package io.didomi.sdk;

import android.widget.TextView;
import io.didomi.sdk.mi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ni extends oi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final l5 f66934a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni(@NotNull l5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66934a = binding;
    }

    public final void a(@NotNull mi.d item) {
        Intrinsics.checkNotNullParameter(item, "item");
        l5 l5Var = this.f66934a;
        l5Var.f66471d.setText(item.d());
        TextView textCtvVendorAdditionalInfoIabtcfTag = l5Var.f66469b;
        Intrinsics.checkNotNullExpressionValue(textCtvVendorAdditionalInfoIabtcfTag, "textCtvVendorAdditionalInfoIabtcfTag");
        textCtvVendorAdditionalInfoIabtcfTag.setVisibility(item.e() ? 0 : 8);
        l5Var.f66470c.setText(item.c());
    }
}
