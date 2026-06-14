package io.bidmachine.util.download;

import androidx.compose.material.MenuKt;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.util.download.DownloadManager;
import io.bidmachine.util.download.DownloadManagerImpl;
import java.io.File;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlin.time.Duration;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.download.DownloadManagerImpl$runDownload$1", f = "DownloadManagerImpl.kt", i = {}, l = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, MenuKt.InTransitionDuration}, m = "invokeSuspend", n = {}, s = {})
final class DownloadManagerImpl$runDownload$1 extends SuspendLambda implements p {
    final /* synthetic */ DownloadManagerImpl.DownloadKey $downloadKey;
    final /* synthetic */ File $outputFile;
    final /* synthetic */ Duration $timeout;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$runDownload$1(DownloadManagerImpl downloadManagerImpl, String str, File file, Duration duration, DownloadManagerImpl.DownloadKey downloadKey, jc.c cVar) {
        super(2, cVar);
        this.this$0 = downloadManagerImpl;
        this.$url = str;
        this.$outputFile = file;
        this.$timeout = duration;
        this.$downloadKey = downloadKey;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new DownloadManagerImpl$runDownload$1(this.this$0, this.$url, this.$outputFile, this.$timeout, this.$downloadKey, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r6 = r6.m8239unboximpl()
            goto L47
        L18:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L20:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L32
        L24:
            kotlin.ResultKt.throwOnFailure(r6)
            io.bidmachine.util.download.DownloadManagerImpl r6 = r5.this$0
            r5.label = r3
            java.lang.Object r6 = r6.ensureCleanupCompleted$bidmachine_android_sdk_ca_3_5_0(r5)
            if (r6 != r0) goto L32
            return r0
        L32:
            io.bidmachine.util.download.DownloadManagerImpl r6 = r5.this$0
            io.bidmachine.util.download.DownloadManagerImpl$b r6 = io.bidmachine.util.download.DownloadManagerImpl.access$getContentFetcher(r6)
            java.lang.String r1 = r5.$url
            java.io.File r3 = r5.$outputFile
            kotlin.time.Duration r4 = r5.$timeout
            r5.label = r2
            java.lang.Object r6 = r6.mo8043getWS52aQU(r1, r3, r4, r5)
            if (r6 != r0) goto L47
            return r0
        L47:
            boolean r0 = kotlin.Result.m8236isFailureimpl(r6)
            if (r0 == 0) goto L4f
            r0 = 0
            goto L50
        L4f:
            r0 = r6
        L50:
            io.bidmachine.util.download.DownloadManager$DownloadData r0 = (io.bidmachine.util.download.DownloadManager.DownloadData) r0
            io.bidmachine.util.download.DownloadManagerImpl r1 = r5.this$0
            java.lang.Object r1 = io.bidmachine.util.download.DownloadManagerImpl.access$getActiveDownloadsLock$p(r1)
            io.bidmachine.util.download.DownloadManagerImpl r2 = r5.this$0
            io.bidmachine.util.download.DownloadManagerImpl$DownloadKey r3 = r5.$downloadKey
            monitor-enter(r1)
            java.util.Map r2 = io.bidmachine.util.download.DownloadManagerImpl.access$getActiveDownloads$p(r2)     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r2 = r2.remove(r3)     // Catch: java.lang.Throwable -> L9d
            io.bidmachine.util.download.DownloadManager$DownloadTask r2 = (io.bidmachine.util.download.DownloadManager.DownloadTask) r2     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r1)
            if (r0 == 0) goto L6f
            java.lang.Object r6 = kotlin.Result.m8231constructorimpl(r0)
            goto L98
        L6f:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to download content from url ("
            r1.append(r2)
            java.lang.String r2 = r5.$url
            r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.Throwable r6 = kotlin.Result.m8234exceptionOrNullimpl(r6)
            r0.<init>(r1, r6)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r6 = kotlin.Result.m8231constructorimpl(r6)
        L98:
            kotlin.Result r6 = kotlin.Result.m8230boximpl(r6)
            return r6
        L9d:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$runDownload$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Result<DownloadManager.DownloadData>> cVar) {
        return ((DownloadManagerImpl$runDownload$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
