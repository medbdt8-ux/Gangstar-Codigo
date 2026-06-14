package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.view.View;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes8.dex */
public final class g {
    public static final kotlinx.coroutines.flow.e b(d0 d0Var, View view) {
        kotlinx.coroutines.flow.e eVarA;
        return (view == null || (eVarA = d0Var.a(view)) == null) ? FlowKt.flowOf(Boolean.FALSE) : eVarA;
    }
}
