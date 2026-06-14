package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f64179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f64180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.meanbackground.a f64181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.meanbackground.b f64182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f64183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f64184f;

    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f64185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f64186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f64187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f64188d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f64190f;

        a(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64188d = obj;
            this.f64190f |= Integer.MIN_VALUE;
            return k.this.a(null, null, this);
        }
    }

    static final class b extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f64192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f64193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Rect f64194d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Bitmap f64195e;

        static final class a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f64196a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f64197b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ k f64198c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Rect f64199d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ CoroutineContext f64200e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Bitmap f64201f;

            /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.k$b$a$a, reason: collision with other inner class name */
            static final class C0882a extends SuspendLambda implements p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f64202a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ k f64203b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Bitmap f64204c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ Rect f64205d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0882a(k kVar, Bitmap bitmap, Rect rect, jc.c cVar) {
                    super(2, cVar);
                    this.f64203b = kVar;
                    this.f64204c = bitmap;
                    this.f64205d = rect;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(s sVar, jc.c cVar) {
                    return ((C0882a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c create(Object obj, jc.c cVar) {
                    return new C0882a(this.f64203b, this.f64204c, this.f64205d, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f64202a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxInt(this.f64203b.f64183e.a(this.f64204c, this.f64205d));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k kVar, Rect rect, CoroutineContext coroutineContext, Bitmap bitmap, jc.c cVar) {
                super(2, cVar);
                this.f64198c = kVar;
                this.f64199d = rect;
                this.f64200e = coroutineContext;
                this.f64201f = bitmap;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                a aVar = new a(this.f64198c, this.f64199d, this.f64200e, this.f64201f, cVar);
                aVar.f64197b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f64196a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    s sVar = (s) this.f64197b;
                    List listA = this.f64198c.f64182d.a(this.f64199d);
                    CoroutineContext coroutineContext = this.f64200e;
                    k kVar = this.f64198c;
                    Bitmap bitmap = this.f64201f;
                    ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(listA, 10));
                    Iterator it = listA.iterator();
                    while (it.hasNext()) {
                        arrayList.add(BuildersKt__Builders_commonKt.async$default(sVar, coroutineContext.plus(io.bidmachine.rendering.internal.g.f63965i.a().b()), null, new C0882a(kVar, bitmap, (Rect) it.next(), null), 2, null));
                    }
                    this.f64196a = 1;
                    obj = AwaitKt.awaitAll(arrayList, this);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CoroutineContext coroutineContext, k kVar, Rect rect, Bitmap bitmap, jc.c cVar) {
            super(1, cVar);
            this.f64192b = coroutineContext;
            this.f64193c = kVar;
            this.f64194d = rect;
            this.f64195e = bitmap;
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c cVar) {
            return ((b) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(jc.c cVar) {
            return new b(this.f64192b, this.f64193c, this.f64194d, this.f64195e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64191a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = this.f64192b;
                a aVar = new a(this.f64193c, this.f64194d, coroutineContext, this.f64195e, null);
                this.f64191a = 1;
                obj = BuildersKt.withContext(coroutineContext, aVar, this);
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

    static final class c extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64206a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Bitmap f64208c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Bitmap bitmap, jc.c cVar) {
            super(1, cVar);
            this.f64208c = bitmap;
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c cVar) {
            return ((c) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(jc.c cVar) {
            return k.this.new c(this.f64208c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64206a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.bidmachine.rendering.internal.meanbackground.a aVar = k.this.f64181c;
                Bitmap bitmap = this.f64208c;
                this.f64206a = 1;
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
        int f64209a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f64211c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(View view, jc.c cVar) {
            super(1, cVar);
            this.f64211c = view;
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c cVar) {
            return ((d) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(jc.c cVar) {
            return k.this.new d(this.f64211c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64209a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                o oVar = k.this.f64180b;
                View viewA = k.this.f64179a.a(this.f64211c);
                this.f64209a = 1;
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

    public k(n viewExtractor, o viewScreenshot, io.bidmachine.rendering.internal.meanbackground.a contentBoundsScanner, io.bidmachine.rendering.internal.meanbackground.b contentCornerExtractor, i meanColorCalculator, l performanceMeasurer) {
        Intrinsics.checkNotNullParameter(viewExtractor, "viewExtractor");
        Intrinsics.checkNotNullParameter(viewScreenshot, "viewScreenshot");
        Intrinsics.checkNotNullParameter(contentBoundsScanner, "contentBoundsScanner");
        Intrinsics.checkNotNullParameter(contentCornerExtractor, "contentCornerExtractor");
        Intrinsics.checkNotNullParameter(meanColorCalculator, "meanColorCalculator");
        Intrinsics.checkNotNullParameter(performanceMeasurer, "performanceMeasurer");
        this.f64179a = viewExtractor;
        this.f64180b = viewScreenshot;
        this.f64181c = contentBoundsScanner;
        this.f64182d = contentCornerExtractor;
        this.f64183e = meanColorCalculator;
        this.f64184f = performanceMeasurer;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // io.bidmachine.rendering.internal.meanbackground.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.CoroutineContext r16, android.view.View r17, jc.c r18) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.meanbackground.k.a(kotlin.coroutines.CoroutineContext, android.view.View, jc.c):java.lang.Object");
    }
}
