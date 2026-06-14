package io.bidmachine.util.cache;

import io.bidmachine.util.cache.MediaFileCacheManager;
import java.io.File;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.cache.MediaFileCacheManager$cleanup$2", f = "MediaFileCacheManager.kt", i = {0, 0, 0, 0}, l = {369}, m = "invokeSuspend", n = {"evictionPolicy", "removedFilesCount", "$this$forEach$iv", "mediaFile"}, s = {"L$0", "L$1", "L$2", "L$4"})
final class MediaFileCacheManager$cleanup$2 extends SuspendLambda implements p {
    final /* synthetic */ MediaFileCacheManager.c $configuration;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$cleanup$2(MediaFileCacheManager.c cVar, MediaFileCacheManager mediaFileCacheManager, jc.c cVar2) {
        super(2, cVar2);
        this.$configuration = cVar;
        this.this$0 = mediaFileCacheManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(MediaFileCacheManager mediaFileCacheManager, File file) {
        Intrinsics.checkNotNullExpressionValue(file, "file");
        return mediaFileCacheManager.g(file);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new MediaFileCacheManager$cleanup$2(this.$configuration, this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01dc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0120 -> B:61:0x01d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0140 -> B:49:0x0143). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.cache.MediaFileCacheManager$cleanup$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
        return ((MediaFileCacheManager$cleanup$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
