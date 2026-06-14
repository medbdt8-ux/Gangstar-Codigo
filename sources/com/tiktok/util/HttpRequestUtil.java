package com.tiktok.util;

import androidx.annotation.Nullable;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.ironsource.D5;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTCrashHandler;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
import v5.b;

/* JADX INFO: loaded from: classes8.dex */
public class HttpRequestUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f53823a = "com.tiktok.util.HttpRequestUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f53824b = new b(HttpRequestUtil.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static int f53825c = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f53826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f53827b;

        public a() {
            int i10 = f53825c;
            this.f53826a = i10;
            this.f53827b = i10;
        }

        public void configConnection(HttpURLConnection httpURLConnection) {
            int i10 = this.f53826a;
            if (i10 != f53825c) {
                httpURLConnection.setConnectTimeout(i10);
            }
            int i11 = this.f53827b;
            if (i11 != f53825c) {
                httpURLConnection.setReadTimeout(i11);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [v5.b] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [v5.b] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static byte[] a(String str) throws Throwable {
        ?? string;
        GZIPOutputStream gZIPOutputStream;
        ?? r02 = 0;
        gZIPOutputStream = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        r02 = 0;
        if (str == null || str.length() == 0) {
            return null;
        }
        int i10 = 0;
        i10 = 0;
        i10 = 0;
        i10 = 0;
        i10 = 0;
        i10 = 0;
        byte[] byteArray = new byte[0];
        try {
            try {
                string = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(string);
                } catch (IOException e10) {
                    e = e10;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                String str2 = D5.N;
                gZIPOutputStream.write(str.getBytes(D5.N));
                try {
                    gZIPOutputStream.close();
                    r02 = str2;
                } catch (IOException e11) {
                    b bVar = f53824b;
                    bVar.error(e11, e11.toString(), new Object[0]);
                    r02 = bVar;
                }
                byteArray = string.toByteArray();
                try {
                    string.close();
                } catch (IOException e12) {
                    r02 = f53824b;
                    string = e12.toString();
                    i10 = new Object[0];
                    r02.error(e12, string, i10);
                }
            } catch (IOException e13) {
                e = e13;
                gZIPOutputStream2 = gZIPOutputStream;
                f53824b.error(e, e.toString(), new Object[0]);
                r02 = gZIPOutputStream2;
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                        r02 = gZIPOutputStream2;
                    } catch (IOException e14) {
                        b bVar2 = f53824b;
                        bVar2.error(e14, e14.toString(), new Object[0]);
                        r02 = bVar2;
                    }
                }
                if (string != 0) {
                    byteArray = string.toByteArray();
                    try {
                        string.close();
                    } catch (IOException e15) {
                        r02 = f53824b;
                        string = e15.toString();
                        i10 = new Object[0];
                        r02.error(e15, string, i10);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r02 = gZIPOutputStream;
                if (r02 != 0) {
                    try {
                        r02.close();
                    } catch (IOException e16) {
                        f53824b.error(e16, e16.toString(), new Object[i10]);
                    }
                }
                if (string == 0) {
                    throw th;
                }
                string.toByteArray();
                try {
                    string.close();
                    throw th;
                } catch (IOException e17) {
                    f53824b.error(e17, e17.toString(), new Object[i10]);
                    throw th;
                }
            }
        } catch (IOException e18) {
            e = e18;
            string = 0;
        } catch (Throwable th3) {
            th = th3;
            string = 0;
        }
        return byteArray;
    }

    private static String b(InputStream inputStream) {
        BufferedReader bufferedReader;
        StringBuilder sb2;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            try {
                sb2 = new StringBuilder();
            } finally {
            }
        } catch (Exception e10) {
            TTCrashHandler.handleCrash(f53823a, e10, 1);
            return null;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                String strTrim = sb2.toString().trim();
                bufferedReader.close();
                return strTrim;
            }
            sb2.append(line);
            TTCrashHandler.handleCrash(f53823a, e10, 1);
            return null;
        }
    }

    public static HttpsURLConnection connect(String str, Map<String, String> map, a aVar, String str2, String str3) {
        HttpsURLConnection httpsURLConnection;
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
        } catch (Exception e10) {
            e = e10;
        }
        try {
            httpsURLConnection.setRequestMethod(str2);
            aVar.configConnection(httpsURLConnection);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setUseCaches(false);
            if (str2.equals("GET")) {
                httpsURLConnection.setDoOutput(false);
            } else if (str2.equals("POST")) {
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestProperty("Content-Length", str3);
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            httpsURLConnection.setRequestProperty("Content-Encoding", "gzip");
            httpsURLConnection.connect();
            return httpsURLConnection;
        } catch (Exception e11) {
            e = e11;
            httpsURLConnection2 = httpsURLConnection;
            TTCrashHandler.handleCrash(f53823a, e, 1);
            if (httpsURLConnection2 != null) {
                try {
                    httpsURLConnection2.disconnect();
                } catch (Exception e12) {
                    TTCrashHandler.handleCrash(f53823a, e12, 1);
                }
            }
            return httpsURLConnection2;
        }
    }

    public static String doGet(String str, Map<String, String> map, a aVar) {
        String message;
        String strB;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = "";
        try {
            message = "";
            str2 = new URL(str).getPath().split("/app_sdk/")[1];
        } catch (Throwable th) {
            message = th.getMessage();
        }
        HttpsURLConnection httpsURLConnectionConnect = connect(str, map, aVar, "GET", null);
        if (httpsURLConnectionConnect == null) {
            return null;
        }
        int responseCode = 0;
        try {
            try {
                if (shouldRedirect(httpsURLConnectionConnect.getResponseCode())) {
                    String headerField = httpsURLConnectionConnect.getHeaderField("Location");
                    httpsURLConnectionConnect.disconnect();
                    httpsURLConnectionConnect = connect(headerField, map, aVar, "GET", null);
                }
                responseCode = httpsURLConnectionConnect.getResponseCode();
                strB = responseCode == 200 ? b(httpsURLConnectionConnect.getInputStream()) : null;
                try {
                    httpsURLConnectionConnect.disconnect();
                } catch (Exception e10) {
                    message = e10.getMessage();
                    TTCrashHandler.handleCrash(f53823a, e10, 1);
                }
            } catch (Throwable th2) {
                if (httpsURLConnectionConnect != null) {
                    try {
                        httpsURLConnectionConnect.disconnect();
                    } catch (Exception e11) {
                        e11.getMessage();
                        TTCrashHandler.handleCrash(f53823a, e11, 1);
                    }
                }
                throw th2;
            }
        } catch (Exception e12) {
            message = e12.getMessage();
            TTCrashHandler.handleCrash(f53823a, e12, 1);
            if (httpsURLConnectionConnect != null) {
                try {
                    httpsURLConnectionConnect.disconnect();
                } catch (Exception e13) {
                    message = e13.getMessage();
                    TTCrashHandler.handleCrash(f53823a, e13, 1);
                }
            }
            strB = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            int codeFromApi = getCodeFromApi(strB);
            if (codeFromApi != 0) {
                if (responseCode == 200) {
                    message = getMessageFromApi(strB);
                    responseCode = codeFromApi;
                }
                TikTokBusinessSdk.getAppEventLogger().monitorMetric("api_err", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put("api_type", str2).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(strB)), null);
            }
        } catch (Exception unused) {
        }
        return strB;
    }

    public static String doPost(String str, Map<String, String> map, String str2, boolean z10) {
        a aVar = new a();
        aVar.f53826a = 2000;
        aVar.f53827b = 5000;
        return doPost(str, map, str2, aVar, z10);
    }

    public static int getCodeFromApi(@Nullable String str) {
        if (str == null) {
            return -1;
        }
        try {
            return new JSONObject(str).getInt("code");
        } catch (Exception unused) {
            return -2;
        }
    }

    public static String getLogIDFromApi(@Nullable String str) {
        if (str != null) {
            try {
                return new JSONObject(str).getString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String getMessageFromApi(@Nullable String str) {
        if (str == null) {
            return "result is empty";
        }
        try {
            return new JSONObject(str).getString("message");
        } catch (Exception e10) {
            return e10.getMessage();
        }
    }

    public static boolean shouldRedirect(int i10) {
        if (i10 != 200) {
            return i10 == 302 || i10 == 301 || i10 == 303 || i10 == 307;
        }
        return false;
    }

    public static String doPost(String str, Map<String, String> map, String str2) {
        return doPost(str, map, str2, true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(2:104|22)|(10:106|23|(1:25)|28|(2:94|30)(1:34)|98|35|(3:37|(1:39)(1:42)|43)|(2:108|44)|48)|89|63|92|64|(1:67)|(1:71)|72) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0110 A[Catch: all -> 0x00e1, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00e1, blocks: (B:48:0x00dd, B:62:0x0110), top: B:90:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0126 A[Catch: all -> 0x0162, TryCatch #2 {all -> 0x0162, blocks: (B:64:0x0117, B:67:0x011f, B:69:0x0126, B:71:0x012e), top: B:92:0x0117 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00e2 -> B:89:0x0113). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String doPost(java.lang.String r18, java.util.Map<java.lang.String, java.lang.String> r19, java.lang.String r20, com.tiktok.util.HttpRequestUtil.a r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tiktok.util.HttpRequestUtil.doPost(java.lang.String, java.util.Map, java.lang.String, com.tiktok.util.HttpRequestUtil$a, boolean):java.lang.String");
    }
}
