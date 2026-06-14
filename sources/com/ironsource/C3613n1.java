package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3613n1 implements InterfaceC3630o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final IronSource.a f38476a;

    /* JADX INFO: renamed from: com.ironsource.n1$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38477a;

        static {
            int[] iArr = new int[IronSource.a.values().length];
            try {
                iArr[IronSource.a.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.a.REWARDED_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.a.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38477a = iArr;
        }
    }

    public C3613n1(@NotNull IronSource.a adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        this.f38476a = adFormat;
    }

    @Override // com.ironsource.InterfaceC3630o1
    @NotNull
    public InterfaceC3647p1 a(@NotNull InterfaceC3560k1 eventBaseData) {
        Intrinsics.checkNotNullParameter(eventBaseData, "eventBaseData");
        int i10 = a.f38477a[this.f38476a.ordinal()];
        if (i10 == 1) {
            return new D9(eventBaseData);
        }
        if (i10 == 2) {
            return new Qd(eventBaseData);
        }
        if (i10 == 3) {
            return new Q2(eventBaseData);
        }
        throw new IllegalArgumentException("Unsupported ad format: " + this.f38476a);
    }
}
