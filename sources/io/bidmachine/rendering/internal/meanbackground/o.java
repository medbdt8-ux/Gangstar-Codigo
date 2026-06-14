package io.bidmachine.rendering.internal.meanbackground;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.View;
import io.bidmachine.util.ImageUtilsKt;
import io.bidmachine.util.MathUtils;
import io.bidmachine.util.ViewUtilsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f64222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.g f64223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f64224c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap.Config f64225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f64226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f64227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InterfaceC0883a f64228d;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.o$a$a, reason: collision with other inner class name */
        public interface InterfaceC0883a {

            /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.o$a$a$a, reason: collision with other inner class name */
            public static final class C0884a implements InterfaceC0883a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0884a f64229a = new C0884a();

                private C0884a() {
                }

                @Override // io.bidmachine.rendering.internal.meanbackground.o.a.InterfaceC0883a
                public int a(Context context, int i10, int i11, int i12, int i13) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return i12;
                }
            }

            /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.o$a$a$b */
            public static final class b implements InterfaceC0883a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final b f64230a = new b();

                private b() {
                }

                @Override // io.bidmachine.rendering.internal.meanbackground.o.a.InterfaceC0883a
                public int a(Context context, int i10, int i11, int i12, int i13) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    float f10 = i13;
                    return (int) kotlin.ranges.m.coerceAtLeast(MathUtils.lerp(i12, f10, f10 / Math.max(i10, i11)), 0.0f);
                }
            }

            int a(Context context, int i10, int i11, int i12, int i13);
        }

        public a(Bitmap.Config bitmapConfig, int i10, int i11, InterfaceC0883a scalingStrategy) {
            Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
            Intrinsics.checkNotNullParameter(scalingStrategy, "scalingStrategy");
            this.f64225a = bitmapConfig;
            this.f64226b = i10;
            this.f64227c = i11;
            this.f64228d = scalingStrategy;
        }

        public final Bitmap.Config a() {
            return this.f64225a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f64225a == aVar.f64225a && this.f64226b == aVar.f64226b && this.f64227c == aVar.f64227c && Intrinsics.areEqual(this.f64228d, aVar.f64228d);
        }

        public int hashCode() {
            return (((((this.f64225a.hashCode() * 31) + Integer.hashCode(this.f64226b)) * 31) + Integer.hashCode(this.f64227c)) * 31) + this.f64228d.hashCode();
        }

        public String toString() {
            return "Config(bitmapConfig=" + this.f64225a + ", minDimensionPx=" + this.f64226b + ", maxDimensionPx=" + this.f64227c + ", scalingStrategy=" + this.f64228d + ')';
        }

        public final int a(Context context, int i10, int i11) {
            Intrinsics.checkNotNullParameter(context, "context");
            return this.f64228d.a(context, i10, i11, this.f64226b, this.f64227c);
        }

        public final int a(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "view.context");
            return a(context, view.getWidth(), view.getHeight());
        }

        public /* synthetic */ a(Bitmap.Config config, int i10, int i11, InterfaceC0883a interfaceC0883a, int i12, kotlin.jvm.internal.l lVar) {
            this((i12 & 1) != 0 ? Bitmap.Config.RGB_565 : config, i10, i11, (i12 & 8) != 0 ? InterfaceC0883a.C0884a.f64229a : interfaceC0883a);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64231a;

        public b(int i10) {
            this.f64231a = i10;
        }

        private final Object b(Bitmap bitmap) {
            try {
                Result.a aVar = Result.f77513a;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i10 = this.f64231a;
                if (width <= i10 && height <= i10) {
                    return Result.m8231constructorimpl(bitmap);
                }
                float f10 = i10;
                float f11 = width;
                float f12 = height;
                float fMin = Math.min(f10 / f11, f10 / f12);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (f11 * fMin), (int) (f12 * fMin), true);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(bitma…idth, scaledHeight, true)");
                if (bitmapCreateScaledBitmap != bitmap) {
                    ImageUtilsKt.recycleSafely(bitmap);
                }
                return Result.m8231constructorimpl(bitmapCreateScaledBitmap);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                return Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }

        public final Bitmap a(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Object objB = b(bitmap);
            if (Result.m8236isFailureimpl(objB)) {
                objB = null;
            }
            Bitmap bitmap2 = (Bitmap) objB;
            return bitmap2 == null ? bitmap : bitmap2;
        }
    }

    public static final class c implements s9.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CancellableContinuation f64232a;

        c(CancellableContinuation cancellableContinuation) {
            this.f64232a = cancellableContinuation;
        }

        @Override // s9.b
        public void a(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.f64232a.resumeWith(Result.m8231constructorimpl(bitmap));
        }

        @Override // s9.b
        public void a() {
            this.f64232a.resumeWith(Result.m8231constructorimpl(null));
        }
    }

    static final class d extends Lambda implements oc.l {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final d f64233l = new d();

        d() {
            super(1);
        }

        public final void a(Throwable th) {
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class e extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64234a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f64236c;

        static final class a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f64237a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f64238b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, jc.c cVar) {
                super(2, cVar);
                this.f64238b = view;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new a(this.f64238b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f64237a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    View view = this.f64238b;
                    this.f64237a = 1;
                    obj = ViewUtilsKt.awaitLayout(view, this);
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
        e(View view, jc.c cVar) {
            super(2, cVar);
            this.f64236c = view;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return o.this.new e(this.f64236c, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r6.f64234a
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L49
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3c
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                io.bidmachine.rendering.internal.meanbackground.o r7 = io.bidmachine.rendering.internal.meanbackground.o.this
                io.bidmachine.rendering.internal.g r7 = io.bidmachine.rendering.internal.meanbackground.o.b(r7)
                kotlinx.coroutines.CoroutineDispatcher r7 = r7.d()
                io.bidmachine.rendering.internal.meanbackground.o$e$a r1 = new io.bidmachine.rendering.internal.meanbackground.o$e$a
                android.view.View r5 = r6.f64236c
                r1.<init>(r5, r2)
                r6.f64234a = r4
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r6)
                if (r7 != r0) goto L3c
                return r0
            L3c:
                io.bidmachine.rendering.internal.meanbackground.o r7 = io.bidmachine.rendering.internal.meanbackground.o.this
                android.view.View r1 = r6.f64236c
                r6.f64234a = r3
                java.lang.Object r7 = io.bidmachine.rendering.internal.meanbackground.o.a(r7, r1, r6)
                if (r7 != r0) goto L49
                return r0
            L49:
                android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
                if (r7 == 0) goto L62
                io.bidmachine.rendering.internal.meanbackground.o r0 = io.bidmachine.rendering.internal.meanbackground.o.this
                android.view.View r1 = r6.f64236c
                io.bidmachine.rendering.internal.meanbackground.o$b r2 = new io.bidmachine.rendering.internal.meanbackground.o$b
                io.bidmachine.rendering.internal.meanbackground.o$a r0 = io.bidmachine.rendering.internal.meanbackground.o.a(r0)
                int r0 = r0.a(r1)
                r2.<init>(r0)
                android.graphics.Bitmap r2 = r2.a(r7)
            L62:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.meanbackground.o.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public o(a config, io.bidmachine.rendering.internal.g coroutineDispatchers, Handler handler) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f64222a = config;
        this.f64223b = coroutineDispatchers;
        this.f64224c = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object c(View view, jc.c cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        s9.a.f82533a.a(view, this.f64224c, this.f64222a.a(), new c(cancellableContinuationImpl));
        cancellableContinuationImpl.invokeOnCancellation(d.f64233l);
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result;
    }

    public final Object b(View view, jc.c cVar) {
        return BuildersKt.withContext(this.f64223b.c(), new e(view, null), cVar);
    }
}
