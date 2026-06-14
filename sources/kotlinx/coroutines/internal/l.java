package kotlinx.coroutines.internal;

import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78971a = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public l(boolean z10) {
        this._cur$volatile = new m(8, z10);
    }

    public final boolean addLast(@NotNull Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78971a;
        while (true) {
            m mVar = (m) atomicReferenceFieldUpdater.get(this);
            int iAddLast = mVar.addLast(obj);
            if (iAddLast == 0) {
                return true;
            }
            if (iAddLast == 1) {
                androidx.concurrent.futures.a.a(f78971a, this, mVar, mVar.next());
            } else if (iAddLast == 2) {
                return false;
            }
        }
    }

    public final void close() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78971a;
        while (true) {
            m mVar = (m) atomicReferenceFieldUpdater.get(this);
            if (mVar.close()) {
                return;
            } else {
                androidx.concurrent.futures.a.a(f78971a, this, mVar, mVar.next());
            }
        }
    }

    public final int getSize() {
        return ((m) f78971a.get(this)).getSize();
    }

    public final boolean isClosed() {
        return ((m) f78971a.get(this)).isClosed();
    }

    public final boolean isEmpty() {
        return ((m) f78971a.get(this)).isEmpty();
    }

    @NotNull
    public final <R> List<R> map(@NotNull oc.l lVar) {
        return ((m) f78971a.get(this)).map(lVar);
    }

    @Nullable
    public final Object removeFirstOrNull() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78971a;
        while (true) {
            m mVar = (m) atomicReferenceFieldUpdater.get(this);
            Object objRemoveFirstOrNull = mVar.removeFirstOrNull();
            if (objRemoveFirstOrNull != m.f78975h) {
                return objRemoveFirstOrNull;
            }
            androidx.concurrent.futures.a.a(f78971a, this, mVar, mVar.next());
        }
    }
}
