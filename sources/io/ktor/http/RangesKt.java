package io.ktor.http;

import com.ironsource.C3411b4;
import io.ktor.http.ContentRange;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.m;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RangesKt {

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(Long.valueOf(((LongRange) obj).getFirst()), Long.valueOf(((LongRange) obj2).getFirst()));
        }
    }

    @NotNull
    public static final List<LongRange> mergeRangesKeepOrder(@NotNull List<LongRange> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<LongRange> listSortedWith = b0.sortedWith(list, new a());
        ArrayList arrayList = new ArrayList(list.size());
        for (LongRange longRange : listSortedWith) {
            if (arrayList.isEmpty()) {
                arrayList.add(longRange);
            } else if (((LongRange) b0.last((List) arrayList)).getLast() < longRange.getFirst() - 1) {
                arrayList.add(longRange);
            } else {
                LongRange longRange2 = (LongRange) b0.last((List) arrayList);
                arrayList.set(b0.getLastIndex(arrayList), new LongRange(longRange2.getFirst(), Math.max(longRange2.getLast(), longRange.getLast())));
            }
        }
        LongRange[] longRangeArr = new LongRange[list.size()];
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            LongRange longRange3 = (LongRange) next;
            int size = list.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                if (io.ktor.util.RangesKt.contains(longRange3, list.get(i10))) {
                    longRangeArr[i10] = longRange3;
                    break;
                }
                i10++;
            }
        }
        return n.filterNotNull(longRangeArr);
    }

    @Nullable
    public static final RangesSpecifier parseRangesSpecifier(@NotNull String rangeSpec) {
        Pair pair;
        ContentRange bounded;
        Intrinsics.checkNotNullParameter(rangeSpec, "rangeSpec");
        try {
            int iIndexOf$default = j.indexOf$default((CharSequence) rangeSpec, C3411b4.j.f36696b, 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                return null;
            }
            String strSubstring = rangeSpec.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = rangeSpec.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            Pair pair2 = TuplesKt.to(strSubstring, strSubstring2);
            String str = (String) pair2.component1();
            List<String> listSplit$default = j.split$default((CharSequence) pair2.component2(), new char[]{','}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(listSplit$default, 10));
            for (String str2 : listSplit$default) {
                if (j.startsWith$default(str2, "-", false, 2, (Object) null)) {
                    bounded = new ContentRange.Suffix(Long.parseLong(j.removePrefix(str2, (CharSequence) "-")));
                } else {
                    int iIndexOf$default2 = j.indexOf$default((CharSequence) str2, "-", 0, false, 6, (Object) null);
                    if (iIndexOf$default2 == -1) {
                        pair = TuplesKt.to("", "");
                    } else {
                        String strSubstring3 = str2.substring(0, iIndexOf$default2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        String strSubstring4 = str2.substring(iIndexOf$default2 + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        pair = TuplesKt.to(strSubstring3, strSubstring4);
                    }
                    String str3 = (String) pair.component1();
                    String str4 = (String) pair.component2();
                    bounded = str4.length() > 0 ? new ContentRange.Bounded(Long.parseLong(str3), Long.parseLong(str4)) : new ContentRange.TailFrom(Long.parseLong(str3));
                }
                arrayList.add(bounded);
            }
            if (!arrayList.isEmpty() && str.length() != 0) {
                RangesSpecifier rangesSpecifier = new RangesSpecifier(str, arrayList);
                if (RangesSpecifier.isValid$default(rangesSpecifier, null, 1, null)) {
                    return rangesSpecifier;
                }
                return null;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @NotNull
    public static final List<LongRange> toLongRanges(@NotNull List<? extends ContentRange> list, long j10) {
        LongRange longRangeUntil;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<? extends ContentRange> list2 = list;
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list2, 10));
        for (ContentRange contentRange : list2) {
            if (contentRange instanceof ContentRange.Bounded) {
                ContentRange.Bounded bounded = (ContentRange.Bounded) contentRange;
                longRangeUntil = new LongRange(bounded.getFrom(), m.coerceAtMost(bounded.getTo(), j10 - 1));
            } else if (contentRange instanceof ContentRange.TailFrom) {
                longRangeUntil = m.until(((ContentRange.TailFrom) contentRange).getFrom(), j10);
            } else {
                if (!(contentRange instanceof ContentRange.Suffix)) {
                    throw new NoWhenBranchMatchedException();
                }
                longRangeUntil = m.until(m.coerceAtLeast(j10 - ((ContentRange.Suffix) contentRange).getLastCount(), 0L), j10);
            }
            arrayList.add(longRangeUntil);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((LongRange) obj).isEmpty()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
