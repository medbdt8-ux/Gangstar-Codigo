package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.yf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3813yf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f39910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f39911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f39912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final Boolean f39913d;

    public C3813yf(@Nullable String str, boolean z10, @Nullable Boolean bool, @Nullable String str2) {
        this.f39910a = str2;
        this.f39911b = str;
        this.f39912c = z10;
        this.f39913d = bool;
    }

    @Nullable
    public final String a() {
        return this.f39910a;
    }

    public final boolean b() {
        return Intrinsics.areEqual(this.f39913d, Boolean.TRUE);
    }

    public final boolean a(@NotNull NetworkSettings networkSettings, @NotNull IronSource.a adUnit) {
        Intrinsics.checkNotNullParameter(networkSettings, "networkSettings");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        String str = this.f39911b;
        if (str == null || str.length() == 0) {
            return true;
        }
        Bf bf = Bf.f34470a;
        return Intrinsics.areEqual(bf.a(networkSettings), this.f39911b) && bf.a(networkSettings, adUnit) == this.f39912c;
    }

    public /* synthetic */ C3813yf(String str, boolean z10, Boolean bool, String str2, int i10, kotlin.jvm.internal.l lVar) {
        this(str, z10, (i10 & 4) != 0 ? Boolean.FALSE : bool, (i10 & 8) != 0 ? null : str2);
    }
}
