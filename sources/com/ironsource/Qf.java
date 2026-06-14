package com.ironsource;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Qf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String[] f35666a = Pf.f35614a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final P6 f35667b = new P6();

    @NotNull
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = this.f35667b.a(this.f35666a);
        Intrinsics.checkNotNullExpressionValue(jSONObjectA, "mGlobalDataReader.getDataByKeys(mTokenKeyList)");
        return a(jSONObjectA);
    }

    @NotNull
    public final JSONObject a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectA = this.f35667b.a(context, this.f35666a);
        Intrinsics.checkNotNullExpressionValue(jSONObjectA, "mGlobalDataReader.getDat…s(context, mTokenKeyList)");
        return a(jSONObjectA);
    }

    private final JSONObject a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectB = Q6.b(jSONObject.optJSONObject(N6.f35439u));
        if (jSONObjectB != null) {
            jSONObject.put(N6.f35439u, jSONObjectB);
        }
        return jSONObject;
    }
}
