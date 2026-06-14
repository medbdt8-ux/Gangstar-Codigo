package io.didomi.sdk;

import android.widget.TextView;
import io.didomi.sdk.kg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class uf extends ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final p4 f68070a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf(@NotNull p4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68070a = binding;
    }

    public final void a(@NotNull kg.e description) {
        Intrinsics.checkNotNullParameter(description, "description");
        TextView root = this.f68070a.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, description.c(), null, null, false, null, 0, null, null, 254, null);
        root.setText(description.c());
    }
}
