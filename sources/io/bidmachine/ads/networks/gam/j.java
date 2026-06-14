package io.bidmachine.ads.networks.gam;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsFormat;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.core.Logger;
import io.bidmachine.utils.BMError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes9.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea.b f55557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f55558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r6.b f55559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f55560d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f55562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f55563g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f55561e = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f55564h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List f55565i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Map f55566j = new WeakHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f55567k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f55568l = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f55569d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f55570e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ScheduledExecutorService f55571a = Executors.newScheduledThreadPool(f55570e);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f55572b = new EnumMap(AdsFormat.class);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f55573c = new Object();

        static {
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            f55569d = iAvailableProcessors;
            f55570e = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(c cVar, AdsFormat adsFormat) {
            cVar.run();
            e(adsFormat, cVar.f55574a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(final AdsFormat adsFormat, final c cVar) {
            try {
                synchronized (this.f55573c) {
                    try {
                        Map map = (Map) this.f55572b.get(adsFormat);
                        if (map == null || map.isEmpty()) {
                            Future<?> futureSubmit = this.f55571a.submit(new Runnable() { // from class: io.bidmachine.ads.networks.gam.k
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f55579a.c(cVar, adsFormat);
                                }
                            });
                            if (map == null) {
                                map = new HashMap();
                                this.f55572b.put(adsFormat, map);
                            }
                            map.put(cVar.f55574a, futureSubmit);
                        }
                    } finally {
                    }
                }
            } catch (Throwable unused) {
            }
        }

        private void e(AdsFormat adsFormat, String str) {
            synchronized (this.f55573c) {
                try {
                    Map map = (Map) this.f55572b.get(adsFormat);
                    if (map != null) {
                        map.remove(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f55574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j f55575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final r f55576c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f55577e;

        private static class a implements m0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CountDownLatch f55578a;

            @Override // io.bidmachine.ads.networks.gam.m0
            public void onAdLoadFailed(@NonNull InternalGAMAd internalGAMAd, @NonNull BMError bMError) {
                this.f55578a.countDown();
            }

            @Override // io.bidmachine.ads.networks.gam.m0
            public void onAdLoaded(@NonNull InternalGAMAd internalGAMAd) {
                this.f55578a.countDown();
            }

            private a(CountDownLatch countDownLatch) {
                this.f55578a = countDownLatch;
            }
        }

        private boolean b(InternalGAMAd internalGAMAd) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            try {
                internalGAMAd.t(this.f55575b.f55558b, new a(countDownLatch));
                countDownLatch.await();
            } catch (Throwable unused) {
                countDownLatch.countDown();
            }
            if (internalGAMAd.k()) {
                this.f55575b.A(internalGAMAd);
                return true;
            }
            this.f55575b.i(internalGAMAd);
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Iterator it = new ArrayList(this.f55576c.getGAMUnitDataList()).iterator();
                while (it.hasNext()) {
                    InternalGAMAd internalGAMAdCreateAd = this.f55575b.f55559c.createAd(this.f55575b, this.f55576c.getAdsFormat(), (s) it.next());
                    if (internalGAMAdCreateAd != null) {
                        if (b(internalGAMAdCreateAd)) {
                            return;
                        } else {
                            Thread.sleep(this.f55577e);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }

        private c(j jVar, r rVar, int i10) {
            this.f55574a = UUID.randomUUID().toString();
            this.f55575b = jVar;
            this.f55576c = rVar;
            this.f55577e = i10;
        }
    }

    j(Context context, r6.b bVar, String str, Map map, String str2, long j10) {
        this.f55557a = new ea.b(str + "Loader");
        this.f55558b = context;
        this.f55559c = bVar;
        this.f55560d = str;
        this.f55562f = str2;
        this.f55563g = j10;
        for (AdsFormat adsFormat : AdsFormat.values()) {
            r rVar = (r) map.get(adsFormat);
            if (rVar != null && !rVar.getGAMUnitDataList().isEmpty()) {
                z(rVar.getGAMUnitDataList());
                this.f55561e.put(rVar.getAdsFormat(), rVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(InternalGAMAd internalGAMAd) {
        try {
            internalGAMAd.destroy();
        } catch (Throwable unused) {
        }
        w(internalGAMAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String m(InternalGAMAd internalGAMAd) {
        return String.format("removeFromCaches (%s)", internalGAMAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String n(NetworkAdUnit networkAdUnit, InternalGAMAd internalGAMAd) {
        return String.format("reserveGAMAd (networkAdUnitId - %s, %s)", networkAdUnit.getId(), internalGAMAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int o(s sVar, s sVar2) {
        return -Float.compare(sVar.getScore(), sVar2.getScore());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int p(InternalGAMAd internalGAMAd, InternalGAMAd internalGAMAd2) {
        return -Float.compare(internalGAMAd.getScope(), internalGAMAd2.getScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String q(NetworkAdUnit networkAdUnit) {
        return String.format("unReserveGAMAd (networkAdUnitId - %s)", networkAdUnit.getId());
    }

    private int t(r rVar) {
        int i10;
        synchronized (this.f55567k) {
            try {
                Iterator it = this.f55565i.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((InternalGAMAd) it.next()).getAdsFormat() == rVar.getAdsFormat()) {
                        i10++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i10;
    }

    private void w(final InternalGAMAd internalGAMAd) {
        synchronized (this.f55567k) {
            try {
                if (this.f55565i.remove(internalGAMAd)) {
                    Logger.d(this.f55557a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.h
                        @Override // ga.b
                        public final Object get() {
                            return j.m(internalGAMAd);
                        }
                    });
                }
                C(internalGAMAd);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void z(List list) {
        Collections.sort(list, new Comparator() { // from class: io.bidmachine.ads.networks.gam.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return j.o((s) obj, (s) obj2);
            }
        });
    }

    void A(InternalGAMAd internalGAMAd) {
        synchronized (this.f55567k) {
            try {
                if (this.f55565i.contains(internalGAMAd)) {
                    return;
                }
                this.f55565i.add(internalGAMAd);
                Collections.sort(this.f55565i, new Comparator() { // from class: io.bidmachine.ads.networks.gam.e
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return j.p((InternalGAMAd) obj, (InternalGAMAd) obj2);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void B(final NetworkAdUnit networkAdUnit) {
        synchronized (this.f55568l) {
            Logger.d(this.f55557a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.f
                @Override // ga.b
                public final Object get() {
                    return j.q(networkAdUnit);
                }
            });
            this.f55566j.remove(networkAdUnit);
        }
    }

    void C(InternalGAMAd internalGAMAd) {
        synchronized (this.f55568l) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : this.f55566j.entrySet()) {
                    if (((InternalGAMAd) entry.getValue()).equals(internalGAMAd)) {
                        arrayList.add((NetworkAdUnit) entry.getKey());
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    B((NetworkAdUnit) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long getExpirationTimeMs() {
        return this.f55563g;
    }

    @NonNull
    public String getNetworkName() {
        return this.f55560d;
    }

    @Nullable
    public String getRequestAgent() {
        return this.f55562f;
    }

    @NonNull
    public r6.b getVersionWrapper() {
        return this.f55559c;
    }

    InternalGAMAd j(String str) {
        synchronized (this.f55567k) {
            try {
                for (InternalGAMAd internalGAMAd : this.f55565i) {
                    if (internalGAMAd.getAdUnitId().equals(str) && !l(internalGAMAd)) {
                        return internalGAMAd;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    InternalGAMAd k(NetworkAdUnit networkAdUnit) {
        InternalGAMAd internalGAMAd;
        synchronized (this.f55568l) {
            internalGAMAd = (InternalGAMAd) this.f55566j.get(networkAdUnit);
        }
        return internalGAMAd;
    }

    boolean l(InternalGAMAd internalGAMAd) {
        boolean zContainsValue;
        synchronized (this.f55568l) {
            zContainsValue = this.f55566j.containsValue(internalGAMAd);
        }
        return zContainsValue;
    }

    void r() {
        for (AdsFormat adsFormat : AdsFormat.values()) {
            s(adsFormat);
        }
    }

    boolean s(AdsFormat adsFormat) {
        r rVar = (r) this.f55561e.get(adsFormat);
        if (rVar == null || t(rVar) >= rVar.getCacheSize()) {
            return false;
        }
        this.f55564h.d(adsFormat, new c(rVar, 500));
        return true;
    }

    void u(InternalGAMAd internalGAMAd, boolean z10) {
        if (!z10) {
            C(internalGAMAd);
        } else {
            internalGAMAd.u();
            w(internalGAMAd);
        }
    }

    void v(InternalGAMAd internalGAMAd) {
        w(internalGAMAd);
    }

    void x(final NetworkAdUnit networkAdUnit, final InternalGAMAd internalGAMAd) {
        synchronized (this.f55568l) {
            Logger.d(this.f55557a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.i
                @Override // ga.b
                public final Object get() {
                    return j.n(networkAdUnit, internalGAMAd);
                }
            });
            this.f55566j.put(networkAdUnit, internalGAMAd);
        }
    }

    s y(NetworkAdUnit networkAdUnit, String str) {
        synchronized (this.f55567k) {
            try {
                InternalGAMAd internalGAMAdJ = j(str);
                if (internalGAMAdJ == null) {
                    return null;
                }
                x(networkAdUnit, internalGAMAdJ);
                return internalGAMAdJ.getGamUnitData();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
