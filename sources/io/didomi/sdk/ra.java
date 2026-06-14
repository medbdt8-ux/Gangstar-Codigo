package io.didomi.sdk;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ra {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f67512a;

    public ra(boolean z10) {
        this.f67512a = z10;
    }

    @NotNull
    public final qa a() {
        return this.f67512a ? new kf() : new s9();
    }
}
