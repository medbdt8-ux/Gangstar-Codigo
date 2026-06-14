package io.didomi.sdk;

import android.view.View;
import android.widget.TextView;
import io.didomi.sdk.ai;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class zh extends ci {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final g5 f68606a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh(@NotNull g5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68606a = binding;
    }

    public final void a(@NotNull ai.c item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f68606a.f65829c.setText(item.e());
        this.f68606a.f65828b.setText(item.d());
        TextView textCtvUserInformationItemDescription = this.f68606a.f65828b;
        Intrinsics.checkNotNullExpressionValue(textCtvUserInformationItemDescription, "textCtvUserInformationItemDescription");
        String strC = item.c();
        if (strC == null) {
            strC = item.d();
        }
        km.a(textCtvUserInformationItemDescription, strC, null, null, false, null, 0, null, null, 254, null);
        View viewCtvUserInformationItemDivider = this.f68606a.f65830d;
        Intrinsics.checkNotNullExpressionValue(viewCtvUserInformationItemDivider, "viewCtvUserInformationItemDivider");
        viewCtvUserInformationItemDivider.setVisibility(item.f() ? 0 : 8);
    }
}
