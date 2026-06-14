package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.domain.task.InitializeStateLoadCache;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "com.unity3d.services.core.domain.task.InitializeStateLoadCache$doWork$2", f = "InitializeStateLoadCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class InitializeStateLoadCache$doWork$2 extends SuspendLambda implements p {
    final /* synthetic */ InitializeStateLoadCache.Params $params;
    int label;
    final /* synthetic */ InitializeStateLoadCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InitializeStateLoadCache$doWork$2(InitializeStateLoadCache initializeStateLoadCache, InitializeStateLoadCache.Params params, jc.c<? super InitializeStateLoadCache$doWork$2> cVar) {
        super(2, cVar);
        this.this$0 = initializeStateLoadCache;
        this.$params = params;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new InitializeStateLoadCache$doWork$2(this.this$0, this.$params, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM8231constructorimpl;
        InitializeStateLoadCache.LoadCacheResult loadCacheResult;
        a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        InitializeStateLoadCache initializeStateLoadCache = this.this$0;
        InitializeStateLoadCache.Params params = this.$params;
        try {
            Result.a aVar = Result.f77513a;
            DeviceLog.debug("Unity Ads init: check if webapp can be loaded from local cache");
            byte[] webViewData = initializeStateLoadCache.getWebViewData();
            boolean z10 = true;
            if (webViewData == null) {
                loadCacheResult = new InitializeStateLoadCache.LoadCacheResult(true, null, 2, null);
            } else {
                String strSha256 = Utilities.Sha256(webViewData);
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(\"UTF-8\")");
                String str = new String(webViewData, charsetForName);
                if (strSha256 != null && Intrinsics.areEqual(strSha256, params.getConfig().getWebViewHash())) {
                    z10 = false;
                }
                if (!z10) {
                    DeviceLog.info("Unity Ads init: webapp loaded from local cache");
                }
                loadCacheResult = new InitializeStateLoadCache.LoadCacheResult(z10, str);
            }
            objM8231constructorimpl = Result.m8231constructorimpl(loadCacheResult);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8237isSuccessimpl(objM8231constructorimpl)) {
            objM8231constructorimpl = Result.m8231constructorimpl(objM8231constructorimpl);
        } else {
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
            if (thM8234exceptionOrNullimpl != null) {
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
            }
        }
        return Result.m8230boximpl(objM8231constructorimpl);
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Result<InitializeStateLoadCache.LoadCacheResult>> cVar) {
        return ((InitializeStateLoadCache$doWork$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
