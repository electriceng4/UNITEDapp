# 🎨 UI Architecture - 프론트엔드 구조

> **UnifiedAgentApp에서 이동된 Jetpack Compose UI**

## 📁 feature/ 디렉토리 구조

### 📅 calendar/ - 캘린더 화면
```
calendar/
└── CalendarScreen.kt         # 캘린더 UI 컴포넌트
```

#### 📄 CalendarScreen.kt
- **기능**: 이벤트 캘린더 표시 및 관리
- **특징**: 
  - 날짜별 이벤트 표시
  - 이벤트 생성/수정/삭제
  - 실시간 이벤트 동기화
- **사용 기술**: Jetpack Compose, StateFlow

### 💬 chat/ - 채팅 화면
```
chat/
└── ChatScreen.kt             # 채팅 UI 컴포넌트
```

#### 📄 ChatScreen.kt
- **기능**: AI 어시스턴트와의 채팅 인터페이스
- **특징**:
  - 실시간 메시지 표시
  - 메시지 히스토리 관리
  - AI 응답 표시
- **사용 기술**: Jetpack Compose, LazyColumn

### 🧩 components/ - 공통 컴포넌트
```
components/
├── BottomBar.kt              # 하단 네비게이션 바
└── EmptyState.kt             # 빈 상태 컴포넌트
```

#### 📄 BottomBar.kt
- **기능**: 하단 네비게이션 바
- **특징**:
  - 4개 주요 화면 간 이동
  - 현재 화면 하이라이트
  - 아이콘과 라벨 표시

#### 📄 EmptyState.kt
- **기능**: 빈 상태 표시 컴포넌트
- **특징**:
  - 재사용 가능한 빈 상태 UI
  - 아이콘, 제목, 설명 표시

### 📊 dashboard/ - 대시보드 화면
```
dashboard/
└── DashboardScreen.kt        # 대시보드 UI 컴포넌트
```

#### 📄 DashboardScreen.kt
- **기능**: 개인화된 정보 요약 대시보드
- **특징**:
  - 최근 이벤트 표시
  - 통계 카드
  - 빠른 액션 버튼
- **사용 기술**: Jetpack Compose, Card, LazyColumn

### 📥 inbox/ - 인박스 화면
```
inbox/
└── InboxScreen.kt           # 인박스 UI 컴포넌트
```

#### 📄 InboxScreen.kt
- **기능**: 수집된 데이터 관리
- **특징**:
  - 수집된 아이템 목록
  - 검색 및 필터링
  - 아이템 상세 보기
- **사용 기술**: Jetpack Compose, SearchBar, LazyColumn

## 🧭 navigation/ - 네비게이션

### 📄 MagaApp.kt
- **기능**: 메인 네비게이션 컴포넌트
- **특징**:
  - 4개 주요 화면 간 네비게이션
  - 하단 네비게이션 바 통합
  - 화면별 라우팅 관리

## 🎨 ui/theme/ - UI 테마

### 📄 Color.kt
- **기능**: 앱 전체 색상 정의
- **특징**:
  - Material Design 3 색상 시스템
  - 다크/라이트 테마 지원
  - 브랜드 색상 정의

### 📄 Theme.kt
- **기능**: 앱 전체 테마 정의
- **특징**:
  - Material Design 3 테마
  - 다크/라이트 모드 자동 전환
  - 커스텀 색상 적용

### 📄 Type.kt
- **기능**: 타이포그래피 정의
- **특징**:
  - Material Design 3 타이포그래피
  - 다양한 텍스트 스타일
  - 접근성 고려

## 🏗️ viewmodel/ - ViewModel들

### 📄 CalendarViewModel.kt
- **기능**: 캘린더 화면 상태 관리
- **특징**:
  - 이벤트 목록 관리
  - 날짜별 이벤트 필터링
  - 이벤트 CRUD 작업

### 📄 ChatViewModel.kt
- **기능**: 채팅 화면 상태 관리
- **특징**:
  - 메시지 목록 관리
  - AI 응답 처리
  - 채팅 히스토리 관리

### 📄 DashboardViewModel.kt
- **기능**: 대시보드 화면 상태 관리
- **특징**:
  - 통계 데이터 관리
  - 최근 이벤트 요약
  - 실시간 데이터 동기화

### 📄 InboxViewModel.kt
- **기능**: 인박스 화면 상태 관리
- **특징**:
  - 수집 데이터 목록 관리
  - 검색 및 필터링
  - 데이터 상세 보기

### 📄 MagaViewModelFactory.kt
- **기능**: ViewModel 팩토리
- **특징**:
  - 의존성 주입된 ViewModel 생성
  - Repository 주입
  - 생명주기 관리

## 🔧 util/ - 유틸리티

### 📄 DateUtils.kt
- **기능**: 날짜 관련 유틸리티 함수
- **특징**:
  - 날짜 포맷팅
  - 날짜 계산
  - 시간대 처리

## 📱 메인 앱 파일들

### 📄 MagaAssistantApp.kt
- **기능**: 앱 클래스 (Application)
- **특징**:
  - 앱 초기화
  - 의존성 주입 설정
  - 전역 설정

### 📄 MainActivity.kt
- **기능**: 메인 액티비티
- **특징**:
  - Compose UI 호스팅
  - 네비게이션 설정
  - 테마 적용

## 🎯 UI 설계 원칙

1. **Material Design 3**: 최신 디자인 시스템 적용
2. **반응형**: StateFlow 기반 실시간 UI 업데이트
3. **모듈화**: 재사용 가능한 컴포넌트
4. **접근성**: 접근성 가이드라인 준수
5. **성능**: LazyColumn을 통한 효율적인 리스트 렌더링

## 🔄 UI 데이터 플로우

```
📱 UI → 🏗️ ViewModel → 🏪 Repository → 🗄️ Database → 📱 UI
```

1. **사용자 입력**: UI에서 사용자 액션 감지
2. **상태 관리**: ViewModel에서 상태 업데이트
3. **데이터 처리**: Repository에서 데이터 처리
4. **저장**: Database에 데이터 저장
5. **UI 업데이트**: StateFlow를 통한 자동 UI 업데이트
