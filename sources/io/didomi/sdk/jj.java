package io.didomi.sdk;

import android.view.View;
import io.didomi.sdk.ij;
import io.didomi.sdk.wi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class jj extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final t5 f66262a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj(@NotNull t5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66262a = binding;
    }

    public final void a(@NotNull ij.j legitimateInterest, @NotNull final wi.a callback) {
        Intrinsics.checkNotNullParameter(legitimateInterest, "legitimateInterest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        t5 t5Var = this.f66262a;
        t5Var.f67796c.setText(legitimateInterest.e());
        t5Var.f67795b.setText(legitimateInterest.d());
        View view = this.itemView;
        Intrinsics.checkNotNull(view);
        km.a(view, legitimateInterest.c());
        view.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.wo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                jj.a(callback, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(wi.a callback, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.a();
    }
}
