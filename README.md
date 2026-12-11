# backend-payout

## 1. 프로젝트 소개 및 목적

`backend-payout`은 글로벌 완구 중고거래 플랫폼 **Respark**의 정산(Payout) 마이크로서비스입니다.  
거래 완료 및 구매 확정 이후 판매자 정산 생성, 정산 조회, 정산 신청, 관리자 정산 승인 및 취소 요청 등 정산 도메인 전반을 담당합니다.

---

## 2. 주요 기능

- **정산 생성**: 결제 완료 시 구매·배송 서비스로부터 상품 가격 및 판매자 계좌 정보를 연동해 정산 데이터 생성
- **정산 조회**: 판매 내역에서 거래 UUID(`tradeUuid`) 기준 정산 정보 조회
- **정산 신청**: 구매 확정 시 관리자 정산 관리 목록에 정산 요청 등록
- **관리자 정산 관리**: 정산 목록 조회, 정산 승인(PG사 정산 신청), 정산 취소 요청 처리

---

## 3. 기술 스택

| 구분 | 기술 |
| :--- | :--- |
| Language | Java 17 |
| Framework | Spring Boot 4.0.10 |
| Web / API | Spring Web MVC, Springdoc OpenAPI (Swagger UI 3.0.3) |
| Data | Spring Data JPA, MySQL (`mysql-connector-j`) |
| Security | Spring Security, JJWT 0.12.6 |
| Build | Gradle |
| Utility | Lombok |

---

## 4. MSA 서비스 구성 및 역할

| 서비스 | 역할 |
| :--- | :--- |
| `Gateway` / `Eureka` | API 라우팅 및 서비스 디스커버리 |
| `Config Repo` | 전 서비스 설정 관리 |
| `backend-user` | 회원 가입/로그인, 인증, 프로필, 멤버십/신고/관리자 |
| `backend-product` | 상품 CRUD, 검색/필터, 카테고리, 찜, AI 시세 조회 |
| `backend-purchase-delivery` | 구매·판매 내역, 구매 확정, 거래 취소, 배송 조회 |
| `backend-chat` | 1:1 채팅, 미디어 첨부, 번역, 거래 안내 메시지 |
| `backend-payment` | 결제 처리, 멤버십 적용, PG/에스크로 연동, 결제 취소 |
| **`backend-payout`** | **정산 생성/조회/신청, 관리자 정산 승인 및 취소 처리** |

---

## 5. 전체 아키텍처

```text
[ Frontend: 유저 / 관리자 페이지 ]
                │
       [ Gateway ] ── [ Eureka ]
                │
  ┌─────────┬───┴─────┬──────────────┬─────────┬─────────┐
  ▼         ▼         ▼              ▼         ▼         ▼
user     product  purchase-       chat     payment    payout
                  delivery                 (결제)     (정산)
```

- `backend-payout`은 Spring Boot 기반 Layered Architecture를 따르며, 현재 공통 설정·보안·예외 처리·공통 엔티티(`common`) 기반 구조가 구성되어 있습니다.
- API Gateway를 통해 `/api/v1/payout/**`, `/api/v1/admin/payout/**` 경로로 요청을 수신합니다.

---

## 6. 디렉터리 구조

```text
backend-payout/
├── docs/
│   ├── api-spec.md                          # 정산 API 정의서
│   ├── feature-spec.md                      # 정산 기능 명세서
│   ├── project-overview.md                  # Respark 전체 아키텍처 개요
│   └── schema.sql                           # 정산 테이블 스키마 정의
├── src/
│   ├── main/
│   │   ├── java/com/spark/backend_payout/
│   │   │   ├── BackendPayoutApplication.java
│   │   │   └── common/
│   │   │       ├── auth/
│   │   │       │   └── LoginMember.java
│   │   │       ├── config/
│   │   │       │   ├── SecurityConfig.java
│   │   │       │   └── SwaggerConfig.java
│   │   │       ├── entity/
│   │   │       │   └── BaseEntity.java
│   │   │       └── error/
│   │   │           ├── BusinessException.java
│   │   │           ├── CustomAccessDeniedHandler.java
│   │   │           ├── CustomAuthenticationEntryPoint.java
│   │   │           ├── CustomSecurityException.java
│   │   │           ├── ErrorCode.java
│   │   │           ├── ErrorResponseDto.java
│   │   │           └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       └── application.yaml
│   └── test/
│       └── java/com/spark/backend_payout/
│           └── BackendPayoutApplicationTests.java
├── build.gradle
├── settings.gradle
└── README.md
```

---

## 7. 실행 방법 및 환경변수 설정 방법

### 사전 요구사항
- JDK 17
- MySQL 8.x (`payout` 데이터베이스 생성 필요)

### 환경 설정
`src/main/resources/application.yaml`에서 서버 포트(`8081`) 및 MySQL 연결 정보를 설정합니다.  

### 빌드 및 실행

```bash
# 빌드
./gradlew build

# 실행 (Linux/macOS)
./gradlew bootRun

# 실행 (Windows)
.\gradlew.bat bootRun
```

### Swagger UI 확인
애플리케이션 실행 후 아래 경로에서 API 문서를 확인할 수 있습니다.
- `http://localhost:8081/swagger-ui.html`

---
