package io.didomi.sdk;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.didomi.sdk.uj;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ek extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final z5 f65646a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek(@NotNull z5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65646a = binding;
    }

    public final void a(@NotNull uj.f title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ConstraintLayout root = this.f65646a.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        km.a(root, title.c(), null, null, false, null, 0, null, null, 254, null);
        this.f65646a.f68578b.setText(title.c());
    }
}
