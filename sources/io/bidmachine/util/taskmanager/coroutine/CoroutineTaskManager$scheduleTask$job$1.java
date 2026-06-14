package io.bidmachine.util.taskmanager.coroutine;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager$scheduleTask$job$1", f = "CoroutineTaskManager.kt", i = {0, 1}, l = {25, 29}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
final class CoroutineTaskManager$scheduleTask$job$1 extends SuspendLambda implements p {
    final /* synthetic */ long $delayMs;
    final /* synthetic */ Runnable $task;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CoroutineTaskManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoroutineTaskManager$scheduleTask$job$1(long j10, Runnable runnable, CoroutineTaskManager coroutineTaskManager, jc.c cVar) {
        super(2, cVar);
        this.$delayMs = j10;
        this.$task = runnable;
        this.this$0 = coroutineTaskManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        CoroutineTaskManager$scheduleTask$job$1 coroutineTaskManager$scheduleTask$job$1 = new CoroutineTaskManager$scheduleTask$job$1(this.$delayMs, this.$task, this.this$0, cVar);
        coroutineTaskManager$scheduleTask$job$1.L$0 = obj;
        return coroutineTaskManager$scheduleTask$job$1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(1:42)|(1:(1:(8:6|7|29|30|44|31|32|33)(2:9|10))(2:11|12))(3:16|17|(2:19|(1:21)))|22|23|(2:25|(1:27))(1:28)|29|30|44|31|32|33|(1:(0))) */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.s r0 = (kotlinx.coroutines.s) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L5f
            goto L5d
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.s r1 = (kotlinx.coroutines.s) r1
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L26
            goto L43
        L26:
            r9 = move-exception
            goto L6b
        L28:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            r1 = r9
            kotlinx.coroutines.s r1 = (kotlinx.coroutines.s) r1
            long r4 = r8.$delayMs     // Catch: java.lang.Throwable -> L26
            r6 = 0
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L43
            r8.L$0 = r1     // Catch: java.lang.Throwable -> L26
            r8.label = r3     // Catch: java.lang.Throwable -> L26
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r4, r8)     // Catch: java.lang.Throwable -> L26
            if (r9 != r0) goto L43
            return r0
        L43:
            java.lang.Runnable r9 = r8.$task     // Catch: java.lang.Throwable -> L26
            boolean r3 = r9 instanceof ca.c     // Catch: java.lang.Throwable -> L5f
            if (r3 == 0) goto L5a
            ca.c r9 = (ca.c) r9     // Catch: java.lang.Throwable -> L5f
            kotlin.coroutines.CoroutineContext r3 = r1.getCoroutineContext()     // Catch: java.lang.Throwable -> L5f
            r8.L$0 = r1     // Catch: java.lang.Throwable -> L5f
            r8.label = r2     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r9 = r9.runSuspend(r3, r8)     // Catch: java.lang.Throwable -> L5f
            if (r9 != r0) goto L5d
            return r0
        L5a:
            r9.run()     // Catch: java.lang.Throwable -> L5f
        L5d:
            kotlin.m r9 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L5f
        L5f:
            io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager r9 = r8.this$0
            java.lang.Runnable r0 = r8.$task
            r9.b(r0)     // Catch: java.lang.Throwable -> L68
            kotlin.m r9 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L68
        L68:
            kotlin.m r9 = kotlin.m.f77947a
            return r9
        L6b:
            io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager r0 = r8.this$0
            java.lang.Runnable r1 = r8.$task
            r0.b(r1)     // Catch: java.lang.Throwable -> L74
            kotlin.m r0 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L74
        L74:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager$scheduleTask$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
        return ((CoroutineTaskManager$scheduleTask$job$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
