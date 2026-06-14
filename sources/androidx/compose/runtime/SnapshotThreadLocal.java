package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.internal.ThreadMap;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class SnapshotThreadLocal<T> {
    public static final int $stable = 8;

    @Nullable
    private T mainThreadValue;

    @NotNull
    private final AtomicReference<ThreadMap> map = new AtomicReference<>(ThreadMap_jvmKt.getEmptyThreadMap());

    @NotNull
    private final Object writeMutex = new Object();

    @Nullable
    public final T get() {
        long id2 = Thread.currentThread().getId();
        return id2 == ActualAndroid_androidKt.getMainThreadId() ? this.mainThreadValue : (T) this.map.get().get(id2);
    }

    public final void set(@Nullable T t10) {
        long id2 = Thread.currentThread().getId();
        if (id2 == ActualAndroid_androidKt.getMainThreadId()) {
            this.mainThreadValue = t10;
            return;
        }
        synchronized (this.writeMutex) {
            ThreadMap threadMap = this.map.get();
            if (threadMap.trySet(id2, t10)) {
                return;
            }
            this.map.set(threadMap.newWith(id2, t10));
            m mVar = m.f77947a;
        }
    }
}
