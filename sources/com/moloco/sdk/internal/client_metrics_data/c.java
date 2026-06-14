package com.moloco.sdk.internal.client_metrics_data;

import com.facebook.login.LoginLogger;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f47930a = new c("success", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f47931b = new c(LoginLogger.EVENT_EXTRAS_FAILURE, 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c[] f47932c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ kc.a f47933e;

    static {
        c[] cVarArrA = a();
        f47932c = cVarArrA;
        f47933e = EnumEntriesKt.enumEntries(cVarArrA);
    }

    public c(String str, int i10) {
    }

    public static final /* synthetic */ c[] a() {
        return new c[]{f47930a, f47931b};
    }

    @NotNull
    public static kc.a b() {
        return f47933e;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f47932c.clone();
    }
}
