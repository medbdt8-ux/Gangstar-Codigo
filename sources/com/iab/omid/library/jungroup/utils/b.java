package com.iab.omid.library.jungroup.utils;

import android.os.Build;
import com.ironsource.N6;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        d.a(jSONObject, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        d.a(jSONObject, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        d.a(jSONObject, N6.F, "Android");
        return jSONObject;
    }
}
