package io.bidmachine.util.cache;

import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.download.DownloadManager;
import io.bidmachine.util.k;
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
@c(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2", f = "MediaFileCacheManager.kt", i = {1, 2}, l = {227, 232, 235, 251}, m = "invokeSuspend", n = {"configuration", "configuration"}, s = {"L$0", "L$0"})
final class MediaFileCacheManager$getMediaFileInternal$2 extends SuspendLambda implements p {
    final /* synthetic */ List<String> $mediaUrlList;
    Object L$0;
    int label;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2$2, reason: invalid class name */
    @c(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2$2", f = "MediaFileCacheManager.kt", i = {0}, l = {252}, m = "invokeSuspend", n = {"downloadData"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements p {
        final /* synthetic */ MediaFileCacheManager.RemoteMediaFileInfo $remoteMediaFile;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MediaFileCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MediaFileCacheManager mediaFileCacheManager, MediaFileCacheManager.RemoteMediaFileInfo remoteMediaFileInfo, jc.c cVar) {
            super(2, cVar);
            this.this$0 = mediaFileCacheManager;
            this.$remoteMediaFile = remoteMediaFileInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$remoteMediaFile, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull DownloadManager.DownloadData downloadData, @Nullable jc.c<? super m> cVar) {
            return ((AnonymousClass2) create(downloadData, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object mediaFileMetadata;
            DownloadManager.DownloadData downloadData;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadManager.DownloadData downloadData2 = (DownloadManager.DownloadData) this.L$0;
                MediaFileMetadataManager mediaFileMetadataManagerE = this.this$0.e();
                File output = downloadData2.getOutput();
                this.L$0 = downloadData2;
                this.label = 1;
                mediaFileMetadata = mediaFileMetadataManagerE.getMediaFileMetadata(output, this);
                if (mediaFileMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                downloadData = downloadData2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                downloadData = (DownloadManager.DownloadData) this.L$0;
                ResultKt.throwOnFailure(obj);
                mediaFileMetadata = obj;
            }
            MediaFileMetadata mediaFileMetadata2 = (MediaFileMetadata) mediaFileMetadata;
            if (mediaFileMetadata2 == null) {
                return m.f77947a;
            }
            String mimeType = mediaFileMetadata2.getMimeType();
            k kVar = k.f64940a;
            if (!kVar.isVisual(mimeType)) {
                mimeType = kVar.isVisual(this.$remoteMediaFile.getContentType()) ? this.$remoteMediaFile.getContentType() : kVar.getMimeTypeFromContent(downloadData.getOutput());
            }
            this.this$0.e().saveMediaFileMetadata(mediaFileMetadata2.m8028copy77cDFVw((183 & 1) != 0 ? mediaFileMetadata2.f64877a : null, (183 & 2) != 0 ? mediaFileMetadata2.f64878b : mimeType, (183 & 4) != 0 ? mediaFileMetadata2.f64879c : 0L, (183 & 8) != 0 ? mediaFileMetadata2.f64880d : 0L, (183 & 16) != 0 ? mediaFileMetadata2.f64881e : this.$remoteMediaFile.m8022getPingTimeUwyO8pc(), (183 & 32) != 0 ? mediaFileMetadata2.f64882f : downloadData.m8042getExecutionTimeUwyO8pc(), (183 & 64) != 0 ? mediaFileMetadata2.f64883g : null, (183 & 128) != 0 ? mediaFileMetadata2.f64884h : null));
            return m.f77947a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$getMediaFileInternal$2(List list, MediaFileCacheManager mediaFileCacheManager, jc.c cVar) {
        super(2, cVar);
        this.$mediaUrlList = list;
        this.this$0 = mediaFileCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new MediaFileCacheManager$getMediaFileInternal$2(this.$mediaUrlList, this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x012c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Result<? extends File>> cVar) {
        return ((MediaFileCacheManager$getMediaFileInternal$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
