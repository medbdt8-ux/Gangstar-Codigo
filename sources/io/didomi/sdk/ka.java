package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final DidomiInitializeParameters f66311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final wk f66312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final ja f66313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final m9 f66314d;

    public ka(@NotNull DidomiInitializeParameters parameters, @NotNull wk userAgentRepository, @NotNull ja organizationUserRepository, @NotNull m9 localPropertiesRepository) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(userAgentRepository, "userAgentRepository");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        Intrinsics.checkNotNullParameter(localPropertiesRepository, "localPropertiesRepository");
        this.f66311a = parameters;
        this.f66312b = userAgentRepository;
        this.f66313c = organizationUserRepository;
        this.f66314d = localPropertiesRepository;
    }

    @NotNull
    public final DidomiInitializeParameters a() {
        return this.f66311a;
    }

    @NotNull
    public final m9 b() {
        return this.f66314d;
    }

    @NotNull
    public final ja c() {
        return this.f66313c;
    }

    @NotNull
    public final wk d() {
        return this.f66312b;
    }
}
