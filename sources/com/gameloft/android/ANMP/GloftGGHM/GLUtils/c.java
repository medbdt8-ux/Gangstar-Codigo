package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.os.Build;
import com.ironsource.C3411b4;
import com.mbridge.msdk.foundation.download.Command;
import com.tapjoy.TJAdUnitConstants;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketException;
import java.net.URL;
import java.net.UnknownHostException;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Runnable, b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f19303l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19306c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f19311i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19304a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Thread f19305b = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HttpURLConnection f19307e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HttpsURLConnection f19308f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f19309g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private OutputStream f19310h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f19312j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19313k = false;

    private boolean a() {
        return this.f19306c.indexOf("https") != -1;
    }

    private void b() {
        ConnectionTimer.stop();
    }

    public void cancel() {
        this.f19309g = null;
        this.f19305b = null;
        System.gc();
        this.f19312j = false;
    }

    public void cleanup() {
        cancel();
        this.f19311i = null;
    }

    public String getResponseHeader(String str) {
        try {
            return !a() ? this.f19307e.getHeaderField(str) : this.f19308f.getHeaderField(str);
        } catch (Exception unused) {
            return "0";
        }
    }

    public boolean isErrorOccurred() {
        return this.f19313k;
    }

    public boolean isInProgress() {
        return this.f19312j;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!a()) {
            try {
                this.f19313k = false;
                a carrier = XPlayer.getCarrier();
                System.setProperty("http.keepAlive", TJAdUnitConstants.String.FALSE);
                URL url = new URL(this.f19306c);
                if (carrier.useProxy()) {
                    this.f19307e = (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(InetAddress.getByName(carrier.getProxyServer()), carrier.getProxyPort())));
                } else {
                    this.f19307e = (HttpURLConnection) url.openConnection();
                }
                this.f19307e.setRequestMethod("GET");
                this.f19307e.setRequestProperty("Connection", "close");
                HttpURLConnection httpURLConnection = this.f19307e;
                XPlayer.getDevice();
                httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, Device.getUserAgent());
                String str = f19303l;
                if (str != null) {
                    this.f19307e.setRequestProperty("x-up-subno", str);
                }
                this.f19307e.setRequestProperty("x-gl-d", SUtils.GetSerialKey());
                this.f19307e.setRequestProperty("x-android-os-build-model", Build.MODEL);
                HttpURLConnection httpURLConnection2 = this.f19307e;
                XPlayer.getDevice();
                httpURLConnection2.setRequestProperty("x-up-gl-subno", Device.getLineNumber());
                HttpURLConnection httpURLConnection3 = this.f19307e;
                XPlayer.getDevice();
                httpURLConnection3.setRequestProperty("x-up-gl-hdidfv", Device.getHDIDFV());
                HttpURLConnection httpURLConnection4 = this.f19307e;
                XPlayer.getDevice();
                httpURLConnection4.setRequestProperty("x-up-gl-gldid", Device.getGLDID());
                if (this.f19306c.contains("gettimestamprequest=1")) {
                    this.f19307e.setRequestProperty("time", "1");
                }
                String str2 = b.K8;
                if (str2 != null) {
                    this.f19307e.setRequestProperty("x-up-calling-line-id", str2);
                }
                String str3 = b.L8;
                if (str3 != null) {
                    this.f19307e.setRequestProperty("x-up-uplink", str3);
                }
                String str4 = b.M8;
                if (str4 != null) {
                    this.f19307e.setRequestProperty("x-Nokia-MSISDN", str4);
                }
            } catch (SocketException unused) {
                this.f19313k = true;
                this.f19312j = false;
                XPlayer.setLastErrorMessage(-2);
            } catch (UnknownHostException unused2) {
                this.f19313k = true;
                this.f19312j = false;
                XPlayer.setLastErrorMessage(-2);
            } catch (Exception unused3) {
                this.f19313k = true;
                this.f19312j = false;
            }
            if (this.f19307e.getResponseCode() != 200) {
                cancel();
                this.f19313k = true;
                this.f19312j = false;
                b();
                return;
            }
            synchronized (this.f19307e) {
                this.f19309g = this.f19307e.getInputStream();
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[16];
            int i10 = 0;
            while (i10 != -1) {
                i10 = this.f19309g.read(bArr, 0, 16);
                if (i10 != -1) {
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
            }
            this.f19311i = byteArrayOutputStream.toString();
            cancel();
            this.f19312j = false;
            b();
            return;
        }
        System.setProperty("https.keepAlive", TJAdUnitConstants.String.FALSE);
        System.setProperty("http.keepAlive", TJAdUnitConstants.String.FALSE);
        try {
            this.f19313k = false;
            a carrier2 = XPlayer.getCarrier();
            URL url2 = new URL(this.f19306c);
            if (carrier2.useProxy()) {
                this.f19308f = (HttpsURLConnection) url2.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(InetAddress.getByName(carrier2.getProxyServer()), carrier2.getProxyPort())));
            } else {
                this.f19308f = (HttpsURLConnection) url2.openConnection();
            }
            this.f19308f.setRequestMethod("GET");
            this.f19308f.setRequestProperty("Connection", "close");
            HttpsURLConnection httpsURLConnection = this.f19308f;
            XPlayer.getDevice();
            httpsURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, Device.getUserAgent());
            String str5 = f19303l;
            if (str5 != null) {
                this.f19308f.setRequestProperty("x-up-subno", str5);
            }
            this.f19308f.setRequestProperty("x-gl-d", SUtils.GetSerialKey());
            this.f19308f.setRequestProperty("x-android-os-build-model", Build.MODEL);
            HttpsURLConnection httpsURLConnection2 = this.f19308f;
            XPlayer.getDevice();
            httpsURLConnection2.setRequestProperty("x-up-gl-subno", Device.getLineNumber());
            HttpsURLConnection httpsURLConnection3 = this.f19308f;
            XPlayer.getDevice();
            httpsURLConnection3.setRequestProperty("x-up-gl-hdidfv", Device.getHDIDFV());
            HttpsURLConnection httpsURLConnection4 = this.f19308f;
            XPlayer.getDevice();
            httpsURLConnection4.setRequestProperty("x-up-gl-gldid", Device.getGLDID());
            if (this.f19306c.contains("gettimestamprequest=1")) {
                this.f19308f.setRequestProperty("time", "1");
            }
            String str6 = b.K8;
            if (str6 != null) {
                this.f19308f.setRequestProperty("x-up-calling-line-id", str6);
            }
            String str7 = b.L8;
            if (str7 != null) {
                this.f19308f.setRequestProperty("x-up-uplink", str7);
            }
            String str8 = b.M8;
            if (str8 != null) {
                this.f19308f.setRequestProperty("x-Nokia-MSISDN", str8);
            }
        } catch (SocketException unused4) {
            this.f19313k = true;
            this.f19312j = false;
            XPlayer.setLastErrorMessage(-2);
        } catch (UnknownHostException unused5) {
            this.f19313k = true;
            this.f19312j = false;
            XPlayer.setLastErrorMessage(-2);
        } catch (Exception unused6) {
            this.f19313k = true;
            this.f19312j = false;
        }
        if (this.f19308f.getResponseCode() != 200) {
            cancel();
            this.f19313k = true;
            this.f19312j = false;
            b();
            return;
        }
        synchronized (this.f19308f) {
            this.f19309g = this.f19308f.getInputStream();
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[16];
        int i11 = 0;
        while (i11 != -1) {
            i11 = this.f19309g.read(bArr2, 0, 16);
            if (i11 != -1) {
                byteArrayOutputStream2.write(bArr2, 0, i11);
            }
        }
        String string = byteArrayOutputStream2.toString();
        this.f19311i = string;
        for (int i12 = 0; i12 < string.split("\n").length; i12++) {
        }
        this.f19308f.disconnect();
        cancel();
        this.f19312j = false;
        b();
    }

    public void sendByGet(String str, String str2) {
        while (this.f19312j) {
            try {
                if (System.currentTimeMillis() - XPlayer.f19286s > 60000) {
                    cancel();
                }
                synchronized (this) {
                    wait(50L);
                }
            } catch (Exception unused) {
            }
        }
        this.f19312j = true;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str.indexOf("?") > 0 ? C3411b4.j.f36698c : "?");
        sb2.append(str2);
        this.f19306c = sb2.toString();
        if (XPlayer.f19284q.equals("TextHtml") || XPlayer.f19284q.equals("texthtml") || XPlayer.f19284q.equals("TEXTHTML")) {
            this.f19306c += "&texthtml=1";
        } else if (XPlayer.f19284q.equals("TextPlain") || XPlayer.f19284q.equals("textplain") || XPlayer.f19284q.equals("TEXTPLAIN")) {
            this.f19306c += "&textplain=1";
        }
        Thread thread = this.f19305b;
        if (thread != null) {
            try {
                thread.join();
            } catch (Exception unused2) {
            }
        }
        ConnectionTimer.start(60000L);
        this.f19313k = false;
        Thread thread2 = new Thread(this);
        this.f19305b = thread2;
        thread2.start();
    }
}
