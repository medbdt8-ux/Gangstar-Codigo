package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49993a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.f49977a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.f49978b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.f49979c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.f49980e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.f49981f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[d.f49982g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[d.f49983h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[d.f49984i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[d.f49985j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[d.f49986k.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[d.f49987l.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[d.f49988m.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[d.f49989n.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[d.f49990o.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            f49993a = iArr;
        }
    }

    @NotNull
    public static final d a(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        switch (a.f49993a[dVar.ordinal()]) {
            case 1:
                return d.f49987l;
            case 2:
                return d.f49988m;
            case 3:
                return d.f49989n;
            case 4:
                return d.f49990o;
            case 5:
                return d.f49981f;
            case 6:
                return d.f49987l;
            case 7:
                return d.f49988m;
            case 8:
                return d.f49989n;
            case 9:
                return d.f49990o;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return dVar;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final d b(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        switch (a.f49993a[dVar.ordinal()]) {
            case 1:
                return d.f49982g;
            case 2:
                return d.f49983h;
            case 3:
                return d.f49984i;
            case 4:
                return d.f49985j;
            case 5:
                return d.f49981f;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return dVar;
            case 11:
                return d.f49982g;
            case 12:
                return d.f49983h;
            case 13:
                return d.f49984i;
            case 14:
                return d.f49985j;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
