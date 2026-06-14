package com.kpadplayer.sdk.server;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class ResultData<T> implements Serializable {
    private static final long serialVersionUID = 1;
    private T mData;
    private ResponseStatus mResponseStatus;
    private int responseCode;

    public T getData() {
        return this.mData;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public ResponseStatus getResponseStatus() {
        return this.mResponseStatus;
    }

    public void setData(T t10) {
        this.mData = t10;
    }

    public void setResponseCode(int i10) {
        this.responseCode = i10;
    }

    public void setResponseStatus(ResponseStatus responseStatus) {
        this.mResponseStatus = responseStatus;
    }
}
