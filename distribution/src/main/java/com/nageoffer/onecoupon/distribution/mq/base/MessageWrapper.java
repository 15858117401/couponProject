package com.nageoffer.onecoupon.distribution.mq.base;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor(force = true)
@AllArgsConstructor
@RequiredArgsConstructor
public final class MessageWrapper<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    @NonNull
    private String keys;

    @NonNull
    private T message;

    private String uuid = UUID.randomUUID().toString();

    private Long timestamp = System.currentTimeMillis();
}
