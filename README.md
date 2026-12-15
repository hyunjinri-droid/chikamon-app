# 치카몬 앱 (Android, Capacitor)

**치카몬 - 세균몬 잡고 이빨 요정 구하는 양치 타이머**
2분 10초 동안 입 그림을 따라 양치하면 세균몬을 잡고 갇혀 있던 요정을 구해 도감에 모아요.

- 패키지명: `com.nextforge.chikamon`
- 방식: Capacitor 8, 화면 파일을 앱 안에 넣은 오프라인 앱 (웹 서버 없음, 인터넷 안 씀)
- 화면: `www/index.html` 한 파일 + `www/fonts/` (Jua, 고운돋움, SIL OFL)
- 광고·로그인·데이터 전송 없음. 기록은 폰 안(웹뷰 저장소)에만 있어요.

## 폴더 구성

| 경로 | 내용 |
|---|---|
| `www/` | 앱 화면 (HTML·CSS·JS 한 파일 + 글꼴) |
| `android/` | 안드로이드 스튜디오 프로젝트 |
| `android/app/src/main/java/.../MainActivity.java` | 음성 안내(TTS)와 양치 중 화면 켜두기 |
| `resources/` | 아이콘 원본, 플레이스토어 아이콘 512px |
| `capacitor.config.json` | 앱 이름·배경색·안전 영역 설정 |
| `docs/planning.md` | 치카몬 기획안 (세계관, 캐릭터 11쌍, 양치 흐름, 수익화 계획) |
| `docs/store-listing.md` | 스토어 등록 자료 (설명 글, 타겟 연령, 데이터 보안 답변) |
| `docs/store-images/` | 스토어 아이콘 512px, 대표 이미지, 스크린샷 6장 |
| `docs/prototype/index.html` | 브라우저에서 열어 보는 프로토타입 |
| `docs/privacy.html` | 개인정보처리방침 원본 (공개 주소: https://calc.richerly.com/chikamon-privacy.html) |

## 테스트용 APK 받기 (Android Studio 없이)

main에 올리면 GitHub Actions가 자동으로 APK를 만들어요 (5~10분).
1. 저장소 → **Releases** → **테스트용 APK (최신)**
2. 폰에서 `chikamon-test.apk`를 받아 설치 ("출처를 알 수 없는 앱" 허용 필요)

## 스토어용 AAB 만들기

1. 저장소 Settings → Secrets and variables → Actions에 4개 등록
   `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, `ANDROID_KEY_PASSWORD`
2. Actions → **스토어용 AAB 만들기** → Run workflow (버전 이름 입력)
3. Releases → **스토어 업로드용 AAB (최신)** 의 `.aab`를 출시 대행 개발자에게 전달

> 업로드 키(.jks)는 저장소에 올리지 말고 따로 보관하세요. 앱을 업데이트할 때 같은 키가 필요해요.

## 앱 전용 기능

- **음성 안내**: 안드로이드 음성 엔진(TTS)으로 읽어요. 한국어 음성이 없는 폰에서는 화면 글자로만 안내해요.
- **화면 켜두기**: 양치하는 동안만 화면이 꺼지지 않아요. 멈추거나 끝나면 원래대로 돌아가요.
- **뒤로 가기**: 처음 화면에서는 앱을 내리고, 양치 중에는 일시정지, 다른 화면에서는 처음 화면으로 가요.
- **시즌**: 12월 1일 ~ 1월 15일은 크리스마스 모드(눈, 징글벨, 시즌 캐릭터 3쌍, 선물상자 캡슐)
- **테스트 모드**: 처음 화면의 "치카몬" 글자를 **7번 연속** 누르면 "빠르게(약 20초)" 스위치가 나타나요. 출시 빌드에도 숨겨진 채로 들어 있으니 아이에게 알려주지 마세요.

## 화면을 고친 뒤에는

`www/index.html`을 고친 다음 `npx cap sync android`를 실행해야 앱에 반영돼요.

## 서명 키와 Secrets

- 업로드 키는 저장소에 없어요. 저장소를 복사한 곳에서 스토어용 AAB를 만들려면 그 저장소의 Settings → Secrets에도 같은 4개를 다시 넣어야 해요.
- Releases(테스트 APK, 스토어 AAB)는 저장소를 복사해도 따라가지 않아요. 복사한 저장소에서 Actions를 한 번 돌리면 다시 만들어져요.
