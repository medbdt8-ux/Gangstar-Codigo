package io.ktor.utils.io;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ReaderJob implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteWriteChannel f70053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Job f70054b;

    /* JADX INFO: renamed from: io.ktor.utils.io.ReaderJob$flushAndClose$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ReaderJob", f = "ByteReadChannelOperations.kt", i = {}, l = {311, 313}, m = "flushAndClose", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReaderJob.this.flushAndClose(this);
        }
    }

    public ReaderJob(@NotNull ByteWriteChannel channel, @NotNull Job job) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(job, "job");
        this.f70053a = channel;
        this.f70054b = job;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object flushAndClose(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.ktor.utils.io.ReaderJob.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.utils.io.ReaderJob$flushAndClose$1 r0 = (io.ktor.utils.io.ReaderJob.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ReaderJob$flushAndClose$1 r0 = new io.ktor.utils.io.ReaderJob$flushAndClose$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7b
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            java.lang.Object r2 = r0.L$0
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L54
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.Job r7 = r6.getJob()
            kotlinx.coroutines.JobKt.cancelChildren$default(r7, r5, r4, r5)
            kotlinx.coroutines.Job r7 = r6.getJob()
            kotlin.sequences.f r7 = r7.getChildren()
            java.util.Iterator r7 = r7.iterator()
            r2 = r7
        L54:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L6e
            java.lang.Object r7 = r2.next()
            kotlinx.coroutines.Job r7 = (kotlinx.coroutines.Job) r7
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r7, r5, r4, r5)
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r7.join(r0)
            if (r7 != r1) goto L54
            return r1
        L6e:
            io.ktor.utils.io.ByteWriteChannel r7 = r6.f70053a
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = r7.flushAndClose(r0)
            if (r7 != r1) goto L7b
            return r1
        L7b:
            kotlin.m r7 = kotlin.m.f77947a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ReaderJob.flushAndClose(jc.c):java.lang.Object");
    }

    @NotNull
    public final ByteWriteChannel getChannel() {
        return this.f70053a;
    }

    @Override // io.ktor.utils.io.g
    @NotNull
    public Job getJob() {
        return this.f70054b;
    }
}
