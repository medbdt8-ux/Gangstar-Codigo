package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.m;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
public final class C3850g {

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$a */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.CountdownFlowKt$countdownSecondsFlow$1", f = "CountdownFlow.kt", i = {0, 0, 1, 1, 2, 2}, l = {26, 29, 30}, m = "invokeSuspend", n = {"$this$flow", "secondsLeft", "$this$flow", "secondsLeft", "$this$flow", "secondsLeft"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f50055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f50056d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f50056d = i10;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.f fVar, jc.c<? super m> cVar) {
            return ((a) create(fVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            a aVar = new a(this.f50056d, cVar);
            aVar.f50055c = obj;
            return aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0075 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0073 -> B:16:0x0049). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r7.f50054b
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2e
                if (r1 == r4) goto L24
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L24
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                int r1 = r7.f50053a
                java.lang.Object r4 = r7.f50055c
                kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.f) r4
                kotlin.ResultKt.throwOnFailure(r8)
                goto L5f
            L24:
                int r1 = r7.f50053a
                java.lang.Object r4 = r7.f50055c
                kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.f) r4
                kotlin.ResultKt.throwOnFailure(r8)
                goto L49
            L2e:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.f50055c
                kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.f) r8
                int r1 = r7.f50056d
                kotlin.UInt r5 = kotlin.UInt.m8265boximpl(r1)
                r7.f50055c = r8
                r7.f50053a = r1
                r7.f50054b = r4
                java.lang.Object r4 = r8.emit(r5, r7)
                if (r4 != r0) goto L48
                return r0
            L48:
                r4 = r8
            L49:
                r8 = 0
                int r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.i0.a(r1, r8)
                if (r8 <= 0) goto L76
                r7.f50055c = r4
                r7.f50053a = r1
                r7.f50054b = r3
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r7)
                if (r8 != r0) goto L5f
                return r0
            L5f:
                int r1 = r1 + (-1)
                int r1 = kotlin.UInt.m8266constructorimpl(r1)
                kotlin.UInt r8 = kotlin.UInt.m8265boximpl(r1)
                r7.f50055c = r4
                r7.f50053a = r1
                r7.f50054b = r2
                java.lang.Object r8 = r4.emit(r8, r7)
                if (r8 != r0) goto L49
                return r0
            L76:
                kotlin.m r8 = kotlin.m.f77947a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3850g.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$b */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.CountdownFlowKt$countdownSecondsStateFlow$1", f = "CountdownFlow.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Ref$IntRef f50059c;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$b$a */
        public static final class a implements kotlinx.coroutines.flow.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Ref$IntRef f50060a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ kotlinx.coroutines.flow.f f50061b;

            public a(Ref$IntRef ref$IntRef, kotlinx.coroutines.flow.f fVar) {
                this.f50060a = ref$IntRef;
                this.f50061b = fVar;
            }

            public final Object a(int i10, jc.c<? super m> cVar) {
                this.f50060a.element = i10;
                Object objEmit = this.f50061b.emit(UInt.m8265boximpl(i10), cVar);
                return objEmit == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objEmit : m.f77947a;
            }

            @Override // kotlinx.coroutines.flow.f
            public /* bridge */ /* synthetic */ Object emit(Object obj, jc.c cVar) {
                return a(((UInt) obj).m8271unboximpl(), cVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref$IntRef ref$IntRef, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f50059c = ref$IntRef;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.f fVar, jc.c<? super m> cVar) {
            return ((b) create(fVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            b bVar = new b(this.f50059c, cVar);
            bVar.f50058b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50057a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.f fVar = (kotlinx.coroutines.flow.f) this.f50058b;
                kotlinx.coroutines.flow.e eVarA = C3850g.a(this.f50059c.element);
                a aVar = new a(this.f50059c, fVar);
                this.f50057a = 1;
                if (eVarA.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e a(int i10) {
        return FlowKt.flow(new a(i10, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.u a(int i10, @NotNull s scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i10;
        return FlowKt.stateIn(FlowKt.flow(new b(ref$IntRef, null)), scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.f78811a, 0L, 0L, 3, null), UInt.m8265boximpl(i10));
    }
}
