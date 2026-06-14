package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.y6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3804y6 implements B6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3770w6 f39890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3669q6 f39891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private C3669q6 f39892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f39893d;

    public C3804y6(@NotNull C3770w6 strategy, @NotNull C3669q6 currentAdUnit, @Nullable C3669q6 c3669q6, boolean z10) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        this.f39890a = strategy;
        this.f39891b = currentAdUnit;
        this.f39892c = c3669q6;
        this.f39893d = z10;
    }

    @Override // com.ironsource.B6
    public void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f39890a.a(new A6(this.f39890a, this.f39891b, this.f39892c));
        this.f39891b.a(activity, this.f39890a);
    }

    @Override // com.ironsource.B6
    public void b(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (Intrinsics.areEqual(this.f39891b, adUnit)) {
            this.f39890a.a("load success after current ad is loaded");
        }
    }

    @Override // com.ironsource.B6
    public void c(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (Intrinsics.areEqual(adUnit, this.f39891b)) {
            this.f39890a.d().onAdInfoChanged(adInfo);
        }
    }

    @Override // com.ironsource.B6
    public void loadAd() {
        kotlin.m mVar;
        if (this.f39893d) {
            this.f39890a.a("load called while current ad is loaded");
            return;
        }
        this.f39893d = true;
        LevelPlayAdInfo levelPlayAdInfoE = this.f39891b.e();
        if (levelPlayAdInfoE != null) {
            this.f39890a.d().b(levelPlayAdInfoE);
            mVar = kotlin.m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            this.f39890a.a("current ad is loaded without ad info");
        } else if (this.f39892c == null) {
            C3669q6 c3669q6A = this.f39890a.b().a(false, this.f39890a.c());
            this.f39892c = c3669q6A;
            c3669q6A.a(this.f39890a);
        }
    }

    @Override // com.ironsource.B6
    public void b(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        if (Intrinsics.areEqual(adUnit, this.f39892c)) {
            this.f39892c = null;
        } else {
            this.f39890a.a("load failed after current ad is loaded");
        }
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (Intrinsics.areEqual(adUnit, this.f39891b)) {
            this.f39890a.a("show success when loaded");
        } else {
            this.f39890a.a("progressive show success while current ad is loaded");
        }
    }

    public /* synthetic */ C3804y6(C3770w6 c3770w6, C3669q6 c3669q6, C3669q6 c3669q62, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
        this(c3770w6, c3669q6, c3669q62, (i10 & 8) != 0 ? false : z10);
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        if (Intrinsics.areEqual(adUnit, this.f39891b)) {
            this.f39890a.a("show failed when loaded");
        } else {
            this.f39890a.a("progressive show failed while current ad is loaded");
        }
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        if (Intrinsics.areEqual(adUnit, this.f39892c)) {
            this.f39892c = null;
        } else if (Intrinsics.areEqual(adUnit, this.f39891b)) {
            a();
        }
    }

    private final void a() {
        B6 c3821z6;
        C3669q6 c3669q6 = this.f39892c;
        if (c3669q6 == null) {
            C3770w6 c3770w6 = this.f39890a;
            c3770w6.a(new C3787x6(c3770w6));
        } else {
            if (c3669q6.e() != null) {
                C3770w6 c3770w62 = this.f39890a;
                C3669q6 c3669q62 = this.f39892c;
                Intrinsics.checkNotNull(c3669q62);
                c3821z6 = new C3804y6(c3770w62, c3669q62, null, false, 8, null);
            } else {
                C3770w6 c3770w63 = this.f39890a;
                C3669q6 c3669q63 = this.f39892c;
                Intrinsics.checkNotNull(c3669q63);
                c3821z6 = new C3821z6(c3770w63, c3669q63, false);
            }
            this.f39890a.a(c3821z6);
        }
        this.f39890a.d().a();
    }
}
