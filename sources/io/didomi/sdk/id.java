package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class id {
    @NotNull
    public final h8 a(@NotNull n0 configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return o0.j(configuration) ? new x() : o0.m(configuration) ? new r9() : !o.d(configuration.b()) ? new g8() : new we();
    }

    @NotNull
    public final vk a() {
        return new vk(false, 1, null);
    }

    @NotNull
    public final wl a(@NotNull n0 configurationRepository, @NotNull h9 languagesHelper, @NotNull sc purposesTranslationsRepository) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(purposesTranslationsRepository, "purposesTranslationsRepository");
        return new wl(configurationRepository, languagesHelper, purposesTranslationsRepository);
    }

    @NotNull
    public final sc a(@NotNull hd remoteFilesHelper, @NotNull g1 contextHelper, @NotNull h9 languagesHelper, @NotNull n0 configurationRepository) throws w8 {
        Intrinsics.checkNotNullParameter(remoteFilesHelper, "remoteFilesHelper");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        sc scVar = new sc(remoteFilesHelper, contextHelper, languagesHelper, configurationRepository);
        scVar.c();
        return scVar;
    }
}
