package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3620n8;
import com.ironsource.InterfaceC3534i8;
import com.ironsource.jg;
import com.ironsource.zg;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a implements InterfaceC3534i8 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f39014d = "loadWithUrl";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f39015e = "sendMessage";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f39016f = "removeAdView";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f39017g = "webviewAction";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f39018h = "handleGetViewVisibility";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f39019i = "functionName";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f39020j = "functionParams";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f39021k = "success";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f39022l = "fail";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f39023m = "errMsg";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f39024n = "%s | unsupported AdViews API";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zg f39025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C3620n8 f39026b = C3620n8.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f39027c;

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.a$a, reason: collision with other inner class name */
    private static class C0456a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f39028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        JSONObject f39029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f39030c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f39031d;

        private C0456a() {
        }
    }

    public a(Context context) {
        this.f39027c = context;
    }

    public void a(zg zgVar) {
        this.f39025a = zgVar;
    }

    @Override // com.ironsource.InterfaceC3534i8
    public void a(String str, JSONObject jSONObject) {
        if (this.f39025a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f39025a.a(str, jSONObject);
    }

    @Override // com.ironsource.InterfaceC3534i8
    public void a(String str, String str2, String str3) {
        a(str, jg.a(str2, str3));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a(java.lang.String r10, com.ironsource.InterfaceC3622na r11) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.a.a(java.lang.String, com.ironsource.na):void");
    }

    private C0456a a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        C0456a c0456a = new C0456a();
        c0456a.f39028a = jSONObject.optString("functionName");
        c0456a.f39029b = jSONObject.optJSONObject("functionParams");
        c0456a.f39030c = jSONObject.optString("success");
        c0456a.f39031d = jSONObject.optString("fail");
        return c0456a;
    }
}
