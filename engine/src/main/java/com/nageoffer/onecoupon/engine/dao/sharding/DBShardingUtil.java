package com.nageoffer.onecoupon.engine.dao.sharding;

import cn.hutool.core.lang.Singleton;

import java.util.Collection;
import java.util.List;

public final class DBShardingUtil {

    private static final DBHashModShardingAlgorithm COUPON_TEMPLATE_DB_SHARDING_ALGORITHM = Singleton.get(
            "coupon-template",
            DBHashModShardingAlgorithm.class
    );

    public static int doCouponSharding(Long shopNumber) {
        return COUPON_TEMPLATE_DB_SHARDING_ALGORITHM.getShardingMod(shopNumber, getAvailableDatabases().size());
    }

    private static Collection<String> getAvailableDatabases() {
        return List.of("ds0", "ds1");
    }
}
