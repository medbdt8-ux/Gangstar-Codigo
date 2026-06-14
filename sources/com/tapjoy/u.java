package com.tapjoy;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJAdUnitJSBridge f53533a;

    public u(TJAdUnitJSBridge tJAdUnitJSBridge) {
        this.f53533a = tJAdUnitJSBridge;
    }

    @com.tapjoy.internal.a0
    public void execute(String str, JSONObject jSONObject) {
        TapjoyLog.d("ExternalEventHandler -- name=" + str + "; data=" + jSONObject.toString());
        this.f53533a.invokeJSAdunitMethod(str, jSONObject);
    }
}
