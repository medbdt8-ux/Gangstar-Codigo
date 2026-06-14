package io.bidmachine.util.cache;

import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$2", f = "MediaFileCacheManager.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
final class MediaFileCacheManager$getMediaFile$2 extends SuspendLambda implements p {
    final /* synthetic */ String $mediaUrl;
    int label;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$getMediaFile$2(MediaFileCacheManager mediaFileCacheManager, String str, jc.c cVar) {
        super(2, cVar);
        this.this$0 = mediaFileCacheManager;
        this.$mediaUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new MediaFileCacheManager$getMediaFile$2(this.this$0, this.$mediaUrl, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM8018getMediaFilegIAlus;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            MediaFileCacheManager mediaFileCacheManager = this.this$0;
            List<String> listListOf = b0.listOf(this.$mediaUrl);
            this.label = 1;
            objM8018getMediaFilegIAlus = mediaFileCacheManager.m8018getMediaFilegIAlus(listListOf, this);
            if (objM8018getMediaFilegIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM8018getMediaFilegIAlus = ((Result) obj).m8239unboximpl();
        }
        return Result.m8230boximpl(objM8018getMediaFilegIAlus);
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Result<? extends File>> cVar) {
        return ((MediaFileCacheManager$getMediaFile$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
