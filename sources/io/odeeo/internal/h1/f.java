package io.odeeo.internal.h1;

import io.odeeo.sdk.OdeeoSDK;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f72415a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static String f72416b = "native";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static String f72417c = "0.0.0";

    @NotNull
    public final String getEngineName() {
        return f72416b;
    }

    @NotNull
    public final String getEngineVersion() {
        return Intrinsics.areEqual(f72416b, "native") ? OdeeoSDK.SDK_VERSION : f72417c;
    }

    public final void setEngineInfo(@NotNull String engineName, @NotNull String engineVersion) {
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        Intrinsics.checkNotNullParameter(engineVersion, "engineVersion");
        f72416b = engineName;
        f72417c = engineVersion;
    }
}
