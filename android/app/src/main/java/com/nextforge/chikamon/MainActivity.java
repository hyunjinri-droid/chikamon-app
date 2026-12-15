package com.nextforge.chikamon;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

import com.getcapacitor.BridgeActivity;

import java.util.Locale;

/**
 * 치카몬 메인 화면.
 * 안드로이드 앱 화면(웹뷰)에는 "음성 읽기"와 "화면 켜두기"가 없어서 앱이 직접 해 줘요.
 * 웹 화면에서 window.ChikaNative.speak("..."), keepAwake(true/false), stopSpeak() 로 불러요.
 */
public class MainActivity extends BridgeActivity {

    private TextToSpeech tts;
    private boolean ttsReady = false;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS && tts != null) {
                int r = tts.setLanguage(Locale.KOREAN);
                ttsReady = r != TextToSpeech.LANG_MISSING_DATA && r != TextToSpeech.LANG_NOT_SUPPORTED;
                tts.setSpeechRate(0.95f);
                tts.setPitch(1.0f);
            }
        });
        if (getBridge() != null) {
            WebView wv = getBridge().getWebView();
            if (wv != null) wv.addJavascriptInterface(new Bridge(), "ChikaNative");
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        // 다른 앱으로 나가면 읽던 말은 멈춰요. (양치 화면은 웹 쪽에서 일시정지돼요)
        if (tts != null) tts.stop();
    }

    @Override
    public void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
            tts = null;
        }
        super.onDestroy();
    }

    private class Bridge {
        @JavascriptInterface
        public void speak(String text) {
            if (tts == null || !ttsReady || text == null) return;
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "chikamon");
        }

        @JavascriptInterface
        public void stopSpeak() {
            if (tts != null) tts.stop();
        }

        @JavascriptInterface
        public boolean canSpeak() {
            return ttsReady;
        }

        /** 양치하는 2분 동안 화면이 꺼지지 않게 해요. 끝나거나 멈추면 다시 원래대로. */
        @JavascriptInterface
        public void keepAwake(final boolean on) {
            runOnUiThread(() -> {
                if (on) getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            });
        }
    }
}
