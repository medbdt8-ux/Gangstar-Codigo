package io.didomi.sdk;

import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class o {
    public static final long a(@NotNull n.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Object objA = aVar.a();
        long jLongValue = objA instanceof Number ? ((Number) aVar.a()).longValue() : objA instanceof String ? he.a((String) aVar.a(), 31622400L) : 31622400L;
        if (jLongValue > 0) {
            return jLongValue;
        }
        return 31622400L;
    }

    @NotNull
    public static final String b(@NotNull n.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (!he.d(aVar.b())) {
            return "AA";
        }
        String strB = aVar.b();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String upperCase = strB.toUpperCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static final long c(@NotNull n.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Object objE = aVar.e();
        long jLongValue = objE instanceof Number ? ((Number) aVar.e()).longValue() : objE instanceof String ? he.a((String) aVar.e(), -1L) : -1L;
        if (jLongValue > 0) {
            return jLongValue;
        }
        return -1L;
    }

    @NotNull
    public static final List<String> d(@NotNull n.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        List<String> listH = aVar.h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            String str = (String) obj;
            List<CustomPurpose> listC = aVar.c();
            if (!(listC instanceof Collection) || !listC.isEmpty()) {
                Iterator<T> it = listC.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((CustomPurpose) it.next()).getId(), str)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    public static final boolean e(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return nVar.f().h().a();
    }

    @NotNull
    public static final Regulation f(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        String strB = nVar.g().b();
        Regulation regulation = Regulation.CCPA;
        if (Intrinsics.areEqual(strB, regulation.getValue()) && nVar.g().a() != null) {
            return regulation;
        }
        String strB2 = nVar.g().b();
        Regulation regulation2 = Regulation.CPA;
        if (Intrinsics.areEqual(strB2, regulation2.getValue())) {
            return regulation2;
        }
        String strB3 = nVar.g().b();
        Regulation regulation3 = Regulation.CPRA;
        if (Intrinsics.areEqual(strB3, regulation3.getValue())) {
            return regulation3;
        }
        String strB4 = nVar.g().b();
        Regulation regulation4 = Regulation.CTDPA;
        if (Intrinsics.areEqual(strB4, regulation4.getValue())) {
            return regulation4;
        }
        String strB5 = nVar.g().b();
        Regulation regulation5 = Regulation.DPDPA;
        if (Intrinsics.areEqual(strB5, regulation5.getValue())) {
            return regulation5;
        }
        String strB6 = nVar.g().b();
        Regulation regulation6 = Regulation.FDBR;
        if (Intrinsics.areEqual(strB6, regulation6.getValue())) {
            return regulation6;
        }
        String strB7 = nVar.g().b();
        Regulation regulation7 = Regulation.ICDPA;
        if (Intrinsics.areEqual(strB7, regulation7.getValue())) {
            return regulation7;
        }
        String strB8 = nVar.g().b();
        Regulation regulation8 = Regulation.INCDPA;
        if (Intrinsics.areEqual(strB8, regulation8.getValue())) {
            return regulation8;
        }
        String strB9 = nVar.g().b();
        Regulation regulation9 = Regulation.KCDPA;
        if (Intrinsics.areEqual(strB9, regulation9.getValue())) {
            return regulation9;
        }
        String strB10 = nVar.g().b();
        Regulation regulation10 = Regulation.MCDPA;
        if (Intrinsics.areEqual(strB10, regulation10.getValue())) {
            return regulation10;
        }
        String strB11 = nVar.g().b();
        Regulation regulation11 = Regulation.MNCDPA;
        if (Intrinsics.areEqual(strB11, regulation11.getValue())) {
            return regulation11;
        }
        String strB12 = nVar.g().b();
        Regulation regulation12 = Regulation.MODPA;
        if (Intrinsics.areEqual(strB12, regulation12.getValue())) {
            return regulation12;
        }
        String strB13 = nVar.g().b();
        Regulation regulation13 = Regulation.NDPA;
        if (Intrinsics.areEqual(strB13, regulation13.getValue())) {
            return regulation13;
        }
        String strB14 = nVar.g().b();
        Regulation regulation14 = Regulation.NHPA;
        if (Intrinsics.areEqual(strB14, regulation14.getValue())) {
            return regulation14;
        }
        String strB15 = nVar.g().b();
        Regulation regulation15 = Regulation.NJDPA;
        if (Intrinsics.areEqual(strB15, regulation15.getValue())) {
            return regulation15;
        }
        String strB16 = nVar.g().b();
        Regulation regulation16 = Regulation.NONE;
        if (Intrinsics.areEqual(strB16, regulation16.getValue())) {
            return regulation16;
        }
        String strB17 = nVar.g().b();
        Regulation regulation17 = Regulation.OCPA;
        if (Intrinsics.areEqual(strB17, regulation17.getValue())) {
            return regulation17;
        }
        String strB18 = nVar.g().b();
        Regulation regulation18 = Regulation.RIDTPPA;
        if (Intrinsics.areEqual(strB18, regulation18.getValue())) {
            return regulation18;
        }
        String strB19 = nVar.g().b();
        Regulation regulation19 = Regulation.TDPSA;
        if (Intrinsics.areEqual(strB19, regulation19.getValue())) {
            return regulation19;
        }
        String strB20 = nVar.g().b();
        Regulation regulation20 = Regulation.TIPA;
        if (Intrinsics.areEqual(strB20, regulation20.getValue())) {
            return regulation20;
        }
        String strB21 = nVar.g().b();
        Regulation regulation21 = Regulation.UCPA;
        if (Intrinsics.areEqual(strB21, regulation21.getValue())) {
            return regulation21;
        }
        String strB22 = nVar.g().b();
        Regulation regulation22 = Regulation.VCDPA;
        return Intrinsics.areEqual(strB22, regulation22.getValue()) ? regulation22 : Regulation.GDPR;
    }

    @Nullable
    public static final String g(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        if (!d(nVar)) {
            return null;
        }
        if (nVar.a().n().d().g() == null) {
            return "2.3";
        }
        if (nVar.a().n().d().f() <= 2 && nVar.a().n().d().g().intValue() < 2) {
            return "2";
        }
        return nVar.a().n().d().f() + "." + nVar.a().n().d().g();
    }

    @NotNull
    public static final Set<InternalVendor> a(@NotNull n.a.b bVar) {
        InternalVendor internalVendorA;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Set<i0> setA = bVar.a();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setA, 10));
        for (i0 i0Var : setA) {
            String strK = i0Var.k();
            if (strK == null || !kotlin.text.j.startsWith$default(strK, "c:", false, 2, (Object) null)) {
                internalVendorA = j0.a(i0Var.a((3932142 & 1) != 0 ? i0Var.f66016a : "c:" + i0Var.k(), (3932142 & 2) != 0 ? i0Var.f66017b : null, (3932142 & 4) != 0 ? i0Var.f66018c : null, (3932142 & 8) != 0 ? i0Var.f66019d : null, (3932142 & 16) != 0 ? i0Var.f66020e : "custom", (3932142 & 32) != 0 ? i0Var.f66021f : null, (3932142 & 64) != 0 ? i0Var.f66022g : null, (3932142 & 128) != 0 ? i0Var.f66023h : null, (3932142 & 256) != 0 ? i0Var.f66024i : null, (3932142 & 512) != 0 ? i0Var.f66025j : null, (3932142 & 1024) != 0 ? i0Var.f66026k : null, (3932142 & 2048) != 0 ? i0Var.f66027l : null, (3932142 & 4096) != 0 ? i0Var.f66028m : null, (3932142 & 8192) != 0 ? i0Var.f66029n : null, (3932142 & 16384) != 0 ? i0Var.f66030o : null, (3932142 & 32768) != 0 ? i0Var.f66031p : null, (3932142 & 65536) != 0 ? i0Var.f66032q : null, (3932142 & 131072) != 0 ? i0Var.f66033r : null, (3932142 & 262144) != 0 ? i0Var.f66034s : i0Var.k(), (3932142 & 524288) != 0 ? i0Var.f66035t : null, (3932142 & 1048576) != 0 ? i0Var.f66036u : null, (3932142 & 2097152) != 0 ? i0Var.f66037v : null));
            } else {
                internalVendorA = j0.a(i0Var);
            }
            arrayList.add(internalVendorA);
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    public static final boolean b(@NotNull n.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        n.e.c cVarG = eVar.g();
        if (cVarG != null) {
            return cVarG.b();
        }
        return false;
    }

    public static final boolean c(@NotNull n.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        n.e.c cVarG = eVar.g();
        return cVarG != null ? cVarG.c() : eVar.e() && Intrinsics.areEqual(eVar.l(), "optin");
    }

    public static final boolean b(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return nVar.a().g() && nVar.b().a();
    }

    public static final boolean c(@NotNull n nVar) {
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        String strG = g(nVar);
        if (strG == null) {
            return false;
        }
        List listSplit$default = kotlin.text.j.split$default((CharSequence) strG, new String[]{"."}, false, 0, 6, (Object) null);
        String str = (String) kotlin.collections.b0.getOrNull(listSplit$default, 0);
        if (str != null && (intOrNull = kotlin.text.j.toIntOrNull(str)) != null) {
            int iIntValue = intOrNull.intValue();
            String str2 = (String) kotlin.collections.b0.getOrNull(listSplit$default, 1);
            int iIntValue2 = (str2 == null || (intOrNull2 = kotlin.text.j.toIntOrNull(str2)) == null) ? 0 : intOrNull2.intValue();
            if (iIntValue == 2 && iIntValue2 >= 2) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final n.e.d d(@NotNull n.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return n.e.d.f66779b.a(eVar.k());
    }

    public static final boolean d(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return f(nVar) == Regulation.GDPR && nVar.a().n().d().c() && nVar.a().n().d().b();
    }

    @NotNull
    public static final n.a.b.C0906a.C0908b.EnumC0913b a(@NotNull n.a.b.C0906a.C0908b c0908b) {
        Intrinsics.checkNotNullParameter(c0908b, "<this>");
        n.a.b.C0906a.C0908b.EnumC0913b.C0914a c0914a = n.a.b.C0906a.C0908b.EnumC0913b.f66743b;
        String strC = c0908b.c();
        if (strC == null) {
            strC = "";
        }
        return c0914a.a(strC);
    }

    @NotNull
    public static final n.h.a a(@NotNull n.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (eVar.g() != null) {
            return a(eVar.g());
        }
        if (!Intrinsics.areEqual(eVar.l(), "optin") || eVar.e()) {
            return n.h.a.f66823e;
        }
        return eVar.f() ? n.h.a.f66821c : n.h.a.f66822d;
    }

    @NotNull
    public static final n.h.a a(@NotNull n.e.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return n.h.a.f66820b.a(cVar.a());
    }

    @NotNull
    public static final String a(@NotNull n.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        return d0.f65518a.a(hVar.c());
    }

    @Nullable
    public static final Date a(@NotNull n.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        String strB = jVar.b();
        if (strB == null || kotlin.text.j.isBlank(strB)) {
            return null;
        }
        d2 d2Var = d2.f65521a;
        Date dateA = d2Var.a(jVar.b());
        if (d2Var.c(dateA)) {
            return dateA;
        }
        return null;
    }

    public static final int a(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        Integer numK = nVar.a().n().d().k();
        if (numK != null) {
            return numK.intValue();
        }
        return 7;
    }
}
