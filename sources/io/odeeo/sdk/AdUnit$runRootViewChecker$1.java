package io.odeeo.sdk;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$runRootViewChecker$1", f = "AdUnit.kt", i = {}, l = {676}, m = "invokeSuspend", n = {}, s = {})
public final class AdUnit$runRootViewChecker$1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdUnitBase<?> f76542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdUnit f76543c;

    /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$runRootViewChecker$1$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$runRootViewChecker$1$3", f = "AdUnit.kt", i = {}, l = {677}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f76545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AdUnit f76546c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AdUnit adUnit, jc.c<? super AnonymousClass3> cVar) {
            super(2, cVar);
            this.f76546c = adUnit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.f76546c, cVar);
            anonymousClass3.f76545b = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (jc.c<? super kotlin.m>) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76544a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z10 = this.f76545b;
                AdUnit adUnit = this.f76546c;
                this.f76544a = 1;
                if (adUnit.processCoverageStatus$odeeoSdk_release(z10, this) == coroutine_suspended) {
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

        @Nullable
        public final Object invoke(boolean z10, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass3) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnit$runRootViewChecker$1(AdUnitBase<?> adUnitBase, AdUnit adUnit, jc.c<? super AdUnit$runRootViewChecker$1> cVar) {
        super(2, cVar);
        this.f76542b = adUnitBase;
        this.f76543c = adUnit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdUnit$runRootViewChecker$1(this.f76542b, this.f76543c, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        final kotlinx.coroutines.flow.e coverageStatusStateFlow;
        final kotlinx.coroutines.flow.e eVarDistinctUntilChanged;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f76541a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            io.odeeo.internal.l2.j rootViewChecker$odeeoSdk_release = this.f76542b.getRootViewChecker$odeeoSdk_release();
            if (rootViewChecker$odeeoSdk_release != null && (coverageStatusStateFlow = rootViewChecker$odeeoSdk_release.getCoverageStatusStateFlow()) != null && (eVarDistinctUntilChanged = FlowKt.distinctUntilChanged(new kotlinx.coroutines.flow.e() { // from class: io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$map$1

                /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.f {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ kotlinx.coroutines.flow.f f76555a;

                    /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$map$1$2", f = "AdUnit.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public /* synthetic */ Object f76556a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public int f76557b;

                        public AnonymousClass1(jc.c cVar) {
                            super(cVar);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.f76556a = obj;
                            this.f76557b |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(kotlinx.coroutines.flow.f fVar) {
                        this.f76555a = fVar;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.f
                    @org.jetbrains.annotations.Nullable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull jc.c r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$map$1$2$1 r0 = (io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.f76557b
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.f76557b = r1
                            goto L18
                        L13:
                            io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$map$1$2$1 r0 = new io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$map$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.f76556a
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                            int r2 = r0.f76557b
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.throwOnFailure(r6)
                            goto L47
                        L29:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L31:
                            kotlin.ResultKt.throwOnFailure(r6)
                            kotlinx.coroutines.flow.f r6 = r4.f76555a
                            io.odeeo.internal.l2.j$a r5 = (io.odeeo.internal.l2.j.a) r5
                            boolean r5 = r5 instanceof io.odeeo.internal.l2.j.a.b
                            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                            r0.f76557b = r3
                            java.lang.Object r5 = r6.emit(r5, r0)
                            if (r5 != r1) goto L47
                            return r1
                        L47:
                            kotlin.m r5 = kotlin.m.f77947a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, jc.c):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.e
                @Nullable
                public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull jc.c cVar) {
                    Object objCollect = coverageStatusStateFlow.collect(new AnonymousClass2(fVar), cVar);
                    return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
                }
            })) != null) {
                final AdUnit adUnit = this.f76543c;
                kotlinx.coroutines.flow.e eVar = new kotlinx.coroutines.flow.e() { // from class: io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.f {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ kotlinx.coroutines.flow.f f76549a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ AdUnit f76550b;

                        /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$filter$1$2", f = "AdUnit.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public /* synthetic */ Object f76551a;

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public int f76552b;

                            public AnonymousClass1(jc.c cVar) {
                                super(cVar);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.f76551a = obj;
                                this.f76552b |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(kotlinx.coroutines.flow.f fVar, AdUnit adUnit) {
                            this.f76549a = fVar;
                            this.f76550b = adUnit;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.f
                        @org.jetbrains.annotations.Nullable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull jc.c r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.f76552b
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.f76552b = r1
                                goto L18
                            L13:
                                io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$filter$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.f76551a
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                                int r2 = r0.f76552b
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.throwOnFailure(r6)
                                goto L4d
                            L29:
                                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                                r5.<init>(r6)
                                throw r5
                            L31:
                                kotlin.ResultKt.throwOnFailure(r6)
                                kotlinx.coroutines.flow.f r6 = r4.f76549a
                                r2 = r5
                                java.lang.Boolean r2 = (java.lang.Boolean) r2
                                r2.booleanValue()
                                io.odeeo.sdk.AdUnit r2 = r4.f76550b
                                boolean r2 = io.odeeo.sdk.AdUnit.access$shouldProcessCoverage(r2)
                                if (r2 == 0) goto L4d
                                r0.f76552b = r3
                                java.lang.Object r5 = r6.emit(r5, r0)
                                if (r5 != r1) goto L4d
                                return r1
                            L4d:
                                kotlin.m r5 = kotlin.m.f77947a
                                return r5
                            */
                            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.AdUnit$runRootViewChecker$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, jc.c):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.e
                    @Nullable
                    public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull jc.c cVar) {
                        Object objCollect = eVarDistinctUntilChanged.collect(new AnonymousClass2(fVar, adUnit), cVar);
                        return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
                    }
                };
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.f76543c, null);
                this.f76541a = 1;
                if (FlowKt.collectLatest(eVar, anonymousClass3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return kotlin.m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((AdUnit$runRootViewChecker$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
