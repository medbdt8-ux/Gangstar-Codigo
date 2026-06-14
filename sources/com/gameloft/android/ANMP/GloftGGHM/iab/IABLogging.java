package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.text.TextUtils;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.ironsource.C3411b4;
import java.util.Hashtable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class IABLogging {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static IABLogging f19839d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19840a = "InAppBilling";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19841b = 100000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Hashtable f19842c = new Hashtable();

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f19844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f19845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f19846d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f19847e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f19848f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double f19849g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        StringBuffer f19850h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        StringBuffer f19851i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        StringBuffer f19852j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        JSONObject f19853k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        JSONObject f19854l;

        public a() {
            this.f19843a = 0;
            this.f19844b = null;
            this.f19845c = null;
            this.f19846d = null;
            this.f19847e = 0L;
            this.f19848f = 0L;
            this.f19849g = 0.0d;
            this.f19850h = null;
            this.f19851i = null;
            this.f19852j = null;
            this.f19853k = null;
            this.f19854l = null;
        }

        private void a(StringBuffer stringBuffer, String str, String str2) {
            if (!b() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            if (stringBuffer.length() > 0) {
                stringBuffer.append(C3411b4.j.f36698c);
            }
            stringBuffer.append(str);
            stringBuffer.append(C3411b4.j.f36696b);
            stringBuffer.append(str2);
        }

        private boolean b() {
            if (this.f19843a == 0) {
                IABLogging.err("InAppBilling", "Trying to use invalid request");
            }
            return this.f19843a > 0;
        }

        public void AppendParams(StringBuffer stringBuffer, String str) {
            if (b() && !TextUtils.isEmpty(str)) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append(C3411b4.j.f36698c);
                }
                stringBuffer.append(str);
            }
        }

        public void AppendParamsRequestHeaders(String str, String str2) {
            a(this.f19850h, str, str2);
        }

        public void AppendParamsRequestPayload(String str, String str2) {
            a(this.f19851i, str, str2);
        }

        public void AppendParamsResponseHeaders(String str, String str2) {
            a(this.f19852j, str, str2);
        }

        public void ComputeTimeElapsed() {
            if (b() && this.f19849g == 0.0d) {
                this.f19848f = System.currentTimeMillis();
                this.f19849g = (r0 - this.f19847e) / 1000.0d;
            }
        }

        public void GenerateRequestJSONLog() {
            if (b()) {
                try {
                    this.f19853k.put(SDKConstants.REQUEST_ID, this.f19843a);
                    this.f19853k.put("url", this.f19845c);
                    this.f19853k.put("payload", this.f19851i.toString());
                    this.f19853k.put("methodType", this.f19846d);
                    this.f19853k.put("headers", this.f19850h.toString());
                    this.f19853k.put("requestType", this.f19844b);
                } catch (Exception e10) {
                    IABLogging.dbg_exception(e10);
                }
            }
        }

        public void GenerateResponseJSONLog(String str) {
            try {
                this.f19854l.put(SDKConstants.REQUEST_ID, this.f19843a);
                this.f19854l.put("raw_response", str);
                this.f19854l.put("server_headers", this.f19852j.toString());
                this.f19854l.put(ServerProtocol.DIALOG_PARAM_RESPONSE_TYPE, this.f19844b);
            } catch (Exception e10) {
                IABLogging.dbg_exception(e10);
            }
        }

        public long GetRequestId() {
            return this.f19843a;
        }

        public String GetRequestJSONData() {
            return !b() ? "" : this.f19853k.toString();
        }

        public String GetRequestName() {
            return this.f19844b;
        }

        public String GetResponseJSONData() {
            return !b() ? "" : this.f19854l.toString();
        }

        public double GetTimeElapsed() {
            return this.f19849g;
        }

        public void setMethodType(String str) {
            this.f19846d = str;
        }

        public void setUrl(String str) {
            this.f19845c = str;
        }

        public void AppendParamsRequestHeaders(String str) {
            AppendParams(this.f19850h, str);
        }

        public void AppendParamsRequestPayload(String str) {
            AppendParams(this.f19851i, str);
        }

        public a(int i10, String str) {
            this.f19845c = null;
            this.f19846d = null;
            this.f19847e = 0L;
            this.f19848f = 0L;
            this.f19849g = 0.0d;
            this.f19850h = null;
            this.f19851i = null;
            this.f19852j = null;
            this.f19853k = null;
            this.f19854l = null;
            this.f19843a = i10;
            this.f19844b = str;
            this.f19847e = System.currentTimeMillis();
            this.f19850h = new StringBuffer();
            this.f19851i = new StringBuffer();
            this.f19852j = new StringBuffer();
            this.f19853k = new JSONObject();
            this.f19854l = new JSONObject();
        }

        public a(IABLogging iABLogging, int i10, String str, String str2, String str3) {
            this(i10, str);
            this.f19845c = str2;
            this.f19846d = str3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dbg_exception(Exception exc) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void err(String str, String str2) {
    }

    public static IABLogging getInstance() {
        if (f19839d == null) {
            f19839d = new IABLogging();
        }
        return f19839d;
    }

    public void AppendParamsRequestHeaders(String str, String str2, String str3) {
        a aVar;
        if (TextUtils.isEmpty(str3) || !this.f19842c.containsKey(str3) || (aVar = (a) this.f19842c.get(str3)) == null) {
            return;
        }
        aVar.AppendParamsRequestHeaders(str, str2);
    }

    public void AppendParamsRequestPayload(String str, String str2, String str3) {
        a aVar;
        if (TextUtils.isEmpty(str3) || !this.f19842c.containsKey(str3) || (aVar = (a) this.f19842c.get(str3)) == null) {
            return;
        }
        aVar.AppendParamsRequestPayload(str, str2);
    }

    public void AppendParamsResponseHeaders(String str, String str2, String str3) {
        a aVar;
        if (TextUtils.isEmpty(str3) || !this.f19842c.containsKey(str3) || (aVar = (a) this.f19842c.get(str3)) == null) {
            return;
        }
        aVar.AppendParamsResponseHeaders(str, str2);
    }

    public void ComputeTimeElapsed(String str) {
        a aVar;
        if (TextUtils.isEmpty(str) || !this.f19842c.containsKey(str) || (aVar = (a) this.f19842c.get(str)) == null) {
            return;
        }
        aVar.ComputeTimeElapsed();
    }

    public long GetRequestId(String str) {
        a aVar;
        if (TextUtils.isEmpty(str) || !this.f19842c.containsKey(str) || (aVar = (a) this.f19842c.get(str)) == null) {
            return -1L;
        }
        return aVar.GetRequestId();
    }

    public String GetRequestInfo(String str) {
        a aVar;
        if (TextUtils.isEmpty(str) || !this.f19842c.containsKey(str) || (aVar = (a) this.f19842c.get(str)) == null) {
            return "";
        }
        aVar.GenerateRequestJSONLog();
        return aVar.GetRequestJSONData();
    }

    public String GetResponseInfo(String str) {
        a aVar;
        return (TextUtils.isEmpty(str) || !this.f19842c.containsKey(str) || (aVar = (a) this.f19842c.get(str)) == null) ? "" : aVar.GetResponseJSONData();
    }

    public double GetTimeElapsed(String str) {
        a aVar;
        if (TextUtils.isEmpty(str) || !this.f19842c.containsKey(str) || (aVar = (a) this.f19842c.get(str)) == null) {
            return 0.0d;
        }
        aVar.ComputeTimeElapsed();
        return aVar.GetTimeElapsed();
    }

    public void LogInfo(int i10, int i11, String str) {
        try {
            new JSONObject();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            InAppBilling.getInstance();
            InAppBilling.c(14, i10, i11, str);
        } catch (Exception e10) {
            dbg_exception(e10);
        }
    }

    public void RemoveRequestInfo(String str) {
        if (!TextUtils.isEmpty(str) && this.f19842c.containsKey(str)) {
            this.f19842c.remove(str);
        }
    }

    public void AppendParamsRequestHeaders(String str, String str2) {
        a aVar;
        if (TextUtils.isEmpty(str2) || !this.f19842c.containsKey(str2) || (aVar = (a) this.f19842c.get(str2)) == null) {
            return;
        }
        aVar.AppendParamsRequestHeaders(str);
    }

    public void AppendParamsRequestPayload(String str, String str2) {
        a aVar;
        if (TextUtils.isEmpty(str2) || !this.f19842c.containsKey(str2) || (aVar = (a) this.f19842c.get(str2)) == null) {
            return;
        }
        aVar.AppendParamsRequestPayload(str);
    }
}
