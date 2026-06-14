package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.unity3d.mediation.LevelPlay;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3475f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final IronSource.a f37106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final UUID f37107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f37108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private C3454dd f37109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final C3813yf f37110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final Double f37111f;

    /* JADX INFO: renamed from: com.ironsource.f0$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37112a;

        static {
            int[] iArr = new int[IronSource.a.values().length];
            try {
                iArr[IronSource.a.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.a.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IronSource.a.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f37112a = iArr;
        }
    }

    public C3475f0(@NotNull IronSource.a adFormat, @NotNull UUID adId, @NotNull String adUnitId, @Nullable C3454dd c3454dd, @Nullable C3813yf c3813yf, @Nullable Double d10) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        this.f37106a = adFormat;
        this.f37107b = adId;
        this.f37108c = adUnitId;
        this.f37109d = c3454dd;
        this.f37110e = c3813yf;
        this.f37111f = d10;
    }

    @NotNull
    public final IronSource.a a() {
        return this.f37106a;
    }

    @NotNull
    public final UUID b() {
        return this.f37107b;
    }

    @NotNull
    public final String c() {
        return this.f37108c;
    }

    @Nullable
    public final Double d() {
        return this.f37111f;
    }

    @NotNull
    public final LevelPlay.AdFormat e() {
        int i10 = a.f37112a[this.f37106a.ordinal()];
        if (i10 == 1) {
            return LevelPlay.AdFormat.REWARDED;
        }
        if (i10 == 2) {
            return LevelPlay.AdFormat.INTERSTITIAL;
        }
        if (i10 == 3) {
            return LevelPlay.AdFormat.BANNER;
        }
        if (i10 == 4) {
            return LevelPlay.AdFormat.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public final C3454dd f() {
        return this.f37109d;
    }

    @Nullable
    public final C3813yf g() {
        return this.f37110e;
    }

    public final void a(@Nullable C3454dd c3454dd) {
        this.f37109d = c3454dd;
    }

    public /* synthetic */ C3475f0(IronSource.a aVar, UUID uuid, String str, C3454dd c3454dd, C3813yf c3813yf, Double d10, int i10, kotlin.jvm.internal.l lVar) {
        this(aVar, uuid, str, (i10 & 8) != 0 ? null : c3454dd, (i10 & 16) != 0 ? null : c3813yf, (i10 & 32) != 0 ? null : d10);
    }
}
