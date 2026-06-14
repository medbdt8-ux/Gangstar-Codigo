package io.bidmachine.cache;

import aa.k;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.UtilsKt;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v9.b0;
import v9.c0;
import v9.d;
import v9.e0;
import v9.t;

/* JADX INFO: loaded from: classes9.dex */
public final class AdaptiveResourcesCacheParamsAdapter implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineDispatcher f56412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.a f56413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f56414c;

    /* JADX INFO: renamed from: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$1, reason: invalid class name */
    @c(c = "io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter", f = "AdaptiveResourcesCacheParamsAdapter.kt", i = {}, l = {37}, m = "getCacheParams", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return AdaptiveResourcesCacheParamsAdapter.this.getCacheParams((k) null, (jc.c<? super Map<String, ? extends Object>>) this);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$10, reason: invalid class name */
    @c(c = "io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter", f = "AdaptiveResourcesCacheParamsAdapter.kt", i = {0, 0, 0, 0, 0}, l = {TokenParametersOuterClass$TokenParameters.APPSETID_FIELD_NUMBER}, m = "getCacheParams", n = {"this", "cacheManager", "destination$iv$iv", "element", "sequence"}, s = {"L$0", "L$1", "L$2", "L$4", "I$0"})
    static final class AnonymousClass10 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass10(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdaptiveResourcesCacheParamsAdapter.this.b(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$4, reason: invalid class name */
    @c(c = "io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter", f = "AdaptiveResourcesCacheParamsAdapter.kt", i = {}, l = {45}, m = "getCacheParams", n = {}, s = {})
    static final class AnonymousClass4 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass4(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdaptiveResourcesCacheParamsAdapter.this.d(null, this);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$6, reason: invalid class name */
    @c(c = "io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter", f = "AdaptiveResourcesCacheParamsAdapter.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {57, 59}, m = "getCacheParams", n = {"this", "$this$getCacheParams", "cacheManager", "$this$getCacheParams_u24lambda_u246", "this", "cacheManager", "destination$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$3"})
    static final class AnonymousClass6 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass6(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdaptiveResourcesCacheParamsAdapter.this.c(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$8, reason: invalid class name */
    @c(c = "io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter", f = "AdaptiveResourcesCacheParamsAdapter.kt", i = {0, 0, 0, 0}, l = {65, 66}, m = "getCacheParams", n = {"this", "$this$getCacheParams", "cacheManager", "$this$getCacheParams_u24lambda_u247"}, s = {"L$0", "L$1", "L$2", "L$4"})
    static final class AnonymousClass8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass8(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdaptiveResourcesCacheParamsAdapter.this.a(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdaptiveResourcesCacheParamsAdapter(@Nullable oc.a aVar) {
        this(null, aVar, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.bidmachine.rendering.model.AdPhaseParams r9, io.bidmachine.util.cache.MediaFileCacheManager r10, jc.c r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.AnonymousClass8
            if (r0 == 0) goto L13
            r0 = r11
            io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$8 r0 = (io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.AnonymousClass8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$8 r0 = new io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$8
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5c
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r9 = r0.L$1
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r0.L$0
            java.util.List r10 = (java.util.List) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lac
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            java.lang.Object r9 = r0.L$5
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r0.L$4
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r2 = r0.L$3
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.L$2
            io.bidmachine.util.cache.MediaFileCacheManager r4 = (io.bidmachine.util.cache.MediaFileCacheManager) r4
            java.lang.Object r5 = r0.L$1
            io.bidmachine.rendering.model.AdPhaseParams r5 = (io.bidmachine.rendering.model.AdPhaseParams) r5
            java.lang.Object r6 = r0.L$0
            io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter r6 = (io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter) r6
            kotlin.ResultKt.throwOnFailure(r11)
            r7 = r2
            r2 = r11
            r11 = r7
            goto L85
        L5c:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.List r11 = kotlin.collections.b0.createListBuilder()
            java.util.List r2 = r9.getAdsList()
            int r5 = r9.getSequence()
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r10
            r0.L$3 = r11
            r0.L$4 = r11
            r0.L$5 = r11
            r0.label = r4
            java.lang.Object r2 = r8.b(r2, r5, r10, r0)
            if (r2 != r1) goto L80
            return r1
        L80:
            r6 = r8
            r5 = r9
            r4 = r10
            r9 = r11
            r10 = r9
        L85:
            java.util.Collection r2 = (java.util.Collection) r2
            r9.addAll(r2)
            java.util.List r9 = r5.getControlsList()
            int r2 = r5.getSequence()
            r0.L$0 = r11
            r0.L$1 = r10
            r5 = 0
            r0.L$2 = r5
            r0.L$3 = r5
            r0.L$4 = r5
            r0.L$5 = r5
            r0.label = r3
            java.lang.Object r9 = r6.b(r9, r2, r4, r0)
            if (r9 != r1) goto La8
            return r1
        La8:
            r7 = r11
            r11 = r9
            r9 = r10
            r10 = r7
        Lac:
            java.util.Collection r11 = (java.util.Collection) r11
            r9.addAll(r11)
            java.util.List r9 = kotlin.collections.b0.build(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.a(io.bidmachine.rendering.model.AdPhaseParams, io.bidmachine.util.cache.MediaFileCacheManager, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae A[LOOP:0: B:22:0x00a8->B:24:0x00ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008e -> B:21:0x0097). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.util.List r26, int r27, io.bidmachine.util.cache.MediaFileCacheManager r28, jc.c r29) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.b(java.util.List, int, io.bidmachine.util.cache.MediaFileCacheManager, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00d7 -> B:30:0x00da). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(v9.a r10, io.bidmachine.util.cache.MediaFileCacheManager r11, jc.c r12) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.c(v9.a, io.bidmachine.util.cache.MediaFileCacheManager, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(v9.a r5, jc.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.AnonymousClass4
            if (r0 == 0) goto L13
            r0 = r6
            io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$4 r0 = (io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.AnonymousClass4) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$4 r0 = new io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$4
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            oc.a r6 = r4.f56413b
            if (r6 == 0) goto L4c
            java.lang.Object r6 = r6.invoke()
            io.bidmachine.util.cache.MediaFileCacheManager r6 = (io.bidmachine.util.cache.MediaFileCacheManager) r6
            if (r6 == 0) goto L4c
            r0.label = r3
            java.lang.Object r6 = r4.c(r5, r6, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            java.util.List r6 = (java.util.List) r6
            goto L4d
        L4c:
            r6 = 0
        L4d:
            java.util.Map r5 = kotlin.collections.o0.createMapBuilder()
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L62
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5d
            goto L62
        L5d:
            java.lang.String r0 = "adaptive_resources_cache"
            r5.put(r0, r6)
        L62:
            java.util.Map r5 = kotlin.collections.o0.build(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.d(v9.a, jc.c):java.lang.Object");
    }

    private final s e() {
        return (s) this.f56414c.getValue();
    }

    private final Set f(AdElementParams adElementParams) {
        d source;
        v9.s image;
        b0 resource;
        c0 source2;
        c0 source3;
        Set setCreateSetBuilder = s0.createSetBuilder();
        b0 resource2 = adElementParams.getResource();
        if (resource2 != null && (source3 = resource2.getSource()) != null) {
            e0 e0Var = (source3 instanceof e0 ? source3 : null) != null ? (e0) source3 : null;
            if (e0Var != null) {
                setCreateSetBuilder.addAll(e0Var.getUrls());
            }
        }
        String source4 = adElementParams.getSource();
        if (source4 != null) {
            if (!UtilsKt.isHttpUrl(source4)) {
                source4 = null;
            }
            if (source4 != null) {
                setCreateSetBuilder.add(source4);
            }
        }
        String placeholder = adElementParams.getPlaceholder();
        if (placeholder != null) {
            if (!UtilsKt.isHttpUrl(placeholder)) {
                placeholder = null;
            }
            if (placeholder != null) {
                setCreateSetBuilder.add(placeholder);
            }
        }
        v9.c background = adElementParams.getAppearanceParams().getBackground();
        if (background != null && (source = background.getSource()) != null) {
            t tVar = (source instanceof t ? source : null) != null ? (t) source : null;
            if (tVar != null && (image = tVar.getImage()) != null && (resource = image.getResource()) != null && (source2 = resource.getSource()) != null) {
                e0 e0Var2 = (source2 instanceof e0 ? source2 : null) != null ? (e0) source2 : null;
                if (e0Var2 != null) {
                    setCreateSetBuilder.addAll(e0Var2.getUrls());
                }
            }
        }
        return s0.build(setCreateSetBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(io.bidmachine.rendering.model.AdElementParams r11, io.bidmachine.util.cache.MediaFileCacheManager r12, jc.c r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getMetaData$1
            if (r0 == 0) goto L13
            r0 = r13
            io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getMetaData$1 r0 = (io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getMetaData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getMetaData$1 r0 = new io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getMetaData$1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r13)
            goto L73
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.Set r11 = r10.f(r11)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r13 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.b0.collectionSizeOrDefault(r11, r2)
            r13.<init>(r2)
            java.util.Iterator r11 = r11.iterator()
        L49:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L6a
            java.lang.Object r2 = r11.next()
            java.lang.String r2 = (java.lang.String) r2
            kotlinx.coroutines.s r4 = r10.e()
            io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getMetaData$2$1 r7 = new io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getMetaData$2$1
            r5 = 0
            r7.<init>(r12, r2, r5)
            r8 = 3
            r9 = 0
            r6 = 0
            kotlinx.coroutines.Deferred r2 = kotlinx.coroutines.BuildersKt.async$default(r4, r5, r6, r7, r8, r9)
            r13.add(r2)
            goto L49
        L6a:
            r0.label = r3
            java.lang.Object r13 = kotlinx.coroutines.AwaitKt.awaitAll(r13, r0)
            if (r13 != r1) goto L73
            return r1
        L73:
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.List r11 = kotlin.collections.b0.filterNotNull(r13)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.g(io.bidmachine.rendering.model.AdElementParams, io.bidmachine.util.cache.MediaFileCacheManager, jc.c):java.lang.Object");
    }

    @Override // io.bidmachine.cache.b
    public /* bridge */ /* synthetic */ Object getCacheParams(Object obj, jc.c cVar) {
        return getCacheParams((k) obj, (jc.c<? super Map<String, ? extends Object>>) cVar);
    }

    public AdaptiveResourcesCacheParamsAdapter(@NotNull CoroutineDispatcher ioDispatcher, @Nullable oc.a aVar) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.f56412a = ioDispatcher;
        this.f56413b = aVar;
        this.f56414c = g.lazy(new oc.a() { // from class: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$coroutineScope$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final s invoke() {
                return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(this.this$0.f56412a));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getCacheParams(@org.jetbrains.annotations.NotNull aa.k r6, @org.jetbrains.annotations.NotNull jc.c<? super java.util.Map<java.lang.String, ? extends java.lang.Object>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$1 r0 = (io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$1 r0 = new io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getCacheParams$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L69
            goto L5f
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = "rendering_configuration"
            java.lang.Object r7 = r6.getObjectOrNull(r7)     // Catch: java.lang.Exception -> L69
            if (r7 == 0) goto L64
            boolean r2 = r7 instanceof io.bidmachine.protobuf.rendering.Rendering     // Catch: java.lang.Exception -> L69
            r4 = 0
            if (r2 == 0) goto L43
            r2 = r7
            goto L44
        L43:
            r2 = r4
        L44:
            if (r2 == 0) goto L49
            r4 = r7
            io.bidmachine.protobuf.rendering.Rendering r4 = (io.bidmachine.protobuf.rendering.Rendering) r4     // Catch: java.lang.Exception -> L69
        L49:
            if (r4 == 0) goto L64
            io.bidmachine.ads.networks.adaptiverendering.w r7 = new io.bidmachine.ads.networks.adaptiverendering.w     // Catch: java.lang.Exception -> L69
            r7.<init>(r6)     // Catch: java.lang.Exception -> L69
            v9.a r6 = r7.getAdParams()     // Catch: java.lang.Exception -> L69
            if (r6 == 0) goto L64
            r0.label = r3     // Catch: java.lang.Exception -> L69
            java.lang.Object r7 = r5.d(r6, r0)     // Catch: java.lang.Exception -> L69
            if (r7 != r1) goto L5f
            return r1
        L5f:
            java.util.Map r7 = (java.util.Map) r7     // Catch: java.lang.Exception -> L69
            if (r7 == 0) goto L64
            goto L6d
        L64:
            java.util.Map r7 = kotlin.collections.o0.emptyMap()     // Catch: java.lang.Exception -> L69
            goto L6d
        L69:
            java.util.Map r7 = kotlin.collections.o0.emptyMap()
        L6d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter.getCacheParams(aa.k, jc.c):java.lang.Object");
    }

    public /* synthetic */ AdaptiveResourcesCacheParamsAdapter(CoroutineDispatcher coroutineDispatcher, oc.a aVar, int i10, l lVar) {
        this((i10 & 1) != 0 ? SdkDispatchers.f64802g.getDefault().getIo() : coroutineDispatcher, aVar);
    }
}
