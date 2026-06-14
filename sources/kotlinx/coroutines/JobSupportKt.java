package kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class JobSupportKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.u f78444a = new kotlinx.coroutines.internal.u("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.u f78445b = new kotlinx.coroutines.internal.u("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.u f78446c = new kotlinx.coroutines.internal.u("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.u f78447d = new kotlinx.coroutines.internal.u("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.u f78448e = new kotlinx.coroutines.internal.u("SEALED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c0 f78449f = new c0(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c0 f78450g = new c0(true);

    @Nullable
    public static final Object boxIncomplete(@Nullable Object obj) {
        return obj instanceof j0 ? new k0((j0) obj) : obj;
    }

    @Nullable
    public static final Object unboxState(@Nullable Object obj) {
        j0 j0Var;
        k0 k0Var = obj instanceof k0 ? (k0) obj : null;
        return (k0Var == null || (j0Var = k0Var.f79000a) == null) ? obj : j0Var;
    }
}
