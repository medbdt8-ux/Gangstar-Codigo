package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f79005b = AtomicIntegerFieldUpdater.newUpdater(m.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f79006a;

    public m(@NotNull Throwable th, boolean z10) {
        this.f79006a = th;
        this._handled$volatile = z10 ? 1 : 0;
    }

    public final boolean getHandled() {
        return f79005b.get(this) == 1;
    }

    public final boolean makeHandled() {
        return f79005b.compareAndSet(this, 0, 1);
    }

    @NotNull
    public String toString() {
        return DebugStringsKt.getClassSimpleName(this) + '[' + this.f79006a + ']';
    }

    public /* synthetic */ m(Throwable th, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
        this(th, (i10 & 2) != 0 ? false : z10);
    }
}
