package kotlinx.coroutines.debug.internal;

import java.util.Comparator;
import kotlinx.coroutines.debug.internal.DebugProbesImpl;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return kotlin.comparisons.a.compareValues(Long.valueOf(((DebugProbesImpl.a) obj).f78599b.f78583b), Long.valueOf(((DebugProbesImpl.a) obj2).f78599b.f78583b));
    }
}
