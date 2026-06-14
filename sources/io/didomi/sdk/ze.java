package io.didomi.sdk;

import android.view.View;
import android.widget.LinearLayout;
import io.didomi.sdk.kg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ze extends ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final y4 f68595a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze(@NotNull y4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68595a = binding;
    }

    public final void a(@NotNull kg.d category, @NotNull final oc.a callback) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(callback, "callback");
        y4 y4Var = this.f68595a;
        y4Var.f68513d.setText(category.f());
        y4Var.f68512c.setText(category.e());
        LinearLayout root = this.f68595a.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, category.c());
        root.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.ls
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ze.a(callback, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(oc.a callback, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.invoke();
    }
}
