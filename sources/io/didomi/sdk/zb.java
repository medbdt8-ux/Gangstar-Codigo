package io.didomi.sdk;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class zb extends mc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f68591d = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final c4 f68592c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb(@NotNull c4 binding, @NotNull ok themeProvider) {
        super(binding, themeProvider);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f68592c = binding;
    }

    public final void a(@NotNull final ub data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.a((ob) data);
        TextView textView = this.f68592c.f65421b;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, u2.f67944c, b());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        Spannable spannableA = de.a(data.d(), b().i().f());
        ColorStateList linkTextColors = textView.getLinkTextColors();
        Intrinsics.checkNotNullExpressionValue(linkTextColors, "getLinkTextColors(...)");
        textView.setText(de.a(spannableA, textView, linkTextColors));
        ViewCompat.enableAccessibleClickableSpanSupport(textView);
        AppCompatButton appCompatButton = this.f68592c.f65422c;
        Spanned spannedF = data.f();
        if (spannedF == null || spannedF.length() == 0) {
            Intrinsics.checkNotNull(appCompatButton);
            appCompatButton.setVisibility(8);
        } else {
            Intrinsics.checkNotNull(appCompatButton);
            nk.a(appCompatButton, b().i().h());
            Spanned spannedF2 = data.f();
            ColorStateList textColors = appCompatButton.getTextColors();
            Intrinsics.checkNotNullExpressionValue(textColors, "getTextColors(...)");
            appCompatButton.setText(de.a(spannedF2, appCompatButton, textColors));
            km.a(appCompatButton, null, data.e(), null, false, null, 0, null, null, 253, null);
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.ks
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    zb.a(data, this, view);
                }
            });
            appCompatButton.setVisibility(0);
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        km.a(itemView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ub data, zb this$0, View view) {
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.itemView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(data.g())));
    }
}
