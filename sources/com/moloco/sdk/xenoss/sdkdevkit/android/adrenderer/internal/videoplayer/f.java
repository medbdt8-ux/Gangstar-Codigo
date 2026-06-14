package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.view.View;
import androidx.annotation.MainThread;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@MainThread
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f52533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f52534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f52535c;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.VisibilityAwareVideoPlayer$1", f = "VisibilityAwareVideoPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f52537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f52538c;

        public a(jc.c<? super a> cVar) {
            super(3, cVar);
        }

        public final Object a(boolean z10, boolean z11, jc.c<? super m> cVar) {
            a aVar = f.this.new a(cVar);
            aVar.f52537b = z10;
            aVar.f52538c = z11;
            return aVar.invokeSuspend(m.f77947a);
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (jc.c) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f52536a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = this.f52537b;
            boolean z11 = this.f52538c;
            if (z10 && z11) {
                f.this.f52533a.play();
            } else {
                f.this.f52533a.pause();
            }
            return m.f77947a;
        }
    }

    public f(@NotNull c basePlayer, @NotNull d0 viewVisibilityTracker) {
        Intrinsics.checkNotNullParameter(basePlayer, "basePlayer");
        Intrinsics.checkNotNullParameter(viewVisibilityTracker, "viewVisibilityTracker");
        this.f52533a = basePlayer;
        s sVarMainScope = CoroutineScopeKt.MainScope();
        this.f52534b = sVarMainScope;
        l lVarMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.f78472b, 2, null);
        this.f52535c = lVarMutableSharedFlow$default;
        FlowKt.launchIn(FlowKt.combine(g.b(viewVisibilityTracker, basePlayer.M()), lVarMutableSharedFlow$default, new a(null)), sVarMainScope);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public boolean C() {
        return this.f52533a.C();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @Nullable
    public View M() {
        return this.f52533a.M();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @Nullable
    public Object a(@NotNull jc.c<? super m> cVar) {
        return this.f52533a.a(cVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public void b(boolean z10) {
        this.f52533a.b(z10);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f52534b, null, 1, null);
        this.f52533a.destroy();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @NotNull
    public u f() {
        return this.f52533a.f();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @NotNull
    public u isPlaying() {
        return this.f52533a.isPlaying();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @Nullable
    public String m() {
        return this.f52533a.m();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @NotNull
    public u o() {
        return this.f52533a.o();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public void pause() {
        this.f52535c.tryEmit(Boolean.FALSE);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public void play() {
        this.f52535c.tryEmit(Boolean.TRUE);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public void seekTo(long j10) {
        this.f52533a.seekTo(j10);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public void a(@Nullable String str) {
        this.f52533a.a(str);
    }
}
