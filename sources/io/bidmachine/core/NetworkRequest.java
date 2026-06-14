package io.bidmachine.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.extractor.MpegAudioUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes9.dex */
public abstract class NetworkRequest {

    @NonNull
    private static final ca.d TASK_MANAGER = new io.bidmachine.util.taskmanager.coroutine.a();

    @Nullable
    private b callback;

    @Nullable
    private c cancelCallback;

    @Nullable
    private ArrayList<g> contentEncoders;

    @Nullable
    private URLConnection currentConnection;
    private State currentState = State.Idle;

    @Nullable
    private f dataBinder;

    @Nullable
    private ArrayList<g> dataEncoders;

    @Nullable
    private Object errorResult;

    @NonNull
    private final Method method;

    @Nullable
    private final String path;

    @Nullable
    private final Object requestData;

    @Nullable
    private Object requestResult;

    public enum Method {
        Get("GET"),
        Post("POST");

        private final String methodString;

        Method(String str) {
            this.methodString = str;
        }

        public void apply(URLConnection uRLConnection) throws ProtocolException {
            if (uRLConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnection).setRequestMethod(this.methodString);
            }
        }
    }

    public enum State {
        Idle,
        Running,
        Success,
        Fail,
        Canceled
    }

    public interface b {
        void onFail(@Nullable Object obj);

        void onSuccess(@Nullable Object obj);
    }

    public interface c {
        void onCanceled();
    }

    public static class d extends g {
        @Override // io.bidmachine.core.NetworkRequest.g
        protected byte[] a(NetworkRequest networkRequest, URLConnection uRLConnection, byte[] bArr) throws Throwable {
            GZIPInputStream gZIPInputStream;
            ByteArrayInputStream byteArrayInputStream;
            Throwable th;
            ByteArrayOutputStream byteArrayOutputStream;
            if (!"gzip".equals(uRLConnection.getContentEncoding())) {
                return bArr;
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byteArrayInputStream = new ByteArrayInputStream(bArr);
                    try {
                        gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                        try {
                            byte[] bArr2 = new byte[1024];
                            while (true) {
                                int i10 = gZIPInputStream.read(bArr2);
                                if (i10 == -1) {
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    Utils.flush(byteArrayOutputStream);
                                    Utils.close(byteArrayOutputStream);
                                    Utils.close(byteArrayInputStream);
                                    Utils.close(gZIPInputStream);
                                    return byteArray;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i10);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            Utils.flush(byteArrayOutputStream);
                            Utils.close(byteArrayOutputStream);
                            Utils.close(byteArrayInputStream);
                            Utils.close(gZIPInputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        gZIPInputStream = null;
                        th = th3;
                    }
                } catch (Throwable th4) {
                    byteArrayInputStream = null;
                    th = th4;
                    gZIPInputStream = null;
                }
            } catch (Throwable th5) {
                gZIPInputStream = null;
                byteArrayInputStream = null;
                th = th5;
                byteArrayOutputStream = null;
            }
        }

        @Override // io.bidmachine.core.NetworkRequest.g
        protected byte[] b(NetworkRequest networkRequest, URLConnection uRLConnection, byte[] bArr) throws Throwable {
            GZIPOutputStream gZIPOutputStream;
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = null;
                }
                try {
                    gZIPOutputStream.write(bArr);
                    Utils.close(gZIPOutputStream);
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    Utils.flush(byteArrayOutputStream2);
                    Utils.close(byteArrayOutputStream2);
                    Utils.flush(null);
                    Utils.close(null);
                    return byteArray;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    Utils.flush(byteArrayOutputStream);
                    Utils.close(byteArrayOutputStream);
                    Utils.flush(gZIPOutputStream);
                    Utils.close(gZIPOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                gZIPOutputStream = null;
            }
        }

        @Override // io.bidmachine.core.NetworkRequest.g
        protected void c(NetworkRequest networkRequest, URLConnection uRLConnection) {
            uRLConnection.setRequestProperty("Accept-Encoding", "gzip");
            uRLConnection.setRequestProperty("Content-Encoding", "gzip");
        }
    }

    private final class e implements Runnable {
        private e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NetworkRequest.this.b();
            if (NetworkRequest.this.callback == null || NetworkRequest.this.isCanceled()) {
                return;
            }
            if (NetworkRequest.this.currentState == State.Success) {
                NetworkRequest.this.callback.onSuccess(NetworkRequest.this.requestResult);
            } else {
                NetworkRequest.this.callback.onFail(NetworkRequest.this.errorResult);
            }
        }
    }

    public static abstract class f {
        protected Object createFailResult(NetworkRequest networkRequest, URLConnection uRLConnection, byte[] bArr) throws Exception {
            return null;
        }

        protected abstract Object createSuccessResult(NetworkRequest networkRequest, URLConnection uRLConnection, byte[] bArr) throws Exception;

        @Nullable
        protected abstract byte[] obtainData(NetworkRequest networkRequest, URLConnection uRLConnection, @Nullable Object obj) throws Exception;

        protected abstract void prepareHeaders(NetworkRequest networkRequest, URLConnection uRLConnection);

        protected void prepareRequest(NetworkRequest networkRequest, URLConnection uRLConnection) {
        }
    }

    public static abstract class g {
        protected abstract byte[] a(NetworkRequest networkRequest, URLConnection uRLConnection, byte[] bArr);

        protected abstract byte[] b(NetworkRequest networkRequest, URLConnection uRLConnection, byte[] bArr);

        protected void c(NetworkRequest networkRequest, URLConnection uRLConnection) {
        }
    }

    public NetworkRequest(@NonNull Method method, @Nullable String str, @Nullable Object obj) {
        this.method = method;
        this.path = str;
        this.requestData = obj;
    }

    private int a(URLConnection uRLConnection) {
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b() {
        /*
            Method dump skipped, instruction units count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.core.NetworkRequest.b():void");
    }

    public void addContentEncoder(g gVar) {
        if (this.contentEncoders == null) {
            this.contentEncoders = new ArrayList<>();
        }
        this.contentEncoders.add(gVar);
    }

    public void addDataEncoder(g gVar) {
        if (this.dataEncoders == null) {
            this.dataEncoders = new ArrayList<>();
        }
        this.dataEncoders.add(gVar);
    }

    public void cancel() {
        this.currentState = State.Canceled;
        c cVar = this.cancelCallback;
        if (cVar != null) {
            cVar.onCanceled();
        }
    }

    protected byte[] decodeResponseData(URLConnection uRLConnection, byte[] bArr) throws Exception {
        ArrayList<g> arrayList = this.contentEncoders;
        if (arrayList != null) {
            Iterator<g> it = arrayList.iterator();
            while (it.hasNext()) {
                bArr = it.next().a(this, uRLConnection, bArr);
            }
        }
        ArrayList<g> arrayList2 = this.dataEncoders;
        if (arrayList2 != null) {
            Iterator<g> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                bArr = it2.next().a(this, uRLConnection, bArr);
            }
        }
        return bArr;
    }

    protected byte[] encodeRequestData(URLConnection uRLConnection, byte[] bArr) throws Exception {
        ArrayList<g> arrayList = this.dataEncoders;
        if (arrayList != null) {
            for (g gVar : arrayList) {
                gVar.c(this, uRLConnection);
                bArr = gVar.b(this, uRLConnection, bArr);
            }
        }
        ArrayList<g> arrayList2 = this.contentEncoders;
        if (arrayList2 != null) {
            for (g gVar2 : arrayList2) {
                gVar2.c(this, uRLConnection);
                bArr = gVar2.b(this, uRLConnection, bArr);
            }
        }
        return bArr;
    }

    protected String getBaseUrl() {
        return "TODO: implement url";
    }

    @NonNull
    public Method getMethod() {
        return this.method;
    }

    @Nullable
    public String getPath() {
        return this.path;
    }

    public boolean isCanceled() {
        return this.currentState == State.Canceled;
    }

    protected abstract Object obtainError(URLConnection uRLConnection, int i10);

    protected abstract Object obtainError(URLConnection uRLConnection, Throwable th);

    protected byte[] obtainRequestData(URLConnection uRLConnection) throws Exception {
        f fVar = this.dataBinder;
        if (fVar == null) {
            return null;
        }
        fVar.prepareRequest(this, uRLConnection);
        this.dataBinder.prepareHeaders(this, uRLConnection);
        return this.dataBinder.obtainData(this, uRLConnection, this.requestData);
    }

    protected void prepareRequestParams(URLConnection uRLConnection) {
        uRLConnection.setConnectTimeout(MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND);
        uRLConnection.setReadTimeout(MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND);
    }

    public void request() {
        request(TASK_MANAGER);
    }

    public void setCallback(@Nullable b bVar) {
        this.callback = bVar;
    }

    public void setCancelCallback(@Nullable c cVar) {
        this.cancelCallback = cVar;
    }

    public void setDataBinder(@Nullable f fVar) {
        this.dataBinder = fVar;
    }

    public void request(@NonNull ca.d dVar) {
        try {
            dVar.execute(new e());
        } catch (Throwable th) {
            Logger.w(th);
            b bVar = this.callback;
            if (bVar != null) {
                bVar.onFail(obtainError((URLConnection) null, th));
            }
        }
    }
}
