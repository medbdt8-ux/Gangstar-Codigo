package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes5.dex */
public class HttpClient {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f20169c = 60000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f20170d = 180000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HttpURLConnection f20171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20172b = false;

    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            HttpURLConnection httpURLConnection = HttpClient.this.f20171a;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            HttpClient.this.f20172b = true;
        }
    }

    public String GetRedirectedUrl(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.replace(" ", "%20")).openConnection();
            this.f20171a = httpURLConnection;
            httpURLConnection.setConnectTimeout(f20169c);
            this.f20171a.setReadTimeout(f20170d);
            this.f20171a.connect();
            this.f20171a.getInputStream();
            return this.f20171a.getURL().toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public void close() {
        this.f20172b = false;
        disconnect();
        while (!this.f20172b) {
            try {
                Thread.sleep(50L);
            } catch (Exception unused) {
            }
        }
        this.f20171a = null;
    }

    public void disconnect() {
        new a().start();
    }

    public URL getConnectionURL() {
        HttpURLConnection httpURLConnection = this.f20171a;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getURL();
    }

    public long getFileSize(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        this.f20171a = httpURLConnection;
        try {
            return Long.parseLong(httpURLConnection.getHeaderField("Content-Length"));
        } catch (Exception unused) {
            return -1L;
        }
    }

    public boolean getHeaderBoolean(String str, boolean z10) {
        getHeaderField(str);
        if (getHeaderField(str).compareToIgnoreCase("no") == 0 || getHeaderField(str).compareToIgnoreCase("0") == 0) {
            return false;
        }
        if (getHeaderField(str).compareToIgnoreCase("yes") == 0 || getHeaderField(str).compareToIgnoreCase("1") == 0) {
            return true;
        }
        return z10;
    }

    public String getHeaderField(String str) {
        String headerField = this.f20171a.getHeaderField(str);
        return headerField == null ? "" : headerField;
    }

    public int getHeaderInt(String str, int i10) {
        try {
            String headerField = getHeaderField(str);
            if (headerField.compareTo("") != 0) {
                return Integer.parseInt(headerField.replace(".", ""));
            }
        } catch (Exception unused) {
        }
        return i10;
    }

    public InputStream getInputStream(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.replace(" ", "%20")).openConnection();
        this.f20171a = httpURLConnection;
        httpURLConnection.setConnectTimeout(f20169c);
        this.f20171a.setReadTimeout(f20170d);
        this.f20171a.connect();
        return this.f20171a.getInputStream();
    }

    public void incrementConnectionTimeout() {
        int i10 = f20169c;
        if (i10 < 120000) {
            f20169c = i10 + 12000;
        }
        int i11 = f20170d;
        if (i11 < 360000) {
            f20170d = i11 + 36000;
        }
    }

    public String getHeaderField(int i10) {
        String headerField = this.f20171a.getHeaderField(i10);
        return headerField == null ? "" : headerField;
    }

    public long getFileSize() {
        HttpURLConnection httpURLConnection = this.f20171a;
        if (httpURLConnection == null) {
            return 0L;
        }
        try {
            return Long.parseLong(httpURLConnection.getHeaderField("Content-Length"));
        } catch (Exception unused) {
            return -1L;
        }
    }

    public InputStream getInputStream(String str, int i10, int i11) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.replace(" ", "%20")).openConnection();
        this.f20171a = httpURLConnection;
        httpURLConnection.setConnectTimeout(i10);
        this.f20171a.setReadTimeout(i11);
        this.f20171a.connect();
        return this.f20171a.getInputStream();
    }

    public InputStream getInputStream(String str, long j10, long j11) throws IOException {
        return getInputStream(str, j10, 0L, j11);
    }

    public InputStream getInputStream(String str, long j10, long j11, long j12) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.replace(" ", "%20")).openConnection();
        this.f20171a = httpURLConnection;
        httpURLConnection.setConnectTimeout(f20169c);
        this.f20171a.setReadTimeout(f20170d);
        if (j12 > 0) {
            HttpURLConnection httpURLConnection2 = this.f20171a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("bytes=");
            long j13 = j11 + j10;
            sb2.append(j13);
            sb2.append("-");
            sb2.append(j13 + j12);
            httpURLConnection2.setRequestProperty(Command.HTTP_HEADER_RANGE, sb2.toString());
        } else {
            this.f20171a.setRequestProperty(Command.HTTP_HEADER_RANGE, "bytes=" + (j11 + j10) + "-");
        }
        this.f20171a.connect();
        return this.f20171a.getInputStream();
    }
}
