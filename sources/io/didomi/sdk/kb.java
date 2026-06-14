package io.didomi.sdk;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class kb extends mc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f66315d = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final a4 f66316c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(@NotNull a4 binding, @NotNull ok themeProvider) {
        super(binding, themeProvider);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f66316c = binding;
    }

    public final void a(@NotNull rb data) {
        int i10;
        Intrinsics.checkNotNullParameter(data, "data");
        super.a((ob) data);
        a4 a4Var = this.f66316c;
        TextView textView = a4Var.f65190c;
        int i11 = 0;
        if (kotlin.text.j.isBlank(data.e())) {
            i10 = 8;
        } else {
            Intrinsics.checkNotNull(textView);
            nk.a(textView, u2.f67945d, b());
            textView.setText(data.e());
            i10 = 0;
        }
        textView.setVisibility(i10);
        TextView textView2 = a4Var.f65189b;
        if (kotlin.text.j.isBlank(data.d())) {
            i11 = 8;
        } else {
            Intrinsics.checkNotNull(textView2);
            nk.a(textView2, u2.f67944c, b());
            textView2.setText(data.d());
        }
        textView2.setVisibility(i11);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        km.a(itemView);
    }
}
