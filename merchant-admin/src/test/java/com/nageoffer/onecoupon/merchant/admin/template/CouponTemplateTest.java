package com.nageoffer.onecoupon.merchant.admin.template;

import cn.hutool.core.lang.Assert;
import com.alibaba.fastjson2.JSONObject;
import com.nageoffer.onecoupon.merchant.admin.common.enums.CouponTemplateStatusEnum;
import com.nageoffer.onecoupon.merchant.admin.dao.entity.CouponTemplateDO;
import com.nageoffer.onecoupon.merchant.admin.service.CouponTemplateService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.Date;

@SpringBootTest
public class CouponTemplateTest {

    @Autowired
    private CouponTemplateService couponTemplateService;

    public CouponTemplateDO buildCouponTemplateDO() {
        JSONObject receiveRule = new JSONObject();
        receiveRule.put("limitPerPerson", 1); 
        receiveRule.put("usageInstructions", "使用说明"); 
        JSONObject consumeRule = new JSONObject();
        consumeRule.put("termsOfUse", new BigDecimal("10")); 
        consumeRule.put("maximumDiscountAmount", new BigDecimal("3")); 
        consumeRule.put("explanationOfUnmetC 3onditions", "不满足使用条件说明"); 
        consumeRule.put("validityPeriod", 48); 
        CouponTemplateDO couponTemplateDO = CouponTemplateDO.builder()
                .shopNumber(1810714735922956666L) 
                .name("商品立减券") 
                .source(0) 
                .target(1) 
                .type(0) 
                .validStartTime(new Date()) 
                .validEndTime(new Date()) 
                .stock(10) 
                .receiveRule(receiveRule.toString()) 
                .consumeRule(consumeRule.toString()) 
                .status(CouponTemplateStatusEnum.ACTIVE.getStatus()) 
                .build();
        return couponTemplateDO;
    }

    @Test
    public void testInsertCouponTemplate() {
        boolean saved = couponTemplateService.save(buildCouponTemplateDO());
        Assert.isTrue(saved);
    }
}
