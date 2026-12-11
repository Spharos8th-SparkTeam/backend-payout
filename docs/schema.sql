CREATE TABLE `payout` (
	`id`	BIGINT	NOT NULL,
	`payout_uuid`	CHAR(36)	NOT NULL,
	`seller_uuid`	CHAR(36)	NOT NULL,
	`trade_uuid`	CHAR(36)	NULL	COMMENT '(구매배송 연동)',
	`gross_amount`	DECIMAL(12,2)	NOT NULL	COMMENT '+) 수수료 차감 전 금액  (구매배송 연동)',
	`fee_rate_percent`	DECIMAL(5,2)	NOT NULL	COMMENT '(고정)',
	`net_amount`	DECIMAL(12,2)	NOT NULL	COMMENT '+) 정산 금액',
	`status`	VARCHAR(20)	NOT NULL	COMMENT 'ex) REQUESTED | PROCESSING | COMPLETED | CANCELED | FAILED'
);

ALTER TABLE `payout` ADD CONSTRAINT `PK_PAYOUT` PRIMARY KEY (
	`id`
);

