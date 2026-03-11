package com.nageoffer.onecoupon.merchant.admin.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum CouponTaskStatusEnum {

    PENDING(0),

    IN_PROGRESS(1),

    FAILED(2),

    SUCCESS(3),

    CANAL(4);

    @Getter
    private final int status;
}
