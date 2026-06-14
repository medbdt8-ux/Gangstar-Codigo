package app.cash.zipline.internal;

import app.cash.zipline.EventListener;
import app.cash.zipline.Zipline;
import app.cash.zipline.ZiplineService;
import app.cash.zipline.internal.bridge.Endpoint;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends Endpoint.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EventListener f4699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Zipline f4700b;

    public b(@NotNull EventListener delegate, @NotNull Zipline zipline) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(zipline, "zipline");
        this.f4699a = delegate;
        this.f4700b = zipline;
    }

    @Override // app.cash.zipline.internal.bridge.Endpoint.a
    public void bindService(@NotNull String name, @NotNull ZiplineService service) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(service, "service");
        this.f4699a.bindService(this.f4700b, name, service);
    }

    @Override // app.cash.zipline.internal.bridge.Endpoint.a
    public void callEnd(@NotNull g.a call, @NotNull g.b result, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.f4699a.callEnd(this.f4700b, call, result, obj);
    }

    @Override // app.cash.zipline.internal.bridge.Endpoint.a
    @Nullable
    public Object callStart(@NotNull g.a call) {
        Intrinsics.checkNotNullParameter(call, "call");
        return this.f4699a.callStart(this.f4700b, call);
    }

    @NotNull
    public final EventListener getDelegate() {
        return this.f4699a;
    }

    @NotNull
    public final Zipline getZipline() {
        return this.f4700b;
    }

    @Override // app.cash.zipline.internal.bridge.Endpoint.a
    public void serviceLeaked(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f4699a.serviceLeaked(this.f4700b, name);
    }

    @Override // app.cash.zipline.internal.bridge.Endpoint.a
    public void takeService(@NotNull String name, @NotNull ZiplineService service) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(service, "service");
        this.f4699a.takeService(this.f4700b, name, service);
    }
}
