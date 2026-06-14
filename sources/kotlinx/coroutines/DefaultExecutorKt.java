package kotlinx.coroutines;

import kotlinx.coroutines.internal.MainDispatchersKt;
import kotlinx.coroutines.internal.SystemPropsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultExecutorKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f78405a = SystemPropsKt.systemProp("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Delay f78406b = a();

    /* JADX WARN: Multi-variable type inference failed */
    private static final Delay a() {
        if (!f78405a) {
            return t.f79139k;
        }
        r0 main = Dispatchers.getMain();
        return (MainDispatchersKt.isMissing(main) || !(main instanceof Delay)) ? t.f79139k : (Delay) main;
    }

    @NotNull
    public static final Delay getDefaultDelay() {
        return f78406b;
    }

    public static /* synthetic */ void getDefaultDelay$annotations() {
    }
}
