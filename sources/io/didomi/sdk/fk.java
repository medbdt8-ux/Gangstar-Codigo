package io.didomi.sdk;

import android.view.View;
import android.widget.TextView;
import io.didomi.sdk.uj;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class fk extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final a6 f65768a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk(@NotNull a6 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65768a = binding;
    }

    public final void a(@NotNull uj.g userInformation, @NotNull final oc.a callback) {
        Intrinsics.checkNotNullParameter(userInformation, "userInformation");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TextView root = this.f65768a.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, userInformation.c());
        root.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.eo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                fk.a(callback, view);
            }
        });
        root.setText(userInformation.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(oc.a callback, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.invoke();
    }
}
