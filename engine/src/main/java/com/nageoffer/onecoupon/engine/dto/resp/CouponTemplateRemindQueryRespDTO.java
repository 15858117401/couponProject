package com.nageoffer.onecoupon.engine.dto.resp;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@Schema(description = "查询优惠券预约抢券提醒返回实体")
public class CouponTemplateRemindQueryRespDTO {

    @Schema(description = "优惠券id")
    private Long id;

    @Schema(description = "店铺编号")
    private Long shopNumber;

    @Schema(description = "优惠券名称")
    private String name;

    @Schema(description = "优惠券来源 0：店铺券 1：平台券")
    private Integer source;

    @Schema(description = "优惠对象 0：商品专属 1：全店通用")
    private Integer target;

    @Schema(description = "优惠商品编码")
    private String goods;

    @Schema(description = "优惠类型 0：立减券 1：满减券 2：折扣券")
    private Integer type;

    @Schema(description = "有效期开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date validStartTime;

    @Schema(description = "有效期结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date validEndTime;

    @Schema(description = "领取规则")
    private String receiveRule;

    @Schema(description = "消耗规则")
    private String consumeRule;

    @Schema(description = "预约的时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private List<Date> remindTime;

    private List<String> remindType;
}
