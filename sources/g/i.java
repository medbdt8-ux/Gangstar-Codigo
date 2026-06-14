package g;

import app.cash.zipline.internal.bridge.OutboundCallHandler;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f54820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f54821b = new LinkedHashSet();

    public final void add$zipline_release(@NotNull OutboundCallHandler callHandler) {
        Intrinsics.checkNotNullParameter(callHandler, "callHandler");
        if (this.f54820a) {
            throw new IllegalStateException("Check failed.");
        }
        this.f54821b.add(callHandler);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.f54820a) {
            return;
        }
        this.f54820a = true;
        OutboundCallHandler[] outboundCallHandlerArr = (OutboundCallHandler[]) this.f54821b.toArray(new OutboundCallHandler[0]);
        this.f54821b.clear();
        for (OutboundCallHandler outboundCallHandler : outboundCallHandlerArr) {
            outboundCallHandler.outboundService().close();
        }
    }

    public final boolean getClosed$zipline_release() {
        return this.f54820a;
    }

    public final void remove$zipline_release(@NotNull OutboundCallHandler callHandler) {
        Intrinsics.checkNotNullParameter(callHandler, "callHandler");
        this.f54821b.remove(callHandler);
    }
}
