package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ya {
    @NotNull
    public final uk a(@NotNull g1 contextHelper, @NotNull n0 configurationRepository) {
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        return contextHelper.g() ? new th() : configurationRepository.j() ? new sm() : new t9(configurationRepository);
    }

    @NotNull
    public final al a() {
        return al.f65229j.a();
    }

    @NotNull
    public final p9 a(@NotNull n0 configurationRepository, @NotNull g1 contextHelper, @NotNull i8 imageUrlLoader, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(imageUrlLoader, "imageUrlLoader");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        return new p9(configurationRepository, contextHelper, imageUrlLoader, coroutineDispatcher);
    }
}
