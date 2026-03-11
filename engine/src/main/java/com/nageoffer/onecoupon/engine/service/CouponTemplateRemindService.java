package com.nageoffer.onecoupon.engine.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nageoffer.onecoupon.engine.dao.entity.CouponTemplateRemindDO;
import com.nageoffer.onecoupon.engine.dto.req.CouponTemplateRemindCancelReqDTO;
import com.nageoffer.onecoupon.engine.dto.req.CouponTemplateRemindCreateReqDTO;
import com.nageoffer.onecoupon.engine.dto.req.CouponTemplateRemindQueryReqDTO;
import com.nageoffer.onecoupon.engine.dto.resp.CouponTemplateRemindQueryRespDTO;
import com.nageoffer.onecoupon.engine.service.handler.remind.dto.CouponTemplateRemindDTO;

import java.util.List;

public interface CouponTemplateRemindService extends IService<CouponTemplateRemindDO> {

    void createCouponRemind(CouponTemplateRemindCreateReqDTO requestParam);

    List<CouponTemplateRemindQueryRespDTO> listCouponRemind(CouponTemplateRemindQueryReqDTO requestParam);

    void cancelCouponRemind(CouponTemplateRemindCancelReqDTO requestParam);

    boolean isCancelRemind(CouponTemplateRemindDTO requestParam);
}
