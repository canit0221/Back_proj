# SSAFIT 백엔드 에이전트 가이드

## 1. 미션 범위
- `README.md` 명세에 따라 SSAFIT 영상 추천·리뷰 플랫폼 백엔드를 구현한다.
- Tomcat 기반 JSP MVC 웹앱을 skeleton 구조를 참고해 구성한다.
- 필수 요구사항(영상 CRUD, 리뷰 CRUD, 회원·인증 CRUD)을 우선 완성한 뒤 선택/고도화 기능을 단계적으로 확장한다.

## 2. 제품 범위 및 우선순위
| 태그 | 도메인 | 기능 설명 | 우선순위 | 메모 |
| ---: | ------ | --------- | :----: | ---- |
| F01-F05 | 영상 | 부위·난이도·평점 기준 CRUD 및 필터/정렬 | 필수 | 목록/상세 화면 포함 |
| F07-F10 | 리뷰 | 영상별 리뷰 CRUD | 필수 | 본인 리뷰만 수정/삭제 가능 |
| F11-F15 | 회원 | 회원 CRUD, 로그인/로그아웃 | 필수 | 삭제 대신 비활성 상태 유지 |
| F06 | 영상 | 찜/즐겨찾기 | 선택 | 회원과 연동 |
| F16 | 회원 | 팔로우/언팔로우 | 선택 | SNS 그래프 필요 |
| F17 | 커뮤니티 | 게시글 CRUD | 선택 | MVC 패턴 재사용 |
| F18 | 계획 | 운동 계획 관리 + 캘린더 | 선택 | 날짜 기반 조회 |
| F19-F20 | AI | AI 추천·코칭 | 고도화 | 범위·검증 절차 선행 |

## 3. 아키텍처 규칙
- **Front Controller**: `web.xml`에 단일 서블릿 등록 후 URI 패턴별로 컨트롤러에 디스패치.
- **Controller** (`com.ssafy.ssafit.controller`): 요청 파라미터 검증, 서비스 호출, JSP 포워딩.
- **Service** (`com.ssafy.ssafit.service`): 비즈니스 로직, 트랜잭션 처리, 유효성 검증.
- **Repository** (`com.ssafy.ssafit.repository`): JDBC/MyBatis 등 데이터 접근 캡슐화.
- **DTO/VO** (`com.ssafy.ssafit.model`): 요청/응답 DTO 분리, 엔티티 직접 노출 금지.
- **View** (`WEB-INF/views`): JSP + JSTL/EL. 비즈니스 로직 금지.
- **세션/쿠키**: HttpSession, 쿠키 보안 속성(HttpOnly, SameSite) 설정.
- **예외 처리**: 공통 예외 핸들러로 에러 JSP·JSON 응답 분기.

> `skeleton` 프로젝트의 STS/Tomcat 설정(`.project`, `.classpath`, `/build`, `/src`)을 그대로 참고해 실제 프로젝트 구조를 잡는다.

## 4. 기본 API 청사진
```
GET    /videos?part=&sort=
POST   /videos
GET    /videos/{id}
PUT    /videos/{id}
DELETE /videos/{id}

GET    /videos/{id}/reviews
POST   /videos/{id}/reviews
PUT    /reviews/{id}
DELETE /reviews/{id}

POST   /auth/login
POST   /auth/logout
POST   /users
GET    /users/{id}
PUT    /users/{id}
DELETE /users/{id}    # 비활성 처리

POST   /favorites/{videoId}
GET    /favorites
DELETE /favorites/{videoId}

POST   /follow/{userId}
DELETE /follow/{userId}
GET    /followings
GET    /followers

POST   /plans
GET    /plans?month=
PUT    /plans/{id}
DELETE /plans/{id}
```

- 요청/응답 스키마와 검증 규칙, 에러 응답 형식을 구현 전에 문서화한다.
- 컨트롤러 메서드 시그니처와 JSP 포워드 경로를 위 라우트 기준으로 정의한다.

## 5. 데이터 모델 초안
| 엔티티 | 주요 필드 | 비고 |
| ------ | -------- | ---- |
| Video  | `id`, `title`, `part`, `level`, `duration`, `url`, `thumbnail`, `hit`, `avgRating` | `part`, `level`은 enum 고려 |
| Review | `id`, `videoId`, `memberId`, `rating`, `content`, `createdAt`, `updatedAt` | 회원·영상 조합 중복 방지 |
| Member | `id`, `email`, `passwordHash`, `nickname`, `status`, `role`, `createdAt` | 비밀번호 해시 저장, 상태값 도입 |
| AuthSession | `sessionId`, `memberId`, `lastAccess` | 로그아웃 처리를 위한 세션 저장 고려 |
| Wishlist (선택) | `memberId`, `videoId`, `createdAt` | 복합 키 유니크 |
| Follow (선택) | `followerId`, `followeeId`, `createdAt` | 자기 자신 팔로우 금지 |
| Plan (선택) | `id`, `memberId`, `scheduleDate`, `workoutType`, `note` | 날짜 인덱스 필요 |

## 6. 전달 체크리스트
- [ ] skeleton 구조에 맞춰 패키지/디렉터리 구성 확정
- [ ] 컨트롤러 라우트 및 JSP 포워드 경로 매핑
- [ ] 서비스 인터페이스/구현 스텁 정의
- [ ] 리포지토리 인터페이스 및 구현(임시 인메모리 가능) 작성
- [ ] DTO, 밸리데이터, 매퍼 유틸 확보
- [ ] 공통 예외 처리 및 에러 JSP 구성
- [ ] JSTL 라이브러리 등 의존성 배치
- [ ] 빌드/배포(STS, Maven/Gradle 등) 설정 문서화
- [ ] 향후 `README.md`에 환경 구성/실행 방법 반영

## 7. 테스트 및 QA 인수
- 서비스/리포지토리 단위 테스트 작성(실DB 미구현 시 Mock 이용).
- 컨트롤러는 통합 테스트 계획 수립(MockMvc/Postman 등).
- Tomcat에서 JSP 렌더링 스모크 테스트.
- 요구사항 미충족/보류 항목은 변경 로그에 기록하고 공유.

---
아키텍처가 구체화되면 이 문서를 업데이트하고, 선택·고도화 기능은 필수 기능 완료 후 작업 보드에 반영하세요.
