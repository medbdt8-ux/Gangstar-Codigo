package io.ktor.http.cio;

import io.ktor.http.cio.n;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class n {

    public static final class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Source f69579a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Source body) {
            super(null);
            Intrinsics.checkNotNullParameter(body, "body");
            this.f69579a = body;
        }

        @NotNull
        public final Source getBody() {
            return this.f69579a;
        }

        @Override // io.ktor.http.cio.n
        public void release() {
            this.f69579a.close();
        }
    }

    public static final class b extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Deferred f69580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteReadChannel f69581b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Deferred headers, @NotNull ByteReadChannel body) {
            super(null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(body, "body");
            this.f69580a = headers;
            this.f69581b = body;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m b(b bVar, Throwable th) {
            if (th != null) {
                ((HttpHeadersMap) bVar.f69580a.getCompleted()).release();
            }
            return kotlin.m.f77947a;
        }

        @NotNull
        public final ByteReadChannel getBody() {
            return this.f69581b;
        }

        @NotNull
        public final Deferred getHeaders() {
            return this.f69580a;
        }

        @Override // io.ktor.http.cio.n
        public void release() {
            this.f69580a.invokeOnCompletion(new oc.l() { // from class: io.ktor.http.cio.o
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return n.b.b(this.f69583a, (Throwable) obj);
                }
            });
            MultipartJvmAndPosixKt.discardBlocking(this.f69581b);
        }
    }

    public static final class c extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Source f69582a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull Source body) {
            super(null);
            Intrinsics.checkNotNullParameter(body, "body");
            this.f69582a = body;
        }

        @NotNull
        public final Source getBody() {
            return this.f69582a;
        }

        @Override // io.ktor.http.cio.n
        public void release() {
            this.f69582a.close();
        }
    }

    public /* synthetic */ n(kotlin.jvm.internal.l lVar) {
        this();
    }

    public abstract void release();

    private n() {
    }
}
