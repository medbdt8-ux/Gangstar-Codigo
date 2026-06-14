package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.os.Bundle;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.MessageDigest;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes5.dex */
public class IABRequestHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static IABRequestHandler f19856e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19857a = "InAppBilling";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f19858b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19859c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f19860d = 2;

    class a extends IABAsyncTask {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c f19861d;

        public a(c cVar) {
            this.f19861d = cVar;
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABAsyncTask
        protected Integer a(Bundle bundle) throws Throwable {
            Bundle bundleA = IABRequestHandler.this.a(bundle);
            c cVar = this.f19861d;
            if (cVar != null) {
                cVar.runCallBack(bundleA);
            }
            return 0;
        }
    }

    private static String GET_STR_CONST(int i10) {
        return InAppBilling.a(0, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0294  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle a(android.os.Bundle r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.iab.IABRequestHandler.a(android.os.Bundle):android.os.Bundle");
    }

    private HttpURLConnection b(URL url, int i10) {
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnection = c(url.toString()) ? (HttpsURLConnection) url.openConnection() : (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            HttpURLConnection.setFollowRedirects(true);
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            if (i10 == 1) {
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod("POST");
            } else if (i10 == 0) {
                httpURLConnection.setRequestMethod("GET");
            } else if (i10 == 2) {
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod("PUT");
            }
        } catch (Exception e10) {
            jdump("InAppBilling", e10.getMessage());
            dbg_exception(e10);
        }
        return httpURLConnection;
    }

    private boolean c(String str) {
        return str.contains("https");
    }

    private static void dbg(String str, String str2) {
    }

    private static void dbg_exception(Exception exc) {
    }

    private static void err(String str, String str2) {
    }

    static IABRequestHandler getInstance() {
        if (f19856e == null) {
            f19856e = new IABRequestHandler();
        }
        return f19856e;
    }

    private static void info(String str, String str2) {
    }

    private static void jdump(String str, String str2) {
    }

    public String SHA256(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(GET_STR_CONST(74));
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] bArrDigest = messageDigest.digest();
            for (byte b10 : bArrDigest) {
                stringBuffer.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
            }
        } catch (Exception e10) {
            err("InAppBilling", e10.getMessage());
        }
        return stringBuffer.toString();
    }

    public void doRequestByGet(String str, String str2, c cVar) {
        doRequestByGet(str, str2, null, cVar);
    }

    public void doRequestByPost(String str, String str2, c cVar) {
        doRequestByPost(str, str2, null, cVar);
    }

    public void doRequestByPut(String str, String str2, String str3, c cVar) {
        Bundle bundle = new Bundle();
        bundle.putString("a1", str);
        bundle.putString("a2", str2);
        bundle.putString("a7", str3);
        bundle.putInt("a3", 2);
        new a(cVar).execute(bundle, null);
    }

    public String encodeString(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception e10) {
            dbg_exception(e10);
            return "";
        }
    }

    public void doRequestByGet(String str, String str2, String str3, c cVar) {
        Bundle bundle = new Bundle();
        bundle.putString("a1", str);
        bundle.putString("a2", str2);
        bundle.putString("a7", str3);
        bundle.putInt("a3", 0);
        new a(cVar).execute(bundle, null);
    }

    public void doRequestByPost(String str, String str2, String str3, c cVar) {
        Bundle bundle = new Bundle();
        bundle.putString("a1", str);
        bundle.putString("a2", str2);
        bundle.putString("a7", str3);
        bundle.putInt("a3", 1);
        new a(cVar).execute(bundle, null);
    }
}
