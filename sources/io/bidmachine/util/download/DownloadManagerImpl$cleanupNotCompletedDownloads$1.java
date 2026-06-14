package io.bidmachine.util.download;

import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.download.DownloadManagerImpl$cleanupNotCompletedDownloads$1", f = "DownloadManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DownloadManagerImpl$cleanupNotCompletedDownloads$1 extends SuspendLambda implements p {
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$cleanupNotCompletedDownloads$1(DownloadManagerImpl downloadManagerImpl, jc.c cVar) {
        super(2, cVar);
        this.this$0 = downloadManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new DownloadManagerImpl$cleanupNotCompletedDownloads$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        FileUtilsKt.deleteChildFiles(this.this$0.f64899a, new l() { // from class: io.bidmachine.util.download.DownloadManagerImpl$cleanupNotCompletedDownloads$1.1
            {
                super(1);
            }

            @Override // oc.l
            @NotNull
            public final Boolean invoke(@NotNull File it) {
                Intrinsics.checkNotNullParameter(it, "it");
                boolean zIsFile = it.isFile();
                if (zIsFile) {
                    ref$IntRef.element++;
                }
                return Boolean.valueOf(zIsFile);
            }
        });
        this.this$0.f64902d.d("DownloadManager", new oc.a() { // from class: io.bidmachine.util.download.DownloadManagerImpl$cleanupNotCompletedDownloads$1.2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final String invoke() {
                return "Cleanup unused files completed, removed count: " + ref$IntRef.element;
            }
        });
        return m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
        return ((DownloadManagerImpl$cleanupNotCompletedDownloads$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
