package okhttp3.internal.cache;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import okio.Buffer;
import okio.i;
import okio.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class c extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f80594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f80595c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull x delegate, @NotNull l onException) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(onException, "onException");
        this.f80594b = onException;
    }

    @Override // okio.i, okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f80595c) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.f80595c = true;
            this.f80594b.invoke(e10);
        }
    }

    @Override // okio.i, okio.x, java.io.Flushable
    public void flush() {
        if (this.f80595c) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.f80595c = true;
            this.f80594b.invoke(e10);
        }
    }

    @NotNull
    public final l getOnException() {
        return this.f80594b;
    }

    @Override // okio.i, okio.x
    public void write(@NotNull Buffer source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f80595c) {
            source.skip(j10);
            return;
        }
        try {
            super.write(source, j10);
        } catch (IOException e10) {
            this.f80595c = true;
            this.f80594b.invoke(e10);
        }
    }
}
