package io.ktor.util;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class AttributesJvmKt {
    @NotNull
    public static final Attributes Attributes(boolean z10) {
        return z10 ? new l() : new s();
    }

    public static /* synthetic */ Attributes Attributes$default(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return Attributes(z10);
    }
}
