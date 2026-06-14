package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3590le {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f37602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f37603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final List<IronSource.a> f37604c;

    public C3590le(@NotNull String appKey, @Nullable String str, @NotNull List<IronSource.a> legacyAdFormats) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(legacyAdFormats, "legacyAdFormats");
        this.f37602a = appKey;
        this.f37603b = str;
        this.f37604c = legacyAdFormats;
    }

    @NotNull
    public final String a() {
        return this.f37602a;
    }

    @Nullable
    public final String b() {
        return this.f37603b;
    }

    @NotNull
    public final List<IronSource.a> c() {
        return this.f37604c;
    }

    @NotNull
    public final String d() {
        return this.f37602a;
    }

    @NotNull
    public final List<IronSource.a> e() {
        return this.f37604c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3590le)) {
            return false;
        }
        C3590le c3590le = (C3590le) obj;
        return Intrinsics.areEqual(this.f37602a, c3590le.f37602a) && Intrinsics.areEqual(this.f37603b, c3590le.f37603b) && Intrinsics.areEqual(this.f37604c, c3590le.f37604c);
    }

    @Nullable
    public final String f() {
        return this.f37603b;
    }

    public int hashCode() {
        int iHashCode = this.f37602a.hashCode() * 31;
        String str = this.f37603b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f37604c.hashCode();
    }

    @NotNull
    public String toString() {
        return "SdkInitRequest(appKey=" + this.f37602a + ", userId=" + this.f37603b + ", legacyAdFormats=" + this.f37604c + ")";
    }

    @NotNull
    public final C3590le a(@NotNull String appKey, @Nullable String str, @NotNull List<IronSource.a> legacyAdFormats) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(legacyAdFormats, "legacyAdFormats");
        return new C3590le(appKey, str, legacyAdFormats);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C3590le a(C3590le c3590le, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c3590le.f37602a;
        }
        if ((i10 & 2) != 0) {
            str2 = c3590le.f37603b;
        }
        if ((i10 & 4) != 0) {
            list = c3590le.f37604c;
        }
        return c3590le.a(str, str2, list);
    }

    public final void a(@NotNull List<? extends IronSource.a> adFormats) {
        Intrinsics.checkNotNullParameter(adFormats, "adFormats");
        this.f37604c.clear();
        this.f37604c.addAll(adFormats);
    }

    public /* synthetic */ C3590le(String str, String str2, List list, int i10, kotlin.jvm.internal.l lVar) {
        this(str, (i10 & 2) != 0 ? null : str2, list);
    }
}
