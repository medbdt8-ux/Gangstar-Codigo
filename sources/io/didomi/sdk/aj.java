package io.didomi.sdk;

import android.view.View;
import io.didomi.sdk.ij;
import io.didomi.sdk.wi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class aj extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final o5 f65228a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj(@NotNull o5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65228a = binding;
    }

    public final void a(@NotNull final ij.d dataCategory, @NotNull final wi.a callback) {
        Intrinsics.checkNotNullParameter(dataCategory, "dataCategory");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f65228a.f67017b.setText(dataCategory.e());
        View view = this.itemView;
        Intrinsics.checkNotNull(view);
        km.a(view, dataCategory.c());
        view.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.wm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                aj.a(callback, dataCategory, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(wi.a callback, ij.d dataCategory, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(dataCategory, "$dataCategory");
        callback.a(dataCategory.d());
    }
}
