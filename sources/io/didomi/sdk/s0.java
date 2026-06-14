package io.didomi.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final c9 f67583a;

    /* JADX WARN: Multi-variable type inference failed */
    public s0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final b1 a(@NotNull io.didomi.sdk.apiEvents.b apiEventsRepository, @NotNull n0 configurationRepository, @NotNull r1 dcsRepository, @NotNull d7 eventsRepository, @NotNull m7 googleManager, @NotNull p7 gppRepository, @NotNull h8 iabStorageRepository, @NotNull dc purposeStatusRepository, @NotNull rk tokenRepository, @NotNull ll userStatusRepository, @NotNull wl vendorRepository, @NotNull h9 languagesHelper, @NotNull SharedPreferences sharedPreferences, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(apiEventsRepository, "apiEventsRepository");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(dcsRepository, "dcsRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(googleManager, "googleManager");
        Intrinsics.checkNotNullParameter(gppRepository, "gppRepository");
        Intrinsics.checkNotNullParameter(iabStorageRepository, "iabStorageRepository");
        Intrinsics.checkNotNullParameter(purposeStatusRepository, "purposeStatusRepository");
        Intrinsics.checkNotNullParameter(tokenRepository, "tokenRepository");
        Intrinsics.checkNotNullParameter(userStatusRepository, "userStatusRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        return new b1(apiEventsRepository, configurationRepository, dcsRepository, eventsRepository, googleManager, gppRepository, iabStorageRepository, purposeStatusRepository, tokenRepository, userStatusRepository, vendorRepository, languagesHelper, sharedPreferences, coroutineDispatcher);
    }

    public s0(@Nullable c9 c9Var) {
        this.f67583a = c9Var;
    }

    @NotNull
    public final c9 a(@NotNull n0 configurationRepository, @NotNull Context context, @NotNull g1 contextHelper, @NotNull dd reflectionHelper, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(reflectionHelper, "reflectionHelper");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        c9 c9Var = this.f67583a;
        if (c9Var != null) {
            return c9Var;
        }
        boolean zA = o0.a(configurationRepository);
        boolean zC = o0.c(configurationRepository);
        boolean zB = o0.b(configurationRepository);
        if (!zA && !zC && !zB) {
            return new z6(false);
        }
        if (ad.f65205c.a(reflectionHelper)) {
            return new ad(coroutineDispatcher);
        }
        if (contextHelper.h()) {
            return new nm(context);
        }
        Log.e$default("Zipline library is not available, but WebView JS evaluation is not supported on this device. DCS, GPP and GCM features will not work properly.", null, 2, null);
        return new z6(true);
    }

    public /* synthetic */ s0(c9 c9Var, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : c9Var);
    }
}
