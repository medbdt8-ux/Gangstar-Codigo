package io.didomi.sdk;

import io.didomi.sdk.ai;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class di extends fl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di(@NotNull n0 configurationRepository, @NotNull b1 consentRepository, @NotNull g1 contextHelper, @NotNull h9 languagesHelper, @NotNull il userRepository, @NotNull p9 logoProvider) {
        super(configurationRepository, consentRepository, contextHelper, languagesHelper, userRepository, logoProvider);
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
    }

    @NotNull
    public final String r() {
        return h9.a(f(), "user_information_subtitle", null, null, null, 14, null);
    }

    @NotNull
    public final List<ai> s() {
        return kotlin.collections.b0.listOf((Object[]) new ai[]{new ai.b(0, 1, null), new ai.d(d(), r(), 0, 4, null), new ai.c(n(), o(), h9.a(f(), "accessibility_screen_reader_long_chain_user_id", null, null, null, 14, null), false, 0, 24, null), new ai.c(k(), l(), h9.a(f(), "accessibility_screen_reader_long_chain_token", null, null, null, 14, null), false, 0, 24, null), new ai.c(h(), i(), null, false, 0, 20, null), new ai.a(0, 1, null)});
    }
}
