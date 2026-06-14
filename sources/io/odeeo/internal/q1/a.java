package io.odeeo.internal.q1;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f74023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f74024b;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ a copy$default(a aVar, b bVar, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = aVar.f74023a;
        }
        if ((i10 & 2) != 0) {
            cVar = aVar.f74024b;
        }
        return aVar.copy(bVar, cVar);
    }

    @NotNull
    public final b component1() {
        return this.f74023a;
    }

    @NotNull
    public final c component2() {
        return this.f74024b;
    }

    @NotNull
    public final a copy(@NotNull b networkState, @NotNull c viewState) {
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        return new a(networkState, viewState);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f74023a == aVar.f74023a && this.f74024b == aVar.f74024b;
    }

    @NotNull
    public final b getNetworkState() {
        return this.f74023a;
    }

    @NotNull
    public final c getViewState() {
        return this.f74024b;
    }

    public int hashCode() {
        return (this.f74023a.hashCode() * 31) + this.f74024b.hashCode();
    }

    @NotNull
    public String toString() {
        return "DisplayBannerAdUnitState(networkState=" + this.f74023a + ", viewState=" + this.f74024b + ')';
    }

    public a(@NotNull b networkState, @NotNull c viewState) {
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        this.f74023a = networkState;
        this.f74024b = viewState;
    }

    public /* synthetic */ a(b bVar, c cVar, int i10, l lVar) {
        this((i10 & 1) != 0 ? b.IDLE : bVar, (i10 & 2) != 0 ? c.NOT_CREATED : cVar);
    }
}
