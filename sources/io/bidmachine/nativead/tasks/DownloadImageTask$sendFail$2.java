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
@c(c = "io.bidmachine.nativead.tasks.DownloadImageTask$sendFail$2", f = "DownloadImageTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DownloadImageTask$sendFail$2 extends SuspendLambda implements p {
    int label;
    final /* synthetic */ DownloadImageTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadImageTask$sendFail$2(DownloadImageTask downloadImageTask, jc.c cVar) {
        super(2, cVar);
        this.this$0 = downloadImageTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new DownloadImageTask$sendFail$2(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.f63415c.onFail(this.this$0);
        return m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
        return ((DownloadImageTask$sendFail$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
