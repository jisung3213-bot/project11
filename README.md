# project11 — 직접 풀어보기 10-3
Java / XML 기반 세컨드 액티비티 계산기.

## 개발 환경
Java 17, AGP 8.2.0, Gradle 8.2, compileSdk 34, minSdk 26, targetSdk 28. 외부 라이브러리 없음.

## 실행
Android Studio에서 저장소를 열고 Gradle JDK 17 및 SDK 34로 동기화 후 실행합니다.

## 동작
MainActivity에서 두 수와 연산을 선택하고 계산하기를 누르면 Intent로 SecondActivity에 전달합니다. 돌아가기 버튼을 누르면 SecondActivity가 계산하고 setResult()로 결과를 반환합니다. MainActivity의 onActivityResult()에서 Toast로 표시합니다. 빈 입력, 잘못된 숫자 및 0으로 나누기를 처리합니다.
