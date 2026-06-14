package io.didomi.sdk;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.didomi.sdk.kg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class qg extends ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final b5 f67412a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg(@NotNull b5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f67412a = binding;
    }

    public final void a(@NotNull kg.l title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ConstraintLayout root = this.f67412a.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        km.a(root, title.c(), null, null, false, null, 0, null, null, 254, null);
        this.f67412a.f65341b.setText(title.c());
    }
}
