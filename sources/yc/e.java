package yc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f83456a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f83457b = AtomicIntegerFieldUpdater.newUpdater(e.class, "copyCount");
    private volatile int copyCount;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    @Override // yc.f
    public void addCopy() {
        f83457b.incrementAndGet(this);
    }

    @Override // yc.f
    public boolean getShared() {
        return this.copyCount > 0;
    }

    @Override // yc.f
    public boolean removeCopy() {
        if (this.copyCount == 0) {
            return false;
        }
        int iDecrementAndGet = f83457b.decrementAndGet(this);
        if (iDecrementAndGet >= 0) {
            return true;
        }
        if (iDecrementAndGet == -1) {
            this.copyCount = 0;
            return false;
        }
        throw new IllegalStateException(("Shared copies count is negative: " + (iDecrementAndGet + 1)).toString());
    }
}
