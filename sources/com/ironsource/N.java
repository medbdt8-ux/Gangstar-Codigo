package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.sdk.controller.f;
import java.util.Date;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class N {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f35348f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f35349g = "0";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final String f35350h = "0";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final String f35351i = "0";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final String f35352j = "0";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final L9 f35353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private T7 f35354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private String f35355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private EnumC3593m0 f35356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f35357e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public N(@NotNull L9 adInstance) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        this.f35353a = adInstance;
        this.f35354b = T7.UnknownProvider;
        this.f35355c = "0";
        this.f35356d = EnumC3593m0.LOAD_REQUEST;
        this.f35357e = new Date().getTime() / 1000.0d;
    }

    @NotNull
    public final L9 a() {
        return this.f35353a;
    }

    @NotNull
    public final IronSource.a b() {
        return this.f35353a.i() ? IronSource.a.BANNER : this.f35353a.n() ? IronSource.a.REWARDED_VIDEO : IronSource.a.INTERSTITIAL;
    }

    @NotNull
    public final String c() {
        String strE = this.f35353a.e();
        Intrinsics.checkNotNullExpressionValue(strE, "adInstance.id");
        return strE;
    }

    @NotNull
    public final L9 d() {
        return this.f35353a;
    }

    @NotNull
    public final T7 e() {
        return this.f35354b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n10 = (N) obj;
        return Intrinsics.areEqual(c(), n10.c()) && Intrinsics.areEqual(g(), n10.g()) && b() == n10.b() && Intrinsics.areEqual(i(), n10.i()) && this.f35354b == n10.f35354b && Intrinsics.areEqual(this.f35355c, n10.f35355c) && this.f35356d == n10.f35356d;
    }

    @NotNull
    public final EnumC3593m0 f() {
        return this.f35356d;
    }

    @NotNull
    public final String g() {
        String strC = this.f35353a.c();
        return strC == null ? "0" : strC;
    }

    @NotNull
    public final String h() {
        return this.f35355c;
    }

    public int hashCode() {
        return Objects.hash(c(), g(), b(), i(), this.f35354b, this.f35355c, this.f35356d, Double.valueOf(this.f35357e));
    }

    @NotNull
    public final String i() {
        String strG = this.f35353a.g();
        Intrinsics.checkNotNullExpressionValue(strG, "adInstance.name");
        return strG;
    }

    public final double j() {
        return this.f35357e;
    }

    @NotNull
    public String toString() {
        String string = new JSONObject().put(f.b.f39140c, c()).put("advertiserBundleId", this.f35355c).put("adProvider", this.f35354b.ordinal()).put("adStatus", this.f35356d.ordinal()).put("lastStatusUpdateTimeStamp", (long) this.f35357e).put("adUnitId", g()).put("adFormat", b().toString()).put("instanceId", i()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject()\n        .pu…ceId)\n        .toString()");
        return string;
    }

    @NotNull
    public final N a(@NotNull L9 adInstance) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        return new N(adInstance);
    }

    public static /* synthetic */ N a(N n10, L9 l92, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l92 = n10.f35353a;
        }
        return n10.a(l92);
    }

    public final void a(@NotNull T7 t72) {
        Intrinsics.checkNotNullParameter(t72, "<set-?>");
        this.f35354b = t72;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f35355c = str;
    }

    public final void a(@NotNull EnumC3593m0 enumC3593m0) {
        Intrinsics.checkNotNullParameter(enumC3593m0, "<set-?>");
        this.f35356d = enumC3593m0;
    }

    public final void a(double d10) {
        this.f35357e = d10;
    }
}
