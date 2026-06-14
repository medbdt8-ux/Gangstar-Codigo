package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f49674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f49675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f49676c;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ResettableCountdownSecondsStateFlow$countdownSecondsStateFlow$1", f = "CountdownFlow.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49678b;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ResettableCountdownSecondsStateFlow$countdownSecondsStateFlow$1$1", f = "CountdownFlow.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0625a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49680a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f49681b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ProducerScope f49682c;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C$a$a$a, reason: collision with other inner class name */
            public static final class C0626a implements kotlinx.coroutines.flow.f {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ ProducerScope f49683a;

                public C0626a(ProducerScope producerScope) {
                    this.f49683a = producerScope;
                }

                public final Object a(int i10, jc.c<? super kotlin.m> cVar) {
                    Object objSend = this.f49683a.send(UInt.m8265boximpl(i10), cVar);
                    return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
                }

                @Override // kotlinx.coroutines.flow.f
                public /* bridge */ /* synthetic */ Object emit(Object obj, jc.c cVar) {
                    return a(((UInt) obj).m8271unboximpl(), cVar);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0625a(ProducerScope producerScope, jc.c<? super C0625a> cVar) {
                super(2, cVar);
                this.f49682c = producerScope;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.flow.u uVar, jc.c<? super kotlin.m> cVar) {
                return ((C0625a) create(uVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                C0625a c0625a = new C0625a(this.f49682c, cVar);
                c0625a.f49681b = obj;
                return c0625a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f49680a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.u uVar = (kotlinx.coroutines.flow.u) this.f49681b;
                    C0626a c0626a = new C0626a(this.f49682c);
                    this.f49680a = 1;
                    if (uVar.collect(c0626a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ProducerScope producerScope, jc.c<? super kotlin.m> cVar) {
            return ((a) create(producerScope, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            a aVar = C.this.new a(cVar);
            aVar.f49678b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49677a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = (ProducerScope) this.f49678b;
                m mVar = C.this.f49675b;
                C0625a c0625a = new C0625a(producerScope, null);
                this.f49677a = 1;
                if (FlowKt.collectLatest(mVar, c0625a, this) == coroutine_suspended) {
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

    public /* synthetic */ C(int i10, s sVar, kotlin.jvm.internal.l lVar) {
        this(i10, sVar);
    }

    public C(int i10, s scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f49674a = scope;
        m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(C3850g.a(i10, scope));
        this.f49675b = mVarMutableStateFlow;
        this.f49676c = FlowKt.stateIn(FlowKt.channelFlow(new a(null)), scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.f78811a, 0L, 0L, 3, null), ((kotlinx.coroutines.flow.u) mVarMutableStateFlow.getValue()).getValue());
    }

    public final void a(int i10) {
        this.f49675b.setValue(C3850g.a(i10, this.f49674a));
    }

    @NotNull
    public final kotlinx.coroutines.flow.u a() {
        return this.f49676c;
    }
}
