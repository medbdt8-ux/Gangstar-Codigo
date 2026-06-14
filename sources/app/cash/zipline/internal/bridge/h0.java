package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import java.lang.ref.PhantomReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class h0 extends PhantomReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Endpoint f4820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final OutboundCallHandler f4822c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(@NotNull Endpoint endpoint, @NotNull String serviceName, @NotNull OutboundCallHandler callHandler, @NotNull ZiplineService service) {
        super(service, LeakCanaryJniKt.f4738b);
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(callHandler, "callHandler");
        Intrinsics.checkNotNullParameter(service, "service");
        this.f4820a = endpoint;
        this.f4821b = serviceName;
        this.f4822c = callHandler;
    }

    public final void afterGc() {
        LeakCanaryJniKt.f4737a.remove(this);
        if (this.f4822c.getServiceState$zipline_release().getClosed()) {
            return;
        }
        this.f4820a.getEventListener$zipline_release().serviceLeaked(this.f4821b);
    }

    @NotNull
    public final Endpoint getEndpoint() {
        return this.f4820a;
    }
}
