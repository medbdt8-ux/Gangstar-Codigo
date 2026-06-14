package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3495g3 extends AbstractC3716t3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3495g3(int i10, @NotNull String placementName, boolean z10, @Nullable C3471ed c3471ed) {
        super(i10, placementName, z10, c3471ed);
        Intrinsics.checkNotNullParameter(placementName, "placementName");
    }

    @Override // com.ironsource.AbstractC3716t3
    @NotNull
    public String toString() {
        return super.toString() + ", placementId: " + b();
    }
}
