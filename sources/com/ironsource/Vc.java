package com.ironsource;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Vc implements J7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final G3 f35919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private ConcurrentHashMap<String, Long> f35920b;

    public Vc(@NotNull G3 storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f35919a = storage;
        this.f35920b = new ConcurrentHashMap<>();
    }

    @Override // com.ironsource.J7
    @Nullable
    public Long a(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Long l10 = this.f35920b.get(identifier);
        if (l10 != null) {
            return l10;
        }
        Long lB = this.f35919a.b(identifier);
        if (lB == null) {
            return null;
        }
        long jLongValue = lB.longValue();
        this.f35920b.put(identifier, Long.valueOf(jLongValue));
        return Long.valueOf(jLongValue);
    }

    @Override // com.ironsource.J7
    public void a(long j10, @NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.f35920b.put(identifier, Long.valueOf(j10));
        this.f35919a.a(identifier, j10);
    }
}
