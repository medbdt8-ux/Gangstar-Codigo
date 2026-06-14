package com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp;

import androidx.browser.trusted.sharing.ShareTarget;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.Device;
import com.ironsource.D5;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes5.dex */
public class HttpRequest implements Callable<Boolean>, Closeable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Device f20106o = new Device();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static ExecutorService f20107p = Executors.newFixedThreadPool(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f20109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Parameters f20110c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parameters f20111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f20112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Future f20114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HttpURLConnection f20115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp.a f20116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f20118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f20119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f20120n;

    public static class Parameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f20121a;

        private Parameters(int i10) {
            this.f20121a = new ArrayList(i10);
        }

        private void a(Object[] objArr) {
            for (int i10 = 0; i10 < objArr.length; i10 += 2) {
                add(objArr[i10], objArr[i10 + 1]);
            }
        }

        public static Parameters create(Object... objArr) {
            if (objArr.length % 2 == 1) {
                return null;
            }
            Parameters parameters = new Parameters(objArr.length);
            parameters.a(objArr);
            return parameters;
        }

        public void add(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return;
            }
            this.f20121a.add(String.valueOf(obj));
            this.f20121a.add(String.valueOf(obj2));
        }

        public List<Map.Entry<String, String>> entriesList() {
            ArrayList arrayList = new ArrayList(this.f20121a.size() / 2);
            for (int i10 = 0; i10 < this.f20121a.size(); i10 += 2) {
                arrayList.add(new AbstractMap.SimpleEntry((String) this.f20121a.get(i10), (String) this.f20121a.get(i10 + 1)));
            }
            return arrayList;
        }

        public boolean isEmpty() {
            int size = this.f20121a.size();
            return size == 0 || size == 1;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            while (i10 < this.f20121a.size() - 1) {
                sb2.append((String) this.f20121a.get(i10));
                sb2.append(" : ");
                i10++;
                sb2.append((String) this.f20121a.get(i10));
                sb2.append("\n");
            }
            return sb2.toString();
        }

        public boolean update(Object obj, Object obj2) {
            if (obj != null && obj2 != null) {
                String strValueOf = String.valueOf(obj);
                int iIndexOf = this.f20121a.indexOf(obj);
                if (iIndexOf >= 0) {
                    this.f20121a.set(iIndexOf, strValueOf);
                    this.f20121a.set(iIndexOf + 1, String.valueOf(obj2));
                    return true;
                }
            }
            return false;
        }
    }

    public enum Type {
        POST("POST"),
        GET("GET");

        private final String value;

        Type(String str) {
            this.value = str;
        }
    }

    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (HttpRequest.this.f20115i != null) {
                HttpRequest.this.f20115i.disconnect();
            }
            HttpRequest.this.f20119m = true;
        }
    }

    private HttpRequest(String str, Type type, Parameters parameters, Parameters parameters2, String str2, String str3) {
        this.f20117k = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        this.f20118l = 10000;
        this.f20120n = false;
        this.f20108a = str;
        this.f20109b = type;
        this.f20110c = parameters == null ? Parameters.create(new Object[0]) : parameters;
        this.f20111e = parameters2 == null ? Parameters.create(new Object[0]) : parameters2;
        this.f20112f = str2;
        this.f20113g = str3;
    }

    private void d() {
        Parameters parameters = this.f20111e;
        if (parameters == null || parameters.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : this.f20111e.entriesList()) {
            if (!entry.getValue().isEmpty()) {
                this.f20115i.addRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    private void h() {
        new a().start();
    }

    private StringBuilder k() {
        Parameters parameters = this.f20110c;
        if (parameters == null || parameters.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : this.f20110c.entriesList()) {
            if (sb2.length() != 0) {
                sb2.append('&');
            }
            sb2.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
            sb2.append(D5.T);
            sb2.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
        }
        return sb2;
    }

    private Proxy l() {
        com.gameloft.android.ANMP.GloftGGHM.GLUtils.a carrier = Device.getCarrier();
        if (!carrier.useProxy()) {
            return null;
        }
        return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(InetAddress.getByName(carrier.getProxyServer()), carrier.getProxyPort()));
    }

    private void m(boolean z10) {
        com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp.a aVar = this.f20116j;
        if (aVar != null) {
            aVar.onFinish(this, z10);
        }
    }

    private void n(String str) {
        URL url = new URL(str.replace(" ", "%20"));
        Proxy proxyL = l();
        if (str.contains("https:")) {
            this.f20115i = (HttpsURLConnection) (proxyL != null ? url.openConnection(proxyL) : url.openConnection());
        } else {
            this.f20115i = (HttpURLConnection) (proxyL != null ? url.openConnection(proxyL) : url.openConnection());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        h();
        while (!this.f20119m) {
            try {
                Thread.sleep(50L);
            } catch (Exception unused) {
            }
        }
        this.f20115i = null;
    }

    public long getFileSize() throws Exception {
        HttpURLConnection httpURLConnection = this.f20115i;
        if (httpURLConnection != null) {
            return Long.parseLong(httpURLConnection.getHeaderField("Content-Length"));
        }
        throw new IOException("Connection is null");
    }

    public String getFullResponse() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[524288];
        InputStream inputStream = getInputStream();
        int i10 = 0;
        while (i10 != -1) {
            i10 = inputStream.read(bArr, 0, 524288);
            if (i10 != -1) {
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        }
        return byteArrayOutputStream.toString();
    }

    public String getHeaderField(String str) throws IOException {
        HttpURLConnection httpURLConnection = this.f20115i;
        if (httpURLConnection == null) {
            throw new IOException("Connection is null");
        }
        String headerField = httpURLConnection.getHeaderField(str);
        return headerField == null ? "" : headerField;
    }

    public InputStream getInputStream() throws IOException {
        if (this.f20115i != null) {
            return getResponseCode() / 100 == 2 ? this.f20115i.getInputStream() : this.f20115i.getErrorStream();
        }
        throw new IOException("Connection is null");
    }

    public String getReponseMsg() throws IOException {
        HttpURLConnection httpURLConnection = this.f20115i;
        if (httpURLConnection != null) {
            return httpURLConnection.getResponseMessage();
        }
        throw new IOException("Connection is null");
    }

    public int getResponseCode() throws IOException {
        HttpURLConnection httpURLConnection = this.f20115i;
        if (httpURLConnection != null) {
            return httpURLConnection.getResponseCode();
        }
        throw new IOException("Connection is null");
    }

    public void incrementConnectionTimeout() {
        setReadTimeout((int) (((double) this.f20118l) * 1.2d));
        setConnectTimeout((int) (((double) this.f20117k) * 1.2d));
    }

    public boolean isAsyncFinished() {
        Future future = this.f20114h;
        return future != null && future.isDone();
    }

    public boolean isAsyncSucceed() {
        try {
            Future future = this.f20114h;
            if (future != null) {
                return ((Boolean) future.get()).booleanValue();
            }
            return false;
        } catch (InterruptedException | ExecutionException unused) {
            return false;
        }
    }

    public void runAsynchronous(com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp.a aVar) throws ExecutionException, InterruptedException {
        Future future = this.f20114h;
        if (future == null || future.isDone()) {
            this.f20116j = aVar;
            this.f20114h = f20107p.submit(this);
        }
    }

    public boolean runSynchronous() throws SocketTimeoutException {
        return call().booleanValue();
    }

    public void setConnectTimeout(int i10) {
        this.f20117k = i10;
    }

    public void setFollowRedirects(boolean z10) {
        this.f20120n = z10;
    }

    public void setReadTimeout(int i10) {
        this.f20118l = i10;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Boolean call() throws SocketTimeoutException {
        try {
            StringBuilder sbK = k();
            String str = this.f20108a;
            if (this.f20109b == Type.GET && sbK != null) {
                str = this.f20108a + "?" + sbK.toString();
            }
            n(str);
            this.f20115i.setConnectTimeout(this.f20117k);
            this.f20115i.setReadTimeout(this.f20118l);
            this.f20115i.setRequestMethod(this.f20109b.value);
            this.f20115i.setInstanceFollowRedirects(this.f20120n);
            d();
            if (this.f20109b != Type.POST || sbK == null) {
                String str2 = this.f20112f;
                if (str2 != null) {
                    byte[] bytes = str2.getBytes("UTF-8");
                    this.f20115i.setRequestProperty("Content-Type", this.f20113g);
                    this.f20115i.setRequestProperty("Content-Length", String.valueOf(bytes.length));
                    this.f20115i.setDoOutput(true);
                    this.f20115i.getOutputStream().write(bytes);
                }
            } else {
                byte[] bytes2 = sbK.toString().getBytes("UTF-8");
                this.f20115i.setRequestProperty("Content-Type", ShareTarget.ENCODING_TYPE_URL_ENCODED);
                this.f20115i.setRequestProperty("Content-Length", String.valueOf(bytes2.length));
                this.f20115i.setDoOutput(true);
                this.f20115i.getOutputStream().write(bytes2);
            }
            this.f20115i.connect();
            this.f20119m = false;
            m(true);
            return Boolean.TRUE;
        } catch (IOException unused) {
            m(false);
            return Boolean.FALSE;
        }
    }

    public HttpRequest(String str, Type type, Parameters parameters, Parameters parameters2) {
        this(str, type, parameters, parameters2, null, null);
    }

    public HttpRequest(String str, Type type, Parameters parameters) {
        this(str, type, parameters, (Parameters) null);
    }

    public HttpRequest(String str, Type type) {
        this(str, type, (Parameters) null, (Parameters) null);
    }

    public HttpRequest(String str, Type type, boolean z10) {
        this(str, type, (Parameters) null, (Parameters) null);
        this.f20120n = z10;
    }

    public HttpRequest(String str, String str2, String str3, Parameters parameters) {
        this(str, Type.POST, null, parameters, str2, str3);
    }

    public HttpRequest(String str, String str2, String str3) {
        this(str, Type.POST, null, null, str2, str3);
    }

    public HttpRequest(String str, String str2) {
        this(str, str2, D5.L);
    }
}
