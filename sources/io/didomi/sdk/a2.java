package io.didomi.sdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a2 {
    public static final void a(@NotNull w1 w1Var, @NotNull g0 translation) {
        Intrinsics.checkNotNullParameter(w1Var, "<this>");
        Intrinsics.checkNotNullParameter(translation, "translation");
        String strF = translation.f();
        if (strF != null) {
            w1Var.setName(kotlin.text.j.trim(strF).toString());
        }
        String strA = translation.a();
        if (strA != null) {
            w1Var.setDescription(kotlin.text.j.trim(strA).toString());
        }
        String strB = translation.b();
        if (strB != null) {
            w1Var.setDescriptionLegal(kotlin.text.j.trim(strB).toString());
        }
        List<String> listE = translation.e();
        if (listE != null) {
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listE, 10));
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                arrayList.add(kotlin.text.j.trim((String) it.next()).toString());
            }
            w1Var.setIllustrations(arrayList);
        }
    }

    public static final void a(@NotNull Set<? extends w1> set, @NotNull Map<String, g0> translations) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        Intrinsics.checkNotNullParameter(translations, "translations");
        for (w1 w1Var : set) {
            g0 g0Var = translations.get(w1Var.getId());
            if (g0Var != null) {
                a(w1Var, g0Var);
            }
        }
    }
}
