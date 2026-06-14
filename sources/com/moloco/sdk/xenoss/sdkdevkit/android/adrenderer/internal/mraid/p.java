package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f50348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f50349b = new p("Portrait", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f50350c = new p("Landscape", 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p f50351e = new p("None", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p[] f50352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ kc.a f50353g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Nullable
        public final p a(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != 3387192) {
                    if (iHashCode != 729267099) {
                        if (iHashCode == 1430647483 && str.equals("landscape")) {
                            return p.f50350c;
                        }
                    } else if (str.equals("portrait")) {
                        return p.f50349b;
                    }
                } else if (str.equals("none")) {
                    return p.f50351e;
                }
            }
            return null;
        }

        public a() {
        }
    }

    static {
        p[] pVarArrA = a();
        f50352f = pVarArrA;
        f50353g = EnumEntriesKt.enumEntries(pVarArrA);
        f50348a = new a(null);
    }

    public p(String str, int i10) {
    }

    public static final /* synthetic */ p[] a() {
        return new p[]{f50349b, f50350c, f50351e};
    }

    @NotNull
    public static kc.a b() {
        return f50353g;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f50352f.clone();
    }
}
