package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3730u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f39563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<NetworkSettings> f39564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final C3603ma f39565c;

    /* JADX WARN: Multi-variable type inference failed */
    public C3730u0(@Nullable String str, @NotNull List<? extends NetworkSettings> providerList, @NotNull C3603ma publisherDataHolder) {
        Intrinsics.checkNotNullParameter(providerList, "providerList");
        Intrinsics.checkNotNullParameter(publisherDataHolder, "publisherDataHolder");
        this.f39563a = str;
        this.f39564b = providerList;
        this.f39565c = publisherDataHolder;
    }

    @Nullable
    public final String a() {
        return this.f39563a;
    }

    @NotNull
    public final List<NetworkSettings> b() {
        return this.f39564b;
    }

    @NotNull
    public final C3603ma c() {
        return this.f39565c;
    }

    @NotNull
    public final List<NetworkSettings> d() {
        return this.f39564b;
    }

    @NotNull
    public final C3603ma e() {
        return this.f39565c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3730u0)) {
            return false;
        }
        C3730u0 c3730u0 = (C3730u0) obj;
        return Intrinsics.areEqual(this.f39563a, c3730u0.f39563a) && Intrinsics.areEqual(this.f39564b, c3730u0.f39564b) && Intrinsics.areEqual(this.f39565c, c3730u0.f39565c);
    }

    @Nullable
    public final String f() {
        return this.f39563a;
    }

    public int hashCode() {
        String str = this.f39563a;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.f39564b.hashCode()) * 31) + this.f39565c.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdUnitCommonData(userId=" + this.f39563a + ", providerList=" + this.f39564b + ", publisherDataHolder=" + this.f39565c + ")";
    }

    @NotNull
    public final C3730u0 a(@Nullable String str, @NotNull List<? extends NetworkSettings> providerList, @NotNull C3603ma publisherDataHolder) {
        Intrinsics.checkNotNullParameter(providerList, "providerList");
        Intrinsics.checkNotNullParameter(publisherDataHolder, "publisherDataHolder");
        return new C3730u0(str, providerList, publisherDataHolder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C3730u0 a(C3730u0 c3730u0, String str, List list, C3603ma c3603ma, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c3730u0.f39563a;
        }
        if ((i10 & 2) != 0) {
            list = c3730u0.f39564b;
        }
        if ((i10 & 4) != 0) {
            c3603ma = c3730u0.f39565c;
        }
        return c3730u0.a(str, list, c3603ma);
    }
}
