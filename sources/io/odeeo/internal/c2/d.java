package io.odeeo.internal.c2;

import io.odeeo.sdk.AdUnitBase;
import io.odeeo.sdk.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f70787a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Set<AdUnitBase.EventType> f70788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Set<String> f70789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Set<Integer> f70790d;

    static {
        Set<AdUnitBase.EventType> of = s0.setOf((Object[]) new AdUnitBase.EventType[]{AdUnitBase.EventType.INTERNAL_AUDIBLE_IMPRESSION, AdUnitBase.EventType.INTERNAL_VOLUME_CHANGE, AdUnitBase.EventType.INTERNAL_CURRENT_VOLUME_LEVEL});
        f70788b = of;
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(of, 10));
        Iterator<T> it = of.iterator();
        while (it.hasNext()) {
            arrayList.add(((AdUnitBase.EventType) it.next()).getValue());
        }
        f70789c = b0.toSet(arrayList);
        f70790d = s0.setOf((Object[]) new Integer[]{Integer.valueOf(p.f76823t.getCode()), Integer.valueOf(p.f76814k.getCode()), Integer.valueOf(p.f76824u.getCode())});
    }

    @Nullable
    public final Boolean map(@NotNull p event, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!z11 && f70788b.contains(event.getEventType())) {
            return Boolean.valueOf(z10);
        }
        return null;
    }

    @Nullable
    public final Boolean map(@NotNull String event, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!z11 && f70789c.contains(event)) {
            return Boolean.valueOf(z10);
        }
        return null;
    }

    @Nullable
    public final Boolean map(int i10, boolean z10, boolean z11) {
        if (!z11 && f70790d.contains(Integer.valueOf(i10))) {
            return Boolean.valueOf(z10);
        }
        return null;
    }
}
