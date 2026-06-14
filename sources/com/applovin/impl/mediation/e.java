package com.applovin.impl.mediation;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.a3;
import com.applovin.impl.d6;
import com.applovin.impl.i5;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.n7;
import com.applovin.impl.p5;
import com.applovin.impl.r3;
import com.applovin.impl.s3;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t2;
import com.applovin.impl.t3;
import com.applovin.impl.u3;
import com.applovin.impl.v5;
import com.applovin.impl.x4;
import com.applovin.impl.y2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f8172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f8173b = new HashMap(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f8174c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f8175d = new HashMap(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f8176e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f8177f = Collections.synchronizedMap(new HashMap(4));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f8178g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f8179h = new Object();

    class a implements p5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f8180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f8181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f8182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a3 f8183d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f8184e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0141a f8185f;

        a(long j10, Map map, String str, a3 a3Var, Context context, a.InterfaceC0141a interfaceC0141a) {
            this.f8180a = j10;
            this.f8181b = map;
            this.f8182c = str;
            this.f8183d = a3Var;
            this.f8184e = context;
            this.f8185f = interfaceC0141a;
        }

        @Override // com.applovin.impl.p5.b
        public void a(JSONArray jSONArray) {
            this.f8181b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.f8180a));
            this.f8181b.put("calfc", Integer.valueOf(e.this.b(this.f8182c)));
            v5 v5Var = new v5(this.f8183d, jSONArray, this.f8184e, e.this.f8172a, this.f8185f);
            if (((Boolean) e.this.f8172a.a(r3.f8854o8)).booleanValue()) {
                e.this.f8172a.q0().a((i5) v5Var, d6.b.MEDIATION);
            } else {
                e.this.f8172a.q0().a(v5Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements a.InterfaceC0141a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f8187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference f8188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f8189c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f8190d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final MaxAdFormat f8191e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map f8192f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Map f8193g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Map f8194h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f8195i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f8196j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f8197k;

        /* synthetic */ b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j10, long j11, e eVar, com.applovin.impl.sdk.k kVar, Context context, a aVar) {
            this(map, map2, map3, cVar, maxAdFormat, j10, j11, eVar, kVar, context);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            throw new IllegalStateException("Wrong callback invoked for ad: " + maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(final String str, MaxError maxError) {
            this.f8189c.d(str);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f8196j;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f8187a.X().processWaterfallInfoPostback(maxAdWaterfallInfoImpl, maxError, this.f8197k, jElapsedRealtime);
            }
            boolean z10 = maxError.getCode() == -5603 && n7.c(this.f8187a) && ((Boolean) this.f8187a.a(x4.A6)).booleanValue();
            if (this.f8187a.a(r3.f8845i8, this.f8191e) && this.f8190d.f8200c < this.f8195i && !z10) {
                c.e(this.f8190d);
                final int iPow = (int) Math.pow(2.0d, this.f8190d.f8200c);
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f8348a.a(iPow, str);
                    }
                }, TimeUnit.SECONDS.toMillis(iPow));
                return;
            }
            this.f8190d.f8200c = 0;
            this.f8190d.f8199b.set(false);
            if (this.f8190d.f8201d != null) {
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError;
                maxErrorImpl.setLoadTag(this.f8190d.f8198a);
                maxErrorImpl.setRequestLatencyMillis(jElapsedRealtime);
                t2.a(this.f8190d.f8201d, str, maxError);
                this.f8190d.f8201d = null;
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            int sizeSafely;
            y2 y2Var = (y2) maxAd;
            y2Var.i(this.f8190d.f8198a);
            y2Var.a(SystemClock.elapsedRealtime() - this.f8196j);
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) y2Var.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f8187a.X().processWaterfallInfoPostback(maxAdWaterfallInfoImpl, null, this.f8197k, y2Var.getRequestLatencyMillis());
            }
            this.f8189c.a(maxAd.getAdUnitId());
            this.f8190d.f8200c = 0;
            if (this.f8190d.f8201d == null) {
                this.f8189c.a(y2Var);
                this.f8190d.f8199b.set(false);
                int iL = y2Var.L();
                synchronized (this.f8189c.f8176e) {
                    sizeSafely = CollectionUtils.getSizeSafely((Queue) this.f8189c.f8175d.get(maxAd.getAdUnitId()));
                }
                if (sizeSafely < iL) {
                    int i10 = sizeSafely + 1;
                    this.f8187a.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f8187a.O().a("MediationAdLoadManagerV2", "Preloading waterfall " + i10 + " of " + iL);
                    }
                    a(maxAd);
                    return;
                }
                return;
            }
            y2Var.A().c().a(this.f8190d.f8201d);
            this.f8190d.f8201d.onAdLoaded(y2Var);
            this.f8189c.f8177f.put(maxAd.getAdUnitId(), y2Var);
            if (y2Var.O().endsWith("load")) {
                this.f8190d.f8201d.onAdRevenuePaid(y2Var);
            }
            this.f8190d.f8201d = null;
            if ((!this.f8187a.c(r3.f8840d8).contains(maxAd.getAdUnitId()) && !this.f8187a.a(r3.f8839c8, maxAd.getFormat())) || this.f8187a.s0().c() || this.f8187a.s0().d()) {
                this.f8190d.f8199b.set(false);
                return;
            }
            int iL2 = y2Var.L();
            this.f8187a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f8187a.O().a("MediationAdLoadManagerV2", "Preloading waterfall 1 of " + iL2);
            }
            a(maxAd);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j10, long j11, e eVar, com.applovin.impl.sdk.k kVar, Context context) {
            this.f8187a = kVar;
            this.f8188b = new WeakReference(context);
            this.f8189c = eVar;
            this.f8190d = cVar;
            this.f8191e = maxAdFormat;
            this.f8193g = map2;
            this.f8192f = map;
            this.f8194h = map3;
            this.f8196j = j10;
            this.f8197k = j11;
            if (CollectionUtils.getBoolean(map2, "disable_auto_retries")) {
                this.f8195i = -1;
            } else if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.f8195i = Math.min(2, ((Integer) kVar.a(r3.f8844h8)).intValue());
            } else {
                this.f8195i = ((Integer) kVar.a(r3.f8844h8)).intValue();
            }
        }

        private void a(MaxAd maxAd) {
            Context contextO = (Context) this.f8188b.get();
            if (contextO == null) {
                contextO = com.applovin.impl.sdk.k.o();
            }
            Context context = contextO;
            this.f8196j = SystemClock.elapsedRealtime();
            this.f8197k = System.currentTimeMillis();
            this.f8194h.put("art", com.applovin.impl.i.SEQUENTIAL_OR_PRECACHE.b());
            this.f8189c.a(maxAd.getAdUnitId(), maxAd.getFormat(), this.f8192f, this.f8193g, this.f8194h, context, this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i10, String str) {
            this.f8193g.put("retry_delay_sec", Integer.valueOf(i10));
            this.f8193g.put("retry_attempt", Integer.valueOf(this.f8190d.f8200c));
            Context contextO = (Context) this.f8188b.get();
            if (contextO == null) {
                contextO = com.applovin.impl.sdk.k.o();
            }
            Context context = contextO;
            this.f8194h.put("art", com.applovin.impl.i.EXPONENTIAL_RETRY.b());
            this.f8194h.put("era", Integer.valueOf(this.f8190d.f8200c));
            this.f8197k = System.currentTimeMillis();
            this.f8189c.a(str, this.f8191e, this.f8192f, this.f8193g, this.f8194h, context, this);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f8199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile a.InterfaceC0141a f8201d;

        /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        static /* synthetic */ int e(c cVar) {
            int i10 = cVar.f8200c;
            cVar.f8200c = i10 + 1;
            return i10;
        }

        private c(String str) {
            this.f8199b = new AtomicBoolean();
            this.f8198a = str;
        }
    }

    public e(com.applovin.impl.sdk.k kVar) {
        this.f8172a = kVar;
    }

    private y2 f(String str) {
        synchronized (this.f8176e) {
            try {
                Queue queue = (Queue) this.f8175d.get(str);
                if (CollectionUtils.isEmpty(queue)) {
                    return null;
                }
                return (y2) queue.poll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(String str) {
        boolean z10;
        synchronized (this.f8176e) {
            z10 = !CollectionUtils.isEmpty((Queue) this.f8175d.get(str));
        }
        return z10;
    }

    private String b(String str, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        if (str2 != null) {
            str3 = "-" + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        return sb2.toString();
    }

    public Queue c(String str) {
        ArrayDeque arrayDeque = new ArrayDeque();
        y2 y2Var = (y2) this.f8177f.get(str);
        if (y2Var != null) {
            arrayDeque.add(y2Var);
        }
        synchronized (this.f8174c) {
            try {
                Queue queue = (Queue) this.f8175d.get(str);
                if (queue != null) {
                    arrayDeque.addAll(queue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayDeque;
    }

    public void d(String str) {
        synchronized (this.f8179h) {
            try {
                this.f8172a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f8172a.O().a("MediationAdLoadManagerV2", "Incrementing ad load failures count for ad unit ID: " + str);
                }
                Integer num = (Integer) this.f8178g.get(str);
                if (num == null) {
                    num = 0;
                }
                this.f8178g.put(str, Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int b(String str) {
        int iIntValue;
        synchronized (this.f8179h) {
            try {
                Integer num = (Integer) this.f8178g.get(str);
                iIntValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public void a(String str, String str2, MaxAdFormat maxAdFormat, com.applovin.impl.i iVar, Map map, Map map2, Context context, a.InterfaceC0141a interfaceC0141a) {
        y2 y2VarF = (this.f8172a.s0().d() || n7.h(com.applovin.impl.sdk.k.o())) ? null : f(str);
        if (y2VarF != null) {
            y2VarF.i(str2);
            y2VarF.A().c().a(interfaceC0141a);
            interfaceC0141a.onAdLoaded(y2VarF);
            this.f8177f.put(str, y2VarF);
            if (y2VarF.O().endsWith("load")) {
                interfaceC0141a.onAdRevenuePaid(y2VarF);
            }
        }
        c cVarA = a(str, str2);
        if (!cVarA.f8199b.compareAndSet(false, true)) {
            if (cVarA.f8201d != null && cVarA.f8201d != interfaceC0141a) {
                com.applovin.impl.sdk.o.j("MediationAdLoadManagerV2", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
            }
            cVarA.f8201d = interfaceC0141a;
            return;
        }
        if (y2VarF == null) {
            cVarA.f8201d = interfaceC0141a;
        }
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        mapSynchronizedMap.put("art", iVar.b());
        if (StringUtils.isValidString(str2)) {
            mapSynchronizedMap.put("alt", str2);
        }
        a(str, maxAdFormat, map, map2, mapSynchronizedMap, context, new b(map, map2, mapSynchronizedMap, cVarA, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.f8172a, context, null));
    }

    public void c(String str, String str2) {
        synchronized (this.f8174c) {
            this.f8173b.remove(b(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, Context context, a.InterfaceC0141a interfaceC0141a) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a3 a3Var = new a3(str, maxAdFormat, map, map2, map3, a(str, maxAdFormat));
        this.f8172a.q0().a((i5) new p5(a3Var, context, this.f8172a, new a(jElapsedRealtime, map3, str, a3Var, context, interfaceC0141a)), d6.b.MEDIATION);
    }

    private com.applovin.impl.h a(String str, MaxAdFormat maxAdFormat) {
        if (((Boolean) this.f8172a.a(x4.M4)).booleanValue()) {
            u3 u3VarY = this.f8172a.Y();
            s3 s3Var = s3.f8921e;
            Map mapA = u3VarY.a(s3Var, t3.a(str));
            s3.a aVar = s3.a.SESSION;
            int iA = a(mapA, aVar);
            s3.a aVar2 = s3.a.INSTALL;
            int iA2 = a(mapA, aVar2);
            Map mapA2 = this.f8172a.Y().a(s3Var, t3.a(maxAdFormat));
            return new com.applovin.impl.h(iA, iA2, a(mapA2, aVar), a(mapA2, aVar2));
        }
        return new com.applovin.impl.h(-1, -1, -1, -1);
    }

    private int a(Map map, s3.a aVar) {
        Long l10;
        if (map == null || (l10 = (Long) map.get(aVar.b())) == null) {
            return -1;
        }
        return l10.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(y2 y2Var) {
        synchronized (this.f8176e) {
            try {
                Queue arrayDeque = (Queue) this.f8175d.get(y2Var.getAdUnitId());
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.f8175d.put(y2Var.getAdUnitId(), arrayDeque);
                }
                arrayDeque.add(y2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private c a(String str, String str2) {
        c cVar;
        synchronized (this.f8174c) {
            try {
                String strB = b(str, str2);
                cVar = (c) this.f8173b.get(strB);
                if (cVar == null) {
                    cVar = new c(str2, null);
                    this.f8173b.put(strB, cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        synchronized (this.f8179h) {
            try {
                this.f8172a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f8172a.O().a("MediationAdLoadManagerV2", "Clearing ad load failures count for ad unit ID: " + str);
                }
                this.f8178g.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
