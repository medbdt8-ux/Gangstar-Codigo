package kotlin.sequences;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public class SequencesKt___SequencesJvmKt extends SequencesKt__SequencesKt {
    @NotNull
    public static <R> f filterIsInstance(@NotNull f fVar, @NotNull final Class<R> klass) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(klass, "klass");
        f fVarFilter = i.filter(fVar, new oc.l() { // from class: kotlin.sequences.p
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SequencesKt___SequencesJvmKt.m(klass, obj));
            }
        });
        Intrinsics.checkNotNull(fVarFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesJvmKt.filterIsInstance>");
        return fVarFilter;
    }

    @NotNull
    public static final <C extends Collection<? super R>, R> C filterIsInstanceTo(@NotNull f fVar, @NotNull C destination, @NotNull Class<R> klass) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(klass, "klass");
        for (Object obj : fVar) {
            if (klass.isInstance(obj)) {
                destination.add(obj);
            }
        }
        return destination;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(Class cls, Object obj) {
        return cls.isInstance(obj);
    }

    /* JADX INFO: renamed from: max, reason: collision with other method in class */
    public static final /* synthetic */ Double m8675max(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return SequencesKt___SequencesKt.m8679maxOrNull(fVar);
    }

    public static final /* synthetic */ <T, R extends Comparable<? super R>> T maxBy(f fVar, oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            Comparable comparable = (Comparable) selector.invoke(next);
            do {
                Object next2 = it.next();
                Comparable comparable2 = (Comparable) selector.invoke(next2);
                if (comparable.compareTo(comparable2) < 0) {
                    next = next2;
                    comparable = comparable2;
                }
            } while (it.hasNext());
        }
        return (T) next;
    }

    public static final /* synthetic */ Object maxWith(f fVar, Comparator comparator) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return SequencesKt___SequencesKt.maxWithOrNull(fVar, comparator);
    }

    /* JADX INFO: renamed from: min, reason: collision with other method in class */
    public static final /* synthetic */ Double m8677min(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return SequencesKt___SequencesKt.m8683minOrNull(fVar);
    }

    public static final /* synthetic */ <T, R extends Comparable<? super R>> T minBy(f fVar, oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            Comparable comparable = (Comparable) selector.invoke(next);
            do {
                Object next2 = it.next();
                Comparable comparable2 = (Comparable) selector.invoke(next2);
                if (comparable.compareTo(comparable2) > 0) {
                    next = next2;
                    comparable = comparable2;
                }
            } while (it.hasNext());
        }
        return (T) next;
    }

    public static final /* synthetic */ Object minWith(f fVar, Comparator comparator) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return SequencesKt___SequencesKt.minWithOrNull(fVar, comparator);
    }

    @NotNull
    public static final <T extends Comparable<? super T>> SortedSet<T> toSortedSet(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return (SortedSet) SequencesKt___SequencesKt.toCollection(fVar, new TreeSet());
    }

    /* JADX INFO: renamed from: max, reason: collision with other method in class */
    public static final /* synthetic */ Float m8676max(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return SequencesKt___SequencesKt.m8680maxOrNull(fVar);
    }

    /* JADX INFO: renamed from: min, reason: collision with other method in class */
    public static final /* synthetic */ Float m8678min(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return SequencesKt___SequencesKt.m8684minOrNull(fVar);
    }

    @NotNull
    public static final <T> SortedSet<T> toSortedSet(@NotNull f fVar, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return (SortedSet) SequencesKt___SequencesKt.toCollection(fVar, new TreeSet(comparator));
    }

    public static final /* synthetic */ Comparable max(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return i.maxOrNull(fVar);
    }

    public static final /* synthetic */ Comparable min(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return SequencesKt___SequencesKt.minOrNull(fVar);
    }
}
