package coil.util;

import coil.size.Size;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class e extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5859a;

    public e(boolean z10) {
        super(null);
        this.f5859a = z10;
    }

    @Override // coil.util.d
    public boolean allowHardwareMainThread(@NotNull Size size) {
        return this.f5859a;
    }

    @Override // coil.util.d
    public boolean allowHardwareWorkerThread() {
        return this.f5859a;
    }
}
