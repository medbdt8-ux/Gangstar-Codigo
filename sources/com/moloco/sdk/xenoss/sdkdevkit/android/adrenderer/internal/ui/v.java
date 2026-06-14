package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.w;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class v extends View {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
    }

    @Nullable
    public final Object a(@NotNull MotionEvent motionEvent, @NotNull com.moloco.sdk.internal.services.s sVar, @Nullable String str, @Nullable String str2, @NotNull i0 i0Var, @Nullable kotlinx.coroutines.flow.l lVar, @NotNull com.moloco.sdk.internal.w wVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objA;
        if (motionEvent.getAction() == 0) {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a(kotlin.collections.n.first(iArr), kotlin.collections.n.last(iArr), getHeight(), getWidth(), (int) (motionEvent.getX() + kotlin.collections.n.first(iArr)), (int) (motionEvent.getY() + kotlin.collections.n.last(iArr)));
            if (str != null) {
                Boxing.boxBoolean(w.a.a(wVar, str, System.currentTimeMillis(), null, 4, null));
            }
            if (str2 != null && (objA = sVar.a(str2, aVar, i0Var, lVar, cVar)) == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                return objA;
            }
        }
        return kotlin.m.f77947a;
    }
}
