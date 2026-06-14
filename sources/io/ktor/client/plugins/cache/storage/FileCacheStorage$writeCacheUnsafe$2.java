package io.ktor.client.plugins.cache.storage;

import io.ktor.client.plugins.cache.HttpCacheKt;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.jvm.javaio.WritingKt;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCacheUnsafe$2", f = "FileCacheStorage.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
final class FileCacheStorage$writeCacheUnsafe$2 extends SuspendLambda implements oc.p {
    final /* synthetic */ List<c> $caches;
    final /* synthetic */ String $urlHex;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FileCacheStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileCacheStorage$writeCacheUnsafe$2(FileCacheStorage fileCacheStorage, String str, List list, jc.c cVar) {
        super(2, cVar);
        this.this$0 = fileCacheStorage;
        this.$urlHex = str;
        this.$caches = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        FileCacheStorage$writeCacheUnsafe$2 fileCacheStorage$writeCacheUnsafe$2 = new FileCacheStorage$writeCacheUnsafe$2(this.this$0, this.$urlHex, this.$caches, cVar);
        fileCacheStorage$writeCacheUnsafe$2.L$0 = obj;
        return fileCacheStorage$writeCacheUnsafe$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Closeable closeable;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar = (s) this.L$0;
            ByteChannel byteChannel = new ByteChannel(false, 1, null);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(this.this$0.f68911b, this.$urlHex)), 8192);
                try {
                    BuildersKt__Builders_commonKt.launch$default(sVar, null, null, new FileCacheStorage$writeCacheUnsafe$2$1$1(byteChannel, this.$caches, this.this$0, null), 3, null);
                    this.L$0 = bufferedOutputStream;
                    this.label = 1;
                    obj = WritingKt.copyTo$default(byteChannel, bufferedOutputStream, 0L, this, 2, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable = bufferedOutputStream;
                } catch (Throwable th) {
                    th = th;
                    closeable = bufferedOutputStream;
                    throw th;
                }
            } catch (Exception e10) {
                vd.c logger = HttpCacheKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.trace("Exception during saving a cache to a file: " + kotlin.c.stackTraceToString(e10));
                }
                return kotlin.m.f77947a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(closeable, th);
                    throw th3;
                }
            }
        }
        Long lBoxLong = Boxing.boxLong(((Number) obj).longValue());
        CloseableKt.closeFinally(closeable, null);
        return lBoxLong;
    }

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<Object> cVar) {
        return ((FileCacheStorage$writeCacheUnsafe$2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
