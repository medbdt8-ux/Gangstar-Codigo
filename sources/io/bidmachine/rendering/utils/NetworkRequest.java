package io.bidmachine.rendering.utils;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.download.Command;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.util.network.NetworkUtils;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class NetworkRequest {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ca.d f64684k = new io.bidmachine.util.taskmanager.coroutine.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f64686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f64687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f64688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f64689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f64690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f64691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f64692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ca.d f64693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private x9.b f64694j;

    public enum Method {
        Get("GET"),
        Post("POST");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f64698a;

        Method(String str) {
            this.f64698a = str;
        }

        public String getNetworkName() {
            return this.f64698a;
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f64699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f64700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f64701c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f64702d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f64703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Integer f64704f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e f64705g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f64706h;

        public a(@NonNull String str, @NonNull Method method) {
            this.f64699a = str;
            this.f64700b = method;
        }

        public a addHeader(@NonNull String str, @NonNull String str2) {
            this.f64701c.put(str, str2);
            return this;
        }

        public a addQueryParameter(@NonNull String str, @NonNull String str2) {
            this.f64702d.put(str, str2);
            return this;
        }

        @NonNull
        public NetworkRequest build() {
            return new NetworkRequest(this.f64699a, this.f64700b, this.f64701c, this.f64702d, this.f64703e, this.f64704f, null, null, this.f64705g, this.f64706h);
        }

        @NonNull
        public NetworkRequest send() {
            NetworkRequest networkRequestBuild = build();
            networkRequestBuild.send();
            return networkRequestBuild;
        }

        public a setConnectTimeout(@Nullable Integer num) {
            this.f64703e = num;
            return this;
        }

        public a setHeaders(@Nullable Map<String, String> map) {
            Utils.set(this.f64701c, map);
            return this;
        }

        public a setListener(@Nullable d dVar) {
            this.f64706h = dVar;
            return this;
        }

        public a setQueryParameters(@Nullable Map<String, String> map) {
            Utils.set(this.f64702d, map);
            return this;
        }

        public a setReadTimeout(@Nullable Integer num) {
            this.f64704f = num;
            return this;
        }

        public a setRequestDataRetriever(@Nullable c cVar) {
            return this;
        }

        public a setResponseTransformer(@Nullable e eVar) {
            this.f64705g = eVar;
            return this;
        }

        public a setUrlConnectionProcessor(@Nullable h hVar) {
            return this;
        }

        public a setUserAgent(@Nullable String str) {
            if (!TextUtils.isEmpty(str)) {
                addHeader(Command.HTTP_HEADER_USER_AGENT, str);
            }
            return this;
        }
    }

    public static abstract class b implements e, f {
        @Override // io.bidmachine.rendering.utils.NetworkRequest.e
        @Nullable
        public Object process(@NonNull URLConnection uRLConnection) throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            InputStream inputStream;
            InputStream inputStream2 = null;
            try {
                inputStream = uRLConnection.getInputStream();
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Throwable th) {
                    inputStream2 = inputStream;
                    th = th;
                    byteArrayOutputStream = null;
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
            }
            try {
                Utils.write(inputStream, byteArrayOutputStream);
                Object objTransform = transform(byteArrayOutputStream.toByteArray());
                io.bidmachine.util.Utils.flushSafely(byteArrayOutputStream);
                io.bidmachine.util.Utils.closeSafely(byteArrayOutputStream);
                io.bidmachine.util.Utils.closeSafely(inputStream);
                return objTransform;
            } catch (Throwable th3) {
                inputStream2 = inputStream;
                th = th3;
                io.bidmachine.util.Utils.flushSafely(byteArrayOutputStream);
                io.bidmachine.util.Utils.closeSafely(byteArrayOutputStream);
                io.bidmachine.util.Utils.closeSafely(inputStream2);
                throw th;
            }
        }

        @Override // io.bidmachine.rendering.utils.NetworkRequest.f
        @Nullable
        public abstract /* synthetic */ Object transform(@NonNull Object obj);
    }

    public interface c {
    }

    public interface d {
        void onError(@NonNull Error error);

        void onSuccess(@Nullable Object obj);
    }

    public interface e {
        @Nullable
        Object process(@NonNull URLConnection uRLConnection);
    }

    public interface f {
        @Nullable
        Object transform(@NonNull Object obj);
    }

    public static class g extends b {
        @Override // io.bidmachine.rendering.utils.NetworkRequest.b, io.bidmachine.rendering.utils.NetworkRequest.f
        @Nullable
        public String transform(@NonNull byte[] bArr) {
            return new String(bArr, StandardCharsets.UTF_8);
        }
    }

    public interface h {
    }

    private class j extends x9.b {
        private j() {
        }

        @Override // x9.b
        public void runTask() {
            NetworkRequest.this.g();
        }
    }

    public NetworkRequest(@NonNull String str, @NonNull Method method, @NonNull Map<String, String> map, @NonNull Map<String, String> map2, @Nullable Integer num, @Nullable Integer num2, @Nullable h hVar, @Nullable c cVar, @Nullable e eVar, @Nullable d dVar) {
        this.f64685a = str;
        this.f64686b = method;
        this.f64689e = num;
        this.f64690f = num2;
        this.f64691g = eVar;
        this.f64687c = map;
        this.f64688d = map2;
        this.f64692h = dVar;
    }

    private String a(String str, Map map) {
        if (map.isEmpty()) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return builderBuildUpon.build().toString();
    }

    private HttpURLConnection b(String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        URL url = new URL(str);
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod(this.f64686b.getNetworkName());
            for (Map.Entry entry : this.f64687c.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            Integer num = this.f64689e;
            if (num != null && num.intValue() >= 0) {
                httpURLConnection.setConnectTimeout(this.f64689e.intValue());
            }
            Integer num2 = this.f64690f;
            if (num2 != null && num2.intValue() >= 0) {
                httpURLConnection.setReadTimeout(this.f64690f.intValue());
            }
            switch (httpURLConnection.getResponseCode()) {
                case 301:
                case 302:
                case 303:
                case 305:
                case 307:
                case 308:
                    String headerField = httpURLConnection.getHeaderField("Location");
                    if (!TextUtils.isEmpty(headerField) && io.bidmachine.util.Utils.isHttpUrl(headerField)) {
                        NetworkUtils.disconnectSafely(httpURLConnection);
                        return b(headerField);
                    }
                    return httpURLConnection;
                case 304:
                case 306:
                default:
                    return httpURLConnection;
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            NetworkUtils.disconnectSafely(httpURLConnection2);
            throw th;
        }
    }

    private void c() {
        this.f64693i = null;
        this.f64694j = null;
    }

    private void d(Error error) {
        d dVar = this.f64692h;
        if (dVar != null) {
            dVar.onError(error);
        }
    }

    private void f(Object obj) {
        d dVar = this.f64692h;
        if (dVar != null) {
            dVar.onSuccess(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        HttpURLConnection httpURLConnectionB;
        Throwable th;
        try {
            httpURLConnectionB = b(a(this.f64685a, this.f64688d));
            try {
                int responseCode = httpURLConnectionB.getResponseCode();
                if (responseCode == 200) {
                    e eVar = this.f64691g;
                    if (eVar == null) {
                        f(null);
                    } else {
                        try {
                            f(eVar.process(httpURLConnectionB));
                        } catch (Throwable th2) {
                            d(Error.create(th2));
                        }
                    }
                } else if (responseCode == 204) {
                    f(null);
                } else {
                    d(new Error("Server response code - " + responseCode + " " + httpURLConnectionB.getResponseMessage()));
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    d(Error.create(th));
                } finally {
                    NetworkUtils.disconnectSafely(httpURLConnectionB);
                }
            }
        } catch (Throwable th4) {
            httpURLConnectionB = null;
            th = th4;
        }
    }

    public void cancel() {
        ca.d dVar = this.f64693i;
        x9.b bVar = this.f64694j;
        if (dVar != null && bVar != null) {
            dVar.cancel(bVar);
        }
        c();
    }

    public void send() {
        send(f64684k);
    }

    public void send(@NonNull ca.d dVar) {
        cancel();
        this.f64693i = dVar;
        j jVar = new j();
        this.f64694j = jVar;
        try {
            dVar.execute(jVar);
        } catch (Throwable th) {
            d(Error.create(th));
        }
    }
}
