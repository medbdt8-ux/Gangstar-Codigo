package io.didomi.sdk;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.didomi.sdk.of;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class hh extends jh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final k4 f66004a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh(@NotNull k4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66004a = binding;
    }

    public final void a(@NotNull of.e title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ConstraintLayout root = this.f66004a.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        km.a(root, title.c(), null, null, false, null, 0, null, null, 254, null);
        this.f66004a.f66297b.setText(title.c());
    }
}
