package la;

import io.ktor.http.Headers;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class r extends OutgoingContent.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.f f79757b = kotlin.g.lazy(new oc.a() { // from class: la.q
        @Override // oc.a
        public final Object invoke() {
            return r.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteChannel b() {
        return new ByteChannel(false, 1, null);
    }

    private final ByteChannel c() {
        return (ByteChannel) this.f79757b.getValue();
    }

    @NotNull
    public final ByteWriteChannel getOutput() {
        return c();
    }

    @Nullable
    public final Object pipeTo(@NotNull ByteWriteChannel byteWriteChannel, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        Object objCopyAndClose = ByteReadChannelOperationsKt.copyAndClose(c(), byteWriteChannel, cVar);
        return objCopyAndClose == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCopyAndClose : kotlin.m.f77947a;
    }

    public abstract void verify(@NotNull Headers headers);
}
