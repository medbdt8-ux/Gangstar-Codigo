package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhzy extends zzhzt implements Set, pc.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzy(@NotNull Collection delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }
}
