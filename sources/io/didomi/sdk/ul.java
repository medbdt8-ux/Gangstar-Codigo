package io.didomi.sdk;

import android.view.View;
import android.widget.TextView;
import com.facebook.internal.FacebookRequestErrorClassification;
import io.didomi.sdk.vl;
import io.didomi.sdk.zl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ul extends hm {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final b6 f68108c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul(@NotNull ok themeProvider, @NotNull b6 binding) {
        super(themeProvider, binding);
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68108c = binding;
    }

    public final void a(@NotNull vl.c index) {
        Intrinsics.checkNotNullParameter(index, "index");
        super.a((vl) index);
        String strValueOf = String.valueOf(index.e());
        TextView textView = this.f68108c.f65343b;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, b().i().c());
        textView.setText(strValueOf);
        km.a(textView, strValueOf, null, null, false, null, 0, Integer.valueOf(index.d()), null, FacebookRequestErrorClassification.EC_INVALID_TOKEN, null);
    }

    public final void a(@NotNull final zl.a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.er
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ul.a(this.f65659a, callback, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ul this$0, zl.a callback, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        if (this$0.c()) {
            zl.a.C0931a.a(callback, null, 1, null);
        }
    }
}
