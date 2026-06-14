package coil.request;

import android.view.View;
import androidx.annotation.MainThread;
import coil.util.Utils;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewTargetRequestManager implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f5780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f5781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Job f5782c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewTargetRequestDelegate f5783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5784f;

    /* JADX INFO: renamed from: coil.request.ViewTargetRequestManager$dispose$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "coil.request.ViewTargetRequestManager$dispose$1", f = "ViewTargetRequestManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return ViewTargetRequestManager.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ViewTargetRequestManager.this.setRequest(null);
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public ViewTargetRequestManager(@NotNull View view) {
        this.f5780a = view;
    }

    public final synchronized void dispose() {
        try {
            Job job = this.f5782c;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.f5782c = BuildersKt__Builders_commonKt.launch$default(h0.f78910a, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
            this.f5781b = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final synchronized h getDisposable(@NotNull Deferred deferred) {
        h hVar = this.f5781b;
        if (hVar != null && Utils.isMainThread() && this.f5784f) {
            this.f5784f = false;
            hVar.setJob(deferred);
            return hVar;
        }
        Job job = this.f5782c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f5782c = null;
        h hVar2 = new h(this.f5780a, deferred);
        this.f5781b = hVar2;
        return hVar2;
    }

    @Nullable
    public final synchronized d getResult() {
        h hVar;
        Deferred job;
        hVar = this.f5781b;
        return (hVar == null || (job = hVar.getJob()) == null) ? null : (d) Utils.getCompletedOrNull(job);
    }

    public final synchronized boolean isDisposed(@NotNull h hVar) {
        return hVar != this.f5781b;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    @MainThread
    public void onViewAttachedToWindow(@NotNull View view) {
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.f5783e;
        if (viewTargetRequestDelegate == null) {
            return;
        }
        this.f5784f = true;
        viewTargetRequestDelegate.restart();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    @MainThread
    public void onViewDetachedFromWindow(@NotNull View view) {
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.f5783e;
        if (viewTargetRequestDelegate != null) {
            viewTargetRequestDelegate.dispose();
        }
    }

    @MainThread
    public final void setRequest(@Nullable ViewTargetRequestDelegate viewTargetRequestDelegate) {
        ViewTargetRequestDelegate viewTargetRequestDelegate2 = this.f5783e;
        if (viewTargetRequestDelegate2 != null) {
            viewTargetRequestDelegate2.dispose();
        }
        this.f5783e = viewTargetRequestDelegate;
    }
}
