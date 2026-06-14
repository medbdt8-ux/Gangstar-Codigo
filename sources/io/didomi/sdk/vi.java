package io.didomi.sdk;

import android.widget.TextView;
import io.didomi.sdk.uj;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class vi extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n5 f68233a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi(@NotNull n5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68233a = binding;
    }

    public final void a(@NotNull uj.b description) {
        Intrinsics.checkNotNullParameter(description, "description");
        TextView root = this.f68233a.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, description.c(), null, null, false, null, 0, null, null, 254, null);
        root.setText(description.c());
    }
}
