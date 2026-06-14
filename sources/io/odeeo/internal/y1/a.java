package io.odeeo.internal.y1;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public ConcurrentHashMap<UUID, oc.a> f76383a = new ConcurrentHashMap<>();

    @NotNull
    public final ConcurrentHashMap<UUID, oc.a> a() {
        return this.f76383a;
    }

    @NotNull
    public final UUID registerNetworkCallback(@NotNull oc.a availabilityCallback) {
        Intrinsics.checkNotNullParameter(availabilityCallback, "availabilityCallback");
        startListenForSystemCallbacksIfInactive();
        UUID uuid = UUID.randomUUID();
        synchronized (this.f76383a) {
            ConcurrentHashMap<UUID, oc.a> concurrentHashMapA = a();
            Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
            concurrentHashMapA.put(uuid, availabilityCallback);
            m mVar = m.f77947a;
        }
        return uuid;
    }

    public abstract void startListenForSystemCallbacksIfInactive();

    public abstract void stopListenForSystemCallbacksIfInactive();
}
