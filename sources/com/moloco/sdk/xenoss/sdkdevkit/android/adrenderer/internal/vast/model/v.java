package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f51726a = new v("CreativeView", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v f51727b = new v("Start", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v f51728c = new v("FirstQuartile", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v f51729e = new v("Midpoint", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v f51730f = new v("ThirdQuartile", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final v f51731g = new v("Complete", 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final v f51732h = new v("Mute", 6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final v f51733i = new v("UnMute", 7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final v f51734j = new v("Pause", 8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final v f51735k = new v("Rewind", 9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final v f51736l = new v("Resume", 10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final v f51737m = new v("CloseLinear", 11);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final v f51738n = new v("Skip", 12);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final v f51739o = new v("Progress", 13);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ v[] f51740p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ kc.a f51741q;

    static {
        v[] vVarArrA = a();
        f51740p = vVarArrA;
        f51741q = EnumEntriesKt.enumEntries(vVarArrA);
    }

    public v(String str, int i10) {
    }

    public static final /* synthetic */ v[] a() {
        return new v[]{f51726a, f51727b, f51728c, f51729e, f51730f, f51731g, f51732h, f51733i, f51734j, f51735k, f51736l, f51737m, f51738n, f51739o};
    }

    @NotNull
    public static kc.a b() {
        return f51741q;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f51740p.clone();
    }
}
