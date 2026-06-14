package io.odeeo.internal.c;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a<E> extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f70418b;

    public a(E e10) {
        super(null);
        this.f70418b = e10;
    }

    @Override // io.odeeo.internal.c.c
    @Nullable
    public Void component1() {
        return null;
    }

    @Override // io.odeeo.internal.c.c
    public E component2() {
        return this.f70418b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(a.class), Reflection.getOrCreateKotlinClass(obj.getClass())) && Intrinsics.areEqual(this.f70418b, ((a) obj).f70418b);
    }

    public final E getError() {
        return this.f70418b;
    }

    public int hashCode() {
        E e10 = this.f70418b;
        if (e10 != null) {
            return e10.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return "Err(" + this.f70418b + ')';
    }
}
