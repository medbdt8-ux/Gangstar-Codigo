package io.didomi.sdk;

import io.didomi.sdk.consent.model.ConsentToken;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class bl {
    public static final void a(@NotNull al alVar, @NotNull ConsentToken consentToken, @NotNull wl vendorRepository) {
        Intrinsics.checkNotNullParameter(alVar, "<this>");
        Intrinsics.checkNotNullParameter(consentToken, "consentToken");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        alVar.a(consentToken, vendorRepository.l(), vendorRepository.n());
    }

    public static final boolean b(@NotNull al alVar, @NotNull String purposeId) {
        Intrinsics.checkNotNullParameter(alVar, "<this>");
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        return a(alVar, purposeId) || c(alVar, purposeId);
    }

    private static final boolean c(al alVar, String str) {
        return x8.a(alVar.h(), str);
    }

    public static final boolean a(@NotNull al alVar, @NotNull String purposeId) {
        Intrinsics.checkNotNullParameter(alVar, "<this>");
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        return x8.a(alVar.f(), purposeId);
    }
}
