package com.ironsource;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3456df implements Q8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final G3 f36965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private ConcurrentHashMap<String, Integer> f36966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private ConcurrentHashMap<String, Long> f36967c;

    public C3456df(@NotNull G3 storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f36965a = storage;
        this.f36966b = new ConcurrentHashMap<>();
        this.f36967c = new ConcurrentHashMap<>();
    }

    @Override // com.ironsource.Q8
    public void a(int i10, @NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.f36966b.put(identifier, Integer.valueOf(i10));
        this.f36965a.a(identifier, i10);
    }

    @Override // com.ironsource.Q8
    @Nullable
    public Long b(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Long l10 = this.f36967c.get(identifier);
        if (l10 != null) {
            return l10;
        }
        Long lA = this.f36965a.a(identifier);
        if (lA == null) {
            return null;
        }
        long jLongValue = lA.longValue();
        this.f36967c.put(identifier, Long.valueOf(jLongValue));
        return Long.valueOf(jLongValue);
    }

    @Override // com.ironsource.Q8
    public int a(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Integer num = this.f36966b.get(identifier);
        if (num != null) {
            return num.intValue();
        }
        Integer numC = this.f36965a.c(identifier);
        if (numC != null) {
            int iIntValue = numC.intValue();
            this.f36966b.put(identifier, Integer.valueOf(iIntValue));
            return iIntValue;
        }
        this.f36966b.put(identifier, 0);
        return 0;
    }

    @Override // com.ironsource.Q8
    public void a(long j10, @NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.f36967c.put(identifier, Long.valueOf(j10));
        this.f36965a.b(identifier, j10);
    }
}
