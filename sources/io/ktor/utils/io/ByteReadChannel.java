package io.ktor.utils.io;

import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ByteReadChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f70023a = Companion.f70024a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f70024a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ByteReadChannel f70025b = new ByteReadChannel() { // from class: io.ktor.utils.io.ByteReadChannel$Companion$Empty$1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Throwable f70026b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Source f70027c = new Buffer();

            public static /* synthetic */ void getReadBuffer$annotations() {
            }

            @Override // io.ktor.utils.io.ByteReadChannel
            public Object awaitContent(int i10, jc.c<? super Boolean> cVar) {
                return Boxing.boxBoolean(false);
            }

            @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
            public void cancel(Throwable th) {
            }

            @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
            public Throwable getClosedCause() {
                return this.f70026b;
            }

            @Override // io.ktor.utils.io.ByteReadChannel
            public Source getReadBuffer() {
                return this.f70027c;
            }

            @Override // io.ktor.utils.io.ByteReadChannel
            public boolean isClosedForRead() {
                return true;
            }
        };

        private Companion() {
        }

        @NotNull
        public final ByteReadChannel getEmpty() {
            return f70025b;
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ Object awaitContent$default(ByteReadChannel byteReadChannel, int i10, jc.c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitContent");
            }
            if ((i11 & 1) != 0) {
                i10 = 1;
            }
            return byteReadChannel.awaitContent(i10, cVar);
        }

        public static /* synthetic */ void getReadBuffer$annotations() {
        }
    }

    @Nullable
    Object awaitContent(int i10, @NotNull jc.c<? super Boolean> cVar);

    void cancel(@Nullable Throwable th);

    @Nullable
    Throwable getClosedCause();

    @NotNull
    Source getReadBuffer();

    boolean isClosedForRead();
}
