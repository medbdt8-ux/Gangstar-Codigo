package com.moloco.sdk.internal.client_metrics_data;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f47934b = new d("Reason", 0, "reason");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f47935c = new d("AdType", 1, "ad_type");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f47936e = new d("Result", 2, "result");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f47937f = new d("Country", 3, "country");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f47938g = new d("RetryAttempt", 4, "attempt");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f47939h = new d("Step", 5, "step");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ d[] f47940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ kc.a f47941j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f47942a;

    static {
        d[] dVarArrA = a();
        f47940i = dVarArrA;
        f47941j = EnumEntriesKt.enumEntries(dVarArrA);
    }

    public d(String str, int i10, String str2) {
        this.f47942a = str2;
    }

    public static final /* synthetic */ d[] a() {
        return new d[]{f47934b, f47935c, f47936e, f47937f, f47938g, f47939h};
    }

    @NotNull
    public static kc.a b() {
        return f47941j;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f47940i.clone();
    }

    @NotNull
    public final String c() {
        return this.f47942a;
    }
}
