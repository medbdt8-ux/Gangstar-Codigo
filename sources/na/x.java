package na;

import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class x extends io.ktor.util.g0 {
    public x() {
        this(0, 1, null);
    }

    @Override // io.ktor.util.g0
    protected void g(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        super.g(name);
        HttpHeaders.f69372a.checkHeaderName(name);
    }

    @Override // io.ktor.util.g0
    protected void h(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super.h(value);
        HttpHeaders.f69372a.checkHeaderValue(value);
    }

    public x(int i10) {
        super(true, i10);
    }

    @Override // io.ktor.util.g0, io.ktor.util.d0
    @NotNull
    public Headers build() {
        return new y(f());
    }

    public /* synthetic */ x(int i10, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? 8 : i10);
    }
}
