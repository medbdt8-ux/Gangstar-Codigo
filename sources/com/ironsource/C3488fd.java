package com.ironsource;

import com.ironsource.K7;
import com.unity3d.mediation.LevelPlay;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3488fd implements K7, K7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final J3 f37150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final P4 f37151b;

    /* JADX INFO: renamed from: com.ironsource.fd$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37152a;

        static {
            int[] iArr = new int[N3.values().length];
            try {
                iArr[N3.Delivery.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N3.Pacing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N3.ShowCount.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37152a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3488fd() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // com.ironsource.K7
    @NotNull
    public synchronized L3 a(@NotNull String placementName, @NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        String strA = new C3572kd(placementName, adFormat).a();
        L3 l3A = this.f37151b.a(strA);
        if (l3A.d()) {
            return l3A;
        }
        return this.f37150a.a(strA);
    }

    @Override // com.ironsource.K7.a
    public synchronized void b(@NotNull String placementName, @NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        String strA = new C3572kd(placementName, adFormat).a();
        if (!this.f37151b.a(strA).d()) {
            this.f37150a.b(strA);
        }
    }

    public C3488fd(@NotNull J3 cappingService, @NotNull P4 deliveryHandler) {
        Intrinsics.checkNotNullParameter(cappingService, "cappingService");
        Intrinsics.checkNotNullParameter(deliveryHandler, "deliveryHandler");
        this.f37150a = cappingService;
        this.f37151b = deliveryHandler;
    }

    public /* synthetic */ C3488fd(J3 j32, P4 p42, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? new J3(null, null, null, 7, null) : j32, (i10 & 2) != 0 ? new P4() : p42);
    }

    @Override // com.ironsource.K7.a
    @NotNull
    public synchronized Object a(@NotNull String placementName, @NotNull LevelPlay.AdFormat adFormat, @NotNull N3 cappingType, @NotNull InterfaceC3636o7 cappingConfig) {
        Object objA;
        try {
            Intrinsics.checkNotNullParameter(placementName, "placementName");
            Intrinsics.checkNotNullParameter(adFormat, "adFormat");
            Intrinsics.checkNotNullParameter(cappingType, "cappingType");
            Intrinsics.checkNotNullParameter(cappingConfig, "cappingConfig");
            String strA = new C3572kd(placementName, adFormat).a();
            int i10 = a.f37152a[cappingType.ordinal()];
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                objA = this.f37150a.a(strA, cappingType, cappingConfig);
            } else {
                objA = this.f37151b.a(strA, cappingType, cappingConfig);
            }
        } catch (Throwable th) {
            throw th;
        }
        return objA;
    }
}
