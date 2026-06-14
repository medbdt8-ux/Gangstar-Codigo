package coil.util;

import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import coil.size.Size;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public /* synthetic */ d(l lVar) {
        this();
    }

    @MainThread
    public abstract boolean allowHardwareMainThread(@NotNull Size size);

    @WorkerThread
    public abstract boolean allowHardwareWorkerThread();

    private d() {
    }
}
