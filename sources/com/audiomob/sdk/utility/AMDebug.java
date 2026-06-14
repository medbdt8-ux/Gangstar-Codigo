package com.audiomob.sdk.utility;

import android.util.Log;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AMDebug implements IAMDebug {

    @NotNull
    private final String DEBUG_TAG = "Audiomob:Debug";

    @NotNull
    private final String PRODUCTION_TAG = "Audiomob";

    @Override // com.audiomob.sdk.interfaces.utility.IAMDebug
    public void log(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.audiomob.sdk.interfaces.utility.IAMDebug
    public void print(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.d(this.PRODUCTION_TAG, message);
    }
}
