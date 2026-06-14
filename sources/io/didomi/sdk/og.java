package io.didomi.sdk;

import android.widget.LinearLayout;
import io.didomi.sdk.kg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class og extends ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final z4 f67102a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og(@NotNull z4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f67102a = binding;
    }

    public final void a(@NotNull kg.j item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f67102a.f68576c.setText(item.d());
        LinearLayout root = this.f67102a.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        km.a(root, item.c());
    }
}
