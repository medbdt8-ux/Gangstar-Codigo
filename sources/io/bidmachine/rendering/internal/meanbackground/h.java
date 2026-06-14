package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.view.View;
import io.bidmachine.rendering.internal.meanbackground.f;
import io.bidmachine.util.ImageUtilsKt;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class h extends ca.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f64130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f64131c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f64132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final oc.a f64133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final oc.l f64134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final WeakReference f64135h;

    static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f64137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f64138c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, h hVar, jc.c cVar) {
            super(2, cVar);
            this.f64137b = obj;
            this.f64138c = hVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new a(this.f64137b, this.f64138c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.m mVar;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f64136a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.f64137b;
            if (obj2 != null) {
                this.f64138c.f64134g.invoke(obj2);
                mVar = kotlin.m.f77947a;
            } else {
                mVar = null;
            }
            if (mVar == null) {
                this.f64138c.f64133f.invoke();
            }
            return kotlin.m.f77947a;
        }
    }

    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f64139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f64140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f64141c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f64143e;

        b(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64141c = obj;
            this.f64143e |= Integer.MIN_VALUE;
            return h.this.runTask(null, this);
        }
    }

    static final class c extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f64145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f64146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f64147d;

        static final class a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f64148a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f64149b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ CoroutineContext f64150c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h hVar, CoroutineContext coroutineContext, jc.c cVar) {
                super(2, cVar);
                this.f64149b = hVar;
                this.f64150c = coroutineContext;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new a(this.f64149b, this.f64150c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f64148a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    View view = (View) this.f64149b.f64135h.get();
                    if (view == null) {
                        return null;
                    }
                    h hVar = this.f64149b;
                    CoroutineContext coroutineContext = this.f64150c;
                    f fVar = hVar.f64131c;
                    this.f64148a = 1;
                    obj = fVar.a(coroutineContext, view, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (f.a) obj;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j10, h hVar, CoroutineContext coroutineContext, jc.c cVar) {
            super(1, cVar);
            this.f64145b = j10;
            this.f64146c = hVar;
            this.f64147d = coroutineContext;
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c cVar) {
            return ((c) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(jc.c cVar) {
            return new c(this.f64145b, this.f64146c, this.f64147d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64144a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.f64145b;
                a aVar = new a(this.f64146c, this.f64147d, null);
                this.f64144a = 1;
                obj = TimeoutKt.withTimeoutOrNull(j10, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public h(View view, long j10, f meanBackgroundExtractor, l performanceMeasurer, oc.a onFallback, oc.l onFinished) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(meanBackgroundExtractor, "meanBackgroundExtractor");
        Intrinsics.checkNotNullParameter(performanceMeasurer, "performanceMeasurer");
        Intrinsics.checkNotNullParameter(onFallback, "onFallback");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        this.f64130b = j10;
        this.f64131c = meanBackgroundExtractor;
        this.f64132e = performanceMeasurer;
        this.f64133f = onFallback;
        this.f64134g = onFinished;
        this.f64135h = new WeakReference(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ca.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object runTask(kotlin.coroutines.CoroutineContext r9, jc.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.bidmachine.rendering.internal.meanbackground.h.b
            if (r0 == 0) goto L13
            r0 = r10
            io.bidmachine.rendering.internal.meanbackground.h$b r0 = (io.bidmachine.rendering.internal.meanbackground.h.b) r0
            int r1 = r0.f64143e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64143e = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.meanbackground.h$b r0 = new io.bidmachine.rendering.internal.meanbackground.h$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f64141c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f64143e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r9 = r0.f64139a
            io.bidmachine.rendering.internal.meanbackground.h r9 = (io.bidmachine.rendering.internal.meanbackground.h) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L77
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            java.lang.Object r9 = r0.f64140b
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            java.lang.Object r2 = r0.f64139a
            io.bidmachine.rendering.internal.meanbackground.h r2 = (io.bidmachine.rendering.internal.meanbackground.h) r2
            kotlin.ResultKt.throwOnFailure(r10)
            r7 = r10
            r10 = r9
            r9 = r2
            r2 = r7
            goto L5d
        L48:
            kotlin.ResultKt.throwOnFailure(r10)
            long r5 = r8.f64130b
            r0.f64139a = r8
            r0.f64140b = r9
            r0.f64143e = r4
            java.lang.Object r10 = r8.b(r9, r5, r0)
            if (r10 != r1) goto L5a
            return r1
        L5a:
            r2 = r10
            r10 = r9
            r9 = r8
        L5d:
            io.bidmachine.rendering.internal.meanbackground.f$a r2 = (io.bidmachine.rendering.internal.meanbackground.f.a) r2
            if (r2 == 0) goto L77
            java.lang.Object r5 = r2.b()
            android.graphics.Bitmap r2 = r2.a()
            r0.f64139a = r9
            r6 = 0
            r0.f64140b = r6
            r0.f64143e = r3
            java.lang.Object r10 = r9.c(r10, r5, r2, r0)
            if (r10 != r1) goto L77
            return r1
        L77:
            r9.setCancel(r4)
            kotlin.m r9 = kotlin.m.f77947a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.meanbackground.h.runTask(kotlin.coroutines.CoroutineContext, jc.c):java.lang.Object");
    }

    private final Object b(CoroutineContext coroutineContext, long j10, jc.c cVar) {
        return this.f64132e.a("Mean background extraction", new c(j10, this, coroutineContext, null), cVar);
    }

    private final Object c(CoroutineContext coroutineContext, Object obj, Bitmap bitmap, jc.c cVar) {
        if (bitmap != null) {
            ImageUtilsKt.recycleSafely(bitmap);
        }
        Object objWithContext = BuildersKt.withContext(coroutineContext.plus(io.bidmachine.rendering.internal.g.f63965i.a().e()), new a(obj, this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }
}
