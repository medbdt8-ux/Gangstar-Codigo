package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f51671a = new i("Image", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f51672b = new i("JS", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ i[] f51673c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ kc.a f51674e;

    static {
        i[] iVarArrA = a();
        f51673c = iVarArrA;
        f51674e = EnumEntriesKt.enumEntries(iVarArrA);
    }

    public i(String str, int i10) {
    }

    public static final /* synthetic */ i[] a() {
        return new i[]{f51671a, f51672b};
    }

    @NotNull
    public static kc.a b() {
        return f51674e;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f51673c.clone();
    }
}
