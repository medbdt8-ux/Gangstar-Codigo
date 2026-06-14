package io.didomi.sdk;

import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k2 extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final x3 f66292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final ok f66293b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(@NotNull x3 binding, @NotNull ok themeProvider) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f66292a = binding;
        this.f66293b = themeProvider;
    }

    public final void a(@NotNull h2 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = this.f66292a.f68431d;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, this.f66293b.i().c());
        textView.setText(item.c());
        TextView textView2 = this.f66292a.f68429b;
        if (kotlin.text.j.isBlank(item.a())) {
            Intrinsics.checkNotNull(textView2);
            textView2.setVisibility(8);
        } else {
            Intrinsics.checkNotNull(textView2);
            nk.a(textView2, this.f66293b.i().d());
            textView2.setText(item.a());
            textView2.setVisibility(0);
        }
        AppCompatImageView disclosureItemDetailIndicator = this.f66292a.f68430c;
        Intrinsics.checkNotNullExpressionValue(disclosureItemDetailIndicator, "disclosureItemDetailIndicator");
        l8.a(disclosureItemDetailIndicator, this.f66293b.j());
    }
}
