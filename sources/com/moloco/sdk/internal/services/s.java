package com.moloco.sdk.internal.services;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface s {

    public static final class a {
        public static /* synthetic */ Object a(s sVar, String str, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0 i0Var, kotlinx.coroutines.flow.l lVar, jc.c cVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runClickThrough");
            }
            if ((i10 & 8) != 0) {
                lVar = null;
            }
            return sVar.a(str, aVar, i0Var, lVar, cVar);
        }

        public static /* synthetic */ Object a(s sVar, String str, kotlinx.coroutines.flow.l lVar, jc.c cVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runTemplateAdClickThrough");
            }
            if ((i10 & 2) != 0) {
                lVar = null;
            }
            return sVar.a(str, lVar, cVar);
        }
    }

    @Nullable
    Object a(@NotNull String str, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a aVar, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0 i0Var, @Nullable kotlinx.coroutines.flow.l lVar, @NotNull jc.c<? super kotlin.m> cVar);

    @Nullable
    Object a(@NotNull String str, @Nullable kotlinx.coroutines.flow.l lVar, @NotNull jc.c<? super kotlin.m> cVar);
}
