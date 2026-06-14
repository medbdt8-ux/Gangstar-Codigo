package io.bidmachine.nativead.tasks;

import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.nativead.tasks.DownloadVideoTask$sendFail$2", f = "DownloadVideoTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DownloadVideoTask$sendFail$2 extends SuspendLambda implements p {
    int label;
    final /* synthetic */ DownloadVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadVideoTask$sendFail$2(DownloadVideoTask downloadVideoTask, jc.c cVar) {
        super(2, cVar);
        this.this$0 = downloadVideoTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new DownloadVideoTask$sendFail$2(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.f63428c.onVideoLoadingError(this.this$0);
        return m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
        return ((DownloadVideoTask$sendFail$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
