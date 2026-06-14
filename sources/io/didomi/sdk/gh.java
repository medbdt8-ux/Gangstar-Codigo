package io.didomi.sdk;

import android.widget.TextView;
import io.didomi.sdk.of;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class gh extends jh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final j4 f65908a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh(@NotNull j4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65908a = binding;
    }

    public final void a(@NotNull of.d subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        TextView root = this.f65908a.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, subtitle.c(), null, null, false, null, 0, null, null, 254, null);
        root.setText(subtitle.c());
    }
}
