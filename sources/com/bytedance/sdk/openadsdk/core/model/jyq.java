package com.bytedance.sdk.openadsdk.core.model;

import androidx.work.WorkRequest;

/* JADX INFO: loaded from: classes4.dex */
public class jyq {
    private long qdl = WorkRequest.MIN_BACKOFF_MILLIS;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private long f12970ud = WorkRequest.MIN_BACKOFF_MILLIS;
    private long lnr = 10;
    private long mml = 20;
    private String mzz = "";

    public long lnr() {
        return this.lnr;
    }

    public long mml() {
        return this.mml;
    }

    public String mzz() {
        return this.mzz;
    }

    public long qdl() {
        return this.qdl;
    }

    public long ud() {
        return this.f12970ud;
    }

    public void lnr(long j10) {
        if (j10 <= 0) {
            this.lnr = 10L;
        } else {
            this.lnr = j10;
        }
    }

    public void mml(long j10) {
        if (j10 < 0) {
            this.mml = 20L;
        } else {
            this.mml = j10;
        }
    }

    public void qdl(long j10) {
        if (j10 <= 0) {
            this.qdl = 10L;
        } else {
            this.qdl = j10;
        }
    }

    public void ud(long j10) {
        if (j10 < 0) {
            this.f12970ud = 20L;
        } else {
            this.f12970ud = j10;
        }
    }

    public void qdl(String str) {
        this.mzz = str;
    }
}
