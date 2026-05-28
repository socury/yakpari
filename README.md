# 약팔이 (yakpari)

## 실행 방법

```bash
docker compose up --build
```

위 명령 하나로 애플리케이션이 빌드되고 `http://localhost:8080`에서 실행됩니다.\
API 키와 JWT 시크릿은 기본값이 내장되어 있어 별도 설정 없이 동작합니다.

swagger: `http://localhost:8080/swagger-ui/index.html`


## 테스트 계정

| 구분 | 이메일 | 비밀번호 | 권한 |
|------|--------|---------|------|
| 관리자 | `admin@test.com` | `admin1234` | ADMIN |
| 일반 사용자 | `user@test.com` | `user1234` | USER |


## 주요 엔드포인트

### 인증 (`/api/auth`, `/api/token`)
| 메서드 | 경로 | 설명 | 인증 |
|--------|------|------|------|
| POST | `/api/auth/signup` | 회원가입 | - |
| POST | `/api/auth/login` | 로그인 (Access/Refresh 토큰 발급) | - |
| POST | `/api/auth/logout` | 로그아웃 | 필요 |
| POST | `/api/token` | AccessToken 재발급 | - |

### 의약품 (`/api/medications`)
| 메서드 | 경로 | 설명 | 인증 |
|--------|------|------|------|
| GET | `/api/medications?keyword=` | 약 검색 (오타 자동 교정) | - |
| GET | `/api/medications/{itemSeq}` | 약 상세 조회 | - |
| GET | `/api/medications/{itemSeq}/alternatives` | 동일 성분 대체약 조회 | - |

### 내 복약 (`/api/me/medications`)
| 메서드 | 경로 | 설명 | 인증 |
|--------|------|------|------|
| POST | `/api/me/medications` | 복약 정보 등록 | 필요 |
| GET | `/api/me/medications` | 복약 목록 조회 | 필요 |
| PUT | `/api/me/medications/{id}` | 복약 정보 수정 | 필요 |
| DELETE | `/api/me/medications/{id}` | 복약 정보 삭제 | 필요 |
| GET | `/api/me/medications/safety-check?itemSeq=` | 복용 안전성 체크 | 필요 |

### 관리자 (`/api/admin`)
| 메서드 | 경로 | 설명 | 인증 |
|--------|------|------|------|
| GET | `/api/admin/search-logs` | 전체 검색 기록 조회 | ADMIN |

