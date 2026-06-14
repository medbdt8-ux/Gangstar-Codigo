package com.ironsource;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Nb {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final a f35466m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f35467n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private G1 f35469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f35471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f35472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final ArrayList<Yb> f35473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private Yb f35474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f35475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private C3631o2 f35476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f35477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f35478k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f35479l;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public Nb(int i10, long j10, boolean z10, @NotNull G1 events, @NotNull C3631o2 auctionSettings, int i11, long j11, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(auctionSettings, "auctionSettings");
        this.f35468a = z13;
        this.f35473f = new ArrayList<>();
        this.f35470c = i10;
        this.f35471d = j10;
        this.f35472e = z10;
        this.f35469b = events;
        this.f35475h = i11;
        this.f35476i = auctionSettings;
        this.f35477j = j11;
        this.f35478k = z11;
        this.f35479l = z12;
    }

    public final void a(@NotNull G1 g12) {
        Intrinsics.checkNotNullParameter(g12, "<set-?>");
        this.f35469b = g12;
    }

    public final int b() {
        return this.f35470c;
    }

    public final long c() {
        return this.f35471d;
    }

    @NotNull
    public final C3631o2 d() {
        return this.f35476i;
    }

    @Nullable
    public final Yb e() {
        for (Yb yb2 : this.f35473f) {
            if (yb2.d()) {
                return yb2;
            }
        }
        return this.f35474g;
    }

    public final int f() {
        return this.f35475h;
    }

    @NotNull
    public final G1 g() {
        return this.f35469b;
    }

    public final long h() {
        return this.f35477j;
    }

    public final boolean i() {
        return this.f35478k;
    }

    public final boolean j() {
        return this.f35468a;
    }

    public final boolean k() {
        return this.f35479l;
    }

    @NotNull
    public String toString() {
        return "NativeAdConfigurations{parallelLoad=" + this.f35470c + ", bidderExclusive=" + this.f35472e + "}";
    }

    public final void a(int i10) {
        this.f35470c = i10;
    }

    public final void b(int i10) {
        this.f35475h = i10;
    }

    public final void c(boolean z10) {
        this.f35479l = z10;
    }

    public final void a(long j10) {
        this.f35471d = j10;
    }

    public final void b(long j10) {
        this.f35477j = j10;
    }

    public final boolean a() {
        return this.f35472e;
    }

    public final void b(boolean z10) {
        this.f35478k = z10;
    }

    public final void a(boolean z10) {
        this.f35472e = z10;
    }

    public final void a(@NotNull C3631o2 c3631o2) {
        Intrinsics.checkNotNullParameter(c3631o2, "<set-?>");
        this.f35476i = c3631o2;
    }

    public final void a(@Nullable Yb yb2) {
        if (yb2 != null) {
            this.f35473f.add(yb2);
            if (this.f35474g == null) {
                this.f35474g = yb2;
            } else if (yb2.b() == 0) {
                this.f35474g = yb2;
            }
        }
    }

    @Nullable
    public final Yb a(@NotNull String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        for (Yb yb2 : this.f35473f) {
            if (Intrinsics.areEqual(yb2.c(), placementName)) {
                return yb2;
            }
        }
        return null;
    }
}
