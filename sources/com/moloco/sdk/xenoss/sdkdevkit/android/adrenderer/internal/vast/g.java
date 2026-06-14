package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f51264a = new Comparator() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.t
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return g.a((a0) obj, (a0) obj2);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f51265b = new Comparator() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.u
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return g.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n) obj, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n) obj2);
        }
    };

    @NotNull
    public static final Comparator<a0> b() {
        return f51264a;
    }

    public static final Pair<Boolean, Boolean> c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVar2, Integer num, Integer num2) {
        return a(b(hVar.i(), hVar.f(), num, num2), b(hVar2.i(), hVar2.f(), num, num2));
    }

    public static final Pair<Integer, Integer> d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVar2, Integer num, Integer num2) {
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        oc.l lVar = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.v
            @Override // oc.l
            public final Object invoke(Object obj) {
                return g.a(ref$IntRef, ref$IntRef2, (Pair) obj);
            }
        };
        lVar.invoke(b(hVar, hVar2, num, num2));
        lVar.invoke(c(hVar, hVar2, num, num2));
        lVar.invoke(a(hVar, hVar2));
        return TuplesKt.to(Integer.valueOf(ref$IntRef.element), Integer.valueOf(ref$IntRef2.element));
    }

    public static final Pair<Integer, Integer> b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s sVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s sVar2, double d10, Long l10, Integer num, Integer num2) {
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        oc.l lVar = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.w
            @Override // oc.l
            public final Object invoke(Object obj) {
                return g.b(ref$IntRef, ref$IntRef2, (Pair) obj);
            }
        };
        lVar.invoke(a(sVar, sVar2, num, num2));
        lVar.invoke(b(sVar, sVar2, num, num2));
        lVar.invoke(a(sVar, sVar2, d10, l10));
        return TuplesKt.to(Integer.valueOf(ref$IntRef.element), Integer.valueOf(ref$IntRef2.element));
    }

    @NotNull
    public static final Comparator<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h> a(@Nullable Integer num, @Nullable Integer num2) {
        return new a(num, num2);
    }

    @NotNull
    public static final Comparator<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n> a() {
        return f51265b;
    }

    @NotNull
    public static final Comparator<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s> a(double d10, @Nullable Long l10, @Nullable Integer num, @Nullable Integer num2) {
        return new b(d10, l10, num, num2);
    }

    public static final int a(a0 a0Var, a0 a0Var2) {
        Intrinsics.checkNotNull(a0Var2);
        int iB = b(a0Var2);
        Intrinsics.checkNotNull(a0Var);
        return Intrinsics.compare(iB, b(a0Var));
    }

    public static final int a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n nVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n nVar2) {
        return f51264a.compare(nVar.g(), nVar2.g());
    }

    public static /* synthetic */ Pair a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVar2, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            num2 = null;
        }
        return d(hVar, hVar2, num, num2);
    }

    public static final kotlin.m a(Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
        if (zBooleanValue) {
            ref$IntRef.element++;
        }
        if (zBooleanValue2) {
            ref$IntRef2.element++;
        }
        return kotlin.m.f77947a;
    }

    public static final kotlin.m b(Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
        if (zBooleanValue) {
            ref$IntRef.element++;
        }
        if (zBooleanValue2) {
            ref$IntRef2.element++;
        }
        return kotlin.m.f77947a;
    }

    public static final boolean a(a0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof a0.c;
    }

    public static final Pair<Boolean, Boolean> a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVar2) {
        Object obj;
        Object next;
        oc.l lVar = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s
            @Override // oc.l
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(g.a((a0) obj2));
            }
        };
        Iterator<T> it = hVar.h().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Boolean) lVar.invoke(next)).booleanValue()) {
                break;
            }
        }
        boolean z10 = next != null;
        Iterator<T> it2 = hVar2.h().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((Boolean) lVar.invoke(next2)).booleanValue()) {
                obj = next2;
                break;
            }
        }
        return TuplesKt.to(Boolean.valueOf(z10), Boolean.valueOf(obj != null));
    }

    public static final Pair<Boolean, Boolean> b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h hVar2, Integer num, Integer num2) {
        return a(a(hVar.i(), hVar.f(), num, num2), a(hVar2.i(), hVar2.f(), num, num2));
    }

    public static final Pair<Boolean, Boolean> b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s sVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s sVar2, Integer num, Integer num2) {
        return a(b(sVar.j(), sVar.d(), num, num2), b(sVar2.j(), sVar2.d(), num, num2));
    }

    public static final Pair<Boolean, Boolean> a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s sVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s sVar2, Integer num, Integer num2) {
        return a(a(sVar.j(), sVar.d(), num, num2), a(sVar2.j(), sVar2.d(), num, num2));
    }

    public static final Double b(Integer num, Integer num2, Integer num3, Integer num4) {
        if (num == null || num.intValue() == 0 || num2 == null || num2.intValue() == 0 || num3 == null || num3.intValue() == 0 || num4 == null || num4.intValue() == 0) {
            return null;
        }
        return Double.valueOf((((double) num.intValue()) / ((double) num2.intValue())) - (((double) num3.intValue()) / ((double) num4.intValue())));
    }

    public static final Pair<Boolean, Boolean> a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s sVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s sVar2, double d10, Long l10) {
        return a(a(sVar, d10, l10), a(sVar2, d10, l10));
    }

    public static final Pair<Boolean, Boolean> a(Double d10, Double d11) {
        if (d10 == null || d11 == null) {
            return TuplesKt.to(Boolean.valueOf(d10 != null), Boolean.valueOf(d11 != null));
        }
        if (Intrinsics.areEqual(d10, d11)) {
            Boolean bool = Boolean.TRUE;
            return TuplesKt.to(bool, bool);
        }
        if (Math.abs(d10.doubleValue()) == Math.abs(d11.doubleValue())) {
            return TuplesKt.to(Boolean.valueOf(d10.doubleValue() < 0.0d), Boolean.valueOf(d11.doubleValue() < 0.0d));
        }
        if (Double.compare(Math.abs(d10.doubleValue()), Math.abs(d11.doubleValue())) < 0) {
            return TuplesKt.to(Boolean.TRUE, Boolean.FALSE);
        }
        return TuplesKt.to(Boolean.FALSE, Boolean.TRUE);
    }

    public static final int b(a0 a0Var) {
        if (a0Var instanceof a0.a) {
            return 4;
        }
        if (a0Var instanceof a0.c) {
            return ((a0.c) a0Var).a().a() == com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i.f51672b ? 3 : 2;
        }
        if (a0Var instanceof a0.b) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Double a(Integer num, Integer num2, Integer num3, Integer num4) {
        if (num == null || num.intValue() == 0 || num2 == null || num2.intValue() == 0 || num3 == null || num3.intValue() == 0 || num4 == null || num4.intValue() == 0) {
            return null;
        }
        return Double.valueOf((((double) num.intValue()) * ((double) num2.intValue())) - (((double) num3.intValue()) * ((double) num4.intValue())));
    }

    public static final Double a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s sVar, double d10, Long l10) {
        Double dA = a(sVar, l10);
        if (dA != null) {
            return Double.valueOf(dA.doubleValue() - d10);
        }
        return null;
    }

    public static final Double a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s sVar, Long l10) {
        Double dValueOf;
        if (l10 == null) {
            return null;
        }
        if (sVar.b() != null) {
            dValueOf = Double.valueOf(sVar.b().intValue());
        } else {
            dValueOf = (sVar.f() == null || sVar.h() == null) ? null : Double.valueOf(((double) (sVar.f().intValue() - sVar.h().intValue())) / 2.0d);
        }
        if (dValueOf != null) {
            return Double.valueOf((dValueOf.doubleValue() / ((double) 8192)) * (l10.longValue() / 1000.0d));
        }
        return null;
    }
}
