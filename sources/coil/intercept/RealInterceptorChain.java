package coil.intercept;

import coil.EventListener;
import coil.intercept.b;
import coil.request.ImageRequest;
import coil.request.e;
import coil.size.Size;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class RealInterceptorChain implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageRequest f5581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f5582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ImageRequest f5584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f5585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final EventListener f5586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f5587g;

    /* JADX INFO: renamed from: coil.intercept.RealInterceptorChain$proceed$1, reason: invalid class name */
    @c(c = "coil.intercept.RealInterceptorChain", f = "RealInterceptorChain.kt", i = {0, 0}, l = {25}, m = "proceed", n = {"this", "interceptor"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RealInterceptorChain.this.proceed(null, this);
        }
    }

    public RealInterceptorChain(@NotNull ImageRequest imageRequest, @NotNull List<? extends b> list, int i10, @NotNull ImageRequest imageRequest2, @NotNull Size size, @NotNull EventListener eventListener, boolean z10) {
        this.f5581a = imageRequest;
        this.f5582b = list;
        this.f5583c = i10;
        this.f5584d = imageRequest2;
        this.f5585e = size;
        this.f5586f = eventListener;
        this.f5587g = z10;
    }

    private final void a(ImageRequest imageRequest, b bVar) {
        if (imageRequest.getContext() != this.f5581a.getContext()) {
            throw new IllegalStateException(("Interceptor '" + bVar + "' cannot modify the request's context.").toString());
        }
        if (imageRequest.getData() == e.f5787a) {
            throw new IllegalStateException(("Interceptor '" + bVar + "' cannot set the request's data to null.").toString());
        }
        if (imageRequest.getTarget() != this.f5581a.getTarget()) {
            throw new IllegalStateException(("Interceptor '" + bVar + "' cannot modify the request's target.").toString());
        }
        if (imageRequest.getLifecycle() != this.f5581a.getLifecycle()) {
            throw new IllegalStateException(("Interceptor '" + bVar + "' cannot modify the request's lifecycle.").toString());
        }
        if (imageRequest.getSizeResolver() == this.f5581a.getSizeResolver()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + bVar + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    private final RealInterceptorChain b(int i10, ImageRequest imageRequest, Size size) {
        return new RealInterceptorChain(this.f5581a, this.f5582b, i10, imageRequest, size, this.f5586f, this.f5587g);
    }

    static /* synthetic */ RealInterceptorChain c(RealInterceptorChain realInterceptorChain, int i10, ImageRequest imageRequest, Size size, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = realInterceptorChain.f5583c;
        }
        if ((i11 & 2) != 0) {
            imageRequest = realInterceptorChain.getRequest();
        }
        if ((i11 & 4) != 0) {
            size = realInterceptorChain.getSize();
        }
        return realInterceptorChain.b(i10, imageRequest, size);
    }

    @NotNull
    public final EventListener getEventListener() {
        return this.f5586f;
    }

    public final int getIndex() {
        return this.f5583c;
    }

    @NotNull
    public final ImageRequest getInitialRequest() {
        return this.f5581a;
    }

    @NotNull
    public final List<b> getInterceptors() {
        return this.f5582b;
    }

    @Override // coil.intercept.b.a
    @NotNull
    public ImageRequest getRequest() {
        return this.f5584d;
    }

    @Override // coil.intercept.b.a
    @NotNull
    public Size getSize() {
        return this.f5585e;
    }

    public final boolean isPlaceholderCached() {
        return this.f5587g;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil.intercept.b.a
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object proceed(@org.jetbrains.annotations.NotNull coil.request.ImageRequest r12, @org.jetbrains.annotations.NotNull jc.c<? super coil.request.d> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof coil.intercept.RealInterceptorChain.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            coil.intercept.RealInterceptorChain$proceed$1 r0 = (coil.intercept.RealInterceptorChain.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.intercept.RealInterceptorChain$proceed$1 r0 = new coil.intercept.RealInterceptorChain$proceed$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r12 = r0.L$1
            coil.intercept.b r12 = (coil.intercept.b) r12
            java.lang.Object r0 = r0.L$0
            coil.intercept.RealInterceptorChain r0 = (coil.intercept.RealInterceptorChain) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L74
        L31:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L39:
            kotlin.ResultKt.throwOnFailure(r13)
            int r13 = r11.f5583c
            if (r13 <= 0) goto L4c
            java.util.List r2 = r11.f5582b
            int r13 = r13 - r3
            java.lang.Object r13 = r2.get(r13)
            coil.intercept.b r13 = (coil.intercept.b) r13
            r11.a(r12, r13)
        L4c:
            java.util.List r13 = r11.f5582b
            int r2 = r11.f5583c
            java.lang.Object r13 = r13.get(r2)
            coil.intercept.b r13 = (coil.intercept.b) r13
            int r2 = r11.f5583c
            int r5 = r2 + 1
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r11
            r6 = r12
            coil.intercept.RealInterceptorChain r12 = c(r4, r5, r6, r7, r8, r9)
            r0.L$0 = r11
            r0.L$1 = r13
            r0.label = r3
            java.lang.Object r12 = r13.intercept(r12, r0)
            if (r12 != r1) goto L70
            return r1
        L70:
            r0 = r11
            r10 = r13
            r13 = r12
            r12 = r10
        L74:
            coil.request.d r13 = (coil.request.d) r13
            coil.request.ImageRequest r1 = r13.getRequest()
            r0.a(r1, r12)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.RealInterceptorChain.proceed(coil.request.ImageRequest, jc.c):java.lang.Object");
    }

    @Override // coil.intercept.b.a
    @NotNull
    public RealInterceptorChain withSize(@NotNull Size size) {
        return c(this, 0, null, size, 3, null);
    }
}
