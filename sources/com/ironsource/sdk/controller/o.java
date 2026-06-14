package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.Dc;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f39229c = "o";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f39230d = "activate";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f39231e = "startSession";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f39232f = "finishSession";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f39233g = "impressionOccurred";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f39234h = "getOmidData";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f39235i = "omidFunction";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f39236j = "omidParams";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f39237k = "success";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f39238l = "fail";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f39239m = "%s | unsupported OMID API";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f39240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Dc f39241b = new Dc();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f39242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        JSONObject f39243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f39244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f39245d;

        private a() {
        }
    }

    public o(Context context) {
        this.f39240a = context;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a(java.lang.String r9, com.ironsource.InterfaceC3622na r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.o.a(java.lang.String, com.ironsource.na):void");
    }

    private a a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        a aVar = new a();
        aVar.f39242a = jSONObject.optString(f39235i);
        aVar.f39243b = jSONObject.optJSONObject(f39236j);
        aVar.f39244c = jSONObject.optString("success");
        aVar.f39245d = jSONObject.optString("fail");
        return aVar;
    }
}
