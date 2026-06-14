package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlay;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC3796xf f34516a;

    public static final class c implements Da {
        c() {
        }

        @Override // com.ironsource.Da
        public void b(@Nullable IronSourceError ironSourceError) {
            Cf.this.a(Df.f34655b, LevelPlay.AdFormat.BANNER, Gf.f35026a.a(ironSourceError != null ? ironSourceError.getErrorMessage() : null));
        }

        @Override // com.ironsource.Da
        public void d(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34659f, LevelPlay.AdFormat.BANNER, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.Da
        public void e(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34663j, LevelPlay.AdFormat.BANNER, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.Da
        public void f(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34666m, LevelPlay.AdFormat.BANNER, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.Da
        public void g(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34664k, LevelPlay.AdFormat.BANNER, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.Da
        public void h(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34665l, LevelPlay.AdFormat.BANNER, Gf.f35026a.a(adInfo));
        }
    }

    public Cf(@NotNull InterfaceC3796xf javaScriptEvaluator) {
        Intrinsics.checkNotNullParameter(javaScriptEvaluator, "javaScriptEvaluator");
        this.f34516a = javaScriptEvaluator;
    }

    private final void b() {
        Bf bf = Bf.f34470a;
        bf.a((InterfaceC3469eb) null);
        bf.a((InterfaceC3657pb) null);
        bf.a((Da) null);
    }

    private final void c() {
        Bf.f34470a.e();
    }

    public final void d() {
        Bf bf = Bf.f34470a;
        bf.a(new a());
        bf.a(new b());
        bf.a(new c());
    }

    public final void a() {
        b();
        c();
    }

    public static final class a implements InterfaceC3469eb {
        a() {
        }

        @Override // com.ironsource.InterfaceC3469eb
        public void a(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34654a, LevelPlay.AdFormat.INTERSTITIAL, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.InterfaceC3469eb
        public void b(@Nullable IronSourceError ironSourceError) {
            Cf.this.a(Df.f34655b, LevelPlay.AdFormat.INTERSTITIAL, Gf.f35026a.a(ironSourceError != null ? ironSourceError.getErrorMessage() : null));
        }

        @Override // com.ironsource.InterfaceC3469eb
        public void c(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34656c, LevelPlay.AdFormat.INTERSTITIAL, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.InterfaceC3469eb
        public void d(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34659f, LevelPlay.AdFormat.INTERSTITIAL, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.InterfaceC3469eb
        public void e(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34657d, LevelPlay.AdFormat.INTERSTITIAL, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.InterfaceC3469eb
        public void a(@Nullable IronSourceError ironSourceError, @Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34658e, LevelPlay.AdFormat.INTERSTITIAL, Gf.f35026a.a(ironSourceError != null ? ironSourceError.getErrorMessage() : null, adInfo));
        }

        @Override // com.ironsource.InterfaceC3469eb
        public void b(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34660g, LevelPlay.AdFormat.INTERSTITIAL, Gf.f35026a.a(adInfo));
        }
    }

    public static final class b implements InterfaceC3690rb, InterfaceC3674qb {
        b() {
        }

        @Override // com.ironsource.InterfaceC3690rb
        public void a(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34654a, LevelPlay.AdFormat.REWARDED, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.InterfaceC3690rb
        public void b(@Nullable IronSourceError ironSourceError) {
            Cf.this.a(Df.f34655b, LevelPlay.AdFormat.REWARDED, Gf.f35026a.a(ironSourceError != null ? ironSourceError.getErrorMessage() : null));
        }

        @Override // com.ironsource.InterfaceC3657pb
        public void c(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34656c, LevelPlay.AdFormat.REWARDED, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.InterfaceC3674qb
        public void d(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34661h, LevelPlay.AdFormat.REWARDED, Gf.f35026a.a(adInfo));
        }

        @Override // com.ironsource.InterfaceC3674qb
        public void a() {
            Cf.this.a(Df.f34667n, LevelPlay.AdFormat.REWARDED, Gf.f35026a.a(new Object[0]));
        }

        @Override // com.ironsource.InterfaceC3657pb
        public void b(@Nullable C3454dd c3454dd, @Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34662i, LevelPlay.AdFormat.REWARDED, Gf.f35026a.a(Bf.f34470a.a(c3454dd), adInfo));
        }

        @Override // com.ironsource.InterfaceC3657pb
        public void a(@Nullable IronSourceError ironSourceError, @Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34658e, LevelPlay.AdFormat.REWARDED, Gf.f35026a.a(ironSourceError != null ? ironSourceError.getErrorMessage() : null, adInfo));
        }

        @Override // com.ironsource.InterfaceC3657pb
        public void a(@Nullable C3454dd c3454dd, @Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34659f, LevelPlay.AdFormat.REWARDED, Gf.f35026a.a(Bf.f34470a.a(c3454dd), adInfo));
        }

        @Override // com.ironsource.InterfaceC3657pb
        public void b(@Nullable AdInfo adInfo) {
            Cf.this.a(Df.f34660g, LevelPlay.AdFormat.REWARDED, Gf.f35026a.a(adInfo));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, LevelPlay.AdFormat adFormat, List<? extends Object> list) {
        this.f34516a.a(str, adFormat, list);
    }
}
