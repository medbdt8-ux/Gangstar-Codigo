package com.bytedance.sdk.openadsdk.core.tvp;

import android.os.SystemClock;
import com.ironsource.C3411b4;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class oth implements com.bytedance.sdk.openadsdk.core.rq.wd.lnr {
    private String mo;
    private long qdl = 0;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private long f13131ud = 0;
    private int lnr = 0;
    private String mml = null;
    private String mzz = null;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private final AtomicBoolean f13132wd = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.core.rq.wd.lnr
    public void qdl(String str) {
        this.mo = str;
        this.qdl = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.wd.lnr
    public void ud(String str) {
        this.mzz = str;
        this.f13131ud = SystemClock.elapsedRealtime();
        this.f13132wd.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.wd.lnr
    public void qdl(int i10, String str, String str2) {
        this.lnr = i10;
        this.mml = str;
        this.mzz = str2;
        this.f13131ud = SystemClock.elapsedRealtime();
        this.f13132wd.set(false);
    }

    public void qdl(com.bytedance.sdk.openadsdk.core.model.ljh ljhVar, String str) {
        if (this.f13132wd.get()) {
            com.bytedance.sdk.openadsdk.mml.lnr.qdl(ljhVar, false, str, "success", this.f13131ud - this.qdl, this.mzz, this.mo, 0, null);
        } else {
            com.bytedance.sdk.openadsdk.mml.lnr.qdl(ljhVar, false, str, C3411b4.g.f36610e, this.f13131ud - this.qdl, this.mzz, this.mo, this.lnr, this.mml);
        }
    }
}
