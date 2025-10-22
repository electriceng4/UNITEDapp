# 🚀 MAGA – Local AI Personal Assistant (Unified Edition)

> **완전 오프라인 AI 개인 비서** - 네트워크 없이도 작동하는 프라이버시 중심의 로컬 AI 어시스턴트

## 📋 프로젝트 개요

MAGA는 두 개의 기존 프로젝트를 통합한 완전한 로컬 AI 개인 비서입니다:
- **UnifiedAgentApp** (UI/Frontend) + **UnifiedAgentApp2** (AI Backend) = **MAGA**
- 완전 오프라인 작동, 네트워크 의존성 없음
- 프라이버시 중심의 로컬 데이터 처리

## 🏗️ 프로젝트 구조

### 📁 루트 디렉토리
```
MAGA/
├── 📱 app/                    # 메인 앱 모듈
├── ⚙️ build.gradle.kts        # 루트 Gradle 설정
├── 📋 settings.gradle.kts     # 프로젝트 설정
├── 🔧 gradle/                # Gradle 설정 파일들
├── 📄 gradle.properties       # Gradle 속성
├── 🚫 .gitignore             # Git 무시 파일
└── 📖 README.md              # 프로젝트 문서
```

### 📱 app/ - 메인 앱 모듈
```
app/
├── build.gradle.kts          # 앱 모듈 Gradle 설정
├── proguard-rules.pro        # ProGuard 난독화 규칙
└── src/main/
    ├── AndroidManifest.xml   # 앱 매니페스트 (권한, 서비스 등)
    ├── java/com/example/magaassistant/
    │   ├── 🎯 core/          # AI 백엔드 (UnifiedAgentApp2에서 이동)
    │   ├── 🎨 feature/       # UI 프론트엔드 (UnifiedAgentApp에서 이동)
    │   ├── 🧭 navigation/    # 네비게이션
    │   ├── 🎨 ui/theme/      # UI 테마
    │   ├── 🔧 util/          # 유틸리티
    │   ├── 🏗️ viewmodel/     # ViewModel들
    │   ├── 🔌 di/            # 의존성 주입
    │   ├── MagaAssistantApp.kt  # 앱 클래스
    │   └── MainActivity.kt   # 메인 액티비티
    └── res/                  # 리소스 파일들
```

### 🎯 core/ - AI 백엔드 (UnifiedAgentApp2에서 이동)
```
core/
├── analyzer/                 # AI 분석기들
│   ├── OcrProcessor.kt       # OCR 텍스트 추출 처리기
│   ├── RuleParser.kt        # 규칙 기반 텍스트 파싱
│   └── SimpleAIAnalyzer.kt  # 간단한 AI 분석 엔진
├── database/                 # Room 데이터베이스
│   ├── Converters.kt        # 데이터 타입 변환기
│   ├── UnifiedDatabase.kt   # 통합 데이터베이스
│   ├── dao/                  # 데이터 접근 객체
│   │   ├── ContactDao.kt    # 연락처 DAO
│   │   ├── EventDao.kt      # 이벤트 DAO
│   │   └── IngestDao.kt     # 수집 데이터 DAO
│   └── entity/              # 데이터베이스 엔티티
│       ├── ContactEntity.kt # 연락처 엔티티
│       ├── EventEntity.kt  # 이벤트 엔티티
│       └── IngestItemEntity.kt # 수집 아이템 엔티티
├── model/                   # 데이터 모델
│   ├── AnalysisResult.kt    # 분석 결과 모델
│   ├── Contact.kt           # 연락처 모델
│   ├── EntityMappers.kt    # 엔티티 매퍼
│   ├── Event.kt             # 이벤트 모델
│   ├── IngestItem.kt        # 수집 아이템 모델
│   └── IngestResult.kt      # 수집 결과 모델
└── repository/              # 데이터 저장소
    ├── EventRepository.kt   # 이벤트 저장소
    ├── IngestRepository.kt  # 수집 데이터 저장소
    └── SearchRepository.kt  # 검색 저장소
```

### 🎨 feature/ - UI 프론트엔드 (UnifiedAgentApp에서 이동)
```
feature/
├── calendar/                # 캘린더 화면
│   └── CalendarScreen.kt    # 캘린더 UI 컴포넌트
├── chat/                    # 채팅 화면
│   └── ChatScreen.kt        # 채팅 UI 컴포넌트
├── components/              # 공통 컴포넌트
│   ├── BottomBar.kt         # 하단 네비게이션 바
│   └── EmptyState.kt        # 빈 상태 컴포넌트
├── dashboard/               # 대시보드 화면
│   └── DashboardScreen.kt   # 대시보드 UI 컴포넌트
└── inbox/                   # 인박스 화면
    └── InboxScreen.kt       # 인박스 UI 컴포넌트
```

### 🧭 navigation/ - 네비게이션
```
navigation/
└── MagaApp.kt               # 메인 네비게이션 컴포넌트
```

### 🎨 ui/theme/ - UI 테마
```
ui/theme/
├── Color.kt                 # 색상 정의
├── Theme.kt                 # 테마 정의
└── Type.kt                  # 타이포그래피 정의
```

### 🔧 util/ - 유틸리티
```
util/
└── DateUtils.kt             # 날짜 유틸리티 함수들
```

### 🏗️ viewmodel/ - ViewModel들
```
viewmodel/
├── CalendarViewModel.kt      # 캘린더 ViewModel
├── ChatViewModel.kt          # 채팅 ViewModel
├── DashboardViewModel.kt    # 대시보드 ViewModel
├── InboxViewModel.kt         # 인박스 ViewModel
└── MagaViewModelFactory.kt    # ViewModel 팩토리
```

### 🔌 di/ - 의존성 주입
```
di/
└── LocalPipelineModule.kt   # 로컬 파이프라인 DI 모듈
```

### 📱 메인 앱 파일들
```
├── MagaAssistantApp.kt       # 앱 클래스 (Application)
└── MainActivity.kt          # 메인 액티비티
```

### 📦 리소스 파일들
```
res/
├── drawable/                 # 드로어블 리소스
│   ├── ic_launcher_background.xml
│   └── ic_launcher_foreground.xml
├── mipmap-*/                 # 앱 아이콘 (다양한 해상도)
└── values/                   # 값 리소스
    ├── colors.xml           # 색상 정의
    ├── strings.xml          # 문자열 리소스
    └── themes.xml           # 테마 정의
```

## 🔧 Gradle 설정

### ⚙️ build.gradle.kts (루트)
- 프로젝트 전체 Gradle 설정
- Kotlin, KSP, Android Gradle Plugin 버전 관리

### 📱 app/build.gradle.kts
- 앱 모듈 Gradle 설정
- 의존성 관리 (Compose, Room, Coroutines 등)
- 빌드 설정

### 🔧 gradle/libs.versions.toml
- 의존성 버전 카탈로그
- 모든 라이브러리 버전 중앙 관리

## 🎯 주요 기능

### 🤖 AI 데이터 파이프라인
- **알림 분석**: 시스템 알림에서 이벤트 추출
- **이메일 분석**: Gmail 데이터 처리
- **OCR 처리**: 이미지에서 텍스트 추출
- **로컬 AI 분석**: 완전 오프라인 AI 처리

### 📱 사용자 인터페이스
- **대시보드**: 개인화된 정보 요약
- **캘린더**: 이벤트 관리 및 시각화
- **채팅**: AI 어시스턴트와 대화
- **인박스**: 수집된 데이터 관리

### 🗄️ 데이터 관리
- **Room 데이터베이스**: 로컬 데이터 저장
- **실시간 동기화**: StateFlow 기반 반응형 UI
- **데이터 검색**: 의미론적 검색 기능

## 🚀 빌드 및 실행

### 필수 요구사항
- Android Studio Arctic Fox 이상
- Android SDK API 24 이상
- Kotlin 1.9.22
- Gradle 8.6.1

### 빌드 명령어
```bash
# 디버그 빌드
./gradlew :app:assembleDebug

# 릴리즈 빌드
./gradlew :app:assembleRelease

# 테스트 실행
./gradlew test
```

## 🔒 프라이버시 및 보안

- **완전 오프라인**: 네트워크 연결 없이 작동
- **로컬 데이터**: 모든 데이터는 기기 내부에 저장
- **암호화**: 민감한 데이터는 암호화하여 저장
- **권한 최소화**: 필요한 권한만 요청

## 📄 라이선스

이 프로젝트는 MIT 라이선스 하에 배포됩니다.

## 🤝 기여하기

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📞 지원

문제가 발생하거나 질문이 있으시면 이슈를 생성해 주세요.

---

**MAGA – Local AI Personal Assistant (Unified Edition)**  
*완전 오프라인 AI 개인 비서로 프라이버시를 보호하면서 강력한 AI 기능을 제공합니다.*
