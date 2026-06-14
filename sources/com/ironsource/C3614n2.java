package com.ironsource;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3614n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f38478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.ironsource.mediationsdk.d f38479b;

    public C3614n2(@NotNull String serverData) {
        Intrinsics.checkNotNullParameter(serverData, "serverData");
        this.f38478a = serverData;
        this.f38479b = com.ironsource.mediationsdk.d.b();
    }

    private final String c() {
        return this.f38478a;
    }

    @NotNull
    public final C3614n2 a(@NotNull String serverData) {
        Intrinsics.checkNotNullParameter(serverData, "serverData");
        return new C3614n2(serverData);
    }

    @NotNull
    public final Map<String, String> b() {
        Map<String, String> mapB = this.f38479b.b(this.f38478a);
        Intrinsics.checkNotNullExpressionValue(mapB, "auctionDataUtils.getAuct…verDataParams(serverData)");
        return mapB;
    }

    @NotNull
    public final String d() {
        String strC = this.f38479b.c(this.f38478a);
        Intrinsics.checkNotNullExpressionValue(strC, "auctionDataUtils.getDyna…romServerData(serverData)");
        return strC;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3614n2) && Intrinsics.areEqual(this.f38478a, ((C3614n2) obj).f38478a);
    }

    public int hashCode() {
        return this.f38478a.hashCode();
    }

    @NotNull
    public String toString() {
        return "AuctionServerData(serverData=" + this.f38478a + ")";
    }

    public static /* synthetic */ C3614n2 a(C3614n2 c3614n2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c3614n2.f38478a;
        }
        return c3614n2.a(str);
    }

    @NotNull
    public final String a() {
        String strA = this.f38479b.a(this.f38478a);
        Intrinsics.checkNotNullExpressionValue(strA, "auctionDataUtils.getAdmFromServerData(serverData)");
        return strA;
    }
}
