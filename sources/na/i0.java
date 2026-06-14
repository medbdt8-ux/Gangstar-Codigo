package na;

import io.ktor.http.Parameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class i0 extends io.ktor.util.g0 implements h0 {
    public i0() {
        this(0, 1, null);
    }

    public /* synthetic */ i0(int i10, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? 8 : i10);
    }

    @Override // io.ktor.util.g0, io.ktor.util.d0
    @NotNull
    public Parameters build() {
        return new j0(f());
    }

    public i0(int i10) {
        super(true, i10);
    }
}
