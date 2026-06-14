package io.didomi.sdk;

import android.view.View;
import io.didomi.sdk.uj;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class vj extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final x5 f68242a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(@NotNull x5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68242a = binding;
    }

    public final void a(@NotNull uj.h vendor, @NotNull final oc.a callback) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        x5 x5Var = this.f68242a;
        x5Var.f68437e.setText(vendor.f());
        x5Var.f68436d.setText(vendor.e());
        x5Var.f68435c.setVisibility(vendor.h() ? 0 : 8);
        x5Var.f68436d.setVisibility(vendor.d() ? 0 : 8);
        View view = this.itemView;
        Intrinsics.checkNotNull(view);
        km.a(view, vendor.c());
        view.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.ir
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                vj.a(callback, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(oc.a callback, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.invoke();
    }
}
