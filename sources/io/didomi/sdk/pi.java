package io.didomi.sdk;

import android.view.View;
import io.didomi.sdk.uj;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class pi extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final m5 f67261a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi(@NotNull m5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f67261a = binding;
    }

    public final void a(@NotNull final uj.a bulk, @NotNull final oc.l callback) {
        Intrinsics.checkNotNullParameter(bulk, "bulk");
        Intrinsics.checkNotNullParameter(callback, "callback");
        m5 m5Var = this.f67261a;
        m5Var.f66554c.setText(bulk.e());
        m5Var.f66553b.setText(bulk.d());
        View view = this.itemView;
        Intrinsics.checkNotNull(view);
        km.a(view, bulk.c());
        view.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.kq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                pi.a(callback, bulk, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(oc.l callback, uj.a bulk, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(bulk, "$bulk");
        callback.invoke(Boolean.valueOf(!bulk.f()));
    }
}
