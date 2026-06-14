package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class S3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Rd f35727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final E9 f35728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final T2 f35729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final Nb f35730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final C3816z1 f35731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final Ff f35732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final com.ironsource.mediationsdk.adquality.a f35733g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private Rd f35734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private E9 f35735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private T2 f35736c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private Nb f35737d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private C3816z1 f35738e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        private Ff f35739f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        private com.ironsource.mediationsdk.adquality.a f35740g;

        public a() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        @NotNull
        public final a a(@Nullable Rd rd2, @Nullable E9 e92, @Nullable T2 t22, @Nullable Nb nb2, @Nullable C3816z1 c3816z1, @Nullable Ff ff, @Nullable com.ironsource.mediationsdk.adquality.a aVar) {
            return new a(rd2, e92, t22, nb2, c3816z1, ff, aVar);
        }

        @Nullable
        public final Rd b() {
            return this.f35734a;
        }

        @Nullable
        public final E9 c() {
            return this.f35735b;
        }

        @Nullable
        public final T2 d() {
            return this.f35736c;
        }

        @Nullable
        public final Nb e() {
            return this.f35737d;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f35734a, aVar.f35734a) && Intrinsics.areEqual(this.f35735b, aVar.f35735b) && Intrinsics.areEqual(this.f35736c, aVar.f35736c) && Intrinsics.areEqual(this.f35737d, aVar.f35737d) && Intrinsics.areEqual(this.f35738e, aVar.f35738e) && Intrinsics.areEqual(this.f35739f, aVar.f35739f) && Intrinsics.areEqual(this.f35740g, aVar.f35740g);
        }

        @Nullable
        public final C3816z1 f() {
            return this.f35738e;
        }

        @Nullable
        public final Ff g() {
            return this.f35739f;
        }

        @Nullable
        public final com.ironsource.mediationsdk.adquality.a h() {
            return this.f35740g;
        }

        public int hashCode() {
            Rd rd2 = this.f35734a;
            int iHashCode = (rd2 == null ? 0 : rd2.hashCode()) * 31;
            E9 e92 = this.f35735b;
            int iHashCode2 = (iHashCode + (e92 == null ? 0 : e92.hashCode())) * 31;
            T2 t22 = this.f35736c;
            int iHashCode3 = (iHashCode2 + (t22 == null ? 0 : t22.hashCode())) * 31;
            Nb nb2 = this.f35737d;
            int iHashCode4 = (iHashCode3 + (nb2 == null ? 0 : nb2.hashCode())) * 31;
            C3816z1 c3816z1 = this.f35738e;
            int iHashCode5 = (iHashCode4 + (c3816z1 == null ? 0 : c3816z1.hashCode())) * 31;
            Ff ff = this.f35739f;
            int iHashCode6 = (iHashCode5 + (ff == null ? 0 : ff.hashCode())) * 31;
            com.ironsource.mediationsdk.adquality.a aVar = this.f35740g;
            return iHashCode6 + (aVar != null ? aVar.hashCode() : 0);
        }

        @Nullable
        public final com.ironsource.mediationsdk.adquality.a i() {
            return this.f35740g;
        }

        @Nullable
        public final C3816z1 j() {
            return this.f35738e;
        }

        @Nullable
        public final T2 k() {
            return this.f35736c;
        }

        @Nullable
        public final E9 l() {
            return this.f35735b;
        }

        @Nullable
        public final Nb m() {
            return this.f35737d;
        }

        @Nullable
        public final Rd n() {
            return this.f35734a;
        }

        @Nullable
        public final Ff o() {
            return this.f35739f;
        }

        @NotNull
        public String toString() {
            return "Builder(rewardedVideoConfigurations=" + this.f35734a + ", interstitialConfigurations=" + this.f35735b + ", bannerConfigurations=" + this.f35736c + ", nativeAdConfigurations=" + this.f35737d + ", applicationConfigurations=" + this.f35738e + ", testSuiteSettings=" + this.f35739f + ", adQualityConfigurations=" + this.f35740g + ")";
        }

        public a(@Nullable Rd rd2, @Nullable E9 e92, @Nullable T2 t22, @Nullable Nb nb2, @Nullable C3816z1 c3816z1, @Nullable Ff ff, @Nullable com.ironsource.mediationsdk.adquality.a aVar) {
            this.f35734a = rd2;
            this.f35735b = e92;
            this.f35736c = t22;
            this.f35737d = nb2;
            this.f35738e = c3816z1;
            this.f35739f = ff;
            this.f35740g = aVar;
        }

        public static /* synthetic */ a a(a aVar, Rd rd2, E9 e92, T2 t22, Nb nb2, C3816z1 c3816z1, Ff ff, com.ironsource.mediationsdk.adquality.a aVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                rd2 = aVar.f35734a;
            }
            if ((i10 & 2) != 0) {
                e92 = aVar.f35735b;
            }
            E9 e93 = e92;
            if ((i10 & 4) != 0) {
                t22 = aVar.f35736c;
            }
            T2 t23 = t22;
            if ((i10 & 8) != 0) {
                nb2 = aVar.f35737d;
            }
            Nb nb3 = nb2;
            if ((i10 & 16) != 0) {
                c3816z1 = aVar.f35738e;
            }
            C3816z1 c3816z12 = c3816z1;
            if ((i10 & 32) != 0) {
                ff = aVar.f35739f;
            }
            Ff ff2 = ff;
            if ((i10 & 64) != 0) {
                aVar2 = aVar.f35740g;
            }
            return aVar.a(rd2, e93, t23, nb3, c3816z12, ff2, aVar2);
        }

        public final void b(@Nullable Rd rd2) {
            this.f35734a = rd2;
        }

        public final void a(@Nullable Ff ff) {
            this.f35739f = ff;
        }

        public final void b(@Nullable E9 e92) {
            this.f35735b = e92;
        }

        @NotNull
        public final a a(@Nullable Rd rd2) {
            this.f35734a = rd2;
            return this;
        }

        public final void b(@Nullable T2 t22) {
            this.f35736c = t22;
        }

        @NotNull
        public final a a(@Nullable E9 e92) {
            this.f35735b = e92;
            return this;
        }

        public final void b(@Nullable Nb nb2) {
            this.f35737d = nb2;
        }

        @NotNull
        public final a a(@Nullable T2 t22) {
            this.f35736c = t22;
            return this;
        }

        public final void b(@Nullable C3816z1 c3816z1) {
            this.f35738e = c3816z1;
        }

        @NotNull
        public final a a(@Nullable Nb nb2) {
            this.f35737d = nb2;
            return this;
        }

        public final void b(@Nullable com.ironsource.mediationsdk.adquality.a aVar) {
            this.f35740g = aVar;
        }

        @NotNull
        public final a a(@Nullable C3816z1 c3816z1) {
            this.f35738e = c3816z1;
            return this;
        }

        @NotNull
        public final a b(@Nullable Ff ff) {
            this.f35739f = ff;
            return this;
        }

        @NotNull
        public final a a(@Nullable com.ironsource.mediationsdk.adquality.a aVar) {
            this.f35740g = aVar;
            return this;
        }

        public /* synthetic */ a(Rd rd2, E9 e92, T2 t22, Nb nb2, C3816z1 c3816z1, Ff ff, com.ironsource.mediationsdk.adquality.a aVar, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : rd2, (i10 & 2) != 0 ? null : e92, (i10 & 4) != 0 ? null : t22, (i10 & 8) != 0 ? null : nb2, (i10 & 16) != 0 ? null : c3816z1, (i10 & 32) != 0 ? null : ff, (i10 & 64) != 0 ? null : aVar);
        }

        @NotNull
        public final S3 a() {
            return new S3(this.f35734a, this.f35735b, this.f35736c, this.f35737d, this.f35738e, this.f35739f, this.f35740g, null);
        }
    }

    public /* synthetic */ S3(Rd rd2, E9 e92, T2 t22, Nb nb2, C3816z1 c3816z1, Ff ff, com.ironsource.mediationsdk.adquality.a aVar, kotlin.jvm.internal.l lVar) {
        this(rd2, e92, t22, nb2, c3816z1, ff, aVar);
    }

    @Nullable
    public final com.ironsource.mediationsdk.adquality.a a() {
        return this.f35733g;
    }

    @Nullable
    public final C3816z1 b() {
        return this.f35731e;
    }

    @Nullable
    public final T2 c() {
        return this.f35729c;
    }

    @Nullable
    public final E9 d() {
        return this.f35728b;
    }

    @Nullable
    public final Nb e() {
        return this.f35730d;
    }

    @Nullable
    public final Rd f() {
        return this.f35727a;
    }

    @Nullable
    public final Ff g() {
        return this.f35732f;
    }

    @NotNull
    public String toString() {
        return "configurations(\n" + this.f35727a + "\n" + this.f35728b + "\n" + this.f35729c + "\n" + this.f35730d + ")";
    }

    private S3(Rd rd2, E9 e92, T2 t22, Nb nb2, C3816z1 c3816z1, Ff ff, com.ironsource.mediationsdk.adquality.a aVar) {
        this.f35727a = rd2;
        this.f35728b = e92;
        this.f35729c = t22;
        this.f35730d = nb2;
        this.f35731e = c3816z1;
        this.f35732f = ff;
        this.f35733g = aVar;
    }
}
