# 🎯 Core Architecture - AI 백엔드 구조

> **UnifiedAgentApp2에서 이동된 AI 데이터 파이프라인**

## 📁 core/ 디렉토리 구조

### 🔍 analyzer/ - AI 분석기들
```
analyzer/
├── OcrProcessor.kt           # OCR 텍스트 추출 처리기
├── RuleParser.kt             # 규칙 기반 텍스트 파싱
└── SimpleAIAnalyzer.kt      # 간단한 AI 분석 엔진
```

#### 📄 OcrProcessor.kt
- **기능**: 이미지에서 텍스트 추출
- **사용처**: 스크린샷, 사진에서 텍스트 인식
- **특징**: 완전 오프라인 OCR 처리

#### 📄 RuleParser.kt
- **기능**: 규칙 기반 텍스트 파싱
- **사용처**: 알림, 이메일에서 구조화된 데이터 추출
- **특징**: 키워드 기반 패턴 매칭

#### 📄 SimpleAIAnalyzer.kt
- **기능**: 간단한 AI 분석 엔진
- **사용처**: 텍스트 분류, 감정 분석, 의도 파악
- **특징**: 로컬 휴리스틱 기반 분석

### 🗄️ database/ - Room 데이터베이스
```
database/
├── Converters.kt             # 데이터 타입 변환기
├── UnifiedDatabase.kt        # 통합 데이터베이스
├── dao/                      # 데이터 접근 객체
│   ├── ContactDao.kt         # 연락처 DAO
│   ├── EventDao.kt          # 이벤트 DAO
│   └── IngestDao.kt         # 수집 데이터 DAO
└── entity/                   # 데이터베이스 엔티티
    ├── ContactEntity.kt      # 연락처 엔티티
    ├── EventEntity.kt       # 이벤트 엔티티
    └── IngestItemEntity.kt   # 수집 아이템 엔티티
```

#### 📄 UnifiedDatabase.kt
- **기능**: 통합 Room 데이터베이스
- **특징**: 모든 데이터를 하나의 데이터베이스에서 관리
- **엔티티**: Contact, Event, IngestItem

#### 📄 Converters.kt
- **기능**: 복잡한 데이터 타입 변환
- **지원 타입**: List<String>, LocalDateTime 등

### 📊 model/ - 데이터 모델
```
model/
├── AnalysisResult.kt         # 분석 결과 모델
├── Contact.kt                # 연락처 모델
├── EntityMappers.kt          # 엔티티 매퍼
├── Event.kt                  # 이벤트 모델
├── IngestItem.kt             # 수집 아이템 모델
└── IngestResult.kt           # 수집 결과 모델
```

#### 📄 EntityMappers.kt
- **기능**: Entity ↔ Model 변환
- **사용처**: 데이터베이스와 UI 간 데이터 변환

### 🏪 repository/ - 데이터 저장소
```
repository/
├── EventRepository.kt        # 이벤트 저장소
├── IngestRepository.kt       # 수집 데이터 저장소
└── SearchRepository.kt       # 검색 저장소
```

#### 📄 EventRepository.kt
- **기능**: 이벤트 CRUD 작업
- **특징**: 실시간 이벤트 관찰 (StateFlow)

#### 📄 IngestRepository.kt
- **기능**: 수집 데이터 관리
- **특징**: 알림, 이메일 데이터 수집 및 저장

#### 📄 SearchRepository.kt
- **기능**: 의미론적 검색
- **특징**: 텍스트 기반 유사도 검색

## 🔄 데이터 플로우

```
📱 알림/이메일 → 🔍 분석기 → 📊 모델 → 🗄️ 데이터베이스 → 📱 UI
```

1. **수집**: 알림, 이메일, OCR 데이터 수집
2. **분석**: AI 분석기로 데이터 처리
3. **저장**: Room 데이터베이스에 저장
4. **표시**: UI에서 실시간 표시

## 🔧 의존성 주입

### 📄 LocalPipelineModule.kt
- **기능**: 모든 Core 컴포넌트 의존성 주입
- **특징**: 수동 DI, 외부 라이브러리 없음
- **제공**: Repository, DAO, Analyzer 등

## 🎯 설계 원칙

1. **로컬 퍼스트**: 모든 처리가 기기 내부에서 수행
2. **모듈화**: 각 컴포넌트가 독립적으로 작동
3. **반응형**: StateFlow 기반 실시간 데이터 동기화
4. **확장성**: 새로운 분석기나 저장소 쉽게 추가 가능
