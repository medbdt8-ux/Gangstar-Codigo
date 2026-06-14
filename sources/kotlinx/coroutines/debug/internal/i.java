package kotlinx.coroutines.debug.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f78610a;

    public i(Object obj, @Nullable ReferenceQueue<Object> referenceQueue) {
        super(obj, referenceQueue);
        this.f78610a = obj != null ? obj.hashCode() : 0;
    }
}
