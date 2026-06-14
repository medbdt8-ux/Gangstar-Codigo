package kotlin.comparisons;

import java.util.Comparator;
import oc.l;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ l f77701a;

    public g(l lVar) {
        this.f77701a = lVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        l lVar = this.f77701a;
        return a.compareValues((Comparable) lVar.invoke(obj), (Comparable) lVar.invoke(obj2));
    }
}
