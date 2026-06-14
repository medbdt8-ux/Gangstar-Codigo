package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f80720a = new LinkedHashSet();

    public final synchronized void connected(@NotNull n route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.f80720a.remove(route);
    }

    public final synchronized void failed(@NotNull n failedRoute) {
        Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        this.f80720a.add(failedRoute);
    }

    public final synchronized boolean shouldPostpone(@NotNull n route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.f80720a.contains(route);
    }
}
