package io.didomi.sdk;

import android.widget.LinearLayout;
import io.didomi.sdk.kg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class nf extends ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final o4 f66921a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf(@NotNull o4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66921a = binding;
    }

    public final void a(@NotNull kg.b item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f66921a.f67015b.setText(item.f());
        LinearLayout root = this.f66921a.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        km.a(root, item.c());
    }
}
