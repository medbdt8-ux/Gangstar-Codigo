package com.audiomob.sdk.utility;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.audiomob.sdk.interfaces.utility.IPermissionUtility;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class PermissionUtility implements IPermissionUtility {

    @NotNull
    private final String backgroundPermission = "android.permission.FOREGROUND_SERVICE";

    @Override // com.audiomob.sdk.interfaces.utility.IPermissionUtility
    public boolean hasBackgroundPermission(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.checkSelfPermission(context, this.backgroundPermission) == 0;
    }
}
