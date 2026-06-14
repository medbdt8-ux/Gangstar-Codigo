package com.moloco.sdk.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3851i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3852j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3853k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class l {
    @NotNull
    public static final C3851i a(@NotNull com.moloco.sdk.internal.ortb.model.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        com.moloco.sdk.internal.ortb.model.l lVarA = jVar.a();
        String strE = lVarA != null ? lVarA.e() : null;
        String strG = jVar.g();
        String strE2 = jVar.e();
        String strO = jVar.o();
        String strQ = jVar.q();
        com.moloco.sdk.internal.ortb.model.l lVarA2 = jVar.a();
        Integer numC = lVarA2 != null ? lVarA2.c() : null;
        com.moloco.sdk.internal.ortb.model.n nVarK = jVar.k();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l lVarA3 = nVarK != null ? a(nVarK) : null;
        com.moloco.sdk.internal.ortb.model.k kVarI = jVar.i();
        C3852j c3852jA = kVarI != null ? a(kVarI) : null;
        com.moloco.sdk.internal.ortb.model.o oVarM = jVar.m();
        return new C3851i(strE, strG, strE2, strO, strQ, numC, lVarA3, c3852jA, oVarM != null ? a(oVarM) : null);
    }

    @NotNull
    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l a(@NotNull com.moloco.sdk.internal.ortb.model.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        Integer numT = nVar.t();
        String strN = nVar.n();
        Integer numL = nVar.l();
        Integer numP = nVar.p();
        com.moloco.sdk.internal.ortb.model.m mVarJ = nVar.j();
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l(numT, strN, numL, numP, mVarJ != null ? a(mVarJ) : null, nVar.r(), nVar.h());
    }

    @NotNull
    public static final C3852j a(@NotNull com.moloco.sdk.internal.ortb.model.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Integer numH = kVar.h();
        String strD = kVar.d();
        com.moloco.sdk.internal.ortb.model.m mVarF = kVar.f();
        return new C3852j(numH, strD, mVarF != null ? a(mVarF) : null);
    }

    @NotNull
    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p a(@NotNull com.moloco.sdk.internal.ortb.model.o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Float fL = oVar.l();
        String strJ = oVar.j();
        if (strJ == null) {
            strJ = "#FFFFFF00";
        }
        String str = strJ;
        String strF = oVar.f();
        if (strF == null) {
            strF = "#FF888888";
        }
        String str2 = strF;
        Integer numN = oVar.n();
        int iIntValue = numN != null ? numN.intValue() : 12;
        Integer numH = oVar.h();
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p(fL, str, str2, iIntValue, numH != null ? numH.intValue() : 9);
    }

    @NotNull
    public static final C3853k a(@NotNull com.moloco.sdk.internal.ortb.model.m mVar) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(mVar, "<this>");
        List<com.moloco.sdk.internal.ortb.model.q> listF = mVar.f();
        if (listF != null) {
            listEmptyList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listF, 10));
            Iterator<T> it = listF.iterator();
            while (it.hasNext()) {
                listEmptyList.add(((com.moloco.sdk.internal.ortb.model.q) it.next()).b());
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = kotlin.collections.b0.emptyList();
        }
        return new C3853k(mVar.d(), listEmptyList);
    }
}
