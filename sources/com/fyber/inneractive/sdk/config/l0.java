package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.util.b1;
import com.fyber.inneractive.sdk.util.c1;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f15353a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public UnitDisplayType f15354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f15355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f15356d;

    @Override // com.fyber.inneractive.sdk.util.b1
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        c1.a(jSONObject, ToolBar.REFRESH, this.f15353a);
        c1.a(jSONObject, "unitDisplayType", this.f15354b);
        c1.a(jSONObject, "close", this.f15355c);
        c1.a(jSONObject, "hideDelay", this.f15356d);
        return jSONObject;
    }
}
