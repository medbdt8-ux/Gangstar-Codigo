package io.didomi.sdk;

import android.widget.TextView;
import io.didomi.sdk.mi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class hi extends oi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final i5 f66005a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi(@NotNull i5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66005a = binding;
    }

    public final void a(@NotNull mi.a item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f66005a.f66061d.setText(item.d());
        TextView textView = this.f66005a.f66060c;
        textView.setText(item.c());
        String strC = item.c();
        textView.setVisibility((strC == null || kotlin.text.j.isBlank(strC)) ? 8 : 0);
    }
}
