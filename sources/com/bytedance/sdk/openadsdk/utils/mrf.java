package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public class mrf {
    public long qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private long f13473ud;

    private mrf(boolean z10) {
        if (z10) {
            mzz();
        }
    }

    public static mrf lnr() {
        return new mrf(false);
    }

    public static mrf ud() {
        return new mrf(true);
    }

    public long mml() {
        return SystemClock.elapsedRealtime() - this.f13473ud;
    }

    public boolean mo() {
        return this.f13473ud > 0;
    }

    public void mzz() {
        this.qdl = System.currentTimeMillis();
        this.f13473ud = SystemClock.elapsedRealtime();
    }

    public long qdl() {
        return this.f13473ud;
    }

    public String toString() {
        return String.valueOf(this.qdl);
    }

    public long qdl(mrf mrfVar) {
        return Math.abs(mrfVar.f13473ud - this.f13473ud);
    }
}
