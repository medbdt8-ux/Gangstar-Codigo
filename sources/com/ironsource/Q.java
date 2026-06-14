package com.ironsource;

import com.ironsource.O;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Q implements O, O.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final ReadWriteLock f35616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Map<String, N> f35617b;

    /* JADX WARN: Multi-variable type inference failed */
    public Q() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.ironsource.O
    @Nullable
    public N a(@NotNull String adId) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        this.f35616a.readLock().lock();
        try {
            return this.f35617b.get(adId);
        } finally {
            this.f35616a.readLock().unlock();
        }
    }

    public Q(@NotNull ReadWriteLock readWriteLock) {
        Intrinsics.checkNotNullParameter(readWriteLock, "readWriteLock");
        this.f35616a = readWriteLock;
        this.f35617b = new LinkedHashMap();
    }

    @Override // com.ironsource.O
    @NotNull
    public List<N> a() {
        this.f35616a.readLock().lock();
        List<N> list = kotlin.collections.b0.toList(this.f35617b.values());
        this.f35616a.readLock().unlock();
        return list;
    }

    public /* synthetic */ Q(ReadWriteLock readWriteLock, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? new ReentrantReadWriteLock() : readWriteLock);
    }

    @Override // com.ironsource.O.a
    public void a(@NotNull N adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f35616a.writeLock().lock();
        try {
            if (this.f35617b.get(adInfo.c()) == null) {
                this.f35617b.put(adInfo.c(), adInfo);
            }
        } finally {
            this.f35616a.writeLock().unlock();
        }
    }

    @Override // com.ironsource.O.a
    public void a(@NotNull JSONObject json, @NotNull EnumC3593m0 adStatus, @NotNull String adId) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(adStatus, "adStatus");
        Intrinsics.checkNotNullParameter(adId, "adId");
        this.f35616a.writeLock().lock();
        try {
            N n10 = this.f35617b.get(adId);
            if (n10 == null) {
                this.f35616a.writeLock().unlock();
                return;
            }
            String bundleId = json.optString("bundleId");
            Intrinsics.checkNotNullExpressionValue(bundleId, "bundleId");
            if (bundleId.length() > 0) {
                n10.a(bundleId);
            }
            String dynamicDemandSourceId = json.optString("dynamicDemandSource");
            Intrinsics.checkNotNullExpressionValue(dynamicDemandSourceId, "dynamicDemandSourceId");
            if (dynamicDemandSourceId.length() > 0) {
                n10.a(T7.f35811b.a(dynamicDemandSourceId));
            }
            n10.a(adStatus);
            this.f35616a.writeLock().unlock();
        } catch (Throwable th) {
            this.f35616a.writeLock().unlock();
            throw th;
        }
    }

    @Override // com.ironsource.O.a
    public void a(@NotNull EnumC3593m0 adStatus, @NotNull String adId) {
        Intrinsics.checkNotNullParameter(adStatus, "adStatus");
        Intrinsics.checkNotNullParameter(adId, "adId");
        this.f35616a.writeLock().lock();
        try {
            N n10 = this.f35617b.get(adId);
            if (n10 == null) {
                return;
            }
            n10.a(adStatus);
            n10.a(System.currentTimeMillis() / 1000.0d);
        } finally {
            this.f35616a.writeLock().unlock();
        }
    }
}
