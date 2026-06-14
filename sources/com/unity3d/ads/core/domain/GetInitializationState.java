package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.InitializationState;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface GetInitializationState {

    public static final class DefaultImpls {
        public static /* synthetic */ InitializationState invoke$default(GetInitializationState getInitializationState, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return getInitializationState.invoke(z10);
        }
    }

    @NotNull
    InitializationState invoke(boolean z10);
}
