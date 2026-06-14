package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final d f66558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final i7 f66559b;

    public m7(@NotNull d additionalConsentRepository, @NotNull i7 gcmRepository) {
        Intrinsics.checkNotNullParameter(additionalConsentRepository, "additionalConsentRepository");
        Intrinsics.checkNotNullParameter(gcmRepository, "gcmRepository");
        this.f66558a = additionalConsentRepository;
        this.f66559b = gcmRepository;
    }

    public final void a(boolean z10) {
        this.f66558a.b();
        if (z10) {
            return;
        }
        this.f66559b.d();
    }
}
