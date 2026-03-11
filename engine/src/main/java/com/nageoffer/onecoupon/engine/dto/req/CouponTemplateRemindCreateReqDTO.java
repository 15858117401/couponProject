package com.nageoffer.onecoupon.engine.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "优惠券预约抢券提醒请求参数实体")
public class CouponTemplateRemindCreateReqDTO {

    @Schema(description = "优惠券模板id", example = "1810966706881941507", required = true)
    private String couponTemplateId;

    @Schema(description = "店铺编号", example = "1810714735922956666", required = true)
    private String shopNumber;

    @Schema(description = "提醒方式", example = "0", required = true)
    private Integer type;

    @Schema(description = "提醒时间", example = "5", required = true)
    private Integer remindTime;
}
