package com.kpadplayer.sdk.server;

/* JADX INFO: loaded from: classes7.dex */
public class ResponseData {
    private String data;
    private Integer forceGdpr = null;
    private int responseCode;

    public String getData() {
        return this.data;
    }

    public Integer getForceGdprApplies() {
        return this.forceGdpr;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setForceGdprApplies(int i10) {
        this.forceGdpr = Integer.valueOf(i10);
    }

    public void setResponseCode(int i10) {
        this.responseCode = i10;
    }

    public String toString() {
        return "responseCode:" + this.responseCode + ",data:" + this.data;
    }
}
