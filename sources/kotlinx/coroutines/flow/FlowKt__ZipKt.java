package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__ZipKt {

    public static final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f78775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f78776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ oc.q f78777c;

        public a(e eVar, e eVar2, oc.q qVar) {
            this.f78775a = eVar;
            this.f78776b = eVar2;
            this.f78777c = qVar;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object collect(f fVar, jc.c<? super kotlin.m> cVar) {
            Object objCombineInternal = CombineKt.combineInternal(fVar, new e[]{this.f78775a, this.f78776b}, FlowKt__ZipKt.a(), new FlowKt__ZipKt$combine$1$1(this.f78777c, null), cVar);
            return objCombineInternal == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCombineInternal : kotlin.m.f77947a;
        }
    }

    public static final class b implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e[] f78778a;

        public b(e[] eVarArr) {
            this.f78778a = eVarArr;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T[], java.lang.Object[]] */
        @Override // oc.a
        public final T[] invoke() {
            int length = this.f78778a.length;
            Intrinsics.reifiedOperationMarker(0, "T?");
            return new Object[length];
        }
    }

    public static final class c implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e[] f78779a;

        public c(e[] eVarArr) {
            this.f78779a = eVarArr;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T[], java.lang.Object[]] */
        @Override // oc.a
        public final T[] invoke() {
            int length = this.f78779a.length;
            Intrinsics.reifiedOperationMarker(0, "T?");
            return new Object[length];
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6", f = "Zip.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass6 extends SuspendLambda implements oc.p {
        final /* synthetic */ e[] $flows;
        final /* synthetic */ oc.q $transform;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$2", f = "Zip.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements oc.q {
            final /* synthetic */ oc.q $transform;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(oc.q qVar, jc.c<? super AnonymousClass2> cVar) {
                super(3, cVar);
                this.$transform = qVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    f fVar = (f) this.L$0;
                    Object[] objArr = (Object[]) this.L$1;
                    oc.q qVar = this.$transform;
                    this.L$0 = null;
                    this.label = 1;
                    if (qVar.invoke(fVar, objArr, this) == coroutine_suspended) {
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

            public final Object invokeSuspend$$forInline(Object obj) {
                this.$transform.invoke((f) this.L$0, (Object[]) this.L$1, this);
                return kotlin.m.f77947a;
            }

            @Override // oc.q
            public final Object invoke(f fVar, T[] tArr, jc.c<? super kotlin.m> cVar) {
                Intrinsics.needClassReification();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, cVar);
                anonymousClass2.L$0 = fVar;
                anonymousClass2.L$1 = tArr;
                return anonymousClass2.invokeSuspend(kotlin.m.f77947a);
            }
        }

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$a */
        public static final class a implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e[] f78790a;

            public a(e[] eVarArr) {
                this.f78790a = eVarArr;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T[], java.lang.Object[]] */
            @Override // oc.a
            public final T[] invoke() {
                int length = this.f78790a.length;
                Intrinsics.reifiedOperationMarker(0, "T?");
                return new Object[length];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(e[] eVarArr, oc.q qVar, jc.c<? super AnonymousClass6> cVar) {
            super(2, cVar);
            this.$flows = eVarArr;
            this.$transform = qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$flows, this.$transform, cVar);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                f fVar = (f) this.L$0;
                e[] eVarArr = this.$flows;
                Intrinsics.needClassReification();
                a aVar = new a(this.$flows);
                Intrinsics.needClassReification();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, null);
                this.label = 1;
                if (CombineKt.combineInternal(fVar, eVarArr, aVar, anonymousClass2, this) == coroutine_suspended) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            f fVar = (f) this.L$0;
            e[] eVarArr = this.$flows;
            Intrinsics.needClassReification();
            a aVar = new a(this.$flows);
            Intrinsics.needClassReification();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, null);
            InlineMarker.mark(0);
            CombineKt.combineInternal(fVar, eVarArr, aVar, anonymousClass2, this);
            InlineMarker.mark(1);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(f fVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass6) create(fVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7", f = "Zip.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass7 extends SuspendLambda implements oc.p {
        final /* synthetic */ e[] $flowArray;
        final /* synthetic */ oc.q $transform;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2", f = "Zip.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements oc.q {
            final /* synthetic */ oc.q $transform;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(oc.q qVar, jc.c<? super AnonymousClass2> cVar) {
                super(3, cVar);
                this.$transform = qVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    f fVar = (f) this.L$0;
                    Object[] objArr = (Object[]) this.L$1;
                    oc.q qVar = this.$transform;
                    this.L$0 = null;
                    this.label = 1;
                    if (qVar.invoke(fVar, objArr, this) == coroutine_suspended) {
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

            public final Object invokeSuspend$$forInline(Object obj) {
                this.$transform.invoke((f) this.L$0, (Object[]) this.L$1, this);
                return kotlin.m.f77947a;
            }

            @Override // oc.q
            public final Object invoke(f fVar, T[] tArr, jc.c<? super kotlin.m> cVar) {
                Intrinsics.needClassReification();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, cVar);
                anonymousClass2.L$0 = fVar;
                anonymousClass2.L$1 = tArr;
                return anonymousClass2.invokeSuspend(kotlin.m.f77947a);
            }
        }

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$a */
        public static final class a implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e[] f78791a;

            public a(e[] eVarArr) {
                this.f78791a = eVarArr;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T[], java.lang.Object[]] */
            @Override // oc.a
            public final T[] invoke() {
                int length = this.f78791a.length;
                Intrinsics.reifiedOperationMarker(0, "T?");
                return new Object[length];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(e[] eVarArr, oc.q qVar, jc.c<? super AnonymousClass7> cVar) {
            super(2, cVar);
            this.$flowArray = eVarArr;
            this.$transform = qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$flowArray, this.$transform, cVar);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                f fVar = (f) this.L$0;
                e[] eVarArr = this.$flowArray;
                Intrinsics.needClassReification();
                a aVar = new a(this.$flowArray);
                Intrinsics.needClassReification();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, null);
                this.label = 1;
                if (CombineKt.combineInternal(fVar, eVarArr, aVar, anonymousClass2, this) == coroutine_suspended) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            f fVar = (f) this.L$0;
            e[] eVarArr = this.$flowArray;
            Intrinsics.needClassReification();
            a aVar = new a(this.$flowArray);
            Intrinsics.needClassReification();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, null);
            InlineMarker.mark(0);
            CombineKt.combineInternal(fVar, eVarArr, aVar, anonymousClass2, this);
            InlineMarker.mark(1);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(f fVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass7) create(fVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    static final class d implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f78792a = new d();

        d() {
        }

        @Override // oc.a
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oc.a a() {
        return d.f78792a;
    }

    @NotNull
    public static final <T1, T2, R> e combine(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.q qVar) {
        return FlowKt.flowCombine(eVar, eVar2, qVar);
    }

    @NotNull
    public static final <T1, T2, R> e combineTransform(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.r rVar) {
        return FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2(new e[]{eVar, eVar2}, null, rVar));
    }

    @NotNull
    public static final <T1, T2, R> e flowCombine(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.q qVar) {
        return new a(eVar, eVar2, qVar);
    }

    @NotNull
    public static final <T1, T2, R> e flowCombineTransform(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.r rVar) {
        return FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1(new e[]{eVar, eVar2}, null, rVar));
    }

    @NotNull
    public static final <T1, T2, R> e zip(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.q qVar) {
        return CombineKt.zipImpl(eVar, eVar2, qVar);
    }

    @NotNull
    public static final <T1, T2, T3, R> e combine(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull final oc.r rVar) {
        final e[] eVarArr = {eVar, eVar2, eVar3};
        return new e() { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2, reason: invalid class name */
            @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", f = "Zip.kt", i = {}, l = {259, 258}, m = "invokeSuspend", n = {}, s = {})
            public static final class AnonymousClass2 extends SuspendLambda implements oc.q {
                final /* synthetic */ oc.r $transform$inlined;
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(jc.c cVar, oc.r rVar) {
                    super(3, cVar);
                    this.$transform$inlined = rVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    f fVar;
                    Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        fVar = (f) this.L$0;
                        Object[] objArr = (Object[]) this.L$1;
                        oc.r rVar = this.$transform$inlined;
                        Object obj2 = objArr[0];
                        Object obj3 = objArr[1];
                        Object obj4 = objArr[2];
                        this.L$0 = fVar;
                        this.label = 1;
                        InlineMarker.mark(6);
                        obj = rVar.invoke(obj2, obj3, obj4, this);
                        InlineMarker.mark(7);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            if (i10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return kotlin.m.f77947a;
                        }
                        fVar = (f) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    this.L$0 = null;
                    this.label = 2;
                    if (fVar.emit(obj, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return kotlin.m.f77947a;
                }

                @Override // oc.q
                public final Object invoke(f fVar, Object[] objArr, jc.c<? super kotlin.m> cVar) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar, this.$transform$inlined);
                    anonymousClass2.L$0 = fVar;
                    anonymousClass2.L$1 = objArr;
                    return anonymousClass2.invokeSuspend(kotlin.m.f77947a);
                }
            }

            @Override // kotlinx.coroutines.flow.e
            public Object collect(f fVar, jc.c cVar) {
                Object objCombineInternal = CombineKt.combineInternal(fVar, eVarArr, FlowKt__ZipKt.a(), new AnonymousClass2(null, rVar), cVar);
                return objCombineInternal == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCombineInternal : kotlin.m.f77947a;
            }
        };
    }

    @NotNull
    public static final <T1, T2, T3, R> e combineTransform(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull oc.s sVar) {
        return FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3(new e[]{eVar, eVar2, eVar3}, null, sVar));
    }

    @NotNull
    public static final <T1, T2, T3, T4, R> e combine(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull final oc.s sVar) {
        final e[] eVarArr = {eVar, eVar2, eVar3, eVar4};
        return new e() { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2, reason: invalid class name */
            @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", f = "Zip.kt", i = {}, l = {259, 258}, m = "invokeSuspend", n = {}, s = {})
            public static final class AnonymousClass2 extends SuspendLambda implements oc.q {
                final /* synthetic */ oc.s $transform$inlined;
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(jc.c cVar, oc.s sVar) {
                    super(3, cVar);
                    this.$transform$inlined = sVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    f fVar;
                    Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        fVar = (f) this.L$0;
                        Object[] objArr = (Object[]) this.L$1;
                        oc.s sVar = this.$transform$inlined;
                        Object obj2 = objArr[0];
                        Object obj3 = objArr[1];
                        Object obj4 = objArr[2];
                        Object obj5 = objArr[3];
                        this.L$0 = fVar;
                        this.label = 1;
                        InlineMarker.mark(6);
                        obj = sVar.invoke(obj2, obj3, obj4, obj5, this);
                        InlineMarker.mark(7);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            if (i10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return kotlin.m.f77947a;
                        }
                        fVar = (f) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    this.L$0 = null;
                    this.label = 2;
                    if (fVar.emit(obj, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return kotlin.m.f77947a;
                }

                @Override // oc.q
                public final Object invoke(f fVar, Object[] objArr, jc.c<? super kotlin.m> cVar) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar, this.$transform$inlined);
                    anonymousClass2.L$0 = fVar;
                    anonymousClass2.L$1 = objArr;
                    return anonymousClass2.invokeSuspend(kotlin.m.f77947a);
                }
            }

            @Override // kotlinx.coroutines.flow.e
            public Object collect(f fVar, jc.c cVar) {
                Object objCombineInternal = CombineKt.combineInternal(fVar, eVarArr, FlowKt__ZipKt.a(), new AnonymousClass2(null, sVar), cVar);
                return objCombineInternal == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCombineInternal : kotlin.m.f77947a;
            }
        };
    }

    @NotNull
    public static final <T1, T2, T3, T4, R> e combineTransform(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull oc.t tVar) {
        return FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4(new e[]{eVar, eVar2, eVar3, eVar4}, null, tVar));
    }

    @NotNull
    public static final <T1, T2, T3, T4, T5, R> e combine(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull e eVar5, @NotNull final oc.t tVar) {
        final e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5};
        return new e() { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2, reason: invalid class name */
            @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2", f = "Zip.kt", i = {}, l = {259, 258}, m = "invokeSuspend", n = {}, s = {})
            public static final class AnonymousClass2 extends SuspendLambda implements oc.q {
                final /* synthetic */ oc.t $transform$inlined;
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(jc.c cVar, oc.t tVar) {
                    super(3, cVar);
                    this.$transform$inlined = tVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    f fVar;
                    Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        fVar = (f) this.L$0;
                        Object[] objArr = (Object[]) this.L$1;
                        oc.t tVar = this.$transform$inlined;
                        Object obj2 = objArr[0];
                        Object obj3 = objArr[1];
                        Object obj4 = objArr[2];
                        Object obj5 = objArr[3];
                        Object obj6 = objArr[4];
                        this.L$0 = fVar;
                        this.label = 1;
                        InlineMarker.mark(6);
                        obj = tVar.invoke(obj2, obj3, obj4, obj5, obj6, this);
                        InlineMarker.mark(7);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            if (i10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return kotlin.m.f77947a;
                        }
                        fVar = (f) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    this.L$0 = null;
                    this.label = 2;
                    if (fVar.emit(obj, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return kotlin.m.f77947a;
                }

                @Override // oc.q
                public final Object invoke(f fVar, Object[] objArr, jc.c<? super kotlin.m> cVar) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar, this.$transform$inlined);
                    anonymousClass2.L$0 = fVar;
                    anonymousClass2.L$1 = objArr;
                    return anonymousClass2.invokeSuspend(kotlin.m.f77947a);
                }
            }

            @Override // kotlinx.coroutines.flow.e
            public Object collect(f fVar, jc.c cVar) {
                Object objCombineInternal = CombineKt.combineInternal(fVar, eVarArr, FlowKt__ZipKt.a(), new AnonymousClass2(null, tVar), cVar);
                return objCombineInternal == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCombineInternal : kotlin.m.f77947a;
            }
        };
    }

    @NotNull
    public static final <T1, T2, T3, T4, T5, R> e combineTransform(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull e eVar5, @NotNull oc.u uVar) {
        return FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5(new e[]{eVar, eVar2, eVar3, eVar4, eVar5}, null, uVar));
    }

    public static final /* synthetic */ <T, R> e combine(Iterable<? extends e> iterable, oc.p pVar) {
        e[] eVarArr = (e[]) b0.toList(iterable).toArray(new e[0]);
        Intrinsics.needClassReification();
        return new FlowKt__ZipKt$combine$$inlined$unsafeFlow$3(eVarArr, pVar);
    }

    public static final /* synthetic */ <T, R> e combineTransform(e[] eVarArr, oc.q qVar) {
        Intrinsics.needClassReification();
        return FlowKt.flow(new AnonymousClass6(eVarArr, qVar, null));
    }

    public static final /* synthetic */ <T, R> e combineTransform(Iterable<? extends e> iterable, oc.q qVar) {
        e[] eVarArr = (e[]) b0.toList(iterable).toArray(new e[0]);
        Intrinsics.needClassReification();
        return FlowKt.flow(new AnonymousClass7(eVarArr, qVar, null));
    }

    public static final /* synthetic */ <T, R> e combine(e[] eVarArr, oc.p pVar) {
        Intrinsics.needClassReification();
        return new FlowKt__ZipKt$combine$$inlined$unsafeFlow$2(eVarArr, pVar);
    }
}
