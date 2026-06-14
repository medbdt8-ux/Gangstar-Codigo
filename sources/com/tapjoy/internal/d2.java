package com.tapjoy.internal;

import com.ironsource.C3411b4;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.tapjoy.TapjoyLog;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d2 {
    public static e2 a(String url, HashMap map, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        return a(url, "", map, "application/json;charset=utf-8", str);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.StringBuilder] */
    public static e2 a(String str, String str2, HashMap map, String str3, String str4) throws Throwable {
        ?? r12 = str2;
        ?? r72 = 0;
        e2 e2Var = new e2(0, null, null, 0L, 0L, null);
        StringBuilder sb2 = new StringBuilder();
        try {
        } catch (Throwable th) {
            th = th;
            r72 = r12;
        }
        try {
            TapjoyLog.d("http " + (str4 == null ? "get" : "post") + ": " + str + r12);
            ?? sb3 = new StringBuilder();
            sb3.append(str);
            sb3.append(r12);
            URL url = new URL(sb3.toString());
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(url, "url");
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            Intrinsics.checkNotNullExpressionValue(uRLConnectionOpenConnection, "openConnection(...)");
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                httpURLConnection.setConnectTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
                httpURLConnection.setReadTimeout(30000);
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                if (str4 != null) {
                    httpURLConnection.setRequestMethod("POST");
                    TapjoyLog.d("Content-Type: " + str3 + " Content: " + str4);
                    httpURLConnection.setRequestProperty("Content-Type", str3);
                    httpURLConnection.setRequestProperty("Connection", "close");
                    httpURLConnection.setDoOutput(true);
                    byte[] bytes = str4.getBytes(kotlin.text.c.f78271b);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
                    try {
                        outputStreamWriter.write(str4);
                        kotlin.m mVar = kotlin.m.f77947a;
                        CloseableKt.closeFinally(outputStreamWriter, null);
                    } finally {
                    }
                }
                httpURLConnection.connect();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                        sb2.append('\n');
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } finally {
                        }
                    }
                }
                kotlin.m mVar2 = kotlin.m.f77947a;
                CloseableKt.closeFinally(bufferedReader, null);
                e2 e2Var2 = new e2(httpURLConnection.getResponseCode(), sb2.toString(), httpURLConnection.getResponseCode() == 302 ? httpURLConnection.getHeaderField("Location") : null, httpURLConnection.getDate(), httpURLConnection.getExpiration(), httpURLConnection.getHeaderFields());
                httpURLConnection.disconnect();
                e2Var = e2Var2;
            } catch (Exception e10) {
                e = e10;
                r12 = httpURLConnection;
                TapjoyLog.e("Exception: " + e.getMessage());
                if (r12 != 0) {
                    try {
                        kotlin.text.j.clear(sb2);
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(r12.getErrorStream()));
                        while (true) {
                            try {
                                String line2 = bufferedReader2.readLine();
                                if (line2 == null) {
                                    break;
                                }
                                sb2.append(line2);
                                sb2.append('\n');
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } finally {
                                }
                            }
                        }
                        kotlin.m mVar3 = kotlin.m.f77947a;
                        CloseableKt.closeFinally(bufferedReader2, null);
                        e2Var.f53290b = sb2.toString();
                    } catch (Exception e11) {
                        TapjoyLog.e("Exception trying to get error code/content: " + e11.getMessage());
                    }
                }
                if (r12 != 0) {
                    r12.disconnect();
                }
            }
        } catch (Exception e12) {
            e = e12;
            r12 = 0;
        } catch (Throwable th4) {
            th = th4;
            if (r72 != 0) {
                r72.disconnect();
            }
            throw th;
        }
        int i10 = e2Var.f53289a;
        String str5 = e2Var.f53290b;
        TapjoyLog.d("Response status: " + i10 + " size: " + (str5 != null ? Integer.valueOf(str5.length()) : null));
        String str6 = e2Var.f53291c;
        if (str6 != null && str6.length() > 0) {
            TapjoyLog.i("redirectURL: " + e2Var.f53291c);
        }
        return e2Var;
    }

    public static String a(Map map) {
        String str = "";
        if (map == null) {
            return "";
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str.length() > 0) {
                str = str + C3411b4.j.f36698c;
            }
            str = str + str2 + C3411b4.j.f36696b + str3;
        }
        return str;
    }
}
