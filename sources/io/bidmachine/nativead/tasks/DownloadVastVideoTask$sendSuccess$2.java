package io.bidmachine.nativead.tasks;

import android.net.Uri;
import io.bidmachine.iab.vast.VastRequest;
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
@c(c = "io.bidmachine.nativead.tasks.DownloadVastVideoTask$sendSuccess$2", f = "DownloadVastVideoTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DownloadVastVideoTask$sendSuccess$2 extends SuspendLambda implements p {
    final /* synthetic */ VastRequest $vastRequest;
    final /* synthetic */ Uri $videoFileUri;
    int label;
    final /* synthetic */ DownloadVastVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadVastVideoTask$sendSuccess$2(DownloadVastVideoTask downloadVastVideoTask, Uri uri, VastRequest vastRequest, jc.c cVar) {
        super(2, cVar);
        this.this$0 = downloadVastVideoTask;
        this.$videoFileUri = uri;
        this.$vastRequest = vastRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new DownloadVastVideoTask$sendSuccess$2(this.this$0, this.$videoFileUri, this.$vastRequest, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.f63421c.onVideoLoaded(this.this$0, this.$videoFileUri, this.$vastRequest);
        return m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
        return ((DownloadVastVideoTask$sendSuccess$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
