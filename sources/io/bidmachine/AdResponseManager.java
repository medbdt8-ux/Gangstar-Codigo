package io.bidmachine;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.core.Logger;
import io.bidmachine.protobuf.AdCachePlacementControl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
class AdResponseManager implements io.bidmachine.cache.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile AdResponseManager f55365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f55366d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f55367a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f55368b = new ArrayList();

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        public int compare(t tVar, t tVar2) {
            return -Double.compare(tVar.getPrice(), tVar2.getPrice());
        }
    }

    AdResponseManager() {
    }

    private AdCachePlacementControl e(AdRequestParameters adRequestParameters) {
        return (AdCachePlacementControl) f55366d.get(adRequestParameters.getAdsType().getName());
    }

    @NonNull
    public static AdResponseManager get() {
        AdResponseManager adResponseManager = f55365c;
        if (adResponseManager == null) {
            synchronized (AdResponseManager.class) {
                try {
                    adResponseManager = f55365c;
                    if (adResponseManager == null) {
                        adResponseManager = new AdResponseManager();
                        f55365c = adResponseManager;
                    }
                } finally {
                }
            }
        }
        return adResponseManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String h(t tVar) {
        return String.format("receive - %s", tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String i(t tVar) {
        return String.format("remove - %s", tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String j(t tVar) {
        return String.format("store - %s", tVar);
    }

    static void n(Map map) {
        Map map2 = f55366d;
        map2.clear();
        if (map != null) {
            map2.putAll(map);
        }
    }

    boolean d(t tVar) {
        boolean zContains;
        synchronized (this.f55367a) {
            zContains = this.f55368b.contains(tVar);
        }
        return zContains;
    }

    int f(AdRequestParameters adRequestParameters) {
        AdCachePlacementControl adCachePlacementControlE = e(adRequestParameters);
        int maxRetainCount = adCachePlacementControlE != null ? adCachePlacementControlE.getMaxRetainCount() : 0;
        if (maxRetainCount > 0) {
            return maxRetainCount;
        }
        return 2;
    }

    int g(AdRequestParameters adRequestParameters) {
        AdCachePlacementControl adCachePlacementControlE = e(adRequestParameters);
        int maxCacheSize = adCachePlacementControlE != null ? adCachePlacementControlE.getMaxCacheSize() : 0;
        if (maxCacheSize > 0) {
            return maxCacheSize;
        }
        return 8;
    }

    @Override // io.bidmachine.cache.a
    @NonNull
    @VisibleForTesting
    public final List<Pair<Double, String>> getCacheParams(@NonNull AdRequestParameters adRequestParameters) {
        ArrayList arrayList;
        synchronized (this.f55367a) {
            try {
                arrayList = new ArrayList();
                for (t tVar : this.f55368b) {
                    if (adRequestParameters.isParametersMatched(tVar.getAdRequestParameters())) {
                        arrayList.add(new Pair(Double.valueOf(tVar.getPrice()), tVar.f64749o));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    List k(AdRequestParameters adRequestParameters) {
        synchronized (this.f55367a) {
            try {
                ArrayList arrayList = new ArrayList();
                for (t tVar : this.f55368b) {
                    if (tVar.getStatus() == AdResponseStatus.Idle && adRequestParameters.isParametersMatched(tVar.getAdRequestParameters())) {
                        arrayList.add(tVar);
                    }
                }
                if (arrayList.isEmpty()) {
                    return arrayList;
                }
                Collections.sort(arrayList, new a());
                return arrayList.subList(0, Math.min(f(adRequestParameters), arrayList.size()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    t l(AdRequestParameters adRequestParameters) {
        synchronized (this.f55367a) {
            try {
                int iF = f(adRequestParameters);
                int i10 = 0;
                final t tVar = null;
                t tVar2 = null;
                for (t tVar3 : this.f55368b) {
                    if (!tVar3.wasShown() && adRequestParameters.isParametersMatched(tVar3.getAdRequestParameters())) {
                        AdResponseStatus status = tVar3.getStatus();
                        AdResponseStatus adResponseStatus = AdResponseStatus.Idle;
                        if (status == adResponseStatus) {
                            if (tVar == null || tVar3.getPrice() > tVar.getPrice()) {
                                tVar = tVar3;
                            }
                        } else if (tVar3.getStatus() == AdResponseStatus.Busy) {
                            i10++;
                            if (tVar2 == null) {
                                tVar2 = tVar3;
                            }
                            if (i10 >= iF) {
                                tVar2.s(null);
                                tVar2.k();
                                tVar2.setStatus(adResponseStatus);
                                if (tVar == null || tVar2.getPrice() >= tVar.getPrice()) {
                                    tVar = tVar2;
                                }
                            }
                        }
                    }
                }
                if (tVar == null || !adRequestParameters.isPricePassedByPriceFloor(tVar.getPrice())) {
                    return null;
                }
                tVar.setCached(true);
                tVar.setStatus(AdResponseStatus.Busy);
                Logger.d("AdResponseManager", new ga.b() { // from class: io.bidmachine.s0
                    @Override // ga.b
                    public final Object get() {
                        return AdResponseManager.h(tVar);
                    }
                });
                this.f55368b.remove(tVar);
                this.f55368b.add(tVar);
                return tVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void m(final t tVar) {
        Logger.d("AdResponseManager", new ga.b() { // from class: io.bidmachine.u0
            @Override // ga.b
            public final Object get() {
                return AdResponseManager.i(tVar);
            }
        });
        tVar.setCached(false);
        synchronized (this.f55367a) {
            this.f55368b.remove(tVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void o(final io.bidmachine.t r13) {
        /*
            r12 = this;
            boolean r0 = r13.canCache()
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.String r0 = "AdResponseManager"
            io.bidmachine.t0 r1 = new io.bidmachine.t0
            r1.<init>()
            io.bidmachine.core.Logger.d(r0, r1)
            java.lang.Object r0 = r12.f55367a
            monitor-enter(r0)
            io.bidmachine.AdRequestParameters r1 = r13.getAdRequestParameters()     // Catch: java.lang.Throwable -> L53
            java.util.List r2 = r12.f55368b     // Catch: java.lang.Throwable -> L53
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L53
            r3 = 0
            r4 = 0
            r5 = r4
            r6 = r5
            r4 = r3
        L23:
            boolean r7 = r2.hasNext()     // Catch: java.lang.Throwable -> L53
            if (r7 == 0) goto L65
            java.lang.Object r7 = r2.next()     // Catch: java.lang.Throwable -> L53
            io.bidmachine.t r7 = (io.bidmachine.t) r7     // Catch: java.lang.Throwable -> L53
            io.bidmachine.AdRequestParameters r8 = r7.getAdRequestParameters()     // Catch: java.lang.Throwable -> L53
            boolean r8 = r1.isParametersMatched(r8)     // Catch: java.lang.Throwable -> L53
            if (r8 != 0) goto L3a
            goto L23
        L3a:
            int r6 = r6 + 1
            io.bidmachine.AdResponseStatus r8 = r7.getStatus()     // Catch: java.lang.Throwable -> L53
            io.bidmachine.AdResponseStatus r9 = io.bidmachine.AdResponseStatus.Idle     // Catch: java.lang.Throwable -> L53
            if (r8 != r9) goto L57
            if (r4 == 0) goto L55
            double r8 = r4.getPrice()     // Catch: java.lang.Throwable -> L53
            double r10 = r7.getPrice()     // Catch: java.lang.Throwable -> L53
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 <= 0) goto L23
            goto L55
        L53:
            r13 = move-exception
            goto Lb1
        L55:
            r4 = r7
            goto L23
        L57:
            io.bidmachine.AdResponseStatus r8 = r7.getStatus()     // Catch: java.lang.Throwable -> L53
            io.bidmachine.AdResponseStatus r9 = io.bidmachine.AdResponseStatus.Busy     // Catch: java.lang.Throwable -> L53
            if (r8 != r9) goto L23
            int r5 = r5 + 1
            if (r3 != 0) goto L23
            r3 = r7
            goto L23
        L65:
            io.bidmachine.AdResponseStatus r2 = r13.getStatus()     // Catch: java.lang.Throwable -> L53
            io.bidmachine.AdResponseStatus r7 = io.bidmachine.AdResponseStatus.Busy     // Catch: java.lang.Throwable -> L53
            if (r2 != r7) goto L89
            if (r3 == 0) goto L89
            int r2 = r12.f(r1)     // Catch: java.lang.Throwable -> L53
            if (r5 < r2) goto L89
            io.bidmachine.AdResponseStatus r2 = io.bidmachine.AdResponseStatus.Idle     // Catch: java.lang.Throwable -> L53
            r3.setStatus(r2)     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L8a
            double r7 = r4.getPrice()     // Catch: java.lang.Throwable -> L53
            double r9 = r3.getPrice()     // Catch: java.lang.Throwable -> L53
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 <= 0) goto L89
            goto L8a
        L89:
            r3 = r4
        L8a:
            int r1 = r12.g(r1)     // Catch: java.lang.Throwable -> L53
            if (r6 < r1) goto Laa
            if (r3 == 0) goto Laa
            double r1 = r13.getPrice()     // Catch: java.lang.Throwable -> L53
            double r4 = r3.getPrice()     // Catch: java.lang.Throwable -> L53
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 < 0) goto La8
            r1 = 1
            r3.D(r1)     // Catch: java.lang.Throwable -> L53
            java.util.List r1 = r12.f55368b     // Catch: java.lang.Throwable -> L53
            r1.remove(r3)     // Catch: java.lang.Throwable -> L53
            goto Laa
        La8:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L53
            return
        Laa:
            java.util.List r1 = r12.f55368b     // Catch: java.lang.Throwable -> L53
            r1.add(r13)     // Catch: java.lang.Throwable -> L53
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L53
            return
        Lb1:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L53
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.AdResponseManager.o(io.bidmachine.t):void");
    }
}
