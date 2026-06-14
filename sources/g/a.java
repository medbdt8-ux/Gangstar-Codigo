package g;

import app.cash.zipline.ZiplineService;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ZiplineService f54807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f54808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f54809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f54810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f54811f;

    public a(@NotNull String serviceName, @NotNull ZiplineService service, @NotNull e function, @NotNull List<?> args, @NotNull String encodedCall, @NotNull List<String> serviceNames) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(encodedCall, "encodedCall");
        Intrinsics.checkNotNullParameter(serviceNames, "serviceNames");
        this.f54806a = serviceName;
        this.f54807b = service;
        this.f54808c = function;
        this.f54809d = args;
        this.f54810e = encodedCall;
        this.f54811f = b0.toList(serviceNames);
    }

    @NotNull
    public final List<?> getArgs() {
        return this.f54809d;
    }

    @NotNull
    public final String getEncodedCall() {
        return this.f54810e;
    }

    @NotNull
    public final e getFunction() {
        return this.f54808c;
    }

    @NotNull
    public final ZiplineService getService() {
        return this.f54807b;
    }

    @NotNull
    public final String getServiceName() {
        return this.f54806a;
    }

    @NotNull
    public final List<String> getServiceNames() {
        return this.f54811f;
    }

    @NotNull
    public String toString() {
        return "Call(receiver=" + this.f54807b + ", function=" + this.f54808c.getSignature() + ", args=" + this.f54809d + ")";
    }
}
