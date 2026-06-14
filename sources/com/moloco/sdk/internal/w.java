package com.moloco.sdk.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface w {

    public static final class a {
        public static /* synthetic */ boolean a(w wVar, String str, long j10, s sVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i10 & 4) != 0) {
                sVar = null;
            }
            return wVar.a(str, j10, sVar);
        }
    }

    boolean a(@NotNull String str, long j10, @Nullable s sVar);
}
