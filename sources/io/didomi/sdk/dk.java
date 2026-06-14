package io.didomi.sdk;

import android.widget.TextView;
import io.didomi.sdk.uj;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class dk extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final y5 f65580a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(@NotNull y5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65580a = binding;
    }

    public final void a(@NotNull uj.e section) {
        Intrinsics.checkNotNullParameter(section, "section");
        TextView root = this.f65580a.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, section.c(), null, null, false, null, 0, null, null, 254, null);
        root.setText(section.c());
    }
}
