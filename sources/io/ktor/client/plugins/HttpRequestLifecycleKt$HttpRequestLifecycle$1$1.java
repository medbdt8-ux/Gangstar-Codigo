package io.ktor.client.plugins;

import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpRequestLifecycleKt$HttpRequestLifecycle$1$1", f = "HttpRequestLifecycle.kt", i = {0}, l = {29}, m = "invokeSuspend", n = {"executionContext"}, s = {"L$0"})
final class HttpRequestLifecycleKt$HttpRequestLifecycle$1$1 extends SuspendLambda implements oc.q {
    final /* synthetic */ io.ktor.client.plugins.api.d $this_createClientPlugin;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(io.ktor.client.plugins.api.d dVar, jc.c cVar) {
        super(3, cVar);
        this.$this_createClientPlugin = dVar;
    }

    @Override // oc.q
    public final Object invoke(io.ktor.client.request.a aVar, oc.l lVar, jc.c<? super kotlin.m> cVar) {
        HttpRequestLifecycleKt$HttpRequestLifecycle$1$1 httpRequestLifecycleKt$HttpRequestLifecycle$1$1 = new HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(this.$this_createClientPlugin, cVar);
        httpRequestLifecycleKt$HttpRequestLifecycle$1$1.L$0 = aVar;
        httpRequestLifecycleKt$HttpRequestLifecycle$1$1.L$1 = lVar;
        return httpRequestLifecycleKt$HttpRequestLifecycle$1$1.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CompletableJob completableJob;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            completableJob = (CompletableJob) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                completableJob.complete();
                return kotlin.m.f77947a;
            } catch (Throwable th) {
                th = th;
                try {
                    completableJob.completeExceptionally(th);
                    throw th;
                } catch (Throwable th2) {
                    completableJob.complete();
                    throw th2;
                }
            }
        }
        ResultKt.throwOnFailure(obj);
        io.ktor.client.request.a aVar = (io.ktor.client.request.a) this.L$0;
        oc.l lVar = (oc.l) this.L$1;
        CompletableJob completableJobSupervisorJob = SupervisorKt.SupervisorJob(aVar.getExecutionContext());
        CoroutineContext.Element element = this.$this_createClientPlugin.getClient().getCoroutineContext().get(Job.Q8);
        Intrinsics.checkNotNull(element);
        HttpRequestLifecycleKt.e(completableJobSupervisorJob, (Job) element);
        try {
            aVar.setExecutionContext$ktor_client_core(completableJobSupervisorJob);
            this.L$0 = completableJobSupervisorJob;
            this.label = 1;
            if (lVar.invoke(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            completableJob = completableJobSupervisorJob;
            completableJob.complete();
            return kotlin.m.f77947a;
        } catch (Throwable th3) {
            th = th3;
            completableJob = completableJobSupervisorJob;
            completableJob.completeExceptionally(th);
            throw th;
        }
    }
}
