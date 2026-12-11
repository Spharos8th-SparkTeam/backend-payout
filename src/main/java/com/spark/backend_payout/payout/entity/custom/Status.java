package com.spark.backend_payout.payout.entity.custom;

import lombok.Getter;

@Getter
public enum Status {

    PENDING("정산 대기"),
    REQUESTED("정산 요청"),
    PROCESSING("정산 처리중"),
    COMPLETED("정산 완료");

    private final String description;

    Status(String description) {
        this.description = description;
    }
}
