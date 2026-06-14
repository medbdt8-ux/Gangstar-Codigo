package io.didomi.sdk;

import android.view.View;
import io.didomi.sdk.kg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class rf extends ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final m4 f67537a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf(@NotNull m4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f67537a = binding;
    }

    public final void a(@NotNull final kg.c bulk, @NotNull final oc.l callback) {
        Intrinsics.checkNotNullParameter(bulk, "bulk");
        Intrinsics.checkNotNullParameter(callback, "callback");
        m4 m4Var = this.f67537a;
        m4Var.f66551c.setText(bulk.e());
        m4Var.f66550b.setText(bulk.d());
        View view = this.itemView;
        Intrinsics.checkNotNull(view);
        km.a(view, bulk.c());
        view.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.rq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                rf.a(callback, bulk, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(oc.l callback, kg.c bulk, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(bulk, "$bulk");
        callback.invoke(Boolean.valueOf(!bulk.f()));
    }
}
