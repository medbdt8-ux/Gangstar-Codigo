package app.cash.zipline.internal;

import app.cash.zipline.EventListener;
import app.cash.zipline.Zipline;
import app.cash.zipline.internal.HostService;
import app.cash.zipline.internal.bridge.Endpoint;
import app.cash.zipline.internal.bridge.SerializableZiplineServiceType;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements HostService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Endpoint f4873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Zipline f4874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventListener f4875c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CoroutineEventLoop f4876e;

    public e(@NotNull Endpoint endpoint, @NotNull Zipline zipline, @NotNull EventListener eventListener, @NotNull CoroutineEventLoop eventLoop) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(zipline, "zipline");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(eventLoop, "eventLoop");
        this.f4873a = endpoint;
        this.f4874b = zipline;
        this.f4875c = eventListener;
        this.f4876e = eventLoop;
    }

    @Override // app.cash.zipline.internal.HostService
    public void clearTimeout(int i10) {
        this.f4876e.clearTimeout(i10);
    }

    @Override // app.cash.zipline.internal.HostService, app.cash.zipline.internal.EndpointService, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
    public void close() {
        HostService.DefaultImpls.close(this);
    }

    @Override // app.cash.zipline.internal.HostService, app.cash.zipline.internal.EndpointService
    @NotNull
    public Set<String> getServiceNames() {
        return this.f4873a.getServiceNames();
    }

    @Override // app.cash.zipline.internal.HostService
    public void log(@NotNull String level, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        LogAndroidKt.log(level, message, th);
    }

    @Override // app.cash.zipline.internal.HostService
    public void serviceLeaked(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f4875c.serviceLeaked(this.f4874b, name);
    }

    @Override // app.cash.zipline.internal.HostService, app.cash.zipline.internal.EndpointService
    @Nullable
    public SerializableZiplineServiceType serviceType(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f4873a.serviceType(name);
    }

    @Override // app.cash.zipline.internal.HostService
    public void setTimeout(int i10, int i11) {
        this.f4876e.setTimeout(i10, i11);
    }
}
