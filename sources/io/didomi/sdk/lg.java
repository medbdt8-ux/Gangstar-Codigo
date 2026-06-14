package io.didomi.sdk;

import android.view.View;
import android.widget.LinearLayout;
import io.didomi.sdk.kg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class lg extends ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final y4 f66485a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg(@NotNull y4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66485a = binding;
    }

    public final void a(@NotNull kg.i purpose, @NotNull final oc.a callback) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(callback, "callback");
        y4 y4Var = this.f66485a;
        y4Var.f68513d.setText(purpose.f());
        y4Var.f68512c.setText(purpose.e());
        LinearLayout root = this.f66485a.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, purpose.c());
        root.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.fp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lg.a(callback, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(oc.a callback, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.invoke();
    }
}
