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
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f8101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f8102b = new HashMap(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f8103c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f8104d = new HashMap(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f8105e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f8106f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f8107g = new Object();

    class a implements p5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f8108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f8109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f8110c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a3 f8111d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f8112e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0141a f8113f;

        a(long j10, Map map, String str, a3 a3Var, Context context, a.InterfaceC0141a interfaceC0141a) {
            this.f8108a = j10;
            this.f8109b = map;
            this.f8110c = str;
            this.f8111d = a3Var;
            this.f8112e = context;
            this.f8113f = interfaceC0141a;
        }

        @Override // com.applovin.impl.p5.b
        public void a(JSONArray jSONArray) {
            this.f8109b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.f8108a));
            this.f8109b.put("calfc", Integer.valueOf(d.this.b(this.f8110c)));
            v5 v5Var = new v5(this.f8111d, jSONArray, this.f8112e, d.this.f8101a, this.f8113f);
            if (((Boolean) d.this.f8101a.a(r3.f8854o8)).booleanValue()) {
                d.this.f8101a.q0().a((i5) v5Var, d6.b.MEDIATION);
            } else {
                d.this.f8101a.q0().a(v5Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements a.InterfaceC0141a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f8115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference f8116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f8117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f8118d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final MaxAdFormat f8119e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map f8120f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Map f8121g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Map f8122h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f8123i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f8124j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f8125k;

        /* synthetic */ b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j10, long j11, d dVar, com.applovin.impl.sdk.k kVar, Context context, a aVar) {
            this(map, map2, map3, cVar, maxAdFormat, j10, j11, dVar, kVar, context);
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
            this.f8117c.c(str);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f8124j;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f8115a.X().processWaterfallInfoPostback(maxAdWaterfallInfoImpl, maxError, this.f8125k, jElapsedRealtime);
            }
            boolean z10 = maxError.getCode() == -5603 && n7.c(this.f8115a) && ((Boolean) this.f8115a.a(x4.A6)).booleanValue();
            if (this.f8115a.a(r3.f8845i8, this.f8119e) && this.f8118d.f8128c < this.f8123i && !z10) {
                c.e(this.f8118d);
                final int iPow = (int) Math.pow(2.0d, this.f8118d.f8128c);
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f8341a.a(iPow, str);
                    }
                }, TimeUnit.SECONDS.toMillis(iPow));
                return;
            }
            this.f8118d.f8128c = 0;
            this.f8118d.f8127b.set(false);
            if (this.f8118d.f8129d != null) {
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError;
                maxErrorImpl.setLoadTag(this.f8118d.f8126a);
                maxErrorImpl.setRequestLatencyMillis(jElapsedRealtime);
                t2.a(this.f8118d.f8129d, str, maxError);
                this.f8118d.f8129d = null;
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            y2 y2Var = (y2) maxAd;
            y2Var.i(this.f8118d.f8126a);
            y2Var.a(SystemClock.elapsedRealtime() - this.f8124j);
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) y2Var.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f8115a.X().processWaterfallInfoPostback(maxAdWaterfallInfoImpl, null, this.f8125k, y2Var.getRequestLatencyMillis());
            }
            this.f8117c.a(maxAd.getAdUnitId());
            this.f8118d.f8128c = 0;
            if (this.f8118d.f8129d == null) {
                this.f8117c.a(y2Var);
                this.f8118d.f8127b.set(false);
                return;
            }
            y2Var.A().c().a(this.f8118d.f8129d);
            this.f8118d.f8129d.onAdLoaded(y2Var);
            if (y2Var.O().endsWith("load")) {
                this.f8118d.f8129d.onAdRevenuePaid(y2Var);
            }
            this.f8118d.f8129d = null;
            if (((Boolean) this.f8115a.a(r3.f8842f8)).booleanValue() || !this.f8117c.a(maxAd)) {
                this.f8118d.f8127b.set(false);
                return;
            }
            Context contextO = (Context) this.f8116b.get();
            if (contextO == null) {
                contextO = com.applovin.impl.sdk.k.o();
            }
            Context context = contextO;
            this.f8124j = SystemClock.elapsedRealtime();
            this.f8125k = System.currentTimeMillis();
            this.f8122h.put("art", com.applovin.impl.i.SEQUENTIAL_OR_PRECACHE.b());
            this.f8117c.a(maxAd.getAdUnitId(), maxAd.getFormat(), this.f8120f, this.f8121g, this.f8122h, context, this);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j10, long j11, d dVar, com.applovin.impl.sdk.k kVar, Context context) {
            this.f8115a = kVar;
            this.f8116b = new WeakReference(context);
            this.f8117c = dVar;
            this.f8118d = cVar;
            this.f8119e = maxAdFormat;
            this.f8121g = map2;
            this.f8120f = map;
            this.f8122h = map3;
            this.f8124j = j10;
            this.f8125k = j11;
            if (CollectionUtils.getBoolean(map2, "disable_auto_retries")) {
                this.f8123i = -1;
            } else if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.f8123i = Math.min(2, ((Integer) kVar.a(r3.f8844h8)).intValue());
            } else {
                this.f8123i = ((Integer) kVar.a(r3.f8844h8)).intValue();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i10, String str) {
            this.f8121g.put("retry_delay_sec", Integer.valueOf(i10));
            this.f8121g.put("retry_attempt", Integer.valueOf(this.f8118d.f8128c));
            Context contextO = (Context) this.f8116b.get();
            if (contextO == null) {
                contextO = com.applovin.impl.sdk.k.o();
            }
            Context context = contextO;
            this.f8122h.put("art", com.applovin.impl.i.EXPONENTIAL_RETRY.b());
            this.f8122h.put("era", Integer.valueOf(this.f8118d.f8128c));
            this.f8125k = System.currentTimeMillis();
            this.f8117c.a(str, this.f8119e, this.f8120f, this.f8121g, this.f8122h, context, this);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f8127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile a.InterfaceC0141a f8129d;

        /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        static /* synthetic */ int e(c cVar) {
            int i10 = cVar.f8128c;
            cVar.f8128c = i10 + 1;
            return i10;
        }

        private c(String str) {
            this.f8127b = new AtomicBoolean();
            this.f8126a = str;
        }
    }

    public d(com.applovin.impl.sdk.k kVar) {
        this.f8101a = kVar;
    }

    private y2 e(String str) {
        y2 y2Var;
        synchronized (this.f8105e) {
            y2Var = (y2) this.f8104d.get(str);
            this.f8104d.remove(str);
        }
        return y2Var;
    }

    public void c(String str, String str2) {
        synchronized (this.f8103c) {
            this.f8102b.remove(b(str, str2));
        }
    }

    public boolean d(String str) {
        boolean z10;
        synchronized (this.f8105e) {
            z10 = this.f8104d.get(str) != null;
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

    public int b(String str) {
        int iIntValue;
        synchronized (this.f8107g) {
            try {
                Integer num = (Integer) this.f8106f.get(str);
                iIntValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public void a(String str, String str2, MaxAdFormat maxAdFormat, com.applovin.impl.i iVar, Map map, Map map2, Context context, a.InterfaceC0141a interfaceC0141a) {
        y2 y2VarE = (this.f8101a.s0().d() || n7.h(com.applovin.impl.sdk.k.o())) ? null : e(str);
        if (y2VarE != null) {
            y2VarE.i(str2);
            y2VarE.A().c().a(interfaceC0141a);
            interfaceC0141a.onAdLoaded(y2VarE);
            if (y2VarE.O().endsWith("load")) {
                interfaceC0141a.onAdRevenuePaid(y2VarE);
            }
            if (((Boolean) this.f8101a.a(r3.f8842f8)).booleanValue() && a((MaxAd) y2VarE)) {
                return;
            }
        }
        c cVarA = a(str, str2);
        if (!cVarA.f8127b.compareAndSet(false, true)) {
            if (cVarA.f8129d != null && cVarA.f8129d != interfaceC0141a) {
                com.applovin.impl.sdk.o.j("MediationAdLoadManager", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
            }
            cVarA.f8129d = interfaceC0141a;
            return;
        }
        if (y2VarE == null) {
            cVarA.f8129d = interfaceC0141a;
        }
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        mapSynchronizedMap.put("art", iVar.b());
        if (StringUtils.isValidString(str2)) {
            mapSynchronizedMap.put("alt", str2);
        }
        a(str, maxAdFormat, map, map2, mapSynchronizedMap, context, new b(map, map2, mapSynchronizedMap, cVarA, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.f8101a, context, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        synchronized (this.f8107g) {
            try {
                this.f8101a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f8101a.O().a("MediationAdLoadManager", "Incrementing ad load failures count for ad unit ID: " + str);
                }
                Integer num = (Integer) this.f8106f.get(str);
                if (num == null) {
                    num = 0;
                }
                this.f8106f.put(str, Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, Context context, a.InterfaceC0141a interfaceC0141a) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a3 a3Var = new a3(str, maxAdFormat, map, map2, map3, a(str, maxAdFormat));
        this.f8101a.q0().a((i5) new p5(a3Var, context, this.f8101a, new a(jElapsedRealtime, map3, str, a3Var, context, interfaceC0141a)), d6.b.MEDIATION);
    }

    private com.applovin.impl.h a(String str, MaxAdFormat maxAdFormat) {
        if (((Boolean) this.f8101a.a(x4.M4)).booleanValue()) {
            u3 u3VarY = this.f8101a.Y();
            s3 s3Var = s3.f8921e;
            Map mapA = u3VarY.a(s3Var, t3.a(str));
            s3.a aVar = s3.a.SESSION;
            int iA = a(mapA, aVar);
            s3.a aVar2 = s3.a.INSTALL;
            int iA2 = a(mapA, aVar2);
            Map mapA2 = this.f8101a.Y().a(s3Var, t3.a(maxAdFormat));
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
        synchronized (this.f8105e) {
            try {
                if (this.f8104d.containsKey(y2Var.getAdUnitId())) {
                    com.applovin.impl.sdk.o.h("AppLovinSdk", "Ad in cache already: " + y2Var.getAdUnitId());
                }
                this.f8104d.put(y2Var.getAdUnitId(), y2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private c a(String str, String str2) {
        c cVar;
        synchronized (this.f8103c) {
            try {
                String strB = b(str, str2);
                cVar = (c) this.f8102b.get(strB);
                if (cVar == null) {
                    cVar = new c(str2, null);
                    this.f8102b.put(strB, cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        synchronized (this.f8107g) {
            try {
                this.f8101a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f8101a.O().a("MediationAdLoadManager", "Clearing ad load failures count for ad unit ID: " + str);
                }
                this.f8106f.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean a(MaxAd maxAd) {
        return ((!this.f8101a.c(r3.f8840d8).contains(maxAd.getAdUnitId()) && !this.f8101a.a(r3.f8839c8, maxAd.getFormat())) || this.f8101a.s0().c() || this.f8101a.s0().d()) ? false : true;
    }
}
