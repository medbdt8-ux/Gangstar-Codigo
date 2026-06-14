package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f64159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f64160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.meanbackground.a f64161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f64162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f64163e;

    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f64164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f64165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f64166c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f64168e;

        a(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64166c = obj;
            this.f64168e |= Integer.MIN_VALUE;
            return j.this.a(null, null, this);
        }
    }

    static final class b extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64169a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Bitmap f64171c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Rect f64172d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Bitmap bitmap, Rect rect, jc.c cVar) {
            super(1, cVar);
            this.f64171c = bitmap;
            this.f64172d = rect;
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c cVar) {
            return ((b) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(jc.c cVar) {
            return j.this.new b(this.f64171c, this.f64172d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f64169a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(j.this.f64162d.a(this.f64171c, this.f64172d));
        }
    }

    static final class c extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64173a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Bitmap f64175c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Bitmap bitmap, jc.c cVar) {
            super(1, cVar);
            this.f64175c = bitmap;
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c cVar) {
            return ((c) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(jc.c cVar) {
            return j.this.new c(this.f64175c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64173a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.bidmachine.rendering.internal.meanbackground.a aVar = j.this.f64161c;
                Bitmap bitmap = this.f64175c;
                this.f64173a = 1;
                obj = io.bidmachine.rendering.internal.meanbackground.a.a(aVar, bitmap, (Rect) null, this, 2, (Object) null);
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

    static final class d extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64176a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f64178c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(View view, jc.c cVar) {
            super(1, cVar);
            this.f64178c = view;
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c cVar) {
            return ((d) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(jc.c cVar) {
            return j.this.new d(this.f64178c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64176a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                o oVar = j.this.f64160b;
                View viewA = j.this.f64159a.a(this.f64178c);
                this.f64176a = 1;
                obj = oVar.b(viewA, this);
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

    public j(n viewExtractor, o viewScreenshot, io.bidmachine.rendering.internal.meanbackground.a contentBoundsScanner, i meanColorCalculator, l performanceMeasurer) {
        Intrinsics.checkNotNullParameter(viewExtractor, "viewExtractor");
        Intrinsics.checkNotNullParameter(viewScreenshot, "viewScreenshot");
        Intrinsics.checkNotNullParameter(contentBoundsScanner, "contentBoundsScanner");
        Intrinsics.checkNotNullParameter(meanColorCalculator, "meanColorCalculator");
        Intrinsics.checkNotNullParameter(performanceMeasurer, "performanceMeasurer");
        this.f64159a = viewExtractor;
        this.f64160b = viewScreenshot;
        this.f64161c = contentBoundsScanner;
        this.f64162d = meanColorCalculator;
        this.f64163e = performanceMeasurer;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.rendering.internal.meanbackground.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.CoroutineContext r9, android.view.View r10, jc.c r11) {
        /*
            r8 = this;
            boolean r9 = r11 instanceof io.bidmachine.rendering.internal.meanbackground.j.a
            if (r9 == 0) goto L13
            r9 = r11
            io.bidmachine.rendering.internal.meanbackground.j$a r9 = (io.bidmachine.rendering.internal.meanbackground.j.a) r9
            int r0 = r9.f64168e
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r9.f64168e = r0
            goto L18
        L13:
            io.bidmachine.rendering.internal.meanbackground.j$a r9 = new io.bidmachine.rendering.internal.meanbackground.j$a
            r9.<init>(r11)
        L18:
            java.lang.Object r11 = r9.f64166c
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r9.f64168e
            r2 = 2
            r3 = 3
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L52
            if (r1 == r4) goto L49
            if (r1 == r2) goto L3d
            if (r1 != r3) goto L35
            java.lang.Object r9 = r9.f64164a
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lae
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            java.lang.Object r10 = r9.f64165b
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            java.lang.Object r1 = r9.f64164a
            io.bidmachine.rendering.internal.meanbackground.j r1 = (io.bidmachine.rendering.internal.meanbackground.j) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8d
        L49:
            java.lang.Object r10 = r9.f64164a
            io.bidmachine.rendering.internal.meanbackground.j r10 = (io.bidmachine.rendering.internal.meanbackground.j) r10
            kotlin.ResultKt.throwOnFailure(r11)
            r1 = r10
            goto L6a
        L52:
            kotlin.ResultKt.throwOnFailure(r11)
            io.bidmachine.rendering.internal.meanbackground.l r11 = r8.f64163e
            io.bidmachine.rendering.internal.meanbackground.j$d r1 = new io.bidmachine.rendering.internal.meanbackground.j$d
            r1.<init>(r10, r5)
            r9.f64164a = r8
            r9.f64168e = r4
            java.lang.String r10 = "Screenshot"
            java.lang.Object r11 = r11.a(r10, r1, r9)
            if (r11 != r0) goto L69
            return r0
        L69:
            r1 = r8
        L6a:
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            if (r11 != 0) goto L74
            io.bidmachine.rendering.internal.meanbackground.f$a r9 = new io.bidmachine.rendering.internal.meanbackground.f$a
            r9.<init>(r5, r5, r3, r5)
            return r9
        L74:
            io.bidmachine.rendering.internal.meanbackground.l r10 = r1.f64163e
            io.bidmachine.rendering.internal.meanbackground.j$c r6 = new io.bidmachine.rendering.internal.meanbackground.j$c
            r6.<init>(r11, r5)
            r9.f64164a = r1
            r9.f64165b = r11
            r9.f64168e = r2
            java.lang.String r2 = "Scan bounds"
            java.lang.Object r10 = r10.a(r2, r6, r9)
            if (r10 != r0) goto L8a
            return r0
        L8a:
            r7 = r11
            r11 = r10
            r10 = r7
        L8d:
            android.graphics.Rect r11 = (android.graphics.Rect) r11
            if (r11 != 0) goto L97
            io.bidmachine.rendering.internal.meanbackground.f$a r9 = new io.bidmachine.rendering.internal.meanbackground.f$a
            r9.<init>(r5, r10, r4, r5)
            return r9
        L97:
            io.bidmachine.rendering.internal.meanbackground.l r2 = r1.f64163e
            io.bidmachine.rendering.internal.meanbackground.j$b r4 = new io.bidmachine.rendering.internal.meanbackground.j$b
            r4.<init>(r10, r11, r5)
            r9.f64164a = r10
            r9.f64165b = r5
            r9.f64168e = r3
            java.lang.String r11 = "Mean color"
            java.lang.Object r11 = r2.a(r11, r4, r9)
            if (r11 != r0) goto Lad
            return r0
        Lad:
            r9 = r10
        Lae:
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            io.bidmachine.rendering.internal.meanbackground.f$a r11 = new io.bidmachine.rendering.internal.meanbackground.f$a
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
            r11.<init>(r10, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.meanbackground.j.a(kotlin.coroutines.CoroutineContext, android.view.View, jc.c):java.lang.Object");
    }
}
