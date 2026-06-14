package io.didomi.sdk;

import io.didomi.sdk.models.DataCategory;
import io.didomi.sdk.models.Feature;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.SpecialFeature;
import io.didomi.sdk.models.SpecialPurpose;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h0 {
    @NotNull
    public static final DataCategory a(@NotNull g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        String strD = g0Var.d();
        if (strD == null) {
            strD = "";
        }
        String strF = g0Var.f();
        if (strF == null) {
            strF = "";
        }
        String strA = g0Var.a();
        return new DataCategory(strD, strF, strA != null ? strA : "");
    }

    @NotNull
    public static final Feature b(@NotNull g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        String strD = g0Var.d();
        String str = strD == null ? "" : strD;
        String strC = g0Var.c();
        String strF = g0Var.f();
        String str2 = strF == null ? "" : strF;
        String strA = g0Var.a();
        return new Feature(str, strC, str2, strA == null ? "" : strA, g0Var.b(), g0Var.e());
    }

    @NotNull
    public static final InternalPurpose c(@NotNull g0 g0Var) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        String strD = g0Var.d();
        String str = strD == null ? "" : strD;
        String strC = g0Var.c();
        String strF = g0Var.f();
        String string = strF != null ? kotlin.text.j.trim(strF).toString() : null;
        String str2 = string == null ? "" : string;
        String strA = g0Var.a();
        String string2 = strA != null ? kotlin.text.j.trim(strA).toString() : null;
        String str3 = string2 == null ? "" : string2;
        String strB = g0Var.b();
        String string3 = strB != null ? kotlin.text.j.trim(strB).toString() : null;
        String str4 = string3 == null ? "" : string3;
        List<String> listE = g0Var.e();
        if (listE != null) {
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listE, 10));
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                arrayList2.add(kotlin.text.j.trim((String) it.next()).toString());
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new InternalPurpose(str, strC, str2, str3, str4, arrayList, false, false, false, Intrinsics.areEqual(g0Var.g(), Boolean.TRUE), null, null, false, false, false, false, 64960, null);
    }

    @NotNull
    public static final SpecialFeature d(@NotNull g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        String strD = g0Var.d();
        String str = strD == null ? "" : strD;
        String strC = g0Var.c();
        String strF = g0Var.f();
        String str2 = strF == null ? "" : strF;
        String strA = g0Var.a();
        return new SpecialFeature(str, strC, str2, strA == null ? "" : strA, g0Var.b(), g0Var.e());
    }

    @NotNull
    public static final SpecialPurpose e(@NotNull g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        String strD = g0Var.d();
        String str = strD == null ? "" : strD;
        String strC = g0Var.c();
        String strF = g0Var.f();
        String str2 = strF == null ? "" : strF;
        String strA = g0Var.a();
        return new SpecialPurpose(str, strC, str2, strA == null ? "" : strA, g0Var.b(), g0Var.e());
    }

    @NotNull
    public static final List<InternalPurpose> a(@NotNull Collection<g0> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(c((g0) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final List<SpecialFeature> b(@NotNull Collection<g0> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(d((g0) it.next()));
        }
        return arrayList;
    }
}
