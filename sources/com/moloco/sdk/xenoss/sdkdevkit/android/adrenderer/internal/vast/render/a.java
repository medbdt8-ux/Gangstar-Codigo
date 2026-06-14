package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3851i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f51781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f51782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f51783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f51784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3851i f51785e;

    public a(@NotNull f linear, @Nullable c cVar, @NotNull List<String> impressionTracking, @NotNull List<String> errorTracking, @Nullable C3851i c3851i) {
        Intrinsics.checkNotNullParameter(linear, "linear");
        Intrinsics.checkNotNullParameter(impressionTracking, "impressionTracking");
        Intrinsics.checkNotNullParameter(errorTracking, "errorTracking");
        this.f51781a = linear;
        this.f51782b = cVar;
        this.f51783c = impressionTracking;
        this.f51784d = errorTracking;
        this.f51785e = c3851i;
    }

    @NotNull
    public final f a() {
        return this.f51781a;
    }

    @Nullable
    public final c b() {
        return this.f51782b;
    }

    @NotNull
    public final List<String> c() {
        return this.f51783c;
    }

    @NotNull
    public final List<String> d() {
        return this.f51784d;
    }

    @Nullable
    public final C3851i e() {
        return this.f51785e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f51781a, aVar.f51781a) && Intrinsics.areEqual(this.f51782b, aVar.f51782b) && Intrinsics.areEqual(this.f51783c, aVar.f51783c) && Intrinsics.areEqual(this.f51784d, aVar.f51784d) && Intrinsics.areEqual(this.f51785e, aVar.f51785e);
    }

    @Nullable
    public final c f() {
        return this.f51782b;
    }

    @Nullable
    public final C3851i g() {
        return this.f51785e;
    }

    @NotNull
    public final List<String> h() {
        return this.f51784d;
    }

    public int hashCode() {
        int iHashCode = this.f51781a.hashCode() * 31;
        c cVar = this.f51782b;
        int iHashCode2 = (((((iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31) + this.f51783c.hashCode()) * 31) + this.f51784d.hashCode()) * 31;
        C3851i c3851i = this.f51785e;
        return iHashCode2 + (c3851i != null ? c3851i.hashCode() : 0);
    }

    @NotNull
    public final List<String> i() {
        return this.f51783c;
    }

    @NotNull
    public final f j() {
        return this.f51781a;
    }

    @NotNull
    public String toString() {
        return "Ad(linear=" + this.f51781a + ", companion=" + this.f51782b + ", impressionTracking=" + this.f51783c + ", errorTracking=" + this.f51784d + ", dec=" + this.f51785e + ')';
    }

    @NotNull
    public final a a(@NotNull f linear, @Nullable c cVar, @NotNull List<String> impressionTracking, @NotNull List<String> errorTracking, @Nullable C3851i c3851i) {
        Intrinsics.checkNotNullParameter(linear, "linear");
        Intrinsics.checkNotNullParameter(impressionTracking, "impressionTracking");
        Intrinsics.checkNotNullParameter(errorTracking, "errorTracking");
        return new a(linear, cVar, impressionTracking, errorTracking, c3851i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a a(a aVar, f fVar, c cVar, List list, List list2, C3851i c3851i, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fVar = aVar.f51781a;
        }
        if ((i10 & 2) != 0) {
            cVar = aVar.f51782b;
        }
        c cVar2 = cVar;
        if ((i10 & 4) != 0) {
            list = aVar.f51783c;
        }
        List list3 = list;
        if ((i10 & 8) != 0) {
            list2 = aVar.f51784d;
        }
        List list4 = list2;
        if ((i10 & 16) != 0) {
            c3851i = aVar.f51785e;
        }
        return aVar.a(fVar, cVar2, list3, list4, c3851i);
    }

    public /* synthetic */ a(f fVar, c cVar, List list, List list2, C3851i c3851i, int i10, kotlin.jvm.internal.l lVar) {
        this(fVar, cVar, list, list2, (i10 & 16) != 0 ? null : c3851i);
    }
}
