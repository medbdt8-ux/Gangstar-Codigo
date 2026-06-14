package io.bidmachine.util.cache;

import android.os.SystemClock;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.download.DownloadManager;
import io.bidmachine.util.log.LoggerInstance;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2", f = "MediaFileCacheManager.kt", i = {0, 0}, l = {303}, m = "invokeSuspend", n = {"downloadPolicy", "startTime"}, s = {"L$0", "J$0"})
final class MediaFileCacheManager$pickRemoteMediaFile$2 extends SuspendLambda implements p {
    final /* synthetic */ MediaFileCacheManager.c $configuration;
    final /* synthetic */ List<String> $mediaUrlList;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$pickRemoteMediaFile$2(MediaFileCacheManager mediaFileCacheManager, MediaFileCacheManager.c cVar, List list, jc.c cVar2) {
        super(2, cVar2);
        this.this$0 = mediaFileCacheManager;
        this.$configuration = cVar;
        this.$mediaUrlList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        MediaFileCacheManager$pickRemoteMediaFile$2 mediaFileCacheManager$pickRemoteMediaFile$2 = new MediaFileCacheManager$pickRemoteMediaFile$2(this.this$0, this.$configuration, this.$mediaUrlList, cVar);
        mediaFileCacheManager$pickRemoteMediaFile$2.L$0 = obj;
        return mediaFileCacheManager$pickRemoteMediaFile$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        long j10;
        Object objAwaitAll;
        MediaFileCacheManager.e eVar;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar = (s) this.L$0;
            LoggerInstance loggerInstance = this.this$0.f64840e;
            final List<String> list = this.$mediaUrlList;
            loggerInstance.d("MediaFileCacheManager", new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // oc.a
                @NotNull
                public final String invoke() {
                    return "Start picking best file from:\n" + b0.joinToString$default(list, "\n", null, null, 0, null, null, 62, null);
                }
            });
            MediaFileCacheManager.e downloadPolicy = this.$configuration.getPolicyConfiguration().getDownloadPolicy();
            long jM8024getHeadRequestTimeoutUwyO8pc = this.$configuration.getConnectionConfiguration().m8024getHeadRequestTimeoutUwyO8pc();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            List<String> list2 = this.$mediaUrlList;
            MediaFileCacheManager mediaFileCacheManager = this.this$0;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(BuildersKt__Builders_commonKt.async$default(sVar, null, null, new MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1(mediaFileCacheManager, (String) it.next(), jM8024getHeadRequestTimeoutUwyO8pc, null), 3, null));
                jElapsedRealtime = jElapsedRealtime;
                arrayList = arrayList2;
                mediaFileCacheManager = mediaFileCacheManager;
                coroutine_suspended = coroutine_suspended;
            }
            Object obj2 = coroutine_suspended;
            j10 = jElapsedRealtime;
            this.L$0 = downloadPolicy;
            this.J$0 = j10;
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == obj2) {
                return obj2;
            }
            eVar = downloadPolicy;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j11 = this.J$0;
            eVar = (MediaFileCacheManager.e) this.L$0;
            ResultKt.throwOnFailure(obj);
            j10 = j11;
            objAwaitAll = obj;
        }
        List<String> list3 = this.$mediaUrlList;
        ArrayList<MediaFileCacheManager.RemoteMediaFileInfo> arrayList3 = new ArrayList();
        int i11 = 0;
        for (Object obj3 : (Iterable) objAwaitAll) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                b0.throwIndexOverflow();
            }
            Object objM8239unboximpl = ((Result) obj3).m8239unboximpl();
            MediaFileCacheManager.RemoteMediaFileInfo remoteMediaFileInfo = null;
            if (Result.m8236isFailureimpl(objM8239unboximpl)) {
                objM8239unboximpl = null;
            }
            DownloadManager.CallData callData = (DownloadManager.CallData) objM8239unboximpl;
            if (callData != null) {
                String str = list3.get(i11);
                long jM8038getExecutionTimeUwyO8pc = callData.m8038getExecutionTimeUwyO8pc();
                String strContentType = callData.contentType();
                if (strContentType == null) {
                    strContentType = "";
                }
                String str2 = strContentType;
                Long lContentLength = callData.contentLength();
                remoteMediaFileInfo = new MediaFileCacheManager.RemoteMediaFileInfo(str, jM8038getExecutionTimeUwyO8pc, str2, lContentLength != null ? lContentLength.longValue() : Long.MAX_VALUE, 0.0d, 16, null);
            }
            if (remoteMediaFileInfo != null) {
                arrayList3.add(remoteMediaFileInfo);
            }
            i11 = i12;
        }
        final ArrayList arrayList4 = new ArrayList(b0.collectionSizeOrDefault(arrayList3, 10));
        for (MediaFileCacheManager.RemoteMediaFileInfo remoteMediaFileInfo2 : arrayList3) {
            arrayList4.add(remoteMediaFileInfo2.m8021copyWPwdCS8((15 & 1) != 0 ? remoteMediaFileInfo2.f64847a : null, (15 & 2) != 0 ? remoteMediaFileInfo2.f64848b : 0L, (15 & 4) != 0 ? remoteMediaFileInfo2.f64849c : null, (15 & 8) != 0 ? remoteMediaFileInfo2.f64850d : 0L, (15 & 16) != 0 ? remoteMediaFileInfo2.f64851e : eVar.getMaxPingTimeMs().scoreInverted(Duration.m8709getInWholeMillisecondsimpl(remoteMediaFileInfo2.m8022getPingTimeUwyO8pc())) + eVar.getMaxFileSizeBytes().scoreInverted(remoteMediaFileInfo2.getSize())));
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j10;
        if (arrayList4.isEmpty()) {
            String str3 = (String) b0.first((List) this.$mediaUrlList);
            Duration.Companion companion = Duration.f78311b;
            return new MediaFileCacheManager.RemoteMediaFileInfo(str3, DurationKt.toDuration(jElapsedRealtime2, DurationUnit.f78320c), null, 0L, 0.0d, 28, null);
        }
        Iterator it2 = arrayList4.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it2.next();
        if (it2.hasNext()) {
            double score = ((MediaFileCacheManager.RemoteMediaFileInfo) next).getScore();
            do {
                Object next2 = it2.next();
                double score2 = ((MediaFileCacheManager.RemoteMediaFileInfo) next2).getScore();
                if (Double.compare(score, score2) < 0) {
                    next = next2;
                    score = score2;
                }
            } while (it2.hasNext());
        }
        MediaFileCacheManager.RemoteMediaFileInfo remoteMediaFileInfo3 = (MediaFileCacheManager.RemoteMediaFileInfo) next;
        this.this$0.f64840e.d("MediaFileCacheManager", new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final String invoke() {
                return "Download and score stat:\n" + b0.joinToString$default(arrayList4, "\n", null, null, 0, null, null, 62, null);
            }
        });
        if (remoteMediaFileInfo3.getScore() > 1.0E-4d) {
            return remoteMediaFileInfo3;
        }
        Iterator it3 = arrayList4.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next3 = it3.next();
        if (it3.hasNext()) {
            long size = ((MediaFileCacheManager.RemoteMediaFileInfo) next3).getSize();
            do {
                Object next4 = it3.next();
                long size2 = ((MediaFileCacheManager.RemoteMediaFileInfo) next4).getSize();
                if (size > size2) {
                    next3 = next4;
                    size = size2;
                }
            } while (it3.hasNext());
        }
        return (MediaFileCacheManager.RemoteMediaFileInfo) next3;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super MediaFileCacheManager.RemoteMediaFileInfo> cVar) {
        return ((MediaFileCacheManager$pickRemoteMediaFile$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
