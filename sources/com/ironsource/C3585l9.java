package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.l9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3585l9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f37593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f37595c;

    public C3585l9() {
        this(null, 0, null, 7, null);
    }

    @NotNull
    public final String a() {
        return this.f37593a;
    }

    public final int b() {
        return this.f37594b;
    }

    @Nullable
    public final String c() {
        return this.f37595c;
    }

    @Nullable
    public final String d() {
        return this.f37595c;
    }

    @NotNull
    public final String e() {
        return this.f37593a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3585l9)) {
            return false;
        }
        C3585l9 c3585l9 = (C3585l9) obj;
        return Intrinsics.areEqual(this.f37593a, c3585l9.f37593a) && this.f37594b == c3585l9.f37594b && Intrinsics.areEqual(this.f37595c, c3585l9.f37595c);
    }

    public final int f() {
        return this.f37594b;
    }

    public int hashCode() {
        int iHashCode = ((this.f37593a.hashCode() * 31) + Integer.hashCode(this.f37594b)) * 31;
        String str = this.f37595c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "InstanceInformation(instanceId=" + this.f37593a + ", instanceType=" + this.f37594b + ", dynamicDemandSourceId=" + this.f37595c + ")";
    }

    public C3585l9(@NotNull String instanceId, int i10, @Nullable String str) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.f37593a = instanceId;
        this.f37594b = i10;
        this.f37595c = str;
    }

    @NotNull
    public final C3585l9 a(@NotNull String instanceId, int i10, @Nullable String str) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return new C3585l9(instanceId, i10, str);
    }

    public static /* synthetic */ C3585l9 a(C3585l9 c3585l9, String str, int i10, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c3585l9.f37593a;
        }
        if ((i11 & 2) != 0) {
            i10 = c3585l9.f37594b;
        }
        if ((i11 & 4) != 0) {
            str2 = c3585l9.f37595c;
        }
        return c3585l9.a(str, i10, str2);
    }

    public /* synthetic */ C3585l9(String str, int i10, String str2, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? "" : str2);
    }
}
