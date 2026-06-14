package io.bidmachine.nativead.tasks;

import android.net.Uri;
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
@c(c = "io.bidmachine.nativead.tasks.DownloadImageTask$run$1$uri$1", f = "DownloadImageTask.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
final class DownloadImageTask$run$1$uri$1 extends SuspendLambda implements p {
    int label;
    final /* synthetic */ DownloadImageTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadImageTask$run$1$uri$1(DownloadImageTask downloadImageTask, jc.c cVar) {
        super(2, cVar);
        this.this$0 = downloadImageTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new DownloadImageTask$run$1$uri$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM8008executeIoAF18A;
        Object coroutine_suspended = a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            DownloadImageTask downloadImageTask = this.this$0;
            this.label = 1;
            objM8008executeIoAF18A = downloadImageTask.m8008executeIoAF18A(this);
            if (objM8008executeIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM8008executeIoAF18A = ((Result) obj).m8239unboximpl();
        }
        if (Result.m8236isFailureimpl(objM8008executeIoAF18A)) {
            return null;
        }
        return objM8008executeIoAF18A;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Uri> cVar) {
        return ((DownloadImageTask$run$1$uri$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
