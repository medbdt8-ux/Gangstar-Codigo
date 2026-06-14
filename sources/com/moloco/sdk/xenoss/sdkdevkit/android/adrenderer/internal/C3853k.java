package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class C3853k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f50078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f50079b;

    public C3853k(@Nullable Integer num, @NotNull List<String> gradient) {
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        this.f50078a = num;
        this.f50079b = gradient;
    }

    @Nullable
    public final Integer a() {
        return this.f50078a;
    }

    @NotNull
    public final List<String> b() {
        return this.f50079b;
    }

    @Nullable
    public final Integer c() {
        return this.f50078a;
    }

    @NotNull
    public final List<String> d() {
        return this.f50079b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3853k)) {
            return false;
        }
        C3853k c3853k = (C3853k) obj;
        return Intrinsics.areEqual(this.f50078a, c3853k.f50078a) && Intrinsics.areEqual(this.f50079b, c3853k.f50079b);
    }

    public int hashCode() {
        Integer num = this.f50078a;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.f50079b.hashCode();
    }

    @NotNull
    public String toString() {
        return "DECBorder(borderWidth=" + this.f50078a + ", gradient=" + this.f50079b + ')';
    }

    @NotNull
    public final C3853k a(@Nullable Integer num, @NotNull List<String> gradient) {
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        return new C3853k(num, gradient);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C3853k a(C3853k c3853k, Integer num, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = c3853k.f50078a;
        }
        if ((i10 & 2) != 0) {
            list = c3853k.f50079b;
        }
        return c3853k.a(num, list);
    }

    public /* synthetic */ C3853k(Integer num, List list, int i10, kotlin.jvm.internal.l lVar) {
        this(num, (i10 & 2) != 0 ? kotlin.collections.b0.emptyList() : list);
    }
}
