package com.nageoffer.onecoupon.engine.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum UserCouponStatusEnum {

    UNUSED(0),

    LOCKING(1),

    USED(2),

    EXPIRED(3),

    REVOKED(4);

    @Getter
    private final int code;
}
