package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Endpoint f4859b;

    public w(@NotNull String name, @NotNull Endpoint endpoint) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f4858a = name;
        this.f4859b = endpoint;
    }

    @NotNull
    public final Endpoint getEndpoint() {
        return this.f4859b;
    }

    @NotNull
    public final String getName() {
        return this.f4858a;
    }

    public final void setEndpoint(@NotNull Endpoint endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "<set-?>");
        this.f4859b = endpoint;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f4858a = str;
    }

    @NotNull
    public final <T extends ZiplineService> T take(@NotNull f0 adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        g.i takeScope$zipline_release = this.f4859b.getTakeScope$zipline_release();
        if (takeScope$zipline_release == null) {
            takeScope$zipline_release = new g.i();
        }
        return (T) this.f4859b.take(this.f4858a, takeScope$zipline_release, adapter);
    }
}
