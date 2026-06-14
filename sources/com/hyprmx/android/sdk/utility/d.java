package com.hyprmx.android.sdk.utility;

import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements a {
    public d(com.hyprmx.android.sdk.core.js.a jsEngine) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        ((com.hyprmx.android.sdk.core.js.c) jsEngine).a("console", this);
    }

    @Override // com.hyprmx.android.sdk.utility.a
    @RetainMethodSignature
    public void debug(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        HyprMXLog.INSTANCE.longDebugLog("HyprMXCore", message);
    }

    @Override // com.hyprmx.android.sdk.utility.a
    @RetainMethodSignature
    public void error(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        HyprMXLog.e("HyprMXCore", message);
    }

    @Override // com.hyprmx.android.sdk.utility.a
    @RetainMethodSignature
    public void log(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        HyprMXLog.i("HyprMXCore", message);
    }

    @Override // com.hyprmx.android.sdk.utility.a
    @RetainMethodSignature
    @NotNull
    public String messages() {
        return HyprMXLog.INSTANCE.getLoggedMessages$HyprMX_Mobile_Android_SDK_release();
    }

    @Override // com.hyprmx.android.sdk.utility.a
    @RetainMethodSignature
    public void warn(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        HyprMXLog.w("HyprMXCore", message);
    }
}
