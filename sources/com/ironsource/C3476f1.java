package com.ironsource;

import java.util.Calendar;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3476f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final We f37113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final T7 f37114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f37115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f37116d;

    public C3476f1(@NotNull We recordType, @NotNull T7 adProvider, @NotNull String adInstanceId) {
        Intrinsics.checkNotNullParameter(recordType, "recordType");
        Intrinsics.checkNotNullParameter(adProvider, "adProvider");
        Intrinsics.checkNotNullParameter(adInstanceId, "adInstanceId");
        this.f37113a = recordType;
        this.f37114b = adProvider;
        this.f37115c = adInstanceId;
        this.f37116d = Calendar.getInstance().getTimeInMillis() / ((long) 1000);
    }

    @NotNull
    public final String a() {
        return this.f37115c;
    }

    @NotNull
    public final T7 b() {
        return this.f37114b;
    }

    @NotNull
    public final Map<String, Object> c() {
        return kotlin.collections.o0.mapOf(TuplesKt.to(C3740ua.f39572c, Integer.valueOf(this.f37114b.b())), TuplesKt.to("ts", String.valueOf(this.f37116d)));
    }

    @NotNull
    public final Map<String, Object> d() {
        return kotlin.collections.o0.mapOf(TuplesKt.to(C3740ua.f39571b, this.f37115c), TuplesKt.to(C3740ua.f39572c, Integer.valueOf(this.f37114b.b())), TuplesKt.to("ts", String.valueOf(this.f37116d)), TuplesKt.to("rt", Integer.valueOf(this.f37113a.ordinal())));
    }

    @NotNull
    public final We e() {
        return this.f37113a;
    }

    public final long f() {
        return this.f37116d;
    }
}
