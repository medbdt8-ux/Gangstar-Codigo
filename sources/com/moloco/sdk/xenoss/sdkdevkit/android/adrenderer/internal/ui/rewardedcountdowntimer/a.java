package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public static final kotlin.m a(com.moloco.sdk.internal.ortb.model.i iVar, int i10, int i11, int i12, Composer composer, int i13) {
        a(iVar, i10, i11, composer, i12 | 1);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m b() {
        return kotlin.m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0260  */
    @androidx.compose.runtime.ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(@org.jetbrains.annotations.NotNull final com.moloco.sdk.internal.ortb.model.i r24, final int r25, final int r26, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.a.a(com.moloco.sdk.internal.ortb.model.i, int, int, androidx.compose.runtime.Composer, int):void");
    }

    public static final kotlin.m b(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.setTestTag(semantics, str);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.setTestTag(semantics, str);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a() {
        return kotlin.m.f77947a;
    }

    public static final float a(int i10, int i11) {
        return ((float) UnsignedKt.uintToDouble(i10)) / ((float) UnsignedKt.uintToDouble(i11));
    }
}
