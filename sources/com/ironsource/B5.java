package com.ironsource;

import com.ironsource.D0;
import com.ironsource.mediationsdk.IronSource;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class B5 implements C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final IronSource.a f34435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final D0 f34436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final List<C0> f34437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final X8 f34438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final C3792xb f34439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final Of f34440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final Q1 f34441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final M f34442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final Sf f34443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final Qc f34444j;

    public B5(@NotNull IronSource.a adFormat, @NotNull D0.b level, @NotNull List<? extends C0> eventsInterfaces, @Nullable AbstractC3682r3 abstractC3682r3) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(eventsInterfaces, "eventsInterfaces");
        this.f34435a = adFormat;
        D0 d02 = new D0(adFormat, level, this, abstractC3682r3);
        this.f34436b = d02;
        this.f34437c = kotlin.collections.b0.toMutableList((Collection) eventsInterfaces);
        X8 x82 = d02.f34525e;
        Intrinsics.checkNotNullExpressionValue(x82, "wrapper.init");
        this.f34438d = x82;
        C3792xb c3792xb = d02.f34526f;
        Intrinsics.checkNotNullExpressionValue(c3792xb, "wrapper.load");
        this.f34439e = c3792xb;
        Of of = d02.f34527g;
        Intrinsics.checkNotNullExpressionValue(of, "wrapper.token");
        this.f34440f = of;
        Q1 q12 = d02.f34528h;
        Intrinsics.checkNotNullExpressionValue(q12, "wrapper.auction");
        this.f34441g = q12;
        M m10 = d02.f34529i;
        Intrinsics.checkNotNullExpressionValue(m10, "wrapper.adInteraction");
        this.f34442h = m10;
        Sf sf = d02.f34530j;
        Intrinsics.checkNotNullExpressionValue(sf, "wrapper.troubleshoot");
        this.f34443i = sf;
        Qc qc2 = d02.f34531k;
        Intrinsics.checkNotNullExpressionValue(qc2, "wrapper.operational");
        this.f34444j = qc2;
    }

    @NotNull
    public final M a() {
        return this.f34442h;
    }

    @NotNull
    public final Q1 b() {
        return this.f34441g;
    }

    @NotNull
    public final List<C0> c() {
        return this.f34437c;
    }

    @NotNull
    public final X8 d() {
        return this.f34438d;
    }

    @NotNull
    public final C3792xb e() {
        return this.f34439e;
    }

    @NotNull
    public final Qc f() {
        return this.f34444j;
    }

    @NotNull
    public final Of g() {
        return this.f34440f;
    }

    @NotNull
    public final Sf h() {
        return this.f34443i;
    }

    @Override // com.ironsource.C0
    @NotNull
    public Map<String, Object> a(@NotNull A0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        HashMap map = new HashMap();
        Iterator<C0> it = this.f34437c.iterator();
        while (it.hasNext()) {
            Map<String, Object> mapA = it.next().a(event);
            Intrinsics.checkNotNullExpressionValue(mapA, "it.getEventsAdditionalDataMap(event)");
            map.putAll(mapA);
        }
        return map;
    }

    public final void a(@NotNull C0 eventInterface) {
        Intrinsics.checkNotNullParameter(eventInterface, "eventInterface");
        this.f34437c.add(eventInterface);
    }

    public final void a(boolean z10) {
        if (z10) {
            this.f34439e.a(true);
        } else {
            if (z10) {
                throw new NoWhenBranchMatchedException();
            }
            if (this.f34435a == IronSource.a.BANNER) {
                this.f34439e.a();
            } else {
                this.f34439e.a(false);
            }
        }
    }

    public /* synthetic */ B5(IronSource.a aVar, D0.b bVar, List list, AbstractC3682r3 abstractC3682r3, int i10, kotlin.jvm.internal.l lVar) {
        this(aVar, bVar, (i10 & 4) != 0 ? kotlin.collections.b0.emptyList() : list, (i10 & 8) != 0 ? null : abstractC3682r3);
    }
}
