package com.nageoffer.onecoupon.engine.service.handler.remind;

import com.nageoffer.onecoupon.engine.service.handler.remind.dto.CouponTemplateRemindDTO;

public interface RemindCouponTemplate {

    boolean remind(CouponTemplateRemindDTO remindCouponTemplateDTO);
}
