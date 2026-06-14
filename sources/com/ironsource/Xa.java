package com.ironsource;

import com.ironsource.C3695s;
import com.ironsource.C3709sd;
import com.ironsource.InterfaceC3753v6;
import com.ironsource.S2;
import com.ironsource.Wa;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Xa extends C3455de {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36074a;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LevelPlay.AdFormat.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f36074a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Xa(@NotNull C3455de sdkConfig) {
        super(sdkConfig);
        Intrinsics.checkNotNullParameter(sdkConfig, "sdkConfig");
    }

    public final boolean a(@NotNull String adUnitId, @NotNull LevelPlay.AdFormat adFormat) {
        Map<String, C3709sd.b> mapA;
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        C3709sd.a aVar = g().d().a().get(adFormat);
        return (aVar == null || (mapA = aVar.a()) == null || !mapA.containsKey(adUnitId)) ? false : true;
    }

    @NotNull
    public final InterfaceC3753v6.a b(@NotNull LevelPlay.AdFormat adFormat, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return new InterfaceC3753v6.a(a(adFormat, adUnitId));
    }

    @NotNull
    public final List<C3759vc> c(@NotNull LevelPlay.AdFormat adFormat) {
        Map<String, C3709sd.b> mapA;
        Set<String> setKeySet;
        List<C3759vc> listDistinct;
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        C3709sd.a aVar = g().d().a().get(adFormat);
        if (aVar != null && (mapA = aVar.a()) != null && (setKeySet = mapA.keySet()) != null) {
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(d(adFormat, (String) it.next()));
            }
            List listFlatten = kotlin.collections.b0.flatten(arrayList);
            if (listFlatten != null && (listDistinct = kotlin.collections.b0.distinct(listFlatten)) != null) {
                return listDistinct;
            }
        }
        return kotlin.collections.b0.emptyList();
    }

    @NotNull
    public final List<C3759vc> d(@NotNull LevelPlay.AdFormat adFormat, @NotNull String adUnitId) {
        Map<String, C3709sd.b> mapA;
        C3709sd.b bVar;
        List<String> listA;
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        C3709sd.a aVar = g().d().a().get(adFormat);
        if (aVar == null || (mapA = aVar.a()) == null || (bVar = mapA.get(adUnitId)) == null || (listA = bVar.a()) == null) {
            return kotlin.collections.b0.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            C3759vc c3759vc = g().e().a().get((String) it.next());
            if (c3759vc != null) {
                arrayList.add(c3759vc);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<LevelPlayAdSize> h() {
        List<String> listA = g().a().c().b().a();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(LevelPlayAdSize.Companion.createAdSize$mediationsdk_release((String) it.next()));
        }
        return arrayList;
    }

    public final float i() {
        return g().a().c().b().b();
    }

    public final boolean j() {
        com.ironsource.mediationsdk.adquality.a aVarA = d().c().a();
        return aVarA != null && aVarA.b();
    }

    public final boolean k() {
        return g().a().b().d();
    }

    @NotNull
    public final C3505gd b(@NotNull C3724tb tools) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        return new C3505gd(tools, g().a().a());
    }

    public final long b(@NotNull LevelPlay.AdFormat adFormat) {
        C3695s.d dVarB;
        Long lD;
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        C3695s c3695s = g().a().a().get(adFormat);
        long jLongValue = (c3695s == null || (dVarB = c3695s.b()) == null || (lD = dVarB.d()) == null) ? 60L : lD.longValue();
        return jLongValue > 0 ? TimeUnit.MINUTES.toMillis(jLongValue) : jLongValue;
    }

    @NotNull
    public final Wa.a a(@NotNull String adUnitId) {
        long jD;
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        S2 s2C = g().a().c();
        S2.b bVar = s2C.a().get(adUnitId);
        int iC = bVar != null ? bVar.c() : s2C.b().c();
        boolean zE = bVar != null ? bVar.e() : s2C.b().e();
        if (bVar != null) {
            jD = bVar.d();
        } else {
            jD = s2C.b().d();
        }
        return new Wa.a(zE, iC, jD);
    }

    @NotNull
    public final List<String> a(@NotNull LevelPlay.AdFormat adFormat) {
        Map<String, C3709sd.b> mapA;
        Set<String> setKeySet;
        List<String> list;
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        C3709sd.a aVar = g().d().a().get(adFormat);
        return (aVar == null || (mapA = aVar.a()) == null || (setKeySet = mapA.keySet()) == null || (list = kotlin.collections.b0.toList(setKeySet)) == null) ? kotlin.collections.b0.emptyList() : list;
    }

    @Nullable
    public final C3454dd c(@NotNull LevelPlay.AdFormat adFormat, @Nullable String str) {
        C3454dd c3454ddA;
        J9 j9A;
        String str2;
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        int i10 = a.f36074a[adFormat.ordinal()];
        if (i10 == 1) {
            Rd rdF = d().c().f();
            if (rdF == null || (c3454ddA = rdF.a(str)) == null) {
                return null;
            }
            Intrinsics.checkNotNullExpressionValue(c3454ddA, "getRewardedVideoPlacement(placementName)");
            return new C3454dd(c3454ddA.b(), c3454ddA.c(), c3454ddA.d(), c3454ddA.f(), c3454ddA.e(), c3454ddA.a());
        }
        if (i10 == 2) {
            E9 e9D = d().c().d();
            if (e9D == null || (j9A = e9D.a(str)) == null) {
                return null;
            }
            Intrinsics.checkNotNullExpressionValue(j9A, "getInterstitialPlacement(placementName)");
            return new C3454dd(j9A);
        }
        if (i10 == 3) {
            T2 t2C = d().c().c();
            if (t2C != null) {
                C3495g3 c3495g3A = t2C.a(str);
                if (c3495g3A == null) {
                    c3495g3A = t2C.i();
                    str2 = "config.defaultBannerPlacement";
                } else {
                    str2 = "config.getBannerPlacemen…ig.defaultBannerPlacement";
                }
                Intrinsics.checkNotNullExpressionValue(c3495g3A, str2);
                return new C3454dd(c3495g3A);
            }
            throw new IllegalStateException("Error getting " + adFormat + " configurations");
        }
        if (i10 == 4) {
            Nb nbE = d().c().e();
            if (nbE != null && str != null) {
                Yb ybA = nbE.a(str);
                if (ybA == null) {
                    ybA = nbE.e();
                }
                if (ybA != null) {
                    return new C3454dd(ybA);
                }
            }
            throw new IllegalStateException("Error getting " + adFormat + " configurations");
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final C3713t0 a(@NotNull C3724tb tools) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        return new C3713t0(tools, g().a().a());
    }

    private final InterfaceC3753v6.c a(LevelPlay.AdFormat adFormat, String str) {
        C3695s.d dVarB;
        C3659pd c3659pdG;
        Map<String, C3695s.d> mapA;
        C3695s.d dVar;
        C3659pd c3659pdG2;
        boolean z10 = adFormat == LevelPlay.AdFormat.REWARDED;
        C3695s c3695s = g().a().a().get(adFormat);
        InterfaceC3753v6.c cVarA = null;
        InterfaceC3753v6.c cVarA2 = (c3695s == null || (mapA = c3695s.a()) == null || (dVar = mapA.get(str)) == null || (c3659pdG2 = dVar.g()) == null) ? null : c3659pdG2.a();
        if (c3695s != null && (dVarB = c3695s.b()) != null && (c3659pdG = dVarB.g()) != null) {
            cVarA = c3659pdG.a();
        }
        if (cVarA2 == null) {
            cVarA2 = cVarA;
        }
        if (cVarA2 != null) {
            return cVarA2;
        }
        if (z10) {
            return InterfaceC3753v6.c.PROGRESSIVE_ON_SHOW_SUCCESS;
        }
        return InterfaceC3753v6.c.SINGLE;
    }

    @NotNull
    public final Bd c(@NotNull C3724tb tools) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        C3695s c3695s = g().a().a().get(LevelPlay.AdFormat.REWARDED);
        return new Bd(tools, c3695s != null ? c3695s.a() : null, c3695s != null ? c3695s.c() : null);
    }
}
