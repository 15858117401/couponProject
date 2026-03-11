package com.nageoffer.onecoupon.merchant.admin.dto.req;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
public class CouponTaskCreateReqDTO {

    @Schema(description = "优惠券批次任务名称",
            example = "发送百万优惠券推送任务",
            required = true)
    private String taskName;

    @Schema(description = "优惠券批次任务名称",

            example = "/Users/machen/workspace/nageoffer/onecoupon-rebuild/tmp/oneCoupon任务推送Excel.xlsx",
            required = true)
    private String fileAddress;

    @Schema(description = "通知方式",
            example = "0,3",
            required = true)
    private String notifyType;

    @Schema(description = "优惠券模板id",
            example = "1810966706881941507",
            required = true)
    private String couponTemplateId;

    @Schema(description = "发送类型",
            example = "0",
            required = true)
    private Integer sendType;

    @Schema(description = "发送时间", example = "2024-08-20 12:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date sendTime;
}
