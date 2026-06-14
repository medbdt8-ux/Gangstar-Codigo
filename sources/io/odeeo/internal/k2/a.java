package io.odeeo.internal.k2;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f72861a;

    public a() {
        this(false, 1, null);
    }

    public final boolean getValue(@Nullable Object obj, @NotNull KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f72861a.get();
    }

    public final void setValue(@Nullable Object obj, @NotNull KProperty<?> property, boolean z10) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.f72861a.set(z10);
    }

    public a(boolean z10) {
        this.f72861a = new AtomicBoolean(z10);
    }

    public /* synthetic */ a(boolean z10, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
