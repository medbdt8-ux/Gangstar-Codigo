package com.bytedance.sdk.openadsdk.mml.mzz.ud;

import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a;
import com.bytedance.sdk.component.utils.aaj;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class rdp implements lnr {
    private final int lnr;
    private final int mml;
    private final String mzz;
    private long qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private long f13319ud;

    public rdp(a aVar) {
        this.lnr = aVar.qdl();
        this.mml = aVar.ud();
        this.mzz = aVar.lnr();
    }

    public void qdl(long j10) {
        this.qdl = j10;
    }

    public void ud(long j10) {
        this.f13319ud = j10;
    }

    @Override // com.bytedance.sdk.openadsdk.mml.mzz.ud.lnr
    public void qdl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.qdl);
            jSONObject.put("total_duration", this.f13319ud);
            jSONObject.put("error_code", this.lnr);
            jSONObject.put("extra_error_code", this.mml);
            jSONObject.put("error_message", this.mzz);
        } catch (Throwable th) {
            aaj.lnr("PlayErrorModel", th.getMessage());
        }
    }
}
