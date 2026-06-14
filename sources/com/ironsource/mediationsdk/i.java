package com.ironsource.mediationsdk;

import com.ironsource.C3417ba;
import com.ironsource.C3477f2;
import com.ironsource.mediationsdk.IronSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final IronSource.a f38076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final ArrayList<C3477f2> f38077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private String f38079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f38080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private Map<String, Object> f38081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private List<String> f38082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private h f38084i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private C3417ba f38085j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private String f38086k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private ISBannerSize f38087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f38088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f38089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f38090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private String f38091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private String f38092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private Boolean f38093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private Double f38094s;

    public i(@NotNull IronSource.a adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f38076a = adUnit;
        this.f38077b = new ArrayList<>();
        this.f38079d = "";
        this.f38081f = new HashMap();
        this.f38082g = new ArrayList();
        this.f38083h = -1;
        this.f38086k = "";
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ void m() {
    }

    @NotNull
    public final IronSource.a a() {
        return this.f38076a;
    }

    public final void b(boolean z10) {
        this.f38080e = z10;
    }

    @NotNull
    public final IronSource.a c() {
        return this.f38076a;
    }

    public final void d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f38086k = str;
    }

    @Nullable
    public final h e() {
        return this.f38084i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f38076a == ((i) obj).f38076a;
    }

    @Nullable
    public final ISBannerSize f() {
        return this.f38087l;
    }

    @Nullable
    public final Double g() {
        return this.f38094s;
    }

    @NotNull
    public final Map<String, Object> h() {
        return this.f38081f;
    }

    public int hashCode() {
        return this.f38076a.hashCode();
    }

    @NotNull
    public final String j() {
        return this.f38079d;
    }

    @NotNull
    public final ArrayList<C3477f2> k() {
        return this.f38077b;
    }

    @NotNull
    public final List<String> l() {
        return this.f38082g;
    }

    @Nullable
    public final C3417ba n() {
        return this.f38085j;
    }

    public final int o() {
        return this.f38083h;
    }

    public final boolean p() {
        return this.f38089n;
    }

    public final boolean q() {
        return this.f38090o;
    }

    @NotNull
    public final String r() {
        return this.f38086k;
    }

    public final boolean s() {
        return this.f38088m;
    }

    public final boolean t() {
        return this.f38080e;
    }

    @NotNull
    public String toString() {
        return "AuctionRequestParams(adUnit=" + this.f38076a + ")";
    }

    @Nullable
    public final Boolean u() {
        return this.f38093r;
    }

    public final boolean v() {
        return this.f38078c;
    }

    @NotNull
    public final i a(@NotNull IronSource.a adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        return new i(adUnit);
    }

    public final void b(@Nullable String str) {
        this.f38091p = str;
    }

    public final void c(boolean z10) {
        this.f38078c = z10;
    }

    public final void d(boolean z10) {
        this.f38089n = z10;
    }

    public final void e(boolean z10) {
        this.f38090o = z10;
    }

    public static /* synthetic */ i a(i iVar, IronSource.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = iVar.f38076a;
        }
        return iVar.a(aVar);
    }

    @Nullable
    public final String b() {
        return this.f38092q;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f38079d = str;
    }

    @Nullable
    public final String d() {
        return this.f38091p;
    }

    public final void a(@NotNull C3477f2 instanceInfo) {
        Intrinsics.checkNotNullParameter(instanceInfo, "instanceInfo");
        this.f38077b.add(instanceInfo);
    }

    public final void a(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f38081f = map;
    }

    public final void a(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f38082g = list;
    }

    public final void a(int i10) {
        this.f38083h = i10;
    }

    public final void a(@Nullable h hVar) {
        this.f38084i = hVar;
    }

    public final void a(@Nullable C3417ba c3417ba) {
        this.f38085j = c3417ba;
    }

    public final void a(@Nullable ISBannerSize iSBannerSize) {
        this.f38087l = iSBannerSize;
    }

    public final void a(boolean z10) {
        this.f38088m = z10;
    }

    public final void a(@Nullable String str) {
        this.f38092q = str;
    }

    public final void a(@Nullable Boolean bool) {
        this.f38093r = bool;
    }

    public final void a(@Nullable Double d10) {
        this.f38094s = d10;
    }
}
