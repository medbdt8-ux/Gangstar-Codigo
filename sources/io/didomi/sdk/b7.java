package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final d7 f65344a;

    public b7(@NotNull d7 eventsRepository) {
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        this.f65344a = eventsRepository;
    }

    @NotNull
    public final d7 a() {
        return this.f65344a;
    }
}
