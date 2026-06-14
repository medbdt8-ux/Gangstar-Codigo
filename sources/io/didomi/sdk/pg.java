package io.didomi.sdk;

import android.widget.TextView;
import io.didomi.sdk.kg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class pg extends ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final a5 f67257a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg(@NotNull a5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f67257a = binding;
    }

    public final void a(@NotNull kg.k section) {
        Intrinsics.checkNotNullParameter(section, "section");
        TextView root = this.f67257a.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, section.c(), null, null, false, null, 0, null, null, 254, null);
        root.setText(section.c());
    }
}
