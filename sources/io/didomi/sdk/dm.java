package io.didomi.sdk;

import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import io.didomi.sdk.vl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class dm extends hm {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final d6 f65581c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm(@NotNull ok themeProvider, @NotNull d6 binding) {
        super(themeProvider, binding);
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65581c = binding;
    }

    public final void a(@NotNull vl.b header, @NotNull final oc.a userInfoCallback) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(userInfoCallback, "userInfoCallback");
        super.a(header);
        TextView textView = this.f65581c.f65545d;
        Intrinsics.checkNotNull(textView);
        km.b(textView);
        nk.a(textView, u2.f67945d, b());
        textView.setText(header.e());
        CharSequence text = textView.getText();
        int i10 = 8;
        textView.setVisibility((text == null || kotlin.text.j.isBlank(text)) ? 8 : 0);
        TextView textView2 = this.f65581c.f65544c;
        Intrinsics.checkNotNull(textView2);
        nk.a(textView2, u2.f67944c, b());
        Spanned spannedD = header.d();
        textView2.setText(spannedD != null ? de.a(spannedD, b().i().f()) : null);
        CharSequence text2 = textView2.getText();
        if (text2 != null && !kotlin.text.j.isBlank(text2)) {
            i10 = 0;
        }
        textView2.setVisibility(i10);
        AppCompatButton appCompatButton = this.f65581c.f65543b;
        Intrinsics.checkNotNull(appCompatButton);
        km.a(appCompatButton, header.f());
        w.b(appCompatButton, b().i().i());
        appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.qn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dm.a(userInfoCallback, view);
            }
        });
        appCompatButton.setText(header.g());
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        km.a(itemView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(oc.a userInfoCallback, View view) {
        Intrinsics.checkNotNullParameter(userInfoCallback, "$userInfoCallback");
        userInfoCallback.invoke();
    }
}
