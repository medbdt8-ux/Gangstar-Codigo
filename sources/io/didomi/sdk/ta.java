package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ta {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ta f67811a = new ta();

    private ta() {
    }

    @NotNull
    public final String a(@NotNull n0 configurationRepository, @NotNull h9 languagesHelper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        String strJ = configurationRepository.b().a().j();
        String strA = h9.a(languagesHelper, configurationRepository.b().f().b().l(), null, 2, null);
        return strA.length() == 0 ? strJ : strA;
    }
}
