package com.applovin.impl;

import android.os.Process;
import androidx.core.util.Consumer;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PriorityBlockingQueue f6938a = new PriorityBlockingQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f6939b;

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BlockingQueue f6940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f6941b;

        private void a() {
            b((c) this.f6940a.take());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        private b(BlockingQueue blockingQueue, int i10, com.applovin.impl.sdk.k kVar) {
            super("AppLovinSdk:network");
            if (blockingQueue == null) {
                throw new IllegalArgumentException("No request queue specified");
            }
            if (kVar == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.f6940a = blockingQueue;
            this.f6941b = kVar;
            setPriority(((Integer) kVar.a(x4.S)).intValue());
        }

        /* JADX WARN: Removed duplicated region for block: B:104:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:60:0x00f1 A[Catch: all -> 0x00fd, TRY_LEAVE, TryCatch #13 {all -> 0x00fd, blocks: (B:58:0x00d9, B:60:0x00f1, B:86:0x0134), top: B:116:0x00d9 }] */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0163  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void b(final com.applovin.impl.b4.c r20) {
            /*
                Method dump skipped, instruction units count: 414
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.b4.b.b(com.applovin.impl.b4$c):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(c cVar, d dVar) {
            cVar.f6948f.accept(dVar);
        }

        private HttpURLConnection a(c cVar) throws ProtocolException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(cVar.f6943a).openConnection();
            httpURLConnection.setRequestMethod(cVar.f6944b);
            httpURLConnection.setConnectTimeout(cVar.f6947e);
            httpURLConnection.setReadTimeout(cVar.f6947e);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!cVar.f6945c.isEmpty()) {
                for (Map.Entry entry : cVar.f6945c.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return httpURLConnection;
        }
    }

    public static class c implements Comparable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final AtomicInteger f6942i = new AtomicInteger();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f6943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f6944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f6945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final byte[] f6946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f6947e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Consumer f6948f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Executor f6949g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f6950h;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f6951a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f6952b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Map f6953c = new HashMap();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private byte[] f6954d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f6955e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Consumer f6956f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Executor f6957g;

            public a a(String str) {
                this.f6951a = str;
                return this;
            }

            public a b(String str) {
                this.f6952b = str;
                return this;
            }

            public a a(Map map) {
                if (map == null) {
                    map = new HashMap();
                }
                this.f6953c = map;
                return this;
            }

            public a a(String str, String str2) {
                this.f6953c.put(str, str2);
                return this;
            }

            public a a(byte[] bArr) {
                this.f6954d = bArr;
                return this;
            }

            public a a(int i10) {
                this.f6955e = i10;
                return this;
            }

            public a a(Consumer consumer) {
                this.f6956f = consumer;
                return this;
            }

            public a a(Executor executor) {
                this.f6957g = executor;
                return this;
            }

            public c a() {
                return new c(this);
            }
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return this.f6950h - cVar.f6950h;
        }

        private c(a aVar) {
            this.f6943a = aVar.f6951a;
            this.f6944b = aVar.f6952b;
            this.f6945c = aVar.f6953c != null ? aVar.f6953c : Collections.emptyMap();
            this.f6946d = aVar.f6954d;
            this.f6947e = aVar.f6955e;
            this.f6948f = aVar.f6956f;
            this.f6949g = aVar.f6957g;
            this.f6950h = f6942i.incrementAndGet();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f6959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f6960c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f6961d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Throwable f6962e;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f6963a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private byte[] f6964b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private byte[] f6965c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private long f6966d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Throwable f6967e;

            public a a(int i10) {
                this.f6963a = i10;
                return this;
            }

            public a b(byte[] bArr) {
                this.f6965c = bArr;
                return this;
            }

            public a a(byte[] bArr) {
                this.f6964b = bArr;
                return this;
            }

            public a a(Throwable th) {
                this.f6967e = th;
                return this;
            }

            public a a(long j10) {
                this.f6966d = j10;
                return this;
            }

            public d a() {
                return new d(this);
            }
        }

        public static a a() {
            return new a();
        }

        public int b() {
            return this.f6958a;
        }

        public int c() throws Throwable {
            Throwable th = this.f6962e;
            if (th == null) {
                return this.f6958a;
            }
            throw th;
        }

        public byte[] d() throws Throwable {
            Throwable th = this.f6962e;
            if (th == null) {
                return this.f6959b;
            }
            throw th;
        }

        public long e() {
            return this.f6961d;
        }

        public byte[] f() {
            return this.f6960c;
        }

        private d(a aVar) {
            this.f6958a = aVar.f6963a;
            this.f6959b = aVar.f6964b;
            this.f6960c = aVar.f6965c;
            this.f6961d = aVar.f6966d;
            this.f6962e = aVar.f6967e;
        }
    }

    public b4(com.applovin.impl.sdk.k kVar) {
        this.f6939b = kVar;
    }

    public void a() {
        for (int i10 = 0; i10 < ((Integer) this.f6939b.a(x4.R)).intValue(); i10++) {
            new b(this.f6938a, i10, this.f6939b).start();
        }
    }

    public void a(c cVar) {
        if (cVar != null) {
            this.f6938a.add(cVar);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }
}
