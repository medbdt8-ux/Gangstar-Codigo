package io.didomi.sdk;

import io.didomi.sdk.Vendor;
import io.didomi.sdk.i0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k0 {
    @NotNull
    public static final Vendor.Namespaces a(@NotNull i0.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return new Vendor.Namespaces(bVar.a(), bVar.getNum());
    }
}
