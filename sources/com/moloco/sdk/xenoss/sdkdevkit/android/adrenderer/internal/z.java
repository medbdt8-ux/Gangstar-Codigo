package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f52680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 f52681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f52682c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e f52683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.z f52684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MraidActivity.a f52685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i f52686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f52687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m.a f52688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p f52689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f52690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f52691m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f52692n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f52693o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f52694p;

    public /* synthetic */ class a extends FunctionReferenceImpl implements oc.l {
        public a(Object obj) {
            super(1, obj, z.class, "onError", "onError(Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/errors/MraidAdError;)V", 0);
        }

        public final void a(d p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((z) this.receiver).a(p02);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((d) obj);
            return kotlin.m.f77947a;
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements oc.a {
        public b(Object obj) {
            super(0, obj, z.class, "destroy", "destroy()V", 0);
        }

        public final void a() {
            ((z) this.receiver).destroy();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public /* synthetic */ class c extends FunctionReferenceImpl implements oc.a {
        public c(Object obj) {
            super(0, obj, z.class, "onForciblyClosed", "onForciblyClosed()V", 0);
        }

        public final void a() {
            ((z) this.receiver).n();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public z(@NotNull Context context, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 watermark, @NotNull x mraidAdLoader, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e mraidBaseAd, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.z mraidFullscreenController, @NotNull MraidActivity.a mraidActivity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(mraidAdLoader, "mraidAdLoader");
        Intrinsics.checkNotNullParameter(mraidBaseAd, "mraidBaseAd");
        Intrinsics.checkNotNullParameter(mraidFullscreenController, "mraidFullscreenController");
        Intrinsics.checkNotNullParameter(mraidActivity, "mraidActivity");
        this.f52680a = context;
        this.f52681b = watermark;
        this.f52682c = mraidAdLoader;
        this.f52683e = mraidBaseAd;
        this.f52684f = mraidFullscreenController;
        this.f52685g = mraidActivity;
        this.f52686h = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49670b;
        this.f52687i = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this.f52691m = mVarMutableStateFlow;
        this.f52692n = mVarMutableStateFlow;
        kotlinx.coroutines.flow.m mVarMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.f52693o = mVarMutableStateFlow2;
        this.f52694p = mVarMutableStateFlow2;
    }

    public static Object b(z zVar) {
        return Reflection.property0(new PropertyReference0Impl(zVar.f52682c, x.class, "isLoaded", "isLoaded()Lkotlinx/coroutines/flow/StateFlow;", 0));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f52687i, null, 1, null);
        this.f52683e.destroy();
        this.f52691m.setValue(Boolean.FALSE);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u
    @NotNull
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i getCreativeType() {
        return this.f52686h;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    @NotNull
    public kotlinx.coroutines.flow.u isLoaded() {
        return this.f52682c.isLoaded();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x
    @NotNull
    public kotlinx.coroutines.flow.u k() {
        return this.f52694p;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l
    @NotNull
    public kotlinx.coroutines.flow.u l() {
        return this.f52692n;
    }

    public final void n() {
        this.f52693o.setValue(Boolean.TRUE);
    }

    public static final kotlin.m b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p pVar) {
        if (pVar != null) {
            pVar.a();
        }
        return kotlin.m.f77947a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    public void a(long j10, @Nullable m.a aVar) {
        this.f52688j = aVar;
        this.f52683e.a(new a(this));
        this.f52682c.a(j10, aVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w
    public void a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q options, @Nullable final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p pVar) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.f52683e.a(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q0
            @Override // oc.a
            public final Object invoke() {
                return z.b(pVar);
            }
        });
        this.f52689k = pVar;
        this.f52690l = true;
        com.moloco.sdk.internal.l0 l0VarA = this.f52682c.a();
        if (l0VarA instanceof l0.a) {
            d dVar = (d) ((l0.a) l0VarA).a();
            if (pVar != null) {
                pVar.a(dVar);
                return;
            }
            return;
        }
        if (l0VarA instanceof l0.b) {
            if (this.f52685g.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.c) ((l0.b) l0VarA).a(), this.f52684f, this.f52680a, options, this.f52681b, new b(this), new c(this), this.f52683e.I())) {
                this.f52691m.setValue(Boolean.TRUE);
                return;
            } else {
                if (pVar != null) {
                    pVar.a(d.f49986k);
                    return;
                }
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void a(d dVar) {
        if (this.f52690l) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p pVar = this.f52689k;
            if (pVar != null) {
                pVar.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.e.b(dVar));
                return;
            }
            return;
        }
        m.a aVar = this.f52688j;
        if (aVar != null) {
            aVar.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.e.b(dVar));
        }
    }
}
