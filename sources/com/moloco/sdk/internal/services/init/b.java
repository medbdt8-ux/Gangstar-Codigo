package com.moloco.sdk.internal.services.init;

import com.facebook.internal.AnalyticsEvents;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f49352a = new b("RequestTimeout", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f49353b = new b("UnknownHostHttpError", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f49354c = new b("HttpSocketError", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f49355e = new b("HttpSslError", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f49356f = new b("PersistentHttpUnavailableError", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f49357g = new b(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f49358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ kc.a f49359i;

    static {
        b[] bVarArrA = a();
        f49358h = bVarArrA;
        f49359i = EnumEntriesKt.enumEntries(bVarArrA);
    }

    public b(String str, int i10) {
    }

    public static final /* synthetic */ b[] a() {
        return new b[]{f49352a, f49353b, f49354c, f49355e, f49356f, f49357g};
    }

    @NotNull
    public static kc.a b() {
        return f49359i;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f49358h.clone();
    }
}
