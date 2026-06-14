package io.bidmachine.util.cache;

import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import java.util.List;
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
@c(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$4", f = "MediaFileCacheManager.kt", i = {1}, l = {181, 184}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
final class MediaFileCacheManager$getMediaFile$4 extends SuspendLambda implements p {
    final /* synthetic */ List<String> $mediaUrlList;
    Object L$0;
    int label;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$getMediaFile$4(MediaFileCacheManager mediaFileCacheManager, List list, jc.c cVar) {
        super(2, cVar);
        this.this$0 = mediaFileCacheManager;
        this.$mediaUrlList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new MediaFileCacheManager$getMediaFile$4(this.this$0, this.$mediaUrlList, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objD;
        Object obj2;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            MediaFileCacheManager mediaFileCacheManager = this.this$0;
            List<String> list = this.$mediaUrlList;
            this.label = 1;
            objD = mediaFileCacheManager.d(list, this);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
                objD = obj2;
                return Result.m8230boximpl(objD);
            }
            ResultKt.throwOnFailure(obj);
            objD = ((Result) obj).m8239unboximpl();
        }
        File file = (File) (Result.m8236isFailureimpl(objD) ? null : objD);
        if (file != null) {
            MediaFileCacheManager mediaFileCacheManager2 = this.this$0;
            if (FileUtilsKt.existsSafely(file)) {
                MediaFileMetadataManager mediaFileMetadataManagerE = mediaFileCacheManager2.e();
                this.L$0 = objD;
                this.label = 2;
                Object objTrackUsage = mediaFileMetadataManagerE.trackUsage(file, this);
                if (objTrackUsage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj2 = objD;
                obj = objTrackUsage;
                objD = obj2;
            } else {
                mediaFileCacheManager2.e().deleteMediaFileMetadata(file);
            }
        }
        return Result.m8230boximpl(objD);
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Result<? extends File>> cVar) {
        return ((MediaFileCacheManager$getMediaFile$4) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
