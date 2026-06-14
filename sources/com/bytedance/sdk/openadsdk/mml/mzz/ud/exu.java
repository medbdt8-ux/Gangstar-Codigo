package com.bytedance.sdk.openadsdk.mml.mzz.ud;

import com.bytedance.sdk.component.utils.aaj;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class exu implements lnr {
    public long lnr;
    public long qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    public int f13312ud;

    public void qdl(long j10) {
        this.qdl = j10;
    }

    public void ud(long j10) {
        this.lnr = j10;
    }

    public void qdl(int i10) {
        this.f13312ud = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.mml.mzz.ud.lnr
    public void qdl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.qdl);
            jSONObject.put("buffers_count", this.f13312ud);
            jSONObject.put("total_duration", this.lnr);
        } catch (Throwable th) {
            aaj.lnr("PlayBufferModel", th.getMessage());
        }
    }
}
