package io.ktor.utils.io;

import io.ktor.utils.io.ByteReadChannel;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.s;
import kotlinx.io.Buffer;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteReadChannelSource implements yc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteReadChannel f70028a;

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelSource$readAtMostTo$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteReadChannelSource$readAtMostTo$1", f = "ByteReadChannelSource.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return ByteReadChannelSource.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ByteReadChannel byteReadChannel = ByteReadChannelSource.this.f70028a;
                this.label = 1;
                obj = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super Boolean> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public ByteReadChannelSource(@NotNull ByteReadChannel origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.f70028a = origin;
    }

    @Override // yc.d, java.lang.AutoCloseable
    public void close() {
        ByteReadChannelKt.cancel(this.f70028a);
    }

    @Override // yc.d
    public long readAtMostTo(@NotNull Buffer sink, long j10) throws InterruptedException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.f70028a.getReadBuffer().exhausted()) {
            BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(null), 1, null);
        }
        if (this.f70028a.getReadBuffer().exhausted()) {
            return -1L;
        }
        return this.f70028a.getReadBuffer().readAtMostTo(sink, j10);
    }
}
