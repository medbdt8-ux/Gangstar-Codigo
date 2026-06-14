package io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteReadChannel f70074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Job f70075b;

    public j(@NotNull ByteReadChannel channel, @NotNull Job job) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(job, "job");
        this.f70074a = channel;
        this.f70075b = job;
    }

    @NotNull
    public final ByteReadChannel getChannel() {
        return this.f70074a;
    }

    @Override // io.ktor.utils.io.g
    @NotNull
    public Job getJob() {
        return this.f70075b;
    }
}
