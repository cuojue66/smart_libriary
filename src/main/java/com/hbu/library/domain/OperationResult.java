package com.hbu.library.domain;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 业务操作结果，统一承载成功标志、提示语与附加数据。
 */
public class OperationResult {

    private final boolean success;
    private final String message;
    private final Map<String, Object> data;

    public OperationResult(boolean success, String message, Map<String, Object> data) {
        this.success = success;
        this.message = message;
        this.data = data == null ? Collections.emptyMap() : data;
    }

    public static OperationResult ok(String message) {
        return new OperationResult(true, message, null);
    }

    public static OperationResult ok(String message, Map<String, Object> data) {
        return new OperationResult(true, message, data);
    }

    public static OperationResult fail(String message) {
        return new OperationResult(false, message, null);
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public Map<String, Object> getData() { return data; }

    public Object get(String key) {
        return data.get(key);
    }

    public static Map<String, Object> data(Object... kv) {
        Map<String, Object> map = new LinkedHashMap<>();
        for (int i = 0; i + 1 < kv.length; i += 2) {
            map.put(String.valueOf(kv[i]), kv[i + 1]);
        }
        return map;
    }
}
