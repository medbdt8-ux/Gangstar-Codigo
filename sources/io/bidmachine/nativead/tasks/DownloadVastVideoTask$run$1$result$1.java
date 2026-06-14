package io.bidmachine.nativead.tasks;

import android.net.Uri;
import io.bidmachine.iab.vast.VastRequest;
import kotlin.Pair;
import kotlin.Result;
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
@c(c = "io.bidmachine.nativead.tasks.DownloadVastVideoTask$run$1$result$1", f = "DownloadVastVideoTask.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {})
final class DownloadVastVideoTask$run$1$result$1 extends SuspendLambda implements p {
    int label;
    final /* synthetic */ DownloadVastVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadVastVideoTask$run$1$result$1(DownloadVastVideoTask downloadVastVideoTask, jc.c cVar) {
        super(2, cVar);
        this.this$0 = downloadVastVideoTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new DownloadVastVideoTask$run$1$result$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM8010executeIoAF18A;
        Object coroutine_suspended = a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            DownloadVastVideoTask downloadVastVideoTask = this.this$0;
            this.label = 1;
            objM8010executeIoAF18A = downloadVastVideoTask.m8010executeIoAF18A(this);
            if (objM8010executeIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM8010executeIoAF18A = ((Result) obj).m8239unboximpl();
        }
        if (Result.m8236isFailureimpl(objM8010executeIoAF18A)) {
            return null;
        }
        return objM8010executeIoAF18A;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Pair<? extends Uri, ? extends VastRequest>> cVar) {
        return ((DownloadVastVideoTask$run$1$result$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
