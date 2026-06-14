package com.moloco.sdk.internal.ortb;

import com.moloco.sdk.internal.ortb.model.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f48214a = new Regex("\\$\\{AUCTION_PRICE\\}");

    @NotNull
    public static final com.moloco.sdk.internal.ortb.model.e a(@NotNull com.moloco.sdk.internal.ortb.model.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        List<y> listB = eVar.b();
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            List<com.moloco.sdk.internal.ortb.model.c> listB2 = ((y) it.next()).b();
            ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(listB2, 10));
            for (com.moloco.sdk.internal.ortb.model.c cVar : listB2) {
                float fI = cVar.i();
                String strE = cVar.e();
                String strA = a(cVar.a(), Float.valueOf(fI));
                String strC = cVar.c();
                arrayList2.add(new com.moloco.sdk.internal.ortb.model.c(strA, fI, strC != null ? a(strC, Float.valueOf(fI)) : null, cVar.g(), strE));
            }
            arrayList.add(new y(arrayList2));
        }
        return new com.moloco.sdk.internal.ortb.model.e(arrayList);
    }

    @NotNull
    public static final String a(@NotNull String str, @Nullable Float f10) {
        String string;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Regex regex = f48214a;
        if (f10 == null || (string = f10.toString()) == null) {
            string = "";
        }
        return regex.replace(str, string);
    }
}
