package io.didomi.sdk;

import io.didomi.sdk.xg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class yg extends zg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final e5 f68542a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg(@NotNull e5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68542a = binding;
    }

    public final void a(@NotNull xg.d title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f68542a.f65615c.setText(title.d());
        this.f68542a.f65616d.setText(title.c());
        this.f68542a.f65614b.setText(title.e());
    }
}
