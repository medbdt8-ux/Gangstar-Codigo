package io.bidmachine.nativead.tasks;

import android.net.Uri;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.nativead.tasks.DownloadVideoTask;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.nativead.tasks.DownloadVastVideoTask$execute$2", f = "DownloadVastVideoTask.kt", i = {0}, l = {57}, m = "invokeSuspend", n = {"urlRequestPair"}, s = {"L$0"})
final class DownloadVastVideoTask$execute$2 extends SuspendLambda implements p {
    Object L$0;
    int label;
    final /* synthetic */ DownloadVastVideoTask this$0;

    public static final class a implements DownloadVideoTask.a {
        a() {
        }

        @Override // io.bidmachine.nativead.tasks.DownloadVideoTask.a
        public /* bridge */ /* synthetic */ void onVideoLoaded(@NotNull DownloadVideoTask downloadVideoTask, @NotNull Uri uri) {
            super.onVideoLoaded(downloadVideoTask, uri);
        }

        @Override // io.bidmachine.nativead.tasks.DownloadVideoTask.a
        public /* bridge */ /* synthetic */ void onVideoLoadingError(@NotNull DownloadVideoTask downloadVideoTask) {
            super.onVideoLoadingError(downloadVideoTask);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadVastVideoTask$execute$2(DownloadVastVideoTask downloadVastVideoTask, jc.c cVar) {
        super(2, cVar);
        this.this$0 = downloadVastVideoTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new DownloadVastVideoTask$execute$2(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM8011executeIoAF18A;
        Pair pair;
        Object objM8231constructorimpl;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Object objA = this.this$0.a();
            Pair pair2 = (Pair) (Result.m8236isFailureimpl(objA) ? null : objA);
            if (pair2 == null) {
                Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objA);
                if (thM8234exceptionOrNullimpl == null) {
                    thM8234exceptionOrNullimpl = new Exception("Unknown error");
                }
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
                return Result.m8230boximpl(objM8231constructorimpl);
            }
            DownloadVideoTask downloadVideoTask = new DownloadVideoTask(this.this$0.f63419a, this.this$0.f63420b, new a(), (String) pair2.getFirst(), this.this$0.f63423f);
            this.L$0 = pair2;
            this.label = 1;
            objM8011executeIoAF18A = downloadVideoTask.m8011executeIoAF18A(this);
            if (objM8011executeIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
            pair = pair2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pair = (Pair) this.L$0;
            ResultKt.throwOnFailure(obj);
            objM8011executeIoAF18A = ((Result) obj).m8239unboximpl();
        }
        Uri uri = (Uri) (Result.m8236isFailureimpl(objM8011executeIoAF18A) ? null : objM8011executeIoAF18A);
        if (uri != null) {
            objM8231constructorimpl = Result.m8231constructorimpl(new Pair(uri, pair.getSecond()));
        } else {
            Throwable thM8234exceptionOrNullimpl2 = Result.m8234exceptionOrNullimpl(objM8011executeIoAF18A);
            if (thM8234exceptionOrNullimpl2 == null) {
                thM8234exceptionOrNullimpl2 = new Exception("Unknown error");
            }
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl2));
        }
        return Result.m8230boximpl(objM8231constructorimpl);
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Result<? extends Pair<? extends Uri, ? extends VastRequest>>> cVar) {
        return ((DownloadVastVideoTask$execute$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
