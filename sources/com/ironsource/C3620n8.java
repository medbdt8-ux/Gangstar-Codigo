package com.ironsource;

import android.content.Context;
import com.ironsource.C3411b4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.n8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3620n8 implements InterfaceC3390a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f38485b = "n8";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C3620n8 f38486c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, H8> f38487a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.ironsource.n8$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3601m8 f38488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f38489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f38490c;

        a(C3601m8 c3601m8, Context context, String str) {
            this.f38488a = c3601m8;
            this.f38489b = context;
            this.f38490c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3620n8.this.f38487a.put(this.f38490c, new C3517h8(this.f38488a, this.f38489b));
        }
    }

    private C3483f8 b(JSONObject jSONObject) {
        C3483f8 c3483f8 = new C3483f8();
        try {
            return a(jSONObject);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return c3483f8;
        }
    }

    private boolean d(JSONObject jSONObject) {
        return jSONObject.optBoolean(C3411b4.i.f36679s0);
    }

    public String c(JSONObject jSONObject) throws JSONException {
        return (jSONObject == null || !jSONObject.has("adViewId")) ? (jSONObject == null || !jSONObject.has("params")) ? "" : new JSONObject(jSONObject.getString("params")).getString("adViewId") : jSONObject.getString("adViewId");
    }

    public static synchronized C3620n8 a() {
        try {
            if (f38486c == null) {
                f38486c = new C3620n8();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f38486c;
    }

    public void d(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = new JSONObject(jSONObject.getString("params")).getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f38485b, "sendMessageToAd fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f38487a.containsKey(string)) {
            Logger.i(f38485b, "sendMessageToAd fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        H8 h82 = this.f38487a.get(string);
        if (h82 != null) {
            h82.c(jSONObject, str, str2);
        }
    }

    private C3483f8 a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(C3411b4.i.O));
            String string = jSONObject2.get("height").toString();
            String string2 = jSONObject2.get("width").toString();
            return new C3483f8(Integer.parseInt(string2), Integer.parseInt(string), jSONObject2.get("label").toString());
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            return new C3483f8();
        }
    }

    public void b(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (!string.isEmpty()) {
            if (this.f38487a.containsKey(string)) {
                H8 h82 = this.f38487a.get(string);
                String string2 = jSONObject.getString(C3411b4.i.f36685v0);
                if (h82 != null) {
                    h82.a(string2, str, str2);
                    return;
                }
                return;
            }
            Logger.i(f38485b, "performWebViewAction fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        Logger.i(f38485b, "performWebViewAction fail - adViewId is empty");
        throw new Exception("adViewId is empty");
    }

    public void c(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (!string.isEmpty()) {
            if (this.f38487a.containsKey(string)) {
                H8 h82 = this.f38487a.get(string);
                this.f38487a.remove(string);
                if (h82 != null) {
                    h82.a(str, str2);
                    return;
                }
                return;
            }
            Logger.i(f38485b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        Logger.i(f38485b, "removeAdView fail - adViewId is empty");
        throw new Exception("adViewId is empty");
    }

    public void a(InterfaceC3534i8 interfaceC3534i8, JSONObject jSONObject, Context context, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (!string.isEmpty()) {
            C3483f8 c3483f8B = b(jSONObject);
            if (!this.f38487a.containsKey(string)) {
                C3601m8 c3601m8 = new C3601m8(interfaceC3534i8, context, string, c3483f8B);
                c3601m8.e(IronSourceStorageUtils.getNetworkStorageDir(context));
                c3601m8.b(jSONObject, str, str2);
                if (d(jSONObject)) {
                    S7.f35745a.d(new a(c3601m8, context, string));
                    return;
                } else {
                    this.f38487a.put(string, c3601m8);
                    return;
                }
            }
            Logger.i(f38485b, "sendMessageToAd fail - collection already contain adViewId");
            throw new Exception("collection already contain adViewId");
        }
        Logger.i(f38485b, "loadWithUrl fail - adViewId is empty");
        throw new Exception("adViewId is empty");
    }

    @Override // com.ironsource.InterfaceC3390a1
    @Nullable
    public H8 a(String str) {
        if (str.isEmpty() || !this.f38487a.containsKey(str)) {
            return null;
        }
        return this.f38487a.get(str);
    }

    public void a(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (!string.isEmpty()) {
            if (this.f38487a.containsKey(string)) {
                H8 h82 = this.f38487a.get(string);
                if (h82 != null) {
                    h82.a(jSONObject, str, str2);
                    return;
                }
                return;
            }
            Logger.i(f38485b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        Logger.i(f38485b, "removeAdView fail - adViewId is empty");
        throw new Exception("adViewId is empty");
    }
}
