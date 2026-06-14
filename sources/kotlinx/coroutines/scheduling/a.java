package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.DebugStringsKt;
import org.jetbrains.annotations.NotNull;
import vc.g;

/* JADX INFO: loaded from: classes10.dex */
final class a extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f79053c;

    public a(@NotNull Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.f79053c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f79053c.run();
    }

    @NotNull
    public String toString() {
        return "Task[" + DebugStringsKt.getClassSimpleName(this.f79053c) + '@' + DebugStringsKt.getHexAddress(this.f79053c) + ", " + this.f82994a + ", " + TasksKt.a(this.f82995b) + ']';
    }
}
