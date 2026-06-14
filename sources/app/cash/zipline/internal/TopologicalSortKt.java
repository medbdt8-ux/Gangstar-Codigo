package app.cash.zipline.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.m;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class TopologicalSortKt {
    public static final <T> boolean isTopologicallySorted(@NotNull List<? extends T> list, @NotNull l sourceToTarget) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(sourceToTarget, "sourceToTarget");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (T t10 : list) {
            Iterable iterable = (Iterable) sourceToTarget.invoke(t10);
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator<T> it = iterable.iterator();
                while (it.hasNext()) {
                    if (!linkedHashSet.contains(it.next())) {
                        return false;
                    }
                }
            }
            linkedHashSet.add(t10);
        }
        return true;
    }

    @NotNull
    public static final <T> List<T> topologicalSort(@NotNull List<? extends T> list, @NotNull l sourceToTarget) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(sourceToTarget, "sourceToTarget");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m mVar = new m();
        for (T t10 : list) {
            boolean z10 = false;
            for (T t11 : (Iterable) sourceToTarget.invoke(t10)) {
                Object linkedHashSet = linkedHashMap.get(t11);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    linkedHashMap.put(t11, linkedHashSet);
                }
                ((Set) linkedHashSet).add(t10);
                z10 = true;
            }
            if (!z10) {
                mVar.add(t10);
            }
        }
        ArrayList arrayList = new ArrayList();
        while (!mVar.isEmpty()) {
            Object objRemoveFirst = mVar.removeFirst();
            arrayList.add(objRemoveFirst);
            Set setEmptySet = (Set) linkedHashMap.get(objRemoveFirst);
            if (setEmptySet == null) {
                setEmptySet = s0.emptySet();
            }
            for (Object obj : setEmptySet) {
                if (!mVar.contains(obj)) {
                    Iterable iterable = (Iterable) sourceToTarget.invoke(obj);
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        for (T t12 : iterable) {
                            if (arrayList.contains(t12) || mVar.contains(t12)) {
                            }
                        }
                    }
                    mVar.add(obj);
                }
            }
        }
        if (arrayList.size() == list.size()) {
            return arrayList;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("No topological ordering is possible for these items:");
        for (Object obj2 : s0.minus(b0.toSet(list), (Iterable) b0.toSet(arrayList))) {
            sb2.append("\n  ");
            sb2.append(obj2);
            b0.joinTo(s0.minus(b0.toSet((Iterable) sourceToTarget.invoke(obj2)), (Iterable) b0.toSet(arrayList)), sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : " (", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        throw new IllegalArgumentException(string.toString());
    }
}
