package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlin.ranges.m;
import kotlinx.coroutines.internal.SystemPropsKt;
import kotlinx.coroutines.internal.SystemPropsKt__SystemProps_commonKt;
import org.jetbrains.annotations.NotNull;
import vc.d;
import vc.f;
import vc.g;

/* JADX INFO: loaded from: classes10.dex */
public final class TasksKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f79042a = SystemPropsKt.systemProp("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f79043b = SystemPropsKt__SystemProps_commonKt.systemProp$default("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, (Object) null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f79044c = SystemPropsKt__SystemProps_commonKt.systemProp$default("kotlinx.coroutines.scheduler.core.pool.size", m.coerceAtLeast(SystemPropsKt.getAVAILABLE_PROCESSORS(), 2), 1, 0, 8, (Object) null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f79045d = SystemPropsKt__SystemProps_commonKt.systemProp$default("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, (Object) null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f79046e = TimeUnit.SECONDS.toNanos(SystemPropsKt__SystemProps_commonKt.systemProp$default("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, (Object) null));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static f f79047f = d.f82988a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String a(boolean z10) {
        return z10 ? "Blocking" : "Non-blocking";
    }

    @NotNull
    public static final g asTask(@NotNull Runnable runnable, long j10, boolean z10) {
        return new a(runnable, j10, z10);
    }

    public static final boolean isBlocking(@NotNull g gVar) {
        return gVar.f82995b;
    }
}
