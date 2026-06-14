package io.didomi.sdk;

import android.os.Build;
import android.widget.TextView;
import io.didomi.sdk.of;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class dh extends jh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final h4 f65578a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh(@NotNull h4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65578a = binding;
    }

    public final void a(@NotNull of.a description) {
        Intrinsics.checkNotNullParameter(description, "description");
        TextView root = this.f65578a.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, description.c(), null, null, false, null, 0, null, null, 254, null);
        root.setText(description.c());
        if (Build.VERSION.SDK_INT >= 26) {
            this.f65578a.getRoot().setFocusable(1);
        }
    }
}
