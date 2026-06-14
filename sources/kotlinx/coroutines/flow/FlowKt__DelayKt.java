package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.Duration;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt;
import kotlinx.coroutines.selects.SelectImplementation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__DelayKt {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1", f = "Delay.kt", i = {0, 1, 2}, l = {307, 309, 310}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements oc.p {
        final /* synthetic */ long $delayMillis;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j10, jc.c cVar) {
            super(2, cVar);
            this.$delayMillis = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$delayMillis, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004f A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:20:0x005c A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:15:0x003f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2a
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L22
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.channels.ProducerScope r1 = (kotlinx.coroutines.channels.ProducerScope) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L50
            L22:
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.channels.ProducerScope r1 = (kotlinx.coroutines.channels.ProducerScope) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L3f
            L2a:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                kotlinx.coroutines.channels.ProducerScope r1 = (kotlinx.coroutines.channels.ProducerScope) r1
                long r5 = r7.$delayMillis
                r7.L$0 = r1
                r7.label = r4
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r7)
                if (r8 != r0) goto L3f
                return r0
            L3f:
                kotlinx.coroutines.channels.SendChannel r8 = r1.getChannel()
                kotlin.m r4 = kotlin.m.f77947a
                r7.L$0 = r1
                r7.label = r3
                java.lang.Object r8 = r8.send(r4, r7)
                if (r8 != r0) goto L50
                return r0
            L50:
                long r4 = r7.$delayMillis
                r7.L$0 = r1
                r7.label = r2
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r4, r7)
                if (r8 != r0) goto L3f
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        public final Object invoke(ProducerScope producerScope, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(producerScope, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", i = {0, 0, 0, 0}, l = {412}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "ticker"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass2 extends SuspendLambda implements oc.q {
        final /* synthetic */ long $periodMillis;
        final /* synthetic */ e $this_sample;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j10, e eVar, jc.c cVar) {
            super(3, cVar);
            this.$periodMillis = j10;
            this.$this_sample = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            f fVar;
            ReceiveChannel receiveChannelFixedPeriodTicker;
            ReceiveChannel receiveChannel;
            Ref$ObjectRef ref$ObjectRef;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.s sVar = (kotlinx.coroutines.s) this.L$0;
                f fVar2 = (f) this.L$1;
                ReceiveChannel receiveChannelProduce$default = ProduceKt.produce$default(sVar, null, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, null), 1, null);
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                fVar = fVar2;
                receiveChannelFixedPeriodTicker = FlowKt.fixedPeriodTicker(sVar, this.$periodMillis);
                receiveChannel = receiveChannelProduce$default;
                ref$ObjectRef = ref$ObjectRef2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                receiveChannelFixedPeriodTicker = (ReceiveChannel) this.L$3;
                ref$ObjectRef = (Ref$ObjectRef) this.L$2;
                receiveChannel = (ReceiveChannel) this.L$1;
                fVar = (f) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (ref$ObjectRef.element != kotlinx.coroutines.flow.internal.h.f78884c) {
                SelectImplementation selectImplementation = new SelectImplementation(getContext());
                selectImplementation.invoke(receiveChannel.getOnReceiveCatching(), new FlowKt__DelayKt$sample$2$1$1(ref$ObjectRef, receiveChannelFixedPeriodTicker, null));
                selectImplementation.invoke(receiveChannelFixedPeriodTicker.getOnReceive(), new FlowKt__DelayKt$sample$2$1$2(ref$ObjectRef, fVar, null));
                this.L$0 = fVar;
                this.L$1 = receiveChannel;
                this.L$2 = ref$ObjectRef;
                this.L$3 = receiveChannelFixedPeriodTicker;
                this.label = 1;
                if (selectImplementation.doSelect(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.q
        public final Object invoke(kotlinx.coroutines.s sVar, f fVar, jc.c<? super kotlin.m> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$periodMillis, this.$this_sample, cVar);
            anonymousClass2.L$0 = sVar;
            anonymousClass2.L$1 = fVar;
            return anonymousClass2.invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long c(long j10, Object obj) {
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long d(oc.l lVar, Object obj) {
        return DelayKt.m8806toDelayMillisLRDsOJo(((Duration) lVar.invoke(obj)).m8739unboximpl());
    }

    @NotNull
    public static final <T> e debounce(@NotNull e eVar, final long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? eVar : e(eVar, new oc.l() { // from class: kotlinx.coroutines.flow.h
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Long.valueOf(FlowKt__DelayKt.c(j10, obj));
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    @NotNull
    /* JADX INFO: renamed from: debounce-HG0u8IE, reason: not valid java name */
    public static final <T> e m8844debounceHG0u8IE(@NotNull e eVar, long j10) {
        return FlowKt.debounce(eVar, DelayKt.m8806toDelayMillisLRDsOJo(j10));
    }

    @NotNull
    public static final <T> e debounceDuration(@NotNull e eVar, @NotNull final oc.l lVar) {
        return e(eVar, new oc.l() { // from class: kotlinx.coroutines.flow.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Long.valueOf(FlowKt__DelayKt.d(lVar, obj));
            }
        });
    }

    private static final e e(e eVar, oc.l lVar) {
        return FlowCoroutineKt.scopedFlow(new FlowKt__DelayKt$debounceInternal$1(lVar, eVar, null));
    }

    private static final e f(e eVar, long j10) {
        return FlowCoroutineKt.scopedFlow(new FlowKt__DelayKt$timeoutInternal$1(j10, eVar, null));
    }

    @NotNull
    public static final ReceiveChannel fixedPeriodTicker(@NotNull kotlinx.coroutines.s sVar, long j10) {
        return ProduceKt.produce$default(sVar, null, 0, new AnonymousClass1(j10, null), 1, null);
    }

    @NotNull
    public static final <T> e sample(@NotNull e eVar, long j10) {
        if (j10 > 0) {
            return FlowCoroutineKt.scopedFlow(new AnonymousClass2(j10, eVar, null));
        }
        throw new IllegalArgumentException("Sample period should be positive");
    }

    @NotNull
    /* JADX INFO: renamed from: sample-HG0u8IE, reason: not valid java name */
    public static final <T> e m8845sampleHG0u8IE(@NotNull e eVar, long j10) {
        return FlowKt.sample(eVar, DelayKt.m8806toDelayMillisLRDsOJo(j10));
    }

    @NotNull
    /* JADX INFO: renamed from: timeout-HG0u8IE, reason: not valid java name */
    public static final <T> e m8846timeoutHG0u8IE(@NotNull e eVar, long j10) {
        return f(eVar, j10);
    }

    @NotNull
    public static final <T> e debounce(@NotNull e eVar, @NotNull oc.l lVar) {
        return e(eVar, lVar);
    }
}
