package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ZiplineService f4799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0 f4800b;

    public b0(@NotNull ZiplineService service, @NotNull f0 adapter) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.f4799a = service;
        this.f4800b = adapter;
    }

    public final void bind(@NotNull Endpoint endpoint, @NotNull String name) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(name, "name");
        endpoint.bind(name, this.f4799a, this.f4800b);
    }

    @NotNull
    public final f0 getAdapter() {
        return this.f4800b;
    }

    @NotNull
    public final ZiplineService getService() {
        return this.f4799a;
    }
}
