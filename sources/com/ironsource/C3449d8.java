package com.ironsource;

import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: com.ironsource.d8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3449d8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f36932a = "POST";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f36933b = "GET";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f36934c = "ISHttpService";

    /* JADX INFO: renamed from: com.ironsource.d8$a */
    public static class a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f36935h = 15000;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f36936i = 15000;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f36937j = "UTF-8";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f36938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f36939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f36940c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f36941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f36942e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final String f36943f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ArrayList<Pair<String, String>> f36944g;

        /* JADX INFO: renamed from: com.ironsource.d8$a$a, reason: collision with other inner class name */
        static class C0443a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            String f36946b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            String f36948d;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            List<Pair<String, String>> f36945a = new ArrayList();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            String f36947c = "POST";

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f36949e = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f36950f = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            String f36951g = "UTF-8";

            C0443a() {
            }

            C0443a a(String str) {
                this.f36948d = str;
                return this;
            }

            C0443a b(String str) {
                this.f36951g = str;
                return this;
            }

            C0443a c(String str) {
                this.f36946b = str;
                return this;
            }

            C0443a d(String str) {
                this.f36947c = str;
                return this;
            }

            C0443a a(int i10) {
                this.f36949e = i10;
                return this;
            }

            C0443a b(int i10) {
                this.f36950f = i10;
                return this;
            }

            C0443a a(Pair<String, String> pair) {
                this.f36945a.add(pair);
                return this;
            }

            C0443a a(List<Pair<String, String>> list) {
                this.f36945a.addAll(list);
                return this;
            }

            a a() {
                return new a(this);
            }
        }

        public a(C0443a c0443a) {
            this.f36938a = c0443a.f36946b;
            this.f36939b = c0443a.f36947c;
            this.f36940c = c0443a.f36948d;
            this.f36944g = new ArrayList<>(c0443a.f36945a);
            this.f36941d = c0443a.f36949e;
            this.f36942e = c0443a.f36950f;
            this.f36943f = c0443a.f36951g;
        }

        boolean a() {
            return "POST".equals(this.f36939b);
        }
    }

    public static C3811yd a(String str, String str2, List<Pair<String, String>> list) throws Exception {
        Uri uriBuild = Uri.parse(str).buildUpon().encodedQuery(str2).build();
        a.C0443a c0443a = new a.C0443a();
        c0443a.c(uriBuild.toString()).a(str2).d("GET").a(list);
        return b(c0443a.a());
    }

    public static C3811yd b(String str, String str2, List<Pair<String, String>> list) throws Exception {
        a.C0443a c0443a = new a.C0443a();
        c0443a.c(str).a(str2).d("POST").a(list);
        return b(c0443a.a());
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0067: MOVE (r8 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:32:0x0067 */
    public static C3811yd b(a aVar) throws Exception {
        HttpURLConnection httpURLConnectionA;
        InputStream inputStream;
        InputStream inputStream2;
        if (a(aVar.f36938a, aVar.f36940c)) {
            C3811yd c3811yd = new C3811yd();
            InputStream inputStream3 = null;
            inputStream3 = null;
            inputStream3 = null;
            inputStream3 = null;
            inputStream3 = null;
            HttpURLConnection httpURLConnection = null;
            try {
                try {
                    httpURLConnectionA = a(aVar);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnectionA = null;
                    inputStream3 = inputStream2;
                }
                try {
                    a(httpURLConnectionA, aVar.f36944g);
                    a(httpURLConnectionA, aVar);
                    inputStream3 = httpURLConnectionA.getInputStream();
                    c3811yd.f39904a = httpURLConnectionA.getResponseCode();
                    if (inputStream3 != null) {
                        c3811yd.f39905b = Yf.a(inputStream3);
                    }
                } catch (InterruptedIOException e10) {
                    e = e10;
                    Log.d(f36934c, "Failed post to " + aVar.f36938a + " exception: " + e.getMessage());
                    throw e;
                } catch (SSLException e11) {
                    e = e11;
                    Log.d(f36934c, "Failed post to " + aVar.f36938a + " exception: " + e.getMessage());
                    throw e;
                } catch (IOException e12) {
                    e = e12;
                    inputStream = inputStream3;
                    httpURLConnection = httpURLConnectionA;
                    C3633o4.d().a(e);
                    if (httpURLConnection != null && httpURLConnection.getHeaderFields().isEmpty()) {
                        throw new Cc(e);
                    }
                    if (httpURLConnection != null) {
                        int responseCode = httpURLConnection.getResponseCode();
                        c3811yd.f39904a = responseCode;
                        if (responseCode >= 400) {
                            Log.d(f36934c, "Failed post to " + aVar.f36938a + " StatusCode: " + c3811yd.f39904a);
                            if (inputStream != null) {
                                InputStream inputStream4 = inputStream;
                                httpURLConnectionA = httpURLConnection;
                                inputStream3 = inputStream4;
                                inputStream3.close();
                            } else {
                                httpURLConnectionA = httpURLConnection;
                            }
                        }
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream3 != null) {
                        inputStream3.close();
                    }
                    if (httpURLConnectionA != null) {
                        httpURLConnectionA.disconnect();
                    }
                    throw th;
                }
            } catch (InterruptedIOException e13) {
                e = e13;
                Log.d(f36934c, "Failed post to " + aVar.f36938a + " exception: " + e.getMessage());
                throw e;
            } catch (SSLException e14) {
                e = e14;
                Log.d(f36934c, "Failed post to " + aVar.f36938a + " exception: " + e.getMessage());
                throw e;
            } catch (IOException e15) {
                e = e15;
                inputStream = null;
            } catch (Throwable th3) {
                th = th3;
                httpURLConnectionA = null;
            }
            if (inputStream3 != null) {
                inputStream3.close();
            }
            httpURLConnectionA.disconnect();
            return c3811yd;
        }
        throw new InvalidParameterException("not valid params");
    }

    private static void a(HttpURLConnection httpURLConnection, a aVar) throws Exception {
        if (aVar.a()) {
            byte[] bytes = aVar.f36940c.getBytes(aVar.f36943f);
            httpURLConnection.setRequestProperty("Content-Length", Integer.toString(bytes.length));
            a(httpURLConnection, bytes);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, List<Pair<String, String>> list) throws ProtocolException {
        for (Pair<String, String> pair : list) {
            httpURLConnection.setRequestProperty((String) pair.first, (String) pair.second);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        httpURLConnection.setDoOutput(true);
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        try {
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } finally {
            dataOutputStream.close();
        }
    }

    private static boolean a(String str, String str2) {
        return (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) ? false : true;
    }

    private static HttpURLConnection a(a aVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(aVar.f36938a).openConnection();
        httpURLConnection.setConnectTimeout(aVar.f36941d);
        httpURLConnection.setReadTimeout(aVar.f36942e);
        httpURLConnection.setRequestMethod(aVar.f36939b);
        return httpURLConnection;
    }
}
