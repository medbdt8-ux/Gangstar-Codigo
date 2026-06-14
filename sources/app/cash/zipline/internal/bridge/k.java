package app.cash.zipline.internal.bridge;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KSerializer f4835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InboundService f4836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g.e f4837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SuspendCallback f4838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f4839g;

    public k(@NotNull String serviceName, @Nullable a aVar, @Nullable KSerializer kSerializer, @Nullable InboundService inboundService, @NotNull g.e function, @Nullable SuspendCallback suspendCallback, @NotNull List<?> args) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(args, "args");
        this.f4833a = serviceName;
        this.f4834b = aVar;
        this.f4835c = kSerializer;
        this.f4836d = inboundService;
        this.f4837e = function;
        this.f4838f = suspendCallback;
        this.f4839g = args;
    }

    @NotNull
    public final List<?> getArgs() {
        return this.f4839g;
    }

    @Nullable
    public final a getArgsListSerializer() {
        return this.f4834b;
    }

    @NotNull
    public final g.e getFunction() {
        return this.f4837e;
    }

    @Nullable
    public final InboundService getInboundService() {
        return this.f4836d;
    }

    @NotNull
    public final String getServiceName() {
        return this.f4833a;
    }

    @Nullable
    public final SuspendCallback getSuspendCallback() {
        return this.f4838f;
    }

    @Nullable
    public final KSerializer getSuspendCallbackSerializer() {
        return this.f4835c;
    }

    @NotNull
    public String toString() {
        return "Call(receiver=" + this.f4833a + ", function=" + this.f4837e.getSignature() + ", args=" + this.f4839g + ")";
    }

    public /* synthetic */ k(String str, a aVar, KSerializer kSerializer, InboundService inboundService, g.e eVar, SuspendCallback suspendCallback, List list, int i10, kotlin.jvm.internal.l lVar) {
        this(str, (i10 & 2) != 0 ? null : aVar, (i10 & 4) != 0 ? null : kSerializer, (i10 & 8) != 0 ? null : inboundService, eVar, (i10 & 32) != 0 ? null : suspendCallback, list);
    }
}
