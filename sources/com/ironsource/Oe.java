package com.ironsource;

import com.ironsource.N8;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.sdk.controller.FeaturesManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Oe implements N8, N8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private Map<String, C3763w> f35534a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3588lc f35535b = new C3588lc();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final ReadWriteLock f35536c = new ReentrantReadWriteLock();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35537a;

        static {
            int[] iArr = new int[Ne.values().length];
            try {
                iArr[Ne.CurrentlyLoadedAdsAndFullHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ne.CurrentlyLoadedAds.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ne.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f35537a = iArr;
        }
    }

    private final void b() {
        Me configuration = FeaturesManager.getInstance().getSessionHistoryConfig();
        C3588lc c3588lc = this.f35535b;
        Intrinsics.checkNotNullExpressionValue(configuration, "configuration");
        c3588lc.a(a(configuration));
        this.f35535b.a(a());
    }

    @Override // com.ironsource.N8.a
    public void a(@NotNull Pe historyRecord) {
        Intrinsics.checkNotNullParameter(historyRecord, "historyRecord");
        this.f35536c.writeLock().lock();
        try {
            N nA = historyRecord.a();
            String strValueOf = String.valueOf(nA != null ? nA.b() : null);
            Map<String, C3763w> map = this.f35534a;
            C3763w c3763w = map.get(strValueOf);
            if (c3763w == null) {
                c3763w = new C3763w();
                map.put(strValueOf, c3763w);
            }
            c3763w.a(historyRecord.a(new Ve()));
            this.f35536c.writeLock().unlock();
            b();
        } catch (Throwable th) {
            this.f35536c.writeLock().unlock();
            throw th;
        }
    }

    @Override // com.ironsource.N8
    @NotNull
    public JSONObject a(@NotNull Ye mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.f35536c.readLock().lock();
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, C3763w> entry : this.f35534a.entrySet()) {
                String key = entry.getKey();
                JSONObject jSONObjectA = entry.getValue().a(mode);
                if (jSONObjectA.length() > 0) {
                    jSONObject.put(key, jSONObjectA);
                }
            }
            return jSONObject;
        } finally {
            this.f35536c.readLock().unlock();
        }
    }

    @Override // com.ironsource.N8
    public int a(@NotNull IronSource.a adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        this.f35536c.readLock().lock();
        try {
            C3763w c3763w = this.f35534a.get(adFormat.toString());
            return c3763w != null ? c3763w.a() : 0;
        } finally {
            this.f35536c.readLock().unlock();
        }
    }

    @Override // com.ironsource.N8
    @NotNull
    public List<String> a() {
        this.f35536c.readLock().lock();
        try {
            Map<String, C3763w> map = this.f35534a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, C3763w> entry : map.entrySet()) {
                if (entry.getValue().b()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            List<String> list = kotlin.collections.b0.toList(linkedHashMap.keySet());
            this.f35536c.readLock().unlock();
            return list;
        } catch (Throwable th) {
            this.f35536c.readLock().unlock();
            throw th;
        }
    }

    @Override // com.ironsource.N8
    @NotNull
    public Map<String, JSONObject> a(@NotNull Me configuration) {
        Map<String, JSONObject> mapMutableMapOf;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f35536c.readLock().lock();
        try {
            int i10 = a.f35537a[configuration.a().ordinal()];
            if (i10 == 1) {
                mapMutableMapOf = kotlin.collections.o0.mutableMapOf(TuplesKt.to(N6.f35456z1, a(Ye.FullHistory)), TuplesKt.to(N6.A1, a(Ye.CurrentlyLoadedAds)));
            } else if (i10 == 2) {
                mapMutableMapOf = kotlin.collections.o0.mutableMapOf(TuplesKt.to(N6.A1, a(Ye.CurrentlyLoadedAds)));
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                mapMutableMapOf = kotlin.collections.o0.emptyMap();
            }
            this.f35536c.readLock().unlock();
            return mapMutableMapOf;
        } catch (Throwable th) {
            this.f35536c.readLock().unlock();
            throw th;
        }
    }
}
