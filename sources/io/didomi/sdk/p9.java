package io.didomi.sdk;

import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class p9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f67222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final i8 f67223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f67224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Bitmap> f67227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Boolean> f67228g;

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.resources.LogoProvider", f = "LogoProvider.kt", i = {0}, l = {64}, m = "loadLogoFromUrl", n = {"this"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f67229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f67230b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f67232d;

        a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f67230b = obj;
            this.f67232d |= Integer.MIN_VALUE;
            return p9.this.a(this);
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g1 f67233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p9 f67234b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g1 g1Var, p9 p9Var) {
            super(0);
            this.f67233a = g1Var;
            this.f67234b = p9Var;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(this.f67233a.a(this.f67234b.f67222a.b().a().i()));
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return p9.this.f67222a.b().a().i();
        }
    }

    static final class d extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc.a f67236a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(oc.a aVar) {
            super(1);
            this.f67236a = aVar;
        }

        public final void a(Boolean bool) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                this.f67236a.invoke();
            }
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Boolean) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class e implements Observer, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ oc.l f67237a;

        e(oc.l function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f67237a = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof kotlin.jvm.internal.m)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((kotlin.jvm.internal.m) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.m
        @NotNull
        public final kotlin.d getFunctionDelegate() {
            return this.f67237a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f67237a.invoke(obj);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.resources.LogoProvider$updateLogo$2", f = "LogoProvider.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67238a;

        f(jc.c<? super f> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((f) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return p9.this.new f(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f67238a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p9 p9Var = p9.this;
                this.f67238a = 1;
                if (p9Var.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    public p9(@NotNull n0 configurationRepository, @NotNull g1 contextHelper, @NotNull i8 imageUrlLoader, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(imageUrlLoader, "imageUrlLoader");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f67222a = configurationRepository;
        this.f67223b = imageUrlLoader;
        this.f67224c = coroutineDispatcher;
        this.f67225d = kotlin.g.lazy(new b(contextHelper, this));
        this.f67226e = kotlin.g.lazy(new c());
        this.f67227f = new MutableLiveData<>();
        this.f67228g = new MutableLiveData<>();
    }

    private final String b() {
        return (String) this.f67226e.getValue();
    }

    private final int a() {
        return ((Number) this.f67225d.getValue()).intValue();
    }

    @NotNull
    public final Object a(@NotNull LifecycleOwner lifecycleOwner, @NotNull oc.l onBitmap, @NotNull oc.l onResource, @NotNull oc.a onNoLogo) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onBitmap, "onBitmap");
        Intrinsics.checkNotNullParameter(onResource, "onResource");
        Intrinsics.checkNotNullParameter(onNoLogo, "onNoLogo");
        if (a() != 0) {
            onResource.invoke(Integer.valueOf(a()));
            return kotlin.m.f77947a;
        }
        Bitmap value = this.f67227f.getValue();
        if (value != null) {
            onBitmap.invoke(value);
        } else {
            value = null;
        }
        if (value != null) {
            return kotlin.m.f77947a;
        }
        if (Intrinsics.areEqual(this.f67228g.getValue(), Boolean.TRUE)) {
            onNoLogo.invoke();
            return kotlin.m.f77947a;
        }
        if (he.e(b())) {
            a(lifecycleOwner, onBitmap, onNoLogo);
            return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f67224c), null, null, new f(null), 3, null);
        }
        onNoLogo.invoke();
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(jc.c<? super kotlin.m> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.didomi.sdk.p9.a
            if (r0 == 0) goto L13
            r0 = r6
            io.didomi.sdk.p9$a r0 = (io.didomi.sdk.p9.a) r0
            int r1 = r0.f67232d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67232d = r1
            goto L18
        L13:
            io.didomi.sdk.p9$a r0 = new io.didomi.sdk.p9$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f67230b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f67232d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.f67229a
            io.didomi.sdk.p9 r0 = (io.didomi.sdk.p9) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            io.didomi.sdk.i8 r6 = r5.f67223b
            io.didomi.sdk.i8$a r2 = new io.didomi.sdk.i8$a
            java.lang.String r4 = r5.b()
            r2.<init>(r4)
            r0.f67229a = r5
            r0.f67232d = r3
            java.lang.Object r6 = r6.b(r2, r0)
            if (r6 != r1) goto L4e
            return r1
        L4e:
            r0 = r5
        L4f:
            io.didomi.sdk.e0 r6 = (io.didomi.sdk.e0) r6
            boolean r1 = r6.c()
            if (r1 == 0) goto L7d
            java.lang.String r1 = r0.b()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Error loading logo from "
            r2.append(r4)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.Throwable r6 = r6.a()
            io.didomi.sdk.Log.e(r1, r6)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r6 = r0.f67228g
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            r6.postValue(r0)
            goto L86
        L7d:
            androidx.lifecycle.MutableLiveData<android.graphics.Bitmap> r0 = r0.f67227f
            java.lang.Object r6 = r6.b()
            r0.postValue(r6)
        L86:
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.p9.a(jc.c):java.lang.Object");
    }

    private final void a(LifecycleOwner lifecycleOwner, oc.l lVar, oc.a aVar) {
        this.f67227f.observe(lifecycleOwner, new e(lVar));
        this.f67228g.observe(lifecycleOwner, new e(new d(aVar)));
    }

    public final void a(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f67227f.removeObservers(lifecycleOwner);
        this.f67228g.removeObservers(lifecycleOwner);
    }
}
