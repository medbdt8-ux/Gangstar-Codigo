package io.ktor.client.request.forms;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f69200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.a f69201b;

    public m(@Nullable Long l10, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f69200a = l10;
        this.f69201b = block;
    }

    @NotNull
    public final oc.a getBlock() {
        return this.f69201b;
    }

    @Nullable
    public final Long getSize() {
        return this.f69200a;
    }

    public /* synthetic */ m(Long l10, oc.a aVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : l10, aVar);
    }
}
