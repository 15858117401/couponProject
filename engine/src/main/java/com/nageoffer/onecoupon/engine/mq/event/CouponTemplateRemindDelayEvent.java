package com.nageoffer.onecoupon.engine.mq.event;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponTemplateRemindDelayEvent {

    private String couponTemplateId;

    private String shopNumber;

    private String userId;

    private String contact;

    private Integer type;

    private Integer remindTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;

    private Long delayTime;
}
