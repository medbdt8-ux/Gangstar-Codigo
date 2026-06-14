package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Dispatchers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Dispatchers f78407a = new Dispatchers();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CoroutineDispatcher f78408b = vc.b.f82987k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CoroutineDispatcher f78409c = g1.f78908e;

    private Dispatchers() {
    }

    @NotNull
    public static final CoroutineDispatcher getDefault() {
        return f78408b;
    }

    public static /* synthetic */ void getDefault$annotations() {
    }

    @NotNull
    public static final CoroutineDispatcher getIO() {
        return vc.a.f82985f;
    }

    public static /* synthetic */ void getIO$annotations() {
    }

    @NotNull
    public static final r0 getMain() {
        return kotlinx.coroutines.internal.n.f78982b;
    }

    public static /* synthetic */ void getMain$annotations() {
    }

    @NotNull
    public static final CoroutineDispatcher getUnconfined() {
        return f78409c;
    }

    public static /* synthetic */ void getUnconfined$annotations() {
    }

    public final void shutdown() {
        t.f79139k.shutdown();
        vc.b.f82987k.shutdown$kotlinx_coroutines_core();
    }
}
