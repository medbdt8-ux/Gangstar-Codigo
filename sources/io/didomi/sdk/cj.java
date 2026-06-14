package io.didomi.sdk;

import io.didomi.sdk.ij;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class cj extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final u5 f65469a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(@NotNull u5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65469a = binding;
    }

    public final void a(@NotNull ij.f deviceStorageDisclosureTitle) {
        Intrinsics.checkNotNullParameter(deviceStorageDisclosureTitle, "deviceStorageDisclosureTitle");
        u5 u5Var = this.f65469a;
        u5Var.f67964c.setVisibility(deviceStorageDisclosureTitle.c() ? 0 : 8);
        u5Var.f67963b.setText(deviceStorageDisclosureTitle.d());
    }
}
