package com.ironsource;

import android.text.TextUtils;
import com.ironsource.InterfaceC3516h7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.r;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.f7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3482f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f37127a = 15000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f37128b = "GET";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f37129c = "POST";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f37130d = "UTF-8";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f37131e = "ERROR:";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f37132f = "Bad Request - 400";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ExecutorService f37133g = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.ironsource.f7$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f37134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3499g7 f37136c;

        a(String str, String str2, InterfaceC3499g7 interfaceC3499g7) {
            this.f37134a = str;
            this.f37135b = str2;
            this.f37136c = interfaceC3499g7;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            HttpURLConnection httpURLConnectionB;
            OutputStream outputStream;
            try {
                httpURLConnectionB = C3482f7.b(this.f37134a);
            } catch (Exception e10) {
                e = e10;
                httpURLConnectionB = null;
                outputStream = null;
            } catch (Throwable th) {
                th = th;
                httpURLConnectionB = null;
                outputStream = null;
            }
            try {
                outputStream = httpURLConnectionB.getOutputStream();
                try {
                    try {
                        C3482f7.a(this.f37135b, outputStream);
                        int responseCode = httpURLConnectionB.getResponseCode();
                        boolean z10 = responseCode == 200;
                        if (!z10) {
                            IronLog.INTERNAL.error("invalid response code " + responseCode + " sending request");
                        }
                        this.f37136c.a(z10);
                    } catch (Exception e11) {
                        e = e11;
                        C3633o4.d().a(e);
                        IronLog.INTERNAL.error("exception while sending request " + e.getMessage());
                        this.f37136c.a(false);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C3482f7.a(outputStream, httpURLConnectionB, (BufferedReader) null);
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
                outputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
                C3482f7.a(outputStream, httpURLConnectionB, (BufferedReader) null);
                throw th;
            }
            C3482f7.a(outputStream, httpURLConnectionB, (BufferedReader) null);
        }
    }

    public static String a(String str) throws Exception {
        return a(str, (r.b) null);
    }

    public static String a(String str, r.b bVar) throws Throwable {
        HttpURLConnection httpURLConnection;
        BufferedReader bufferedReader;
        Exception e10;
        BufferedReader bufferedReader2;
        Throwable th;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 400) {
                    if (bVar != null) {
                        bVar.a("Bad Request - 400");
                    }
                    a((OutputStream) null, httpURLConnection, (BufferedReader) null);
                    return null;
                }
                bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                try {
                    String strA = a(bufferedReader2);
                    a((OutputStream) null, httpURLConnection, bufferedReader2);
                    return strA;
                } catch (Exception e11) {
                    e10 = e11;
                    try {
                        C3633o4.d().a(e10);
                        a((OutputStream) null, httpURLConnection, bufferedReader2);
                        return null;
                    } catch (Throwable th2) {
                        bufferedReader = bufferedReader2;
                        th = th2;
                        BufferedReader bufferedReader3 = bufferedReader;
                        th = th;
                        bufferedReader2 = bufferedReader3;
                        a((OutputStream) null, httpURLConnection, bufferedReader2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a((OutputStream) null, httpURLConnection, bufferedReader2);
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
                e10 = e;
                bufferedReader2 = null;
                C3633o4.d().a(e10);
                a((OutputStream) null, httpURLConnection, bufferedReader2);
                return null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
                BufferedReader bufferedReader32 = bufferedReader;
                th = th;
                bufferedReader2 = bufferedReader32;
                a((OutputStream) null, httpURLConnection, bufferedReader2);
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            httpURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
            bufferedReader = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HttpURLConnection b(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        return httpURLConnection;
    }

    public static void a(String str, String str2, InterfaceC3499g7 interfaceC3499g7) {
        f37133g.submit(new a(str, str2, interfaceC3499g7));
    }

    @Nullable
    public static String a(String str, String str2, r.b bVar) {
        InterfaceC3516h7 interfaceC3516h7A = a(str, str2);
        if (interfaceC3516h7A instanceof InterfaceC3516h7.a) {
            InterfaceC3516h7.a aVar = (InterfaceC3516h7.a) interfaceC3516h7A;
            if (aVar.b()) {
                return null;
            }
            bVar.a(aVar.a());
            return null;
        }
        return ((InterfaceC3516h7.b) interfaceC3516h7A).d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    public static InterfaceC3516h7 a(String str, String str2) throws Throwable {
        OutputStream outputStream;
        Exception e10;
        Exception e11;
        BufferedReader bufferedReader;
        ?? r02 = 0;
        r02 = 0;
        r02 = 0;
        try {
            try {
                str = b(str);
                try {
                    str.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                    outputStream = str.getOutputStream();
                } catch (Exception e12) {
                    e10 = e12;
                    outputStream = null;
                } catch (Throwable th) {
                    th = th;
                    outputStream = null;
                }
            } catch (Throwable th2) {
                r02 = str2;
                th = th2;
            }
            try {
                a(str2, outputStream);
                int responseCode = str.getResponseCode();
                if (responseCode == 200) {
                    bufferedReader = new BufferedReader(new InputStreamReader(str.getInputStream()));
                    try {
                        String strA = a(bufferedReader);
                        if (strA != null) {
                            InterfaceC3516h7.b bVar = new InterfaceC3516h7.b(strA);
                            a(outputStream, (HttpURLConnection) str, bufferedReader);
                            return bVar;
                        }
                        InterfaceC3516h7.a.c cVar = new InterfaceC3516h7.a.c();
                        a(outputStream, (HttpURLConnection) str, bufferedReader);
                        return cVar;
                    } catch (Exception e13) {
                        e11 = e13;
                        C3633o4.d().a(e11);
                        IronLog.INTERNAL.error("exception while sending request " + e11.getMessage());
                        InterfaceC3516h7.a.C0447a c0447a = new InterfaceC3516h7.a.C0447a(e11);
                        a(outputStream, (HttpURLConnection) str, bufferedReader);
                        return c0447a;
                    }
                }
                InterfaceC3516h7.a.b bVar2 = new InterfaceC3516h7.a.b(responseCode, str.getResponseMessage());
                a(outputStream, (HttpURLConnection) str, (BufferedReader) null);
                return bVar2;
            } catch (Exception e14) {
                e10 = e14;
                e11 = e10;
                bufferedReader = null;
                C3633o4.d().a(e11);
                IronLog.INTERNAL.error("exception while sending request " + e11.getMessage());
                InterfaceC3516h7.a.C0447a c0447a2 = new InterfaceC3516h7.a.C0447a(e11);
                a(outputStream, (HttpURLConnection) str, bufferedReader);
                return c0447a2;
            } catch (Throwable th3) {
                th = th3;
                a(outputStream, (HttpURLConnection) str, (BufferedReader) r02);
                throw th;
            }
        } catch (Exception e15) {
            e10 = e15;
            str = 0;
            outputStream = null;
        } catch (Throwable th4) {
            th = th4;
            str = 0;
            outputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(String str, OutputStream outputStream) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
        bufferedWriter.write(str);
        bufferedWriter.flush();
        bufferedWriter.close();
    }

    @Nullable
    private static String a(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb2.append(line);
        }
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(OutputStream outputStream, HttpURLConnection httpURLConnection, BufferedReader bufferedReader) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error("exception while closing output stream " + e10.getMessage());
            }
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e11) {
                C3633o4.d().a(e11);
                IronLog.INTERNAL.error("exception while closing reader " + e11.getMessage());
            }
        }
    }
}
