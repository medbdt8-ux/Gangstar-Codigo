package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__ShareKt {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$stateIn$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ShareKt", f = "Share.kt", i = {}, l = {326}, m = "stateIn", n = {}, s = {})
    static final class AnonymousClass1<T> extends ContinuationImpl {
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
            return FlowKt.stateIn(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final kotlinx.coroutines.flow.s a(kotlinx.coroutines.flow.e r7, int r8) {
        /*
            kotlinx.coroutines.channels.Channel$Factory r0 = kotlinx.coroutines.channels.Channel.R8
            int r0 = r0.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core()
            int r0 = kotlin.ranges.m.coerceAtLeast(r8, r0)
            int r0 = r0 - r8
            boolean r1 = r7 instanceof kotlinx.coroutines.flow.internal.ChannelFlow
            if (r1 == 0) goto L3c
            r1 = r7
            kotlinx.coroutines.flow.internal.ChannelFlow r1 = (kotlinx.coroutines.flow.internal.ChannelFlow) r1
            kotlinx.coroutines.flow.e r2 = r1.dropChannelOperators()
            if (r2 == 0) goto L3c
            kotlinx.coroutines.flow.s r7 = new kotlinx.coroutines.flow.s
            int r3 = r1.f78841b
            r4 = -3
            if (r3 == r4) goto L26
            r4 = -2
            if (r3 == r4) goto L26
            if (r3 == 0) goto L26
            r0 = r3
            goto L34
        L26:
            kotlinx.coroutines.channels.BufferOverflow r4 = r1.f78842c
            kotlinx.coroutines.channels.BufferOverflow r5 = kotlinx.coroutines.channels.BufferOverflow.f78471a
            r6 = 0
            if (r4 != r5) goto L31
            if (r3 != 0) goto L34
        L2f:
            r0 = r6
            goto L34
        L31:
            if (r8 != 0) goto L2f
            r0 = 1
        L34:
            kotlinx.coroutines.channels.BufferOverflow r8 = r1.f78842c
            kotlin.coroutines.CoroutineContext r1 = r1.f78840a
            r7.<init>(r2, r0, r8, r1)
            return r7
        L3c:
            kotlinx.coroutines.flow.s r8 = new kotlinx.coroutines.flow.s
            kotlinx.coroutines.channels.BufferOverflow r1 = kotlinx.coroutines.channels.BufferOverflow.f78471a
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.f77715a
            r8.<init>(r7, r0, r1, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ShareKt.a(kotlinx.coroutines.flow.e, int):kotlinx.coroutines.flow.s");
    }

    @NotNull
    public static final <T> q asSharedFlow(@NotNull l lVar) {
        return new n(lVar, null);
    }

    @NotNull
    public static final <T> u asStateFlow(@NotNull m mVar) {
        return new o(mVar, null);
    }

    private static final Job b(kotlinx.coroutines.s sVar, CoroutineContext coroutineContext, e eVar, l lVar, SharingStarted sharingStarted, Object obj) {
        return BuildersKt.launch(sVar, coroutineContext, Intrinsics.areEqual(sharingStarted, SharingStarted.f78811a.getEagerly()) ? CoroutineStart.f78395a : CoroutineStart.f78398e, new FlowKt__ShareKt$launchSharing$1(sharingStarted, eVar, lVar, obj, null));
    }

    private static final void c(kotlinx.coroutines.s sVar, CoroutineContext coroutineContext, e eVar, CompletableDeferred completableDeferred) {
        BuildersKt__Builders_commonKt.launch$default(sVar, coroutineContext, null, new FlowKt__ShareKt$launchSharingDeferred$1(eVar, completableDeferred, null), 2, null);
    }

    @NotNull
    public static final <T> q onSubscription(@NotNull q qVar, @NotNull oc.p pVar) {
        return new SubscribedSharedFlow(qVar, pVar);
    }

    @NotNull
    public static final <T> q shareIn(@NotNull e eVar, @NotNull kotlinx.coroutines.s sVar, @NotNull SharingStarted sharingStarted, int i10) {
        s sVarA = a(eVar, i10);
        l lVarMutableSharedFlow = SharedFlowKt.MutableSharedFlow(i10, sVarA.f78897b, sVarA.f78898c);
        return new n(lVarMutableSharedFlow, b(sVar, sVarA.f78899d, sVarA.f78896a, lVarMutableSharedFlow, sharingStarted, SharedFlowKt.f78805a));
    }

    public static /* synthetic */ q shareIn$default(e eVar, kotlinx.coroutines.s sVar, SharingStarted sharingStarted, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return FlowKt.shareIn(eVar, sVar, sharingStarted, i10);
    }

    @NotNull
    public static final <T> u stateIn(@NotNull e eVar, @NotNull kotlinx.coroutines.s sVar, @NotNull SharingStarted sharingStarted, T t10) {
        s sVarA = a(eVar, 1);
        m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(t10);
        return new o(mVarMutableStateFlow, b(sVar, sVarA.f78899d, sVarA.f78896a, mVarMutableStateFlow, sharingStarted, t10));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object stateIn(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.e r4, @org.jetbrains.annotations.NotNull kotlinx.coroutines.s r5, @org.jetbrains.annotations.NotNull jc.c<? super kotlinx.coroutines.flow.u> r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ShareKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__ShareKt$stateIn$1 r0 = (kotlinx.coroutines.flow.FlowKt__ShareKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ShareKt$stateIn$1 r0 = new kotlinx.coroutines.flow.FlowKt__ShareKt$stateIn$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L58
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.s r4 = a(r4, r3)
            kotlin.coroutines.CoroutineContext r6 = r5.getCoroutineContext()
            kotlinx.coroutines.Job$a r2 = kotlinx.coroutines.Job.Q8
            kotlin.coroutines.CoroutineContext$Element r6 = r6.get(r2)
            kotlinx.coroutines.Job r6 = (kotlinx.coroutines.Job) r6
            kotlinx.coroutines.CompletableDeferred r6 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(r6)
            kotlin.coroutines.CoroutineContext r2 = r4.f78899d
            kotlinx.coroutines.flow.e r4 = r4.f78896a
            c(r5, r2, r4, r6)
            r0.label = r3
            java.lang.Object r6 = r6.await(r0)
            if (r6 != r1) goto L58
            return r1
        L58:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r4 = r6.m8239unboximpl()
            kotlin.ResultKt.throwOnFailure(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ShareKt.stateIn(kotlinx.coroutines.flow.e, kotlinx.coroutines.s, jc.c):java.lang.Object");
    }
}
