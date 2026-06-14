package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private String f34941a;

    /* JADX WARN: Multi-variable type inference failed */
    public Ff() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Nullable
    public final String a() {
        return this.f34941a;
    }

    @Nullable
    public final String b() {
        return this.f34941a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Ff) && Intrinsics.areEqual(this.f34941a, ((Ff) obj).f34941a);
    }

    public int hashCode() {
        String str = this.f34941a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "TestSuiteSettings(controllerUrl=" + this.f34941a + ")";
    }

    public Ff(@Nullable String str) {
        this.f34941a = str;
    }

    @NotNull
    public final Ff a(@Nullable String str) {
        return new Ff(str);
    }

    public final void b(@Nullable String str) {
        this.f34941a = str;
    }

    public /* synthetic */ Ff(String str, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    public static /* synthetic */ Ff a(Ff ff, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ff.f34941a;
        }
        return ff.a(str);
    }
}
