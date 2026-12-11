package com.spark.backend_payout.payout.entity;

import com.spark.backend_payout.common.entity.BaseEntity;
import com.spark.backend_payout.payout.entity.custom.Status;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Payout extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long payoutId;

    @Column(name = "payout_uuid", length = 36, nullable = false)
    private String payoutUuid;

    @Column(name = "seller_uuid", nullable = false, length = 36)
    private String sellerUuid;

    @Column(name = "trade_uuid", length = 36)
    private String tradeUuid;

    @Column(name = "gross_amount", precision = 12, scale = 2, nullable = false)
    private BigDecimal grossAmount;

    @Column(name = "fee_rate_percent", precision = 5, scale = 2, nullable = false)
    private BigDecimal feeRatePercent;

    @Column(name = "net_amount", precision = 12, scale = 2, nullable = false)
    private BigDecimal netAmount;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "status", length = 20, nullable = false)
    private Status status = Status.PENDING;
    
}
