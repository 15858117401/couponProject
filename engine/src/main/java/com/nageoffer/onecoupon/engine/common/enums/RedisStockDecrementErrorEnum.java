package com.nageoffer.onecoupon.engine.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum RedisStockDecrementErrorEnum {

    SUCCESS(0, "成功"),

    STOCK_INSUFFICIENT(1, "优惠券已被领取完啦"),

    LIMIT_REACHED(2, "用户已经达到领取上限");

    @Getter
    private final long code;
    @Getter
    private final String message;

    public static boolean isFail(long code) {
        for (RedisStockDecrementErrorEnum status : values()) {
            if (status.code == code) {
                return status != SUCCESS;
            }
        }
        return false;
    }

    public static String fromType(long code) {
        for (RedisStockDecrementErrorEnum method : RedisStockDecrementErrorEnum.values()) {
            if (method.getCode() == code) {
                return method.getMessage();
            }
        }
        throw new IllegalArgumentException("Invalid code: " + code);
    }
}
