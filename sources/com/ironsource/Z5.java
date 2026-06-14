package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
class Z5 implements Callable<C3463e5> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f36250d = "FileWorkerThread";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f36251e = "X-Android-Protocols";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f36252f = "http/1.1,h2";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3446d5 f36253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f36254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f36255c;

    Z5(C3446d5 c3446d5, String str, long j10) {
        this.f36253a = c3446d5;
        this.f36254b = str;
        this.f36255c = j10;
    }

    int a(byte[] bArr, String str) throws Exception {
        return IronSourceStorageUtils.saveFile(bArr, str);
    }

    boolean a(String str, String str2) throws Exception {
        return IronSourceStorageUtils.renameFile(str, str2);
    }

    byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr, 0, 8192);
            if (i10 != -1) {
                byteArrayOutputStream.write(bArr, 0, i10);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3463e5 call() throws Throwable {
        if (this.f36255c == 0) {
            this.f36255c = 1L;
        }
        C3463e5 c3463e5A = null;
        for (int i10 = 0; i10 < this.f36255c; i10++) {
            c3463e5A = a(this.f36253a.e(), i10, this.f36253a.a(), this.f36253a.c(), this.f36253a.f());
            int iB = c3463e5A.b();
            if (iB != 1008 && iB != 1009) {
                break;
            }
        }
        if (c3463e5A != null && c3463e5A.a() != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f36254b);
            String str = File.separator;
            sb2.append(str);
            sb2.append(this.f36253a.b().getName());
            String string = sb2.toString();
            String str2 = this.f36253a.d() + str + C3445d4.E + this.f36253a.b().getName();
            try {
                if (a(c3463e5A.a(), str2) == 0) {
                    c3463e5A.a(1006);
                } else if (!a(str2, string)) {
                    c3463e5A.a(1014);
                }
            } catch (FileNotFoundException e10) {
                C3633o4.d().a(e10);
                c3463e5A.a(1018);
            } catch (Error e11) {
                C3633o4.d().a(e11);
                if (!TextUtils.isEmpty(e11.getMessage())) {
                    Logger.i(f36250d, e11.getMessage());
                }
                c3463e5A.a(1019);
            } catch (Exception e12) {
                C3633o4.d().a(e12);
                if (!TextUtils.isEmpty(e12.getMessage())) {
                    Logger.i(f36250d, e12.getMessage());
                }
                c3463e5A.a(1009);
            }
        }
        return c3463e5A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    C3463e5 a(String str, int i10, int i11, int i12, boolean z10) throws Throwable {
        HttpURLConnection httpURLConnection;
        C3463e5 c3463e5 = new C3463e5();
        if (TextUtils.isEmpty(str)) {
            c3463e5.a(str);
            c3463e5.a(1007);
            return c3463e5;
        }
        InputStream inputStream = null;
        Object[] objArr = 0;
        InputStream inputStream2 = null;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        int responseCode = 0;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                try {
                    URL url = new URL(str);
                    url.toURI();
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                } catch (Throwable th2) {
                    C3633o4.d().a(th2);
                    IronLog.INTERNAL.error(th2.toString());
                }
            } catch (Throwable th3) {
                C3633o4.d().a(th3);
                IronLog.INTERNAL.error(th3.toString());
                c3463e5.a(str);
                c3463e5.a(i10);
                return c3463e5;
            }
            try {
                httpURLConnection.setRequestMethod("GET");
                if (z10) {
                    try {
                        httpURLConnection.setRequestProperty(f36251e, f36252f);
                    } catch (IllegalStateException e10) {
                        C3633o4.d().a(e10);
                    }
                }
                httpURLConnection.setConnectTimeout(i11);
                httpURLConnection.setReadTimeout(i12);
                httpURLConnection.connect();
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode >= 200 && responseCode < 400) {
                    inputStream2 = httpURLConnection.getInputStream();
                    c3463e5.a(a(inputStream2));
                } else {
                    Logger.i(f36250d, " RESPONSE CODE: " + responseCode + " URL: " + str + " ATTEMPT: " + i10);
                    responseCode = 1011;
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpURLConnection.disconnect();
            } catch (FileNotFoundException e11) {
                e = e11;
                C3633o4.d().a(e);
                i10 = 1018;
                if (0 != 0) {
                    (objArr2 == true ? 1 : 0).close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                c3463e5.a(str);
                c3463e5.a(i10);
                return c3463e5;
            } catch (Error e12) {
                e = e12;
                C3633o4.d().a(e);
                responseCode = 1019;
                if (!TextUtils.isEmpty(e.getMessage())) {
                    Logger.i(f36250d, e.getMessage());
                }
                if (0 != 0) {
                    (objArr3 == true ? 1 : 0).close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            } catch (MalformedURLException e13) {
                e = e13;
                C3633o4.d().a(e);
                i10 = 1004;
                if (0 != 0) {
                    (objArr4 == true ? 1 : 0).close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                c3463e5.a(str);
                c3463e5.a(i10);
                return c3463e5;
            } catch (SocketTimeoutException e14) {
                e = e14;
                C3633o4.d().a(e);
                i10 = 1008;
                if (0 != 0) {
                    (objArr5 == true ? 1 : 0).close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                c3463e5.a(str);
                c3463e5.a(i10);
                return c3463e5;
            } catch (URISyntaxException e15) {
                e = e15;
                C3633o4.d().a(e);
                i10 = 1010;
                if (0 != 0) {
                    (objArr6 == true ? 1 : 0).close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                c3463e5.a(str);
                c3463e5.a(i10);
                return c3463e5;
            } catch (Exception e16) {
                e = e16;
                C3633o4.d().a(e);
                if (!TextUtils.isEmpty(e.getMessage())) {
                    Logger.i(f36250d, e.getMessage());
                }
                i10 = 1009;
                if (0 != 0) {
                    (objArr7 == true ? 1 : 0).close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                c3463e5.a(str);
                c3463e5.a(i10);
                return c3463e5;
            }
        } catch (FileNotFoundException e17) {
            e = e17;
            httpURLConnection = null;
        } catch (Error e18) {
            e = e18;
            httpURLConnection = null;
        } catch (MalformedURLException e19) {
            e = e19;
            httpURLConnection = null;
        } catch (SocketTimeoutException e20) {
            e = e20;
            httpURLConnection = null;
        } catch (URISyntaxException e21) {
            e = e21;
            httpURLConnection = null;
        } catch (Exception e22) {
            e = e22;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (Throwable th5) {
                    C3633o4.d().a(th5);
                    IronLog.INTERNAL.error(th5.toString());
                    c3463e5.a(str);
                    c3463e5.a(0);
                    throw th;
                }
            }
            if (0 != 0) {
                (objArr == true ? 1 : 0).disconnect();
            }
            c3463e5.a(str);
            c3463e5.a(0);
            throw th;
        }
        c3463e5.a(str);
        c3463e5.a(responseCode);
        return c3463e5;
    }
}
