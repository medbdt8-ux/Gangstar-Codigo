package io.didomi.sdk;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final p0 f67801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final z7 f67802b;

    /* JADX WARN: Multi-variable type inference failed */
    public t7() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final g1 a(@NotNull Context context, @NotNull DidomiInitializeParameters parameters, @NotNull m9 localPropertiesRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(localPropertiesRepository, "localPropertiesRepository");
        return new g1(context, parameters, localPropertiesRepository);
    }

    @NotNull
    public final od b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new od(context);
    }

    public t7(@Nullable p0 p0Var, @Nullable z7 z7Var) {
        this.f67801a = p0Var;
        this.f67802b = z7Var;
    }

    @NotNull
    public final p0 a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        p0 p0Var = this.f67801a;
        return p0Var == null ? new p0(context) : p0Var;
    }

    @NotNull
    public final z7 a(@NotNull wk userAgentRepository) {
        Intrinsics.checkNotNullParameter(userAgentRepository, "userAgentRepository");
        z7 z7Var = this.f67802b;
        return z7Var == null ? new z7(userAgentRepository) : z7Var;
    }

    @NotNull
    public final hd a(@NotNull Context context, @NotNull p0 connectivityHelper, @NotNull z7 httpRequestHelper, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(connectivityHelper, "connectivityHelper");
        Intrinsics.checkNotNullParameter(httpRequestHelper, "httpRequestHelper");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        return new hd(context, connectivityHelper, httpRequestHelper, coroutineDispatcher);
    }

    public /* synthetic */ t7(p0 p0Var, z7 z7Var, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : p0Var, (i10 & 2) != 0 ? null : z7Var);
    }
}
