package com.nageoffer.onecoupon.engine.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nageoffer.onecoupon.engine.dao.entity.CouponTemplateDO;
import org.apache.ibatis.annotations.Param;

public interface CouponTemplateMapper extends BaseMapper<CouponTemplateDO> {

    int decrementCouponTemplateStock(@Param("shopNumber") Long shopNumber, @Param("couponTemplateId") Long couponTemplateId, @Param("decrementStock") Long decrementStock);
}
