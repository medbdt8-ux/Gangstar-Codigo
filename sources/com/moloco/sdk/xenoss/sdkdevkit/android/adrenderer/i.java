package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f49669a = new i("VAST", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f49670b = new i("MRAID", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f49671c = new i("STATIC", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ i[] f49672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a f49673f;

    static {
        i[] iVarArrA = a();
        f49672e = iVarArrA;
        f49673f = EnumEntriesKt.enumEntries(iVarArrA);
    }

    public i(String str, int i10) {
    }

    public static final /* synthetic */ i[] a() {
        return new i[]{f49669a, f49670b, f49671c};
    }

    @NotNull
    public static a b() {
        return f49673f;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f49672e.clone();
    }
}
