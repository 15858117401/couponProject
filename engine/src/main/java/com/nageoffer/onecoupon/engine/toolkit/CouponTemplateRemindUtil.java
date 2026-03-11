package com.nageoffer.onecoupon.engine.toolkit;

import cn.hutool.core.date.DateUtil;
import com.nageoffer.onecoupon.engine.common.enums.CouponRemindTypeEnum;
import com.nageoffer.onecoupon.engine.dto.resp.CouponTemplateRemindQueryRespDTO;
import com.nageoffer.onecoupon.framework.exception.ClientException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CouponTemplateRemindUtil {

    private static final int NEXT_TYPE_BITS = 12;

    private static final int TIME_INTERVAL = 5;
    private static final int TYPE_COUNT = CouponRemindTypeEnum.values().length;

    public static void fillRemindInformation(CouponTemplateRemindQueryRespDTO resp, Long information) {
        List<Date> dateList = new ArrayList<>();
        List<String> remindType = new ArrayList<>();
        Date validStartTime = resp.getValidStartTime();
        for (int i = NEXT_TYPE_BITS - 1; i >= 0; i--) {
            for (int j = 0; j < TYPE_COUNT; j++) {
                if (((information >> (j * NEXT_TYPE_BITS + i)) & 1) == 1) {
                    Date date = DateUtil.offsetMinute(validStartTime, -((i + 1) * TIME_INTERVAL));
                    dateList.add(date);
                    remindType.add(CouponRemindTypeEnum.getDescribeByType(j));
                }
            }
        }
        resp.setRemindTime(dateList);
        resp.setRemindType(remindType);
    }

    public static Long calculateBitMap(Integer remindTime, Integer type) {
        if (remindTime > TIME_INTERVAL * NEXT_TYPE_BITS) {
            throw new ClientException("预约提醒的时间不能早于开票前" + TIME_INTERVAL * NEXT_TYPE_BITS + "分钟");
        }
        return 1L << (type * NEXT_TYPE_BITS + Math.max(0, remindTime / TIME_INTERVAL - 1));
    }
}
