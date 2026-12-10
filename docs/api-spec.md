# backend-payout API 정의서 (정산 서비스)

| 요구사항 이름 | HTTP 메소드 | Version | URI | 비고 |
|---|---|---|---|---|
| 정산 생성 | POST | /api/v1 | /payout | 결제 완료 시 구매배송 서비스에 상품 가격, 판매자 계좌 정보 요청 후 정산 데이터 생성 |
| 정산 조회 | GET | /api/v1 | /payout/{tradeUuid} | 판매 내역 페이지에서 거래별 정산 정보 조회 |
| 정산 신청 | POST | /api/v1 | /payout/requests | 구매 확정 시 관리자 정산 관리 목록에 추가 |
| 관리자 정산 목록 조회 | GET | /api/v1 | /admin/payout | |
| 관리자 정산 승인 및 PG사 정산 신청 | POST | /api/v1 | /admin/payout/approvals | 요청일시 생성 및 정산 상태 변경 |
