package io.odeeo.internal.c;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b<V> extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f70419b;

    public b(V v10) {
        super(null);
        this.f70419b = v10;
    }

    @Override // io.odeeo.internal.c.c
    public V component1() {
        return this.f70419b;
    }

    @Override // io.odeeo.internal.c.c
    @Nullable
    public Void component2() {
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(b.class), Reflection.getOrCreateKotlinClass(obj.getClass())) && Intrinsics.areEqual(this.f70419b, ((b) obj).f70419b);
    }

    public final V getValue() {
        return this.f70419b;
    }

    public int hashCode() {
        V v10 = this.f70419b;
        if (v10 != null) {
            return v10.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return "Ok(" + this.f70419b + ')';
    }
}
