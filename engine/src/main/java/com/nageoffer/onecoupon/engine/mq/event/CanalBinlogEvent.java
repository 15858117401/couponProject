package com.nageoffer.onecoupon.engine.mq.event;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class CanalBinlogEvent {

    private List<Map<String, Object>> data;

    private String database;

    private Long es;

    private Long id;

    private Boolean isDdl;

    private Map<String, Object> mysqlType;

    private List<Map<String, Object>> old;

    private List<String> pkNames;

    private String sql;

    private Map<String, Object> sqlType;

    private String table;

    private Long ts;

    private String type;
}
