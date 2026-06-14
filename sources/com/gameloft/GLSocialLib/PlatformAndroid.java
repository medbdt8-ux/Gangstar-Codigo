package com.gameloft.GLSocialLib;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class PlatformAndroid {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f19089a;

    class a implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19090a;

        a(String str) {
            this.f19090a = str;
        }

        @Override // java.util.concurrent.Callable
        public byte[] call() {
            try {
                ConsoleAndroidGLSocialLib.Log_Debug("PlatformAndroid: Downloading data from url: " + this.f19090a);
                URLConnection uRLConnectionOpenConnection = new URL(this.f19090a).openConnection();
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    ConsoleAndroidGLSocialLib.Log_Major_Error("PlatformAndroid: Unable to open connection");
                    return null;
                }
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    int i10 = 0;
                    httpURLConnection.setAllowUserInteraction(false);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        ConsoleAndroidGLSocialLib.Log_Debug("PlatformAndroidL: response code diff than ok: " + responseCode);
                        throw new Exception();
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    int contentLength = httpURLConnection.getContentLength();
                    if (contentLength >= 0) {
                        byte[] bArr = new byte[contentLength];
                        do {
                            int i11 = inputStream.read(bArr, i10, contentLength - i10);
                            if (i11 <= 0) {
                                break;
                            }
                            i10 += i11;
                        } while (i10 < contentLength);
                        return bArr;
                    }
                    byte[] bArr2 = new byte[4096];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int i12 = inputStream.read(bArr2);
                        if (i12 <= 0) {
                            return byteArrayOutputStream.toByteArray();
                        }
                        byteArrayOutputStream.write(bArr2, 0, i12);
                    }
                } catch (Exception e10) {
                    ConsoleAndroidGLSocialLib.Log_Major_Error("PlatformAndroid: Unable to get input stream from URL. Exception: " + e10.toString());
                }
            } catch (Exception unused) {
            }
            return null;
        }
    }

    public PlatformAndroid(Context context) {
        f19089a = context;
    }

    public static byte[] GetDataFromURL(String str) {
        a aVar = new a(str);
        try {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            byte[] bArr = (byte[]) executorServiceNewSingleThreadExecutor.submit(aVar).get();
            executorServiceNewSingleThreadExecutor.shutdown();
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public static native void nativeInit();
}
