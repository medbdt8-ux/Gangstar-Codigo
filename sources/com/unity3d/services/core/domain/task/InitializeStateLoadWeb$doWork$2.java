package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.domain.task.InitializeStateLoadWeb;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "com.unity3d.services.core.domain.task.InitializeStateLoadWeb$doWork$2", f = "InitializeStateLoadWeb.kt", i = {0, 0, 1}, l = {46, 64, 71}, m = "invokeSuspend", n = {"$this$withContext", "request", "request"}, s = {"L$0", "L$3", "L$2"})
final class InitializeStateLoadWeb$doWork$2 extends SuspendLambda implements p {
    final /* synthetic */ InitializeStateLoadWeb.Params $params;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ InitializeStateLoadWeb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InitializeStateLoadWeb$doWork$2(InitializeStateLoadWeb.Params params, InitializeStateLoadWeb initializeStateLoadWeb, jc.c<? super InitializeStateLoadWeb$doWork$2> cVar) {
        super(2, cVar);
        this.$params = params;
        this.this$0 = initializeStateLoadWeb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        InitializeStateLoadWeb$doWork$2 initializeStateLoadWeb$doWork$2 = new InitializeStateLoadWeb$doWork$2(this.$params, this.this$0, cVar);
        initializeStateLoadWeb$doWork$2.L$0 = obj;
        return initializeStateLoadWeb$doWork$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016e A[Catch: all -> 0x0020, CancellationException -> 0x0023, TryCatch #6 {CancellationException -> 0x0023, all -> 0x0020, blocks: (B:8:0x0018, B:54:0x018d, B:58:0x01b0, B:60:0x01ba, B:63:0x01c5, B:64:0x01d7, B:66:0x01da, B:67:0x01e6, B:49:0x0168, B:51:0x016e, B:55:0x0190, B:56:0x01a2, B:48:0x015e, B:41:0x0130, B:57:0x01a3, B:40:0x0126, B:27:0x0075, B:17:0x003d, B:46:0x0155, B:43:0x0136), top: B:83:0x000c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0190 A[Catch: all -> 0x0020, CancellationException -> 0x0023, TryCatch #6 {CancellationException -> 0x0023, all -> 0x0020, blocks: (B:8:0x0018, B:54:0x018d, B:58:0x01b0, B:60:0x01ba, B:63:0x01c5, B:64:0x01d7, B:66:0x01da, B:67:0x01e6, B:49:0x0168, B:51:0x016e, B:55:0x0190, B:56:0x01a2, B:48:0x015e, B:41:0x0130, B:57:0x01a3, B:40:0x0126, B:27:0x0075, B:17:0x003d, B:46:0x0155, B:43:0x0136), top: B:83:0x000c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ba A[Catch: all -> 0x0020, CancellationException -> 0x0023, TryCatch #6 {CancellationException -> 0x0023, all -> 0x0020, blocks: (B:8:0x0018, B:54:0x018d, B:58:0x01b0, B:60:0x01ba, B:63:0x01c5, B:64:0x01d7, B:66:0x01da, B:67:0x01e6, B:49:0x0168, B:51:0x016e, B:55:0x0190, B:56:0x01a2, B:48:0x015e, B:41:0x0130, B:57:0x01a3, B:40:0x0126, B:27:0x0075, B:17:0x003d, B:46:0x0155, B:43:0x0136), top: B:83:0x000c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01da A[Catch: all -> 0x0020, CancellationException -> 0x0023, TryCatch #6 {CancellationException -> 0x0023, all -> 0x0020, blocks: (B:8:0x0018, B:54:0x018d, B:58:0x01b0, B:60:0x01ba, B:63:0x01c5, B:64:0x01d7, B:66:0x01da, B:67:0x01e6, B:49:0x0168, B:51:0x016e, B:55:0x0190, B:56:0x01a2, B:48:0x015e, B:41:0x0130, B:57:0x01a3, B:40:0x0126, B:27:0x0075, B:17:0x003d, B:46:0x0155, B:43:0x0136), top: B:83:0x000c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0209  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.unity3d.services.core.network.model.HttpRequest] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r37) {
        /*
            Method dump skipped, instruction units count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.services.core.domain.task.InitializeStateLoadWeb$doWork$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Result<InitializeStateLoadWeb.LoadWebResult>> cVar) {
        return ((InitializeStateLoadWeb$doWork$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
