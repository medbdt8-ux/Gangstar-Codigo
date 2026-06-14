package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class u implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f50368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.s f50369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Job f50370c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View.OnLayoutChangeListener f50371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f50372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f50373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f50374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f50375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f50376j;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d0 f50377a;

        public a(@NotNull d0 value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f50377a = value;
        }

        @NotNull
        public final d0 a() {
            return this.f50377a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidViewVisualMetricsTracker$layoutChangeListener$1$1", f = "MraidViewVisualMetricsTracker.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50378a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f50380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f50381d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f50382e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f50383f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, int i11, int i12, int i13, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f50380c = i10;
            this.f50381d = i11;
            this.f50382e = i12;
            this.f50383f = i13;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return u.this.new b(this.f50380c, this.f50381d, this.f50382e, this.f50383f, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50378a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f50378a = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            u.this.n();
            u.this.a(this.f50380c, this.f50381d, this.f50382e, this.f50383f);
            return kotlin.m.f77947a;
        }
    }

    public u(@NotNull View view, @NotNull Context context, @NotNull kotlinx.coroutines.s scope) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f50368a = view;
        this.f50369b = CoroutineScopeKt.plus(scope, com.moloco.sdk.internal.scheduling.b.a().getMain());
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                u.a(this.f50305a, view2, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        };
        this.f50371e = onLayoutChangeListener;
        view.addOnLayoutChangeListener(onLayoutChangeListener);
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.f50372f = mVarMutableStateFlow;
        this.f50373g = mVarMutableStateFlow;
        d0 d0Var = new d0(context);
        this.f50374h = d0Var;
        kotlinx.coroutines.flow.m mVarMutableStateFlow2 = StateFlowKt.MutableStateFlow(new a(d0Var));
        this.f50375i = mVarMutableStateFlow2;
        this.f50376j = mVarMutableStateFlow2;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        Job job = this.f50370c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f50368a.removeOnLayoutChangeListener(this.f50371e);
    }

    @NotNull
    public final kotlinx.coroutines.flow.u k() {
        return this.f50376j;
    }

    @NotNull
    public final kotlinx.coroutines.flow.u l() {
        return this.f50373g;
    }

    public final void n() {
        this.f50372f.setValue(Boolean.valueOf(this.f50368a.isShown()));
    }

    public static final void a(u uVar, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Job job = uVar.f50370c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        uVar.f50370c = BuildersKt__Builders_commonKt.launch$default(uVar.f50369b, null, null, uVar.new b(i10, i11, i12, i13, null), 3, null);
    }

    public final void a(int i10, int i11, int i12, int i13) {
        Rect rect = new Rect(i10, i11, i12, i13);
        int iWidth = rect.width();
        int iHeight = rect.height();
        d0 d0Var = this.f50374h;
        d0Var.a(i10, i11, iWidth, iHeight);
        d0Var.b(i10, i11, iWidth, iHeight);
        d0Var.c(i10, i11, iWidth, iHeight);
        d0Var.a(iWidth, iHeight);
        this.f50375i.setValue(new a(this.f50374h));
    }
}
