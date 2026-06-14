package com.tapjoy.internal;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q {
    public static final void a(JSONObject jSONObject, String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!(obj instanceof String) || ((CharSequence) obj).length() > 0) {
            jSONObject.putOpt(key, obj);
        }
    }
}
