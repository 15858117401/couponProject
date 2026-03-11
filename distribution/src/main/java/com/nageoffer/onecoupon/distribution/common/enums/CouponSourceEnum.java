package com.nageoffer.onecoupon.distribution.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum CouponSourceEnum {

    SHOP(0),

    PLATFORM(1);

    @Getter
    private final int type;
}
