package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.domain.task.InitializeStateReset;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "com.unity3d.services.core.domain.task.InitializeStateReset$doWork$2", f = "InitializeStateReset.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
final class InitializeStateReset$doWork$2 extends SuspendLambda implements p {
    final /* synthetic */ InitializeStateReset.Params $params;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ InitializeStateReset this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InitializeStateReset$doWork$2(InitializeStateReset.Params params, InitializeStateReset initializeStateReset, jc.c<? super InitializeStateReset$doWork$2> cVar) {
        super(2, cVar);
        this.$params = params;
        this.this$0 = initializeStateReset;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new InitializeStateReset$doWork$2(this.$params, this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0080 A[Catch: all -> 0x0018, CancellationException -> 0x001b, TryCatch #2 {CancellationException -> 0x001b, all -> 0x0018, blocks: (B:6:0x0014, B:26:0x0063, B:31:0x0071, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:38:0x0096, B:40:0x0099, B:42:0x00a5, B:43:0x00b0, B:44:0x00b2, B:45:0x00bb, B:46:0x00c2, B:47:0x00c3, B:48:0x00ca, B:29:0x0069, B:30:0x0070, B:15:0x002d, B:17:0x003a, B:19:0x003f, B:22:0x0047), top: B:59:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3 A[Catch: all -> 0x0018, CancellationException -> 0x001b, TryCatch #2 {CancellationException -> 0x001b, all -> 0x0018, blocks: (B:6:0x0014, B:26:0x0063, B:31:0x0071, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:38:0x0096, B:40:0x0099, B:42:0x00a5, B:43:0x00b0, B:44:0x00b2, B:45:0x00bb, B:46:0x00c2, B:47:0x00c3, B:48:0x00ca, B:29:0x0069, B:30:0x0070, B:15:0x002d, B:17:0x003a, B:19:0x003f, B:22:0x0047), top: B:59:0x0008 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.services.core.domain.task.InitializeStateReset$doWork$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Result<? extends Configuration>> cVar) {
        return ((InitializeStateReset$doWork$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
