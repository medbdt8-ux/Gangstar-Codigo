package io.didomi.sdk;

import io.didomi.sdk.Vendor;
import io.didomi.sdk.i0;
import io.didomi.sdk.models.InternalVendor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class j0 {
    @NotNull
    public static final InternalVendor a(@NotNull i0 i0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "<this>");
        String strK = i0Var.k();
        String str = strK == null ? "" : strK;
        String strJ = i0Var.j();
        String strM = i0Var.m();
        if (strM == null) {
            strM = "";
        }
        String string = kotlin.text.j.trim(strM).toString();
        String strP = i0Var.p();
        String strN = i0Var.n();
        String str2 = strN == null ? "" : strN;
        i0.b bVarO = i0Var.o();
        Vendor.Namespaces namespacesA = bVarO != null ? k0.a(bVarO) : null;
        List<String> listQ = i0Var.q();
        if (listQ == null) {
            listQ = kotlin.collections.b0.emptyList();
        }
        List mutableList = kotlin.collections.b0.toMutableList((Collection) listQ);
        List<String> listI = i0Var.i();
        if (listI == null) {
            listI = kotlin.collections.b0.emptyList();
        }
        List<String> list = listI;
        List<String> listS = i0Var.s();
        if (listS == null) {
            listS = kotlin.collections.b0.emptyList();
        }
        List<String> list2 = listS;
        List<String> listL = i0Var.l();
        if (listL == null) {
            listL = kotlin.collections.b0.emptyList();
        }
        List mutableList2 = kotlin.collections.b0.toMutableList((Collection) listL);
        List<String> listH = i0Var.h();
        if (listH == null) {
            listH = kotlin.collections.b0.emptyList();
        }
        List<String> list3 = listH;
        List<String> listR = i0Var.r();
        if (listR == null) {
            listR = kotlin.collections.b0.emptyList();
        }
        List<String> list4 = listR;
        Long lA = i0Var.a();
        boolean zAreEqual = Intrinsics.areEqual(i0Var.v(), Boolean.TRUE);
        String strE = i0Var.e();
        Set<String> setB = i0Var.b();
        i0.a aVarC = i0Var.c();
        InternalVendor.a aVarA = aVarC != null ? a(aVarC) : null;
        List<i0.d> listU = i0Var.u();
        List<Vendor.Url> listB = listU != null ? b(listU) : null;
        String strF = i0Var.f();
        String strD = i0Var.d();
        List<String> listG = i0Var.g();
        if (listG == null) {
            listG = kotlin.collections.b0.emptyList();
        }
        return new InternalVendor(str, string, strP, str2, namespacesA, mutableList, mutableList2, strJ, list, list2, list3, list4, lA, zAreEqual, strE, setB, aVarA, listB, strF, strD, kotlin.collections.b0.toMutableList((Collection) listG), i0.c.f66043b.a(i0Var.t()) == i0.c.f66044c);
    }

    private static final List<Vendor.Url> b(Collection<i0.d> collection) {
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(a((i0.d) it.next()));
        }
        return arrayList;
    }

    private static final InternalVendor.a a(i0.a aVar) {
        return new InternalVendor.a(aVar.c(), aVar.a(), aVar.b());
    }

    private static final Vendor.Url a(i0.d dVar) {
        return new Vendor.Url(dVar.a(), dVar.c(), dVar.b());
    }

    @NotNull
    public static final List<InternalVendor> a(@NotNull Collection<i0> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(a((i0) it.next()));
        }
        return arrayList;
    }
}
