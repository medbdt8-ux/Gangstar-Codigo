package io.ktor.utils.io;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteReadChannelOperationsKt$reader$job$1", f = "ByteReadChannelOperations.kt", i = {0, 0}, l = {333, 343, 343, 343}, m = "invokeSuspend", n = {"$this$launch", "nested"}, s = {"L$0", "L$1"})
final class ByteReadChannelOperationsKt$reader$job$1 extends SuspendLambda implements p {
    final /* synthetic */ p $block;
    final /* synthetic */ ByteChannel $channel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteReadChannelOperationsKt$reader$job$1(p pVar, ByteChannel byteChannel, jc.c cVar) {
        super(2, cVar);
        this.$block = pVar;
        this.$channel = byteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<m> create(Object obj, jc.c<?> cVar) {
        ByteReadChannelOperationsKt$reader$job$1 byteReadChannelOperationsKt$reader$job$1 = new ByteReadChannelOperationsKt$reader$job$1(this.$block, this.$channel, cVar);
        byteReadChannelOperationsKt$reader$job$1.L$0 = obj;
        return byteReadChannelOperationsKt$reader$job$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.CompletableJob, kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6, types: [kotlinx.coroutines.CompletableJob] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        s sVar;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ?? r12 = this.label;
        try {
        } catch (Throwable th) {
            try {
                JobKt.cancel(r12, "Exception thrown while reading from channel", th);
                ByteWriteChannelOperationsKt.close(this.$channel, th);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                if (r12.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                this.L$0 = th2;
                this.L$1 = null;
                this.label = 4;
                if (r12.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th2;
            }
        }
        if (r12 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar2 = (s) this.L$0;
            CompletableJob completableJobJob = JobKt.Job(JobKt.getJob(sVar2.getCoroutineContext()));
            p pVar = this.$block;
            i iVar = new i(this.$channel, sVar2.getCoroutineContext().plus(completableJobJob));
            this.L$0 = sVar2;
            this.L$1 = completableJobJob;
            this.label = 1;
            if (pVar.invoke(iVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            sVar = sVar2;
            r12 = completableJobJob;
        } else {
            if (r12 != 1) {
                if (r12 == 2 || r12 == 3) {
                    ResultKt.throwOnFailure(obj);
                    return m.f77947a;
                }
                if (r12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th3 = (Throwable) this.L$0;
                ResultKt.throwOnFailure(obj);
                throw th3;
            }
            CompletableJob completableJob = (CompletableJob) this.L$1;
            sVar = (s) this.L$0;
            ResultKt.throwOnFailure(obj);
            r12 = completableJob;
        }
        r12.complete();
        if (JobKt.getJob(sVar.getCoroutineContext()).isCancelled()) {
            this.$channel.cancel(JobKt.getJob(sVar.getCoroutineContext()).getCancellationException());
        }
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (r12.join(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return m.f77947a;
    }

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super m> cVar) {
        return ((ByteReadChannelOperationsKt$reader$job$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
