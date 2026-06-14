package io.didomi.sdk;

import io.didomi.sdk.models.CurrentUserStatus;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ml {
    @NotNull
    public static final CurrentUserStatus a(@NotNull ll llVar, @NotNull b1 consentRepository) {
        Intrinsics.checkNotNullParameter(llVar, "<this>");
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        CurrentUserStatus currentUserStatusD = llVar.d();
        currentUserStatusD.setShouldBeCollected$android_release(Boolean.valueOf(consentRepository.m()));
        currentUserStatusD.setExpirationInDays$android_release(llVar.a().b().e().c());
        return currentUserStatusD;
    }
}
