package com.ironsource;

import android.content.Context;
import com.ironsource.C3411b4;
import com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class V3 implements InterfaceC3720t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC3703s7 f35878a;

    protected V3(JSONObject jSONObject, Context context) {
        this.f35878a = a(jSONObject, context);
        Logger.i(V3.class.getSimpleName(), "created ConnectivityAdapter with strategy " + this.f35878a.getClass().getSimpleName());
    }

    @Override // com.ironsource.InterfaceC3720t7
    public void a() {
    }

    @Override // com.ironsource.InterfaceC3720t7
    public void b(String str, JSONObject jSONObject) {
    }

    public void c(Context context) {
        this.f35878a.a(context);
    }

    @Override // com.ironsource.InterfaceC3720t7
    public void a(String str, JSONObject jSONObject) {
    }

    public void b(Context context) {
        this.f35878a.b(context);
    }

    public JSONObject a(Context context) {
        return this.f35878a.c(context);
    }

    public void b() {
        this.f35878a.a();
    }

    private InterfaceC3703s7 a(JSONObject jSONObject, Context context) {
        if (jSONObject.optInt(C3411b4.j.f36707g0) == 1) {
            return new BroadcastReceiverStrategy(this);
        }
        if (!B1.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return new BroadcastReceiverStrategy(this);
        }
        return new C3487fc(this);
    }
}
