package com.nageoffer.onecoupon.merchant.admin.mq.base;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public final class BaseSendExtendDTO {

    private String eventName;

    private String topic;

    private String tag;

    private String keys;

    private Long sentTimeout;

    private Long delayTime;
}
