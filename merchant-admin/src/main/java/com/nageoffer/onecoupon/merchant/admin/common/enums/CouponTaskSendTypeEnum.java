package com.nageoffer.onecoupon.merchant.admin.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum CouponTaskSendTypeEnum {

    IMMEDIATE(0),

    SCHEDULED(1);

    @Getter
    private final int type;
}
