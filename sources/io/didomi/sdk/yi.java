package io.didomi.sdk;

import android.view.View;
import io.didomi.sdk.ij;
import io.didomi.sdk.wi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class yi extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final p5 f68543a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi(@NotNull p5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68543a = binding;
    }

    public final void a(@NotNull ij.b consent, @NotNull final wi.a callback) {
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        p5 p5Var = this.f68543a;
        p5Var.f67203c.setText(consent.e());
        p5Var.f67202b.setText(consent.d());
        View view = this.itemView;
        Intrinsics.checkNotNull(view);
        km.a(view, consent.c());
        view.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.gs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                yi.a(callback, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(wi.a callback, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.d();
    }
}
