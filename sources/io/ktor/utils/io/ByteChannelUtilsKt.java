package io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.Job;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteChannelUtilsKt {
    public static final void attachJob(@NotNull final ByteChannel byteChannel, @NotNull Job job) {
        Intrinsics.checkNotNullParameter(byteChannel, "<this>");
        Intrinsics.checkNotNullParameter(job, "job");
        job.invokeOnCompletion(new l() { // from class: io.ktor.utils.io.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return ByteChannelUtilsKt.b(byteChannel, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m b(ByteChannel byteChannel, Throwable th) {
        if (th != null) {
            byteChannel.cancel(th);
        }
        return m.f77947a;
    }

    public static final void attachJob(@NotNull ByteChannel byteChannel, @NotNull g job) {
        Intrinsics.checkNotNullParameter(byteChannel, "<this>");
        Intrinsics.checkNotNullParameter(job, "job");
        attachJob(byteChannel, job.getJob());
    }
}
