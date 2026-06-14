package io.didomi.sdk;

import android.widget.TextView;
import io.didomi.sdk.ij;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class lj extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final v5 f66494a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(@NotNull v5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66494a = binding;
    }

    public final void a(@NotNull ij.l disclaimer) {
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        v5 v5Var = this.f66494a;
        v5Var.f68186b.setText(disclaimer.c());
        TextView textCtvVendorDetailTitleIabtcfTag = v5Var.f68187c;
        Intrinsics.checkNotNullExpressionValue(textCtvVendorDetailTitleIabtcfTag, "textCtvVendorDetailTitleIabtcfTag");
        textCtvVendorDetailTitleIabtcfTag.setVisibility(disclaimer.d() ? 0 : 8);
    }
}
