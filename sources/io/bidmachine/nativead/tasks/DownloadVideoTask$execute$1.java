package io.bidmachine.nativead.tasks;

import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.nativead.tasks.DownloadVideoTask", f = "DownloadVideoTask.kt", i = {}, l = {47}, m = "execute-IoAF18A", n = {}, s = {})
final class DownloadVideoTask$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadVideoTask$execute$1(DownloadVideoTask downloadVideoTask, jc.c cVar) {
        super(cVar);
        this.this$0 = downloadVideoTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8011executeIoAF18A = this.this$0.m8011executeIoAF18A(this);
        return objM8011executeIoAF18A == a.getCOROUTINE_SUSPENDED() ? objM8011executeIoAF18A : Result.m8230boximpl(objM8011executeIoAF18A);
    }
}
