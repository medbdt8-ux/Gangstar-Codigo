package com.applovin.impl.sdk;

import android.app.ActivityManager;
import com.applovin.impl.n7;
import com.applovin.impl.w3;
import com.applovin.impl.x4;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a f9302l = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f9303a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f9305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f9306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f9307e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f9310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f9311i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f9304b = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f9308f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f9309g = new AtomicBoolean();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f9312j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f9313k = new Object();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f9314a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9315b;

        protected boolean a(Object obj) {
            return obj instanceof a;
        }

        public long b() {
            return this.f9314a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.a((Object) this) && b() == aVar.b() && a() == aVar.a();
        }

        public int hashCode() {
            long jB = b();
            return ((((int) (jB ^ (jB >>> 32))) + 59) * 59) + a();
        }

        public String toString() {
            return "FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=" + b() + ", attemptCount=" + a() + ")";
        }

        static /* synthetic */ int a(a aVar) {
            int i10 = aVar.f9315b;
            aVar.f9315b = i10 + 1;
            return i10;
        }

        public int a() {
            return this.f9315b;
        }
    }

    n(k kVar) {
        this.f9303a = kVar;
    }

    public Long c() {
        return this.f9306d;
    }

    public boolean d() {
        return this.f9304b.get();
    }

    public boolean e() {
        return this.f9309g.get();
    }

    public void a(boolean z10) {
        synchronized (this.f9308f) {
            try {
                this.f9309g.set(z10);
                if (z10) {
                    this.f9310h = System.currentTimeMillis();
                    this.f9303a.O();
                    if (o.a()) {
                        this.f9303a.O().a("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.f9310h);
                    }
                    ActivityManager.MemoryInfo memoryInfoA = n7.a((ActivityManager) k.o().getSystemService("activity"));
                    if (memoryInfoA != null) {
                        this.f9307e = memoryInfoA.availMem;
                    }
                    final Long l10 = (Long) this.f9303a.a(x4.J1);
                    if (l10.longValue() >= 0) {
                        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.i2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f9207a.a(l10);
                            }
                        }, l10.longValue());
                    }
                } else {
                    this.f9310h = 0L;
                    this.f9303a.O();
                    if (o.a()) {
                        this.f9303a.O().a("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long b() {
        return this.f9305c;
    }

    public void c(String str) {
        synchronized (this.f9313k) {
            try {
                a aVar = (a) this.f9312j.get(str);
                if (aVar == null) {
                    aVar = new a();
                    this.f9312j.put(str, aVar);
                }
                aVar.f9314a = System.currentTimeMillis();
                a.a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(Object obj) {
        if (!w3.a(obj) && this.f9304b.compareAndSet(true, false)) {
            this.f9311i = null;
            this.f9303a.O();
            if (o.a()) {
                this.f9303a.O().a("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", obj);
        }
    }

    public a b(String str) {
        a aVar;
        synchronized (this.f9313k) {
            aVar = (a) this.f9312j.get(str);
            if (aVar == null) {
                aVar = f9302l;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l10) {
        if (e() && System.currentTimeMillis() - this.f9310h >= l10.longValue()) {
            this.f9303a.O();
            if (o.a()) {
                this.f9303a.O().a("FullScreenAdTracker", "Resetting \"pending display\" state...");
            }
            this.f9309g.set(false);
        }
    }

    public Object a() {
        return this.f9311i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(final java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = com.applovin.impl.w3.a(r8)
            if (r0 == 0) goto L7
            return
        L7:
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.f9304b
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L8e
            r7.f9311i = r8
            long r0 = java.lang.System.currentTimeMillis()
            r7.f9305c = r0
            com.applovin.impl.sdk.k r0 = r7.f9303a
            r0.O()
            boolean r0 = com.applovin.impl.sdk.o.a()
            if (r0 == 0) goto L42
            com.applovin.impl.sdk.k r0 = r7.f9303a
            com.applovin.impl.sdk.o r0 = r0.O()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Setting fullscreen ad displayed: "
            r1.append(r2)
            long r2 = r7.f9305c
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "FullScreenAdTracker"
            r0.a(r2, r1)
        L42:
            android.content.Context r0 = com.applovin.impl.sdk.k.o()
            java.lang.String r1 = "activity"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            android.app.ActivityManager$MemoryInfo r0 = com.applovin.impl.n7.a(r0)
            r1 = 0
            if (r0 == 0) goto L68
            long r3 = r7.f9307e
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 <= 0) goto L68
            long r5 = r0.availMem
            long r3 = r3 - r5
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r7.f9306d = r0
            r7.f9307e = r1
            goto L6b
        L68:
            r0 = 0
            r7.f9306d = r0
        L6b:
            java.lang.String r0 = "com.applovin.fullscreen_ad_displayed"
            com.applovin.impl.sdk.AppLovinBroadcastManager.sendBroadcastWithAdObject(r0, r8)
            com.applovin.impl.sdk.k r0 = r7.f9303a
            com.applovin.impl.x4 r3 = com.applovin.impl.x4.K1
            java.lang.Object r0 = r0.a(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r3 = r0.longValue()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 < 0) goto L8e
            com.applovin.impl.sdk.j2 r1 = new com.applovin.impl.sdk.j2
            r1.<init>()
            long r2 = r0.longValue()
            com.applovin.sdk.AppLovinSdkUtils.runOnUiThreadDelayed(r1, r2)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.n.a(java.lang.Object):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l10, Object obj) {
        if (this.f9304b.get() && System.currentTimeMillis() - this.f9305c >= l10.longValue()) {
            this.f9303a.O();
            if (o.a()) {
                this.f9303a.O().a("FullScreenAdTracker", "Resetting \"display\" state...");
            }
            b(obj);
        }
    }

    public void a(String str) {
        synchronized (this.f9313k) {
            this.f9312j.remove(str);
        }
    }
}
