package com.nageoffer.onecoupon.engine.service.handler.remind.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(description = "发送抢券提醒实体")
public class CouponTemplateRemindDTO {

    @Schema(description = " ", example = "1810966706881941507", required = true)
    private String couponTemplateId;

    @Schema(description = "店铺编号", example = "1810714735922956666", required = true)
    private String shopNumber;

    @Schema(description = "用户id", example = "1810868149847928832", required = true)
    private String userId;

    @Schema(description = "用户联系方式")
    private String contact;

    @Schema(description = "提醒方式", example = "0", required = true)
    private Integer type;

    @Schema(description = "提醒时间")
    private Integer remindTime;

    @Schema(description = "开抢时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;
}
