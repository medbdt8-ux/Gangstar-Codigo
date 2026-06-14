package io.odeeo.internal.v1;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c {
    /* JADX INFO: renamed from: isPidValid-00XPtyU, reason: not valid java name */
    public static final boolean m8207isPidValid00XPtyU(@NotNull String isPidValid) {
        Intrinsics.checkNotNullParameter(isPidValid, "$this$isPidValid");
        return TextUtils.isDigitsOnly(isPidValid) && isPidValid.length() > 0;
    }
}
