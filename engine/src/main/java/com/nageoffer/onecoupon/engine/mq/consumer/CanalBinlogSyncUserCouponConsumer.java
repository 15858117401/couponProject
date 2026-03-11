package com.nageoffer.onecoupon.engine.mq.consumer;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.nageoffer.onecoupon.engine.common.constant.EngineRedisConstant;
import com.nageoffer.onecoupon.engine.mq.event.CanalBinlogEvent;
import com.nageoffer.onecoupon.engine.mq.event.UserCouponDelayCloseEvent;
import com.nageoffer.onecoupon.engine.mq.producer.UserCouponDelayCloseProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
@RocketMQMessageListener(
        topic = "one-coupon_canal_engine-service_common-sync_topic${unique-name:}",
        consumerGroup = "one-coupon_canal_engine-service_common-sync_cg${unique-name:}"
)
public class CanalBinlogSyncUserCouponConsumer implements RocketMQListener<CanalBinlogEvent> {

    private final StringRedisTemplate stringRedisTemplate;
    private final UserCouponDelayCloseProducer couponDelayCloseProducer;

    @Value("${one-coupon.user-coupon-list.save-cache.type:direct}")
    private String userCouponListSaveCacheType;

    @Override
    public void onMessage(CanalBinlogEvent canalBinlogEvent) {
        if (ObjectUtil.notEqual(userCouponListSaveCacheType, "binlog")) {
            return;
        }
        Map<String, Object> first = CollUtil.getFirst(canalBinlogEvent.getData());
        String couponTemplateId = first.get("coupon_template_id").toString();
        String userCouponId = first.get("id").toString();
        
        if (ObjectUtil.equal(canalBinlogEvent.getType(), "INSERT")) {
            
            String userCouponListCacheKey = String.format(EngineRedisConstant.USER_COUPON_TEMPLATE_LIST_KEY, first.get("user_id").toString());
            String userCouponItemCacheKey = StrUtil.builder()
                    .append(couponTemplateId)
                    .append("_")
                    .append(userCouponId)
                    .toString();
            Date receiveTime = DateUtil.parse(first.get("receive_time").toString());
            stringRedisTemplate.opsForZSet().add(userCouponListCacheKey, userCouponItemCacheKey, receiveTime.getTime());

            Double scored;
            try {
                scored = stringRedisTemplate.opsForZSet().score(userCouponListCacheKey, userCouponItemCacheKey);
                
                if (scored == null) {
                    
                    stringRedisTemplate.opsForZSet().add(userCouponListCacheKey, userCouponItemCacheKey, receiveTime.getTime());
                }
            } catch (Throwable ex) {
                log.warn("查询Redis用户优惠券记录为空或抛异常，可能Redis宕机或主从复制数据丢失，基础错误信息：{}", ex.getMessage());
                
                stringRedisTemplate.opsForZSet().add(userCouponListCacheKey, userCouponItemCacheKey, receiveTime.getTime());
            }

            UserCouponDelayCloseEvent userCouponDelayCloseEvent = UserCouponDelayCloseEvent.builder()
                    .couponTemplateId(couponTemplateId)
                    .userCouponId(userCouponId)
                    .userId(first.get("user_id").toString())
                    .delayTime(DateUtil.parse(first.get("valid_end_time").toString()).getTime())
                    .build();
            SendResult sendResult = couponDelayCloseProducer.sendMessage(userCouponDelayCloseEvent);

            if (ObjectUtil.notEqual(sendResult.getSendStatus().name(), "SEND_OK")) {
                log.warn("发送优惠券关闭延时队列失败，消息参数：{}", JSON.toJSONString(userCouponDelayCloseEvent));
            }
        }
    }
}
