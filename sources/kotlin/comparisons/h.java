package kotlin.comparisons;

import java.util.Comparator;
import oc.l;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ l f77702a;

    public h(l lVar) {
        this.f77702a = lVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        l lVar = this.f77702a;
        return a.compareValues((Comparable) lVar.invoke(obj2), (Comparable) lVar.invoke(obj));
    }
}
