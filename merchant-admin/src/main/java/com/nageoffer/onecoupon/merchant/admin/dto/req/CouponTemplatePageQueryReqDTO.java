package com.nageoffer.onecoupon.merchant.admin.dto.req;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "优惠券模板分页查询参数")
public class CouponTemplatePageQueryReqDTO extends Page {

    @Schema(description = "优惠券名称")
    private String name;

    @Schema(description = "优惠对象 0：商品专属 1：全店通用")
    private Integer target;

    @Schema(description = "优惠商品编码")
    private String goods;

    @Schema(description = "优惠类型 0：立减券 1：满减券 2：折扣券")
    private Integer type;
}
