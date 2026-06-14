package io.didomi.sdk;

import io.didomi.sdk.xg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class sg extends zg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final c5 f67685a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg(@NotNull c5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f67685a = binding;
    }

    public final void a(@NotNull xg.a content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.f67685a.getRoot().setText(content.c());
    }
}
