package com.max.bank.dto.apiresponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.annotation.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class APIContent<T> {

    private String msg;
    private int code;
    private Boolean success;
    private T data;

    public APIContent(int code, String message, Boolean success) {
        this.code = code;
        this.msg = message;
        this.success = success;
    }

    public APIContent(int code, String message, Boolean success, @Nullable T data) {
        this.code = code;
        this.msg = message;
        this.success = success;
        this.data = data;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
