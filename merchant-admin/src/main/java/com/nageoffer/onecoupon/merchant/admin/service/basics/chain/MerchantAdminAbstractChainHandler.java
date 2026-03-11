package com.nageoffer.onecoupon.merchant.admin.service.basics.chain;

import org.springframework.core.Ordered;

public interface MerchantAdminAbstractChainHandler<T> extends Ordered {

    void handler(T requestParam);

    String mark();
}
