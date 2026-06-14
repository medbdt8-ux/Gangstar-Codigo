package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0660a f50529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f50530b = new a("Portrait", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f50531c = new a("Landscape", 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f50532e = new a("None", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f50533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ kc.a f50534g;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a$a, reason: collision with other inner class name */
    public static final class C0660a {
        public /* synthetic */ C0660a(l lVar) {
            this();
        }

        @Nullable
        public final a a(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != 3387192) {
                    if (iHashCode != 729267099) {
                        if (iHashCode == 1430647483 && str.equals("landscape")) {
                            return a.f50531c;
                        }
                    } else if (str.equals("portrait")) {
                        return a.f50530b;
                    }
                } else if (str.equals("none")) {
                    return a.f50532e;
                }
            }
            return null;
        }

        public C0660a() {
        }
    }

    static {
        a[] aVarArrA = a();
        f50533f = aVarArrA;
        f50534g = EnumEntriesKt.enumEntries(aVarArrA);
        f50529a = new C0660a(null);
    }

    public a(String str, int i10) {
    }

    public static final /* synthetic */ a[] a() {
        return new a[]{f50530b, f50531c, f50532e};
    }

    @NotNull
    public static kc.a b() {
        return f50534g;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f50533f.clone();
    }
}
