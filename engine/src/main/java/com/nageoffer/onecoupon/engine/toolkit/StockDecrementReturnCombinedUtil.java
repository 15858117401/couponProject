package com.nageoffer.onecoupon.engine.toolkit;

public final class StockDecrementReturnCombinedUtil {

    private static final int SECOND_FIELD_BITS = 14;

    public static long extractFirstField(long combined) {
        return (combined >> SECOND_FIELD_BITS) & 0b11;
    }

    public static long extractSecondField(long combined) {
        return combined & ((1 << SECOND_FIELD_BITS) - 1);
    }
}
