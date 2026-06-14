package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Oc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f35532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f35533b;

    public Oc(@NotNull String url, @Nullable String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f35532a = url;
        this.f35533b = str;
    }

    @NotNull
    public final String a() {
        return this.f35532a;
    }

    @Nullable
    public final String b() {
        return this.f35533b;
    }

    @Nullable
    public final String c() {
        return this.f35533b;
    }

    @NotNull
    public final String d() {
        return this.f35532a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Oc)) {
            return false;
        }
        Oc oc2 = (Oc) obj;
        return Intrinsics.areEqual(this.f35532a, oc2.f35532a) && Intrinsics.areEqual(this.f35533b, oc2.f35533b);
    }

    public int hashCode() {
        int iHashCode = this.f35532a.hashCode() * 31;
        String str = this.f35533b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OpenUrl(url=" + this.f35532a + ", packageName=" + this.f35533b + ")";
    }

    public /* synthetic */ Oc(String str, String str2, int i10, kotlin.jvm.internal.l lVar) {
        this(str, (i10 & 2) != 0 ? "" : str2);
    }

    @NotNull
    public final Oc a(@NotNull String url, @Nullable String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new Oc(url, str);
    }

    public static /* synthetic */ Oc a(Oc oc2, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = oc2.f35532a;
        }
        if ((i10 & 2) != 0) {
            str2 = oc2.f35533b;
        }
        return oc2.a(str, str2);
    }
}
