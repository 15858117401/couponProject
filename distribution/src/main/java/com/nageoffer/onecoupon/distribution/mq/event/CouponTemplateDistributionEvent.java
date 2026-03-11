package com.nageoffer.onecoupon.distribution.mq.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponTemplateDistributionEvent {

    private Long couponTaskId;

    private Long couponTaskBatchId;

    private Long shopNumber;

    private Long couponTemplateId;

    private Date validEndTime;

    private String couponTemplateConsumeRule;

    private Integer batchUserSetSize;

    private Boolean distributionEndFlag;
}
