package kotlinx.serialization.json.internal;

import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f79549a;

    public b0(@NotNull InputStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        this.f79549a = new n(stream, kotlin.text.c.f78271b);
    }

    @Override // kotlinx.serialization.json.internal.z
    public int read(@NotNull char[] buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return this.f79549a.read(buffer, i10, i11);
    }

    public final void release() {
        this.f79549a.release();
    }
}
