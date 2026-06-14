package kotlinx.coroutines.channels;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2", f = "BroadcastChannel.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {})
final class BroadcastChannelImpl$registerSelectForSend$2 extends SuspendLambda implements oc.p {
    final /* synthetic */ Object $element;
    final /* synthetic */ kotlinx.coroutines.selects.i $select;
    int label;
    final /* synthetic */ BroadcastChannelImpl<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BroadcastChannelImpl$registerSelectForSend$2(BroadcastChannelImpl broadcastChannelImpl, Object obj, kotlinx.coroutines.selects.i iVar, jc.c cVar) {
        super(2, cVar);
        this.this$0 = broadcastChannelImpl;
        this.$element = obj;
        this.$select = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        return new BroadcastChannelImpl$registerSelectForSend$2(this.this$0, this.$element, this.$select, cVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type jc.c to kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2 for r5v1 'this'  jc.c
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> Lf
            goto L3e
        Lf:
            r6 = move-exception
            goto L29
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r6 = r5.this$0     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r1 = r5.$element     // Catch: java.lang.Throwable -> Lf
            r5.label = r2     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r6 = r6.send(r1, r5)     // Catch: java.lang.Throwable -> Lf
            if (r6 != r0) goto L3e
            return r0
        L29:
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r5.this$0
            boolean r0 = r0.isClosedForSend()
            if (r0 == 0) goto L81
            boolean r0 = r6 instanceof kotlinx.coroutines.channels.ClosedSendChannelException
            if (r0 != 0) goto L3d
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r5.this$0
            java.lang.Throwable r0 = r0.C()
            if (r0 != r6) goto L81
        L3d:
            r2 = 0
        L3e:
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r6 = r5.this$0
            java.util.concurrent.locks.ReentrantLock r6 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getLock$p(r6)
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r5.this$0
            kotlinx.coroutines.selects.i r1 = r5.$select
            r6.lock()
            java.util.HashMap r3 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getOnSendInternalResult$p(r0)     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L56
            kotlin.m r2 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L54
            goto L5a
        L54:
            r0 = move-exception
            goto L7d
        L56:
            kotlinx.coroutines.internal.u r2 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()     // Catch: java.lang.Throwable -> L54
        L5a:
            r3.put(r1, r2)     // Catch: java.lang.Throwable -> L54
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L54
            r2 = r1
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2     // Catch: java.lang.Throwable -> L54
            r2 = r1
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2     // Catch: java.lang.Throwable -> L54
            kotlin.m r3 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L54
            kotlinx.coroutines.selects.TrySelectDetailedResult r2 = r2.trySelectDetailed(r0, r3)     // Catch: java.lang.Throwable -> L54
            kotlinx.coroutines.selects.TrySelectDetailedResult r4 = kotlinx.coroutines.selects.TrySelectDetailedResult.f79080b     // Catch: java.lang.Throwable -> L54
            if (r2 == r4) goto L79
            java.util.HashMap r0 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getOnSendInternalResult$p(r0)     // Catch: java.lang.Throwable -> L54
            r0.remove(r1)     // Catch: java.lang.Throwable -> L54
        L79:
            r6.unlock()
            return r3
        L7d:
            r6.unlock()
            throw r0
        L81:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
        return ((BroadcastChannelImpl$registerSelectForSend$2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
