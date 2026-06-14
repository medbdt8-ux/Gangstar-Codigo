package com.ironsource;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.ironsource.mediationsdk.logger.IronLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.k8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3567k8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC3534i8 f37485a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebView f37487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f37488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f37489e = C3567k8.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f37490f = {"handleGetViewVisibility"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f37491g = {C3500g8.f37202h, C3500g8.f37203i, C3500g8.f37201g, "handleGetViewVisibility", C3500g8.f37204j};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private fg f37486b = new fg();

    /* JADX INFO: renamed from: com.ironsource.k8$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f37492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ JSONObject f37495d;

        a(String str, String str2, String str3, JSONObject jSONObject) {
            this.f37492a = str;
            this.f37493b = str2;
            this.f37494c = str3;
            this.f37495d = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!C3567k8.this.b(this.f37492a)) {
                    String str = "ISNAdViewLogic | handleMessageFromController | cannot handle command: " + this.f37492a;
                    Log.e(C3567k8.this.f37489e, str);
                    C3567k8.this.a(this.f37493b, str);
                    return;
                }
                if (this.f37492a.equalsIgnoreCase("handleGetViewVisibility")) {
                    C3567k8.this.e(this.f37494c);
                } else if (this.f37492a.equalsIgnoreCase(C3500g8.f37204j) || this.f37492a.equalsIgnoreCase(C3500g8.f37203i)) {
                    C3567k8.this.a(this.f37495d.getString("params"), this.f37494c, this.f37493b);
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                String str2 = "ISNAdViewLogic | handleMessageFromController | Error while trying handle message: " + this.f37492a;
                Log.e(C3567k8.this.f37489e, str2);
                C3567k8.this.a(this.f37493b, str2);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.k8$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f37497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37498b;

        b(String str, String str2) {
            this.f37497a = str;
            this.f37498b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3567k8.this.f37487c.evaluateJavascript(this.f37497a, null);
            } catch (Throwable th) {
                C3633o4.d().a(th);
                Log.e(C3567k8.this.f37489e, "injectJavaScriptIntoWebView | Error while trying inject JS into external adUnit: " + this.f37498b + "Android API level: " + Build.VERSION.SDK_INT);
            }
        }
    }

    private void d() {
        if (this.f37485a == null || this.f37486b == null) {
            return;
        }
        a(C3500g8.f37195a, a());
    }

    private boolean h(String str) {
        for (String str2 : this.f37490f) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    private boolean i(String str) {
        return str.equalsIgnoreCase(C3500g8.f37205k);
    }

    public void e() {
        if (this.f37485a == null || this.f37486b == null) {
            return;
        }
        a(C3500g8.f37196b, a());
    }

    public void f(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adViewId", this.f37488d);
            a(str, jSONObject);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void g(String str) {
        this.f37488d = str;
    }

    public void a(WebView webView) {
        this.f37487c = webView;
    }

    public void b() {
        this.f37485a = null;
        this.f37486b = null;
    }

    public String c() {
        return this.f37488d;
    }

    public void a(InterfaceC3534i8 interfaceC3534i8) {
        this.f37485a = interfaceC3534i8;
    }

    public void c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("method");
            if (!TextUtils.isEmpty(strOptString) && h(strOptString)) {
                if (strOptString.equalsIgnoreCase("handleGetViewVisibility")) {
                    a(jSONObject, (String) null, (String) null);
                }
            } else {
                a(jSONObject.optString(C3500g8.f37216v, C3500g8.f37197c), jSONObject);
            }
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            Log.e(this.f37489e, "ISNAdViewLogic | receiveMessageFromExternal | Error while trying handle message: " + str);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        for (String str2 : this.f37491g) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    private void d(String str) {
        S7.f35745a.d(new b("javascript:try{" + str + "}catch(e){console.log(\"JS exception: \" + JSON.stringify(e));}", str));
    }

    public void a(String str, JSONObject jSONObject) {
        InterfaceC3534i8 interfaceC3534i8 = this.f37485a;
        if (interfaceC3534i8 != null) {
            interfaceC3534i8.a(str, jSONObject);
        }
    }

    public void e(String str) throws JSONException {
        JSONObject jSONObjectA = this.f37486b.a();
        jSONObjectA.put("adViewId", this.f37488d);
        a(str, jSONObjectA);
    }

    public void a(String str, String str2) {
        InterfaceC3534i8 interfaceC3534i8 = this.f37485a;
        if (interfaceC3534i8 != null) {
            interfaceC3534i8.a(str, str2, this.f37488d);
        }
    }

    void a(String str, JSONObject jSONObject, String str2, String str3) {
        if (this.f37485a == null) {
            C3789x8.a(Xd.f36100t, new C3704s8().a(D5.f34592y, "mDelegate is null").a());
        } else {
            S7.f35745a.d(new a(str, str3, str2, jSONObject));
        }
    }

    public void a(String str, int i10, boolean z10) {
        this.f37486b.a(str, i10, z10);
        if (i(str)) {
            d();
        }
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C3500g8.f37213s, this.f37486b.a());
            jSONObject.put(C3500g8.f37210p, jSONObject2);
            jSONObject.put("adViewId", c());
            return jSONObject;
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return new JSONObject();
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        a(a(jSONObject).toString(), str, str2);
    }

    public void a(String str, String str2, String str3) throws JSONException {
        if (this.f37487c == null) {
            String str4 = "No external adUnit attached to ISNAdView while trying to send message: " + str;
            Log.e(this.f37489e, str4);
            this.f37485a.a(str3, str4, this.f37488d);
            return;
        }
        try {
            new JSONObject(str);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            str = "\"" + str + "\"";
        }
        d(a(str));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adViewId", this.f37488d);
        a(str2, jSONObject);
    }

    private String a(String str) {
        return String.format(C3500g8.f37215u, str);
    }

    private JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", jSONObject.getString("id"));
            jSONObject2.put("data", this.f37486b.a());
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            Log.e(this.f37489e, "Error while trying execute method buildVisibilityMessageForAdUnit | params: " + jSONObject);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject2;
    }
}
