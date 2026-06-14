package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.LogTime;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final b f10580h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w.b f10581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f10583c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HttpURLConnection f10584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InputStream f10585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f10586g;

    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection build(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    interface b {
        HttpURLConnection build(URL url) throws IOException;
    }

    public j(w.b bVar, int i10) {
        this(bVar, i10, f10580h);
    }

    private HttpURLConnection a(URL url, Map map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionBuild = this.f10583c.build(url);
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionBuild.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnectionBuild.setConnectTimeout(this.f10582b);
            httpURLConnectionBuild.setReadTimeout(this.f10582b);
            httpURLConnectionBuild.setUseCaches(false);
            httpURLConnectionBuild.setDoInput(true);
            httpURLConnectionBuild.setInstanceFollowRedirects(false);
            return httpURLConnectionBuild;
        } catch (IOException e10) {
            throw new HttpException("URL.openConnection threw", 0, e10);
        }
    }

    private static int b(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e10) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e10);
            return -1;
        }
    }

    private InputStream c(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f10585f = ContentLengthInputStream.obtain(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f10585f = httpURLConnection.getInputStream();
            }
            return this.f10585f;
        } catch (IOException e10) {
            throw new HttpException("Failed to obtain InputStream", b(httpURLConnection), e10);
        }
    }

    private static boolean d(int i10) {
        return i10 / 100 == 2;
    }

    private static boolean e(int i10) {
        return i10 / 100 == 3;
    }

    private InputStream f(URL url, int i10, URL url2, Map map) throws HttpException {
        if (i10 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionA = a(url, map);
        this.f10584e = httpURLConnectionA;
        try {
            httpURLConnectionA.connect();
            this.f10585f = this.f10584e.getInputStream();
            if (this.f10586g) {
                return null;
            }
            int iB = b(this.f10584e);
            if (d(iB)) {
                return c(this.f10584e);
            }
            if (!e(iB)) {
                if (iB == -1) {
                    throw new HttpException(iB);
                }
                try {
                    throw new HttpException(this.f10584e.getResponseMessage(), iB);
                } catch (IOException e10) {
                    throw new HttpException("Failed to get a response message", iB, e10);
                }
            }
            String headerField = this.f10584e.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iB);
            }
            try {
                URL url3 = new URL(url, headerField);
                cleanup();
                return f(url3, i10 + 1, url, map);
            } catch (MalformedURLException e11) {
                throw new HttpException("Bad redirect url: " + headerField, iB, e11);
            }
        } catch (IOException e12) {
            throw new HttpException("Failed to connect or obtain data", b(this.f10584e), e12);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f10586g = true;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cleanup() {
        InputStream inputStream = this.f10585f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f10584e;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f10584e = null;
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void loadData(@NonNull Priority priority, @NonNull d.a aVar) {
        StringBuilder sb2;
        long logTime = LogTime.getLogTime();
        try {
            try {
                aVar.onDataReady(f(this.f10581a.toURL(), 0, null, this.f10581a.getHeaders()));
            } catch (IOException e10) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e10);
                }
                aVar.onLoadFailed(e10);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                } else {
                    sb2 = new StringBuilder();
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb2 = new StringBuilder();
                sb2.append("Finished http url fetcher fetch in ");
                sb2.append(LogTime.getElapsedMillis(logTime));
                Log.v("HttpUrlFetcher", sb2.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + LogTime.getElapsedMillis(logTime));
            }
            throw th;
        }
    }

    j(w.b bVar, int i10, b bVar2) {
        this.f10581a = bVar;
        this.f10582b = i10;
        this.f10583c = bVar2;
    }
}
