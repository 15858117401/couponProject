package com.nageoffer.onecoupon.engine.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "兑换优惠券请求参数实体")
public class CouponTemplateRedeemReqDTO {

    @Schema(description = "券来源", example = "0", required = true)
    private Integer source;

    @Schema(description = "店铺编号", example = "1810714735922956666", required = true)
    private String shopNumber;

    @Schema(description = "优惠券模板id", example = "1810966706881941507", required = true)
    private String couponTemplateId;
}
