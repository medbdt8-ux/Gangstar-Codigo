package app.cash.zipline;

import app.cash.zipline.internal.bridge.CallChannel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class JniCallChannel implements CallChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final QuickJs f4623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4624b;

    public JniCallChannel(@NotNull QuickJs quickJs, long j10) {
        Intrinsics.checkNotNullParameter(quickJs, "quickJs");
        this.f4623a = quickJs;
        this.f4624b = j10;
    }

    private final native String call(long j10, long j11, String str);

    private final native boolean disconnect(long j10, long j11, String str);

    @Override // app.cash.zipline.internal.bridge.CallChannel
    @NotNull
    public String call(@NotNull String callJson) {
        Intrinsics.checkNotNullParameter(callJson, "callJson");
        return call(this.f4623a.getContext$zipline_release(), this.f4624b, callJson);
    }

    @Override // app.cash.zipline.internal.bridge.CallChannel
    public boolean disconnect(@NotNull String instanceName) {
        Intrinsics.checkNotNullParameter(instanceName, "instanceName");
        return disconnect(this.f4623a.getContext$zipline_release(), this.f4624b, instanceName);
    }
}
