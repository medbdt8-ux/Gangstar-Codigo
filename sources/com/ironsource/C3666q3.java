package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3666q3 implements InterfaceC3442d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final S3 f38703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final C3760vd f38704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final IronSource.a f38705c;

    /* JADX INFO: renamed from: com.ironsource.q3$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38706a;

        static {
            int[] iArr = new int[IronSource.a.values().length];
            try {
                iArr[IronSource.a.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.a.REWARDED_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38706a = iArr;
        }
    }

    public C3666q3(@NotNull S3 adFormatConfigurations, @Nullable C3760vd c3760vd, @NotNull IronSource.a adFormat) {
        Intrinsics.checkNotNullParameter(adFormatConfigurations, "adFormatConfigurations");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        this.f38703a = adFormatConfigurations;
        this.f38704b = c3760vd;
        this.f38705c = adFormat;
    }

    @Override // com.ironsource.InterfaceC3442d1
    @Nullable
    public InterfaceC3568k9 a(@NotNull InterfaceC3692rd providerName) {
        NetworkSettings networkSettingsB;
        Rd rdF;
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        C3760vd c3760vd = this.f38704b;
        if (c3760vd == null || (networkSettingsB = c3760vd.b(providerName.value())) == null) {
            return null;
        }
        int i10 = a.f38706a[this.f38705c.ordinal()];
        if (i10 == 1) {
            T2 t2C = this.f38703a.c();
            if (t2C != null) {
                return new Y2(new C3408b1(networkSettingsB, networkSettingsB.getBannerSettings(), this.f38705c), t2C);
            }
            return null;
        }
        if (i10 != 2) {
            if (i10 == 3 && (rdF = this.f38703a.f()) != null) {
                return new Ed(new C3408b1(networkSettingsB, networkSettingsB.getRewardedVideoSettings(), this.f38705c), rdF);
            }
            return null;
        }
        E9 e9D = this.f38703a.d();
        if (e9D != null) {
            return new H9(new C3408b1(networkSettingsB, networkSettingsB.getInterstitialSettings(), this.f38705c), e9D);
        }
        return null;
    }
}
