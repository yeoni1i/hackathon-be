# AtoCube Backend GitHub 운영 계획

## 프로젝트

**이름:** AtoCube Backend Delivery

| 필드 | 값 |
|---|---|
| Status | Backlog, Ready, In Progress, In Review, Done |
| Priority | P0, P1, P2 |
| Domain | Global, Scratch, Environment, Guardian, Model, Analysis, Community |

### 권장 보기

- `MVP Board`: Status 기준 보드
- `P0 Roadmap`: P0 작업을 마일스톤 기준으로 정렬
- `By Domain`: Domain 기준 그룹

## 라벨

| 이름 | 색상 | 설명 |
|---|---|---|
| `type: feature` | `1D76DB` | 사용자 가치 또는 도메인 기능 |
| `type: bug` | `D73A4A` | 의도와 다른 동작 |
| `type: chore` | `6A737D` | 설정·인프라·유지보수 |
| `type: docs` | `0075CA` | 문서 변경 |
| `type: test` | `BFDADC` | 테스트 추가·개선 |
| `domain: global` | `5319E7` | 공통 기반 |
| `domain: scratch` | `E99695` | 긁음 이벤트 수집·리포트 |
| `domain: environment` | `C5DEF5` | 환경 데이터 |
| `domain: guardian` | `F9D0C4` | 보호자 권한·동의 |
| `domain: model` | `FEF2C0` | 모델 배포·피드백 |
| `domain: analysis` | `D4C5F9` | 분석 준비도·인사이트 |
| `domain: community` | `BFD4F2` | 커뮤니티·익명성 |
| `priority: P0` | `B60205` | MVP 필수 |
| `priority: P1` | `FBCA04` | MVP 이후 핵심 |
| `priority: P2` | `0E8A16` | 확장 단계 |
| `status: needs-data` | `E4E669` | 데이터 확보 후 진행 |
| `status: blocked` | `000000` | 외부 조건으로 중단 |

## 마일스톤

### P0 - 이벤트 수집 기반

긁음 이벤트를 중복과 연결 단절에 안전하게 저장하고 일간 리포트로 조회할 수 있는 단계.

### P1 - 개인 맥락 분석

환경·생활 데이터와 결합하고 충분한 관측기간을 충족한 사용자에게 연관성 기반 인사이트를 제공하는 단계.

### P2 - 보호자와 커뮤니티 확장

권한·감사·익명성 정책을 기반으로 보호자 공유와 유사 사용자 기능을 제공하는 단계.

## 커밋 기반 이슈

### 1. 공통 시간 처리와 API 오류 응답 기반 구축

- **라벨:** `type: feature`, `domain: global`, `priority: P0`
- **마일스톤:** P0 - 이벤트 수집 기반
- **커밋:** `4487d23`
- **완료 조건:**
  - UTC 시간 공급자를 주입할 수 있다.
  - 공통 오류 코드와 응답 형태를 제공한다.
  - 모든 응답에 요청 추적 ID가 포함된다.

### 2. 긁음 이벤트 멱등 수집과 72시간 재동기화

- **라벨:** `type: feature`, `domain: scratch`, `priority: P0`
- **마일스톤:** P0 - 이벤트 수집 기반
- **커밋:** `7101c84`
- **완료 조건:**
  - 동일 배치 재전송은 최초 결과를 반환한다.
  - 다른 배치의 동일 워치 이벤트는 중복 저장하지 않는다.
  - 72시간 초과 이벤트와 backfill 정책을 검증한다.

### 3. 착용시간이 보정된 일간 리포트 제공

- **라벨:** `type: feature`, `domain: scratch`, `priority: P0`
- **마일스톤:** P0 - 이벤트 수집 기반
- **커밋:** `7101c84`
- **완료 조건:**
  - 사용자 타임존 기준으로 날짜 경계를 계산한다.
  - 긁음 횟수·시간·평균 강도를 반환한다.
  - 착용시간당 긁음 시간을 제공한다.

### 4. 환경 격자 관측과 stale 데이터 차단

- **라벨:** `type: feature`, `domain: environment`, `priority: P1`
- **마일스톤:** P1 - 개인 맥락 분석
- **커밋:** `fbdae9c`
- **완료 조건:**
  - 정밀 좌표 대신 기상 격자를 저장한다.
  - 6시간 이상 지난 데이터는 분석에서 제외한다.

### 5. 보호자 동의와 자녀 열람 감사

- **라벨:** `type: feature`, `domain: guardian`, `priority: P1`
- **마일스톤:** P2 - 보호자와 커뮤니티 확장
- **커밋:** `ca23431`
- **완료 조건:**
  - 만 14세 미만 연결에 법정대리인 동의를 요구한다.
  - 권한 없는 타임라인 접근을 거부한다.
  - 허용된 열람도 감사 로그로 기록한다.

### 6. 온디바이스 모델 배포 계약과 오탐 피드백

- **라벨:** `type: feature`, `domain: model`, `priority: P1`
- **마일스톤:** P1 - 개인 맥락 분석
- **커밋:** `82178e6`
- **완료 조건:**
  - 워치가 모델 버전과 해시를 확인할 수 있다.
  - 사용자 오탐 피드백을 원본 이벤트와 별도로 저장한다.

### 7. 개인 분석 데이터 성숙도 관리

- **라벨:** `type: feature`, `domain: analysis`, `priority: P1`, `status: needs-data`
- **마일스톤:** P1 - 개인 맥락 분석
- **커밋:** `728dba1`
- **완료 조건:**
  - 관측일에 따라 분석 상태를 구분한다.
  - 14일 미만 사용자에게 분석 결과를 단정하지 않는다.

### 8. 커뮤니티 그룹 k-익명성 적용

- **라벨:** `type: feature`, `domain: community`, `priority: P2`
- **마일스톤:** P2 - 보호자와 커뮤니티 확장
- **커밋:** `968696a`
- **완료 조건:**
  - 멤버가 20명 미만인 그룹을 추천하지 않는다.

## PR 초안

### 제목

`FEAT: AtoCube 온디바이스 이벤트 수집과 웰니스 분석 기반 구축`

### 연결 이슈

위 1~8번 이슈를 생성한 뒤 PR 본문의 `Closes #` 항목에 연결한다.

### 검토 순서

1. 공통 오류와 시간 처리
2. 긁음 이벤트 멱등성 및 DB 제약
3. 착용시간·타임존 집계
4. 환경 stale 정책
5. 보호자 권한과 감사
6. 모델 피드백 및 분석 성숙도
7. 커뮤니티 익명성
