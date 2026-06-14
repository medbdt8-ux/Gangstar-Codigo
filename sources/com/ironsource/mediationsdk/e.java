package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import com.ironsource.C3417ba;
import com.ironsource.C3595m2;
import com.ironsource.C3598m5;
import com.ironsource.C3631o2;
import com.ironsource.C3633o4;
import com.ironsource.Ee;
import com.ironsource.K9;
import com.ironsource.R1;
import com.ironsource.X1;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f38030a = "1";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f38031b = "102";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f38032c = "102";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f38033d = "GenericNotifications";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f38034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IronSource.a f38035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C3631o2 f38036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private R1 f38037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ISBannerSize f38038i;

    public e(f fVar) {
        this.f38034e = fVar;
    }

    @Deprecated
    public void a(Context context, Map<String, Object> map, List<String> list, h hVar, int i10, C3417ba c3417ba, ISBannerSize iSBannerSize) {
        this.f38038i = iSBannerSize;
        a(context, map, list, hVar, i10, c3417ba);
    }

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected R1 f38039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected d.a f38040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f38041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected String f38042d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected long f38043e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f38044f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f38046h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final URL f38049k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final JSONObject f38050l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final boolean f38051m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final int f38052n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final long f38053o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final boolean f38054p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f38055q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f38056r;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected String f38047i = "";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected int f38048j = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected String f38045g = a((Integer) null);

        public a(R1 r12, URL url, JSONObject jSONObject, boolean z10, C3631o2 c3631o2) {
            this.f38039a = r12;
            this.f38049k = url;
            this.f38050l = jSONObject;
            this.f38051m = z10;
            this.f38052n = c3631o2.g();
            this.f38053o = c3631o2.m();
            this.f38054p = c3631o2.o();
            this.f38055q = c3631o2.p();
            this.f38046h = c3631o2.d();
            this.f38056r = c3631o2.n();
        }

        private void a(long j10, long j11) {
            long time = j10 - (new Date().getTime() - j11);
            if (time > 0) {
                SystemClock.sleep(time);
            }
        }

        protected boolean b() {
            long time;
            IronLog ironLog;
            int responseCode;
            this.f38043e = new Date().getTime();
            try {
                this.f38046h = this.f38048j == 1015 ? 1 : this.f38046h;
                this.f38044f = 0;
                HttpURLConnection httpURLConnectionA = null;
                while (true) {
                    int i10 = this.f38044f;
                    int i11 = this.f38052n;
                    if (i10 >= i11) {
                        this.f38044f = i11 - 1;
                        this.f38045g = a(Integer.valueOf(this.f38041c));
                        return false;
                    }
                    try {
                        time = new Date().getTime();
                        String str = "Auction Handler: auction trial " + (this.f38044f + 1) + " out of " + this.f38052n + " max trials";
                        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, str, 0);
                        IronSourceUtils.i(str);
                        httpURLConnectionA = a(this.f38049k, this.f38053o);
                        ironLog = IronLog.INTERNAL;
                        ironLog.verbose("parameters for auction url: " + this.f38049k.getQuery());
                        ironLog.verbose("parameters for auction POST data: " + this.f38050l);
                        a(httpURLConnectionA, this.f38050l, this.f38054p);
                        responseCode = httpURLConnectionA.getResponseCode();
                    } catch (SocketTimeoutException e10) {
                        C3633o4.d().a(e10);
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                        }
                        this.f38041c = 1006;
                        this.f38042d = "Connection timed out";
                        IronLog.INTERNAL.error("Auction socket timeout exception " + e10.getMessage());
                    } catch (Throwable th) {
                        C3633o4.d().a(th);
                        IronLog.INTERNAL.error("getting exception " + th);
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                        }
                        this.f38041c = 1000;
                        this.f38042d = th.getMessage();
                        this.f38045g = a(Integer.valueOf(this.f38041c));
                        return false;
                    }
                    if (responseCode == 200 || responseCode == 204) {
                        try {
                            a(a(httpURLConnectionA), this.f38051m, this.f38055q);
                            httpURLConnectionA.disconnect();
                            return true;
                        } catch (JSONException e11) {
                            C3633o4.d().a(e11);
                            if (e11.getMessage() != null && e11.getMessage().equalsIgnoreCase("decryption error")) {
                                this.f38041c = 1003;
                                this.f38042d = "Auction decryption error";
                            } else if (e11.getMessage() == null || !e11.getMessage().equalsIgnoreCase("decompression error")) {
                                this.f38041c = 1002;
                                this.f38042d = "Auction parsing error";
                            } else {
                                this.f38041c = 1008;
                                this.f38042d = "Auction decompression error";
                            }
                            this.f38045g = a(Integer.valueOf(this.f38041c));
                            IronLog.INTERNAL.error("Auction handle response exception " + e11.getMessage());
                            httpURLConnectionA.disconnect();
                            return false;
                        }
                    }
                    this.f38041c = 1001;
                    String str2 = "Auction response code not valid, error code response from server - " + responseCode;
                    this.f38042d = str2;
                    ironLog.error(str2);
                    httpURLConnectionA.disconnect();
                    if (this.f38044f < this.f38052n - 1) {
                        a(this.f38053o, time);
                    }
                    this.f38044f++;
                }
            } catch (Exception e12) {
                C3633o4.d().a(e12);
                this.f38041c = 1007;
                this.f38042d = e12.getMessage();
                this.f38044f = 0;
                this.f38045g = a(Integer.valueOf(this.f38041c));
                IronLog.INTERNAL.error("Auction request exception " + e12.getMessage());
                return false;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zB = b();
            R1 r12 = this.f38039a;
            if (r12 == null) {
                return;
            }
            a(zB, r12, new Date().getTime() - this.f38043e);
        }

        private String a() {
            if (this.f38046h == 2) {
                return C3598m5.b().d();
            }
            return C3598m5.b().c();
        }

        private void a(HttpURLConnection httpURLConnection, JSONObject jSONObject, boolean z10) throws Exception {
            String strA;
            String strE;
            String str;
            OutputStream outputStream = httpURLConnection.getOutputStream();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, "UTF-8");
            BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
            if (this.f38046h == 2) {
                try {
                    strA = C3598m5.b().a();
                } catch (JSONException e10) {
                    C3633o4.d().a(e10);
                    this.f38047i = e10.getLocalizedMessage();
                    this.f38048j = 1015;
                    this.f38046h = 1;
                    IronLog.INTERNAL.error("get encrypted session key exception " + e10.getMessage());
                    strA = "";
                }
            } else {
                strA = "";
            }
            String string = jSONObject.toString();
            String strA2 = a();
            if (z10) {
                IronLog.INTERNAL.verbose("compressing and encrypting auction request");
                strE = K9.a(strA2, string);
            } else {
                strE = K9.e(strA2, string);
            }
            if (this.f38046h == 2) {
                str = String.format("{\"sk\" : \"%1$s\", \"ct\" : \"%2$s\"}", strA, strE);
            } else {
                str = String.format("{\"request\" : \"%1$s\"}", strE);
            }
            bufferedWriter.write(str);
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStreamWriter.close();
            outputStream.close();
        }

        private HttpURLConnection a(URL url, long j10) throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            httpURLConnection.setReadTimeout((int) j10);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            return httpURLConnection;
        }

        protected JSONObject a(JSONObject jSONObject, boolean z10) throws JSONException {
            String str;
            String strA = a();
            if (this.f38046h == 2) {
                str = UserDataStore.CITY;
            } else {
                str = Ee.f34789n;
            }
            String string = jSONObject.getString(str);
            if (z10) {
                return b(strA, string);
            }
            return a(strA, string);
        }

        protected void a(String str, boolean z10, boolean z11) throws JSONException {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                if (z10) {
                    jSONObject = a(jSONObject, z11);
                }
                d.a aVarA = d.b().a(jSONObject);
                this.f38040b = aVarA;
                this.f38041c = aVarA.c();
                this.f38042d = this.f38040b.d();
                return;
            }
            throw new JSONException("empty response");
        }

        private JSONObject a(String str, String str2) throws JSONException {
            String strB = K9.b(str, str2);
            if (!TextUtils.isEmpty(strB)) {
                return new JSONObject(strB);
            }
            throw new JSONException("decryption error");
        }

        private String a(HttpURLConnection httpURLConnection) throws IOException {
            InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                } else {
                    bufferedReader.close();
                    inputStreamReader.close();
                    return sb2.toString();
                }
            }
        }

        private JSONObject b(String str, String str2) throws JSONException {
            IronLog.INTERNAL.verbose("decrypting and decompressing auction response");
            String strD = K9.d(str, str2);
            if (strD != null) {
                return new JSONObject(strD);
            }
            throw new JSONException("decompression error");
        }

        protected void a(boolean z10, R1 r12, long j10) {
            if (z10) {
                r12.a(this.f38040b.h(), this.f38040b.a(), this.f38040b.e(), this.f38040b.f(), this.f38040b.b(), this.f38044f + 1, j10, this.f38048j, this.f38047i);
            } else {
                r12.a(this.f38041c, this.f38042d, this.f38044f + 1, this.f38045g, j10);
            }
        }

        private String a(Integer num) {
            return X1.f36023a.a(this.f38056r, num);
        }
    }

    public void a(Context context, i iVar, R1 r12) {
        try {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f38034e.a(context, iVar, r12));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error("execute auction exception " + e10.getMessage());
            if (r12 != null) {
                r12.a(1000, e10.getMessage(), 0, X1.f36023a.a(this.f38034e.a(), 1000), 0L);
            }
        }
    }

    @Deprecated
    public e(IronSource.a aVar, C3631o2 c3631o2, R1 r12) {
        this.f38035f = aVar;
        this.f38036g = c3631o2;
        this.f38037h = r12;
    }

    @Deprecated
    public void a(Context context, Map<String, Object> map, List<String> list, h hVar, int i10, C3417ba c3417ba) {
        try {
            boolean zG = IronSourceUtils.g();
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(this.f38037h, new URL(this.f38036g.a(false)), a(map, list, hVar, i10, zG, c3417ba), zG, this.f38036g));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error("execute auction exception " + e10.getMessage());
            this.f38037h.a(1000, e10.getMessage(), 0, X1.f36023a.a(this.f38036g.n(), 1000), 0L);
        }
    }

    public void a(C3595m2 c3595m2, int i10, C3595m2 c3595m22, String str) {
        Iterator<String> it = c3595m2.b().iterator();
        while (it.hasNext()) {
            d.b().a("reportImpression", c3595m2.c(), d.b().a(it.next(), i10, c3595m2, "", "", str));
        }
        if (c3595m22 != null) {
            Iterator<String> it2 = c3595m22.b().iterator();
            while (it2.hasNext()) {
                d.b().a("reportImpression", "GenericNotifications", d.b().a(it2.next(), i10, c3595m2, "", "102", str));
            }
        }
    }

    public void a(C3595m2 c3595m2, int i10, C3595m2 c3595m22) {
        Iterator<String> it = c3595m2.h().iterator();
        while (it.hasNext()) {
            d.b().a("reportLoadSuccess", c3595m2.c(), d.b().a(it.next(), i10, c3595m2, "", "", ""));
        }
        if (c3595m22 != null) {
            Iterator<String> it2 = c3595m22.h().iterator();
            while (it2.hasNext()) {
                d.b().a("reportLoadSuccess", "GenericNotifications", d.b().a(it2.next(), i10, c3595m2, "", "102", ""));
            }
        }
    }

    public void a(CopyOnWriteArrayList<A> copyOnWriteArrayList, ConcurrentHashMap<String, C3595m2> concurrentHashMap, int i10, C3595m2 c3595m2, C3595m2 c3595m22) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<A> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c());
        }
        a(arrayList, concurrentHashMap, i10, c3595m2, c3595m22);
    }

    public void a(ArrayList<String> arrayList, ConcurrentHashMap<String, C3595m2> concurrentHashMap, int i10, C3595m2 c3595m2, C3595m2 c3595m22) {
        int iJ = c3595m22.j();
        for (String str : arrayList) {
            if (!str.equals(c3595m22.c())) {
                C3595m2 c3595m23 = concurrentHashMap.get(str);
                int iJ2 = c3595m23.j();
                String strI = c3595m23.i();
                String str2 = iJ2 < iJ ? "1" : "102";
                IronLog.INTERNAL.verbose("instance=" + c3595m23.c() + ", instancePriceOrder= " + iJ2 + ", loseReasonCode=" + str2 + ", winnerInstance=" + c3595m22.c() + ", winnerInstancePriceOrder=" + iJ);
                Iterator<String> it = c3595m23.g().iterator();
                while (it.hasNext()) {
                    d.b().a("reportAuctionLose", c3595m23.c(), d.b().a(it.next(), i10, c3595m22, strI, str2, ""));
                }
            }
        }
        if (c3595m2 != null) {
            Iterator<String> it2 = c3595m2.g().iterator();
            while (it2.hasNext()) {
                d.b().a("reportAuctionLose", "GenericNotifications", d.b().a(it2.next(), i10, c3595m22, "", "102", ""));
            }
        }
    }

    private JSONObject a(Map<String, Object> map, List<String> list, h hVar, int i10, boolean z10, C3417ba c3417ba) throws JSONException {
        i iVar = new i(this.f38035f);
        iVar.a(map);
        iVar.a(list);
        iVar.a(hVar);
        iVar.a(i10);
        iVar.a(this.f38038i);
        iVar.a(c3417ba);
        iVar.b(z10);
        return d.b().a(iVar);
    }

    public boolean a() {
        return this.f38034e.b();
    }
}
