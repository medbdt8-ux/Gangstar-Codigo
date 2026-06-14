package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.Immutable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.sequences.h;
import kotlin.sequences.i;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class SnapshotIdSet implements Iterable<Integer>, pc.a {
    public static final int $stable = 0;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final SnapshotIdSet EMPTY = new SnapshotIdSet(0, 0, 0, null);

    @Nullable
    private final int[] belowBound;
    private final int lowerBound;
    private final long lowerSet;
    private final long upperSet;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final SnapshotIdSet getEMPTY() {
            return SnapshotIdSet.EMPTY;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1, reason: invalid class name */
    @c(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", i = {0, 0, 1, 1, 2, 2}, l = {295, 300, 307}, m = "invokeSuspend", n = {"$this$sequence", "belowBound", "$this$sequence", "index", "$this$sequence", "index"}, s = {"L$0", "L$1", "L$0", "I$0", "L$0", "I$0"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements p {
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(jc.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = SnapshotIdSet.this.new AnonymousClass1(cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0072 -> B:19:0x0075). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0092 -> B:30:0x00ae). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ab -> B:30:0x00ae). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ca -> B:43:0x00ea). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00e8 -> B:42:0x00e9). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 239
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotIdSet.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull h hVar, @Nullable jc.c<? super m> cVar) {
            return ((AnonymousClass1) create(hVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    private SnapshotIdSet(long j10, long j11, int i10, int[] iArr) {
        this.upperSet = j10;
        this.lowerSet = j11;
        this.lowerBound = i10;
        this.belowBound = iArr;
    }

    @NotNull
    public final SnapshotIdSet and(@NotNull SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSet2 = EMPTY;
        if (Intrinsics.areEqual(snapshotIdSet, snapshotIdSet2) || Intrinsics.areEqual(this, snapshotIdSet2)) {
            return snapshotIdSet2;
        }
        int i10 = snapshotIdSet.lowerBound;
        int i11 = this.lowerBound;
        if (i10 == i11) {
            int[] iArr = snapshotIdSet.belowBound;
            int[] iArr2 = this.belowBound;
            if (iArr == iArr2) {
                long j10 = this.upperSet;
                long j11 = snapshotIdSet.upperSet;
                long j12 = j10 & j11;
                long j13 = this.lowerSet;
                SnapshotIdSet snapshotIdSet3 = snapshotIdSet2;
                long j14 = snapshotIdSet.lowerSet;
                long j15 = j13 & j14;
                if (j12 != 0 || j15 != 0 || iArr2 != null) {
                    snapshotIdSet3 = new SnapshotIdSet(j10 & j11, j14 & j13, i11, iArr2);
                }
                return snapshotIdSet3;
            }
        }
        SnapshotIdSet snapshotIdSet4 = snapshotIdSet2;
        int i12 = 0;
        if (this.belowBound != null) {
            int[] iArr3 = snapshotIdSet.belowBound;
            if (iArr3 != null) {
                for (int i13 : iArr3) {
                    if (get(i13)) {
                        snapshotIdSet4 = snapshotIdSet4.set(i13);
                    }
                }
            }
            SnapshotIdSet snapshotIdSet5 = snapshotIdSet4;
            long j16 = 0;
            if (snapshotIdSet.lowerSet != 0) {
                int i14 = 0;
                while (i14 < 64) {
                    if ((snapshotIdSet.lowerSet & (1 << i14)) != j16) {
                        int i15 = snapshotIdSet.lowerBound + i14;
                        if (get(i15)) {
                            snapshotIdSet5 = snapshotIdSet5.set(i15);
                        }
                    }
                    i14++;
                    j16 = 0;
                }
            }
            if (snapshotIdSet.upperSet == 0) {
                return snapshotIdSet5;
            }
            while (i12 < 64) {
                if ((snapshotIdSet.upperSet & (1 << i12)) != 0) {
                    int i16 = i12 + 64 + snapshotIdSet.lowerBound;
                    if (get(i16)) {
                        snapshotIdSet5 = snapshotIdSet5.set(i16);
                    }
                }
                i12++;
            }
            return snapshotIdSet5;
        }
        int[] iArr4 = this.belowBound;
        if (iArr4 != null) {
            for (int i17 : iArr4) {
                if (snapshotIdSet.get(i17)) {
                    snapshotIdSet4 = snapshotIdSet4.set(i17);
                }
            }
        }
        SnapshotIdSet snapshotIdSet6 = snapshotIdSet4;
        long j17 = 0;
        if (this.lowerSet != 0) {
            int i18 = 0;
            while (i18 < 64) {
                if ((this.lowerSet & (1 << i18)) != j17) {
                    int i19 = this.lowerBound + i18;
                    if (snapshotIdSet.get(i19)) {
                        snapshotIdSet6 = snapshotIdSet6.set(i19);
                    }
                }
                i18++;
                j17 = 0;
            }
        }
        long j18 = 0;
        if (this.upperSet == 0) {
            return snapshotIdSet6;
        }
        while (i12 < 64) {
            if ((this.upperSet & (1 << i12)) != j18) {
                int i20 = i12 + 64 + this.lowerBound;
                if (snapshotIdSet.get(i20)) {
                    snapshotIdSet6 = snapshotIdSet6.set(i20);
                }
            }
            i12++;
            j18 = 0;
        }
        return snapshotIdSet6;
    }

    @NotNull
    public final SnapshotIdSet andNot(@NotNull SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSetClear;
        SnapshotIdSet snapshotIdSet2 = EMPTY;
        if (snapshotIdSet == snapshotIdSet2) {
            return this;
        }
        if (this == snapshotIdSet2) {
            return snapshotIdSet2;
        }
        int i10 = snapshotIdSet.lowerBound;
        int i11 = this.lowerBound;
        if (i10 == i11) {
            int[] iArr = snapshotIdSet.belowBound;
            int[] iArr2 = this.belowBound;
            if (iArr == iArr2) {
                return new SnapshotIdSet(this.upperSet & (~snapshotIdSet.upperSet), this.lowerSet & (~snapshotIdSet.lowerSet), i11, iArr2);
            }
        }
        int[] iArr3 = snapshotIdSet.belowBound;
        if (iArr3 != null) {
            snapshotIdSetClear = this;
            for (int i12 : iArr3) {
                snapshotIdSetClear = snapshotIdSetClear.clear(i12);
            }
        } else {
            snapshotIdSetClear = this;
        }
        if (snapshotIdSet.lowerSet != 0) {
            for (int i13 = 0; i13 < 64; i13++) {
                if ((snapshotIdSet.lowerSet & (1 << i13)) != 0) {
                    snapshotIdSetClear = snapshotIdSetClear.clear(snapshotIdSet.lowerBound + i13);
                }
            }
        }
        if (snapshotIdSet.upperSet != 0) {
            for (int i14 = 0; i14 < 64; i14++) {
                if ((snapshotIdSet.upperSet & (1 << i14)) != 0) {
                    snapshotIdSetClear = snapshotIdSetClear.clear(i14 + 64 + snapshotIdSet.lowerBound);
                }
            }
        }
        return snapshotIdSetClear;
    }

    @NotNull
    public final SnapshotIdSet clear(int i10) {
        int[] iArr;
        int iBinarySearch;
        int i11 = this.lowerBound;
        int i12 = i10 - i11;
        if (i12 >= 0 && i12 < 64) {
            long j10 = 1 << i12;
            long j11 = this.lowerSet;
            if ((j11 & j10) != 0) {
                return new SnapshotIdSet(this.upperSet, j11 & (~j10), i11, this.belowBound);
            }
        } else if (i12 >= 64 && i12 < 128) {
            long j12 = 1 << (i12 - 64);
            long j13 = this.upperSet;
            if ((j13 & j12) != 0) {
                return new SnapshotIdSet(j13 & (~j12), this.lowerSet, i11, this.belowBound);
            }
        } else if (i12 < 0 && (iArr = this.belowBound) != null && (iBinarySearch = SnapshotIdSetKt.binarySearch(iArr, i10)) >= 0) {
            int length = iArr.length;
            int i13 = length - 1;
            if (i13 == 0) {
                return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, null);
            }
            int[] iArr2 = new int[i13];
            if (iBinarySearch > 0) {
                n.copyInto(iArr, iArr2, 0, 0, iBinarySearch);
            }
            if (iBinarySearch < i13) {
                n.copyInto(iArr, iArr2, iBinarySearch, iBinarySearch + 1, length);
            }
            return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, iArr2);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [androidx.compose.runtime.snapshots.SnapshotIdSet] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [oc.p] */
    @NotNull
    public final SnapshotIdSet fastFold(@NotNull SnapshotIdSet snapshotIdSet, @NotNull p pVar) {
        int[] iArr = this.belowBound;
        int i10 = 0;
        if (iArr != null) {
            int length = iArr.length;
            int i11 = 0;
            snapshotIdSet = snapshotIdSet;
            while (i11 < length) {
                Object objInvoke = pVar.invoke(snapshotIdSet, Integer.valueOf(iArr[i11]));
                i11++;
                snapshotIdSet = objInvoke;
            }
        }
        if (this.lowerSet != 0) {
            int i12 = 0;
            snapshotIdSet = snapshotIdSet;
            while (i12 < 64) {
                if ((this.lowerSet & (1 << i12)) != 0) {
                    snapshotIdSet = pVar.invoke(snapshotIdSet, Integer.valueOf(this.lowerBound + i12));
                }
                i12++;
                snapshotIdSet = snapshotIdSet;
            }
        }
        snapshotIdSet = snapshotIdSet;
        if (this.upperSet != 0) {
            while (i10 < 64) {
                if ((this.upperSet & (1 << i10)) != 0) {
                    snapshotIdSet = pVar.invoke(snapshotIdSet, Integer.valueOf(i10 + 64 + this.lowerBound));
                }
                i10++;
                snapshotIdSet = snapshotIdSet;
            }
        }
        return (SnapshotIdSet) snapshotIdSet;
    }

    public final void fastForEach(@NotNull oc.l lVar) {
        int[] iArr = this.belowBound;
        if (iArr != null) {
            for (int i10 : iArr) {
                lVar.invoke(Integer.valueOf(i10));
            }
        }
        if (this.lowerSet != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if ((this.lowerSet & (1 << i11)) != 0) {
                    lVar.invoke(Integer.valueOf(this.lowerBound + i11));
                }
            }
        }
        if (this.upperSet != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if ((this.upperSet & (1 << i12)) != 0) {
                    lVar.invoke(Integer.valueOf(i12 + 64 + this.lowerBound));
                }
            }
        }
    }

    public final boolean get(int i10) {
        int[] iArr;
        int i11 = i10 - this.lowerBound;
        if (i11 >= 0 && i11 < 64) {
            return ((1 << i11) & this.lowerSet) != 0;
        }
        if (i11 >= 64 && i11 < 128) {
            return ((1 << (i11 - 64)) & this.upperSet) != 0;
        }
        if (i11 <= 0 && (iArr = this.belowBound) != null) {
            return SnapshotIdSetKt.binarySearch(iArr, i10) >= 0;
        }
        return false;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Integer> iterator() {
        return i.sequence(new AnonymousClass1(null)).iterator();
    }

    public final int lowest(int i10) {
        int[] iArr = this.belowBound;
        if (iArr != null) {
            return iArr[0];
        }
        long j10 = this.lowerSet;
        if (j10 != 0) {
            return this.lowerBound + Long.numberOfTrailingZeros(j10);
        }
        long j11 = this.upperSet;
        return j11 != 0 ? this.lowerBound + 64 + Long.numberOfTrailingZeros(j11) : i10;
    }

    @NotNull
    public final SnapshotIdSet or(@NotNull SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSet2;
        SnapshotIdSet snapshotIdSet3 = EMPTY;
        if (snapshotIdSet == snapshotIdSet3) {
            return this;
        }
        if (this == snapshotIdSet3) {
            return snapshotIdSet;
        }
        int i10 = snapshotIdSet.lowerBound;
        int i11 = this.lowerBound;
        if (i10 == i11) {
            int[] iArr = snapshotIdSet.belowBound;
            int[] iArr2 = this.belowBound;
            if (iArr == iArr2) {
                return new SnapshotIdSet(this.upperSet | snapshotIdSet.upperSet, this.lowerSet | snapshotIdSet.lowerSet, i11, iArr2);
            }
        }
        int i12 = 0;
        if (this.belowBound == null) {
            int[] iArr3 = this.belowBound;
            if (iArr3 != null) {
                for (int i13 : iArr3) {
                    snapshotIdSet = snapshotIdSet.set(i13);
                }
            }
            if (this.lowerSet != 0) {
                for (int i14 = 0; i14 < 64; i14++) {
                    if ((this.lowerSet & (1 << i14)) != 0) {
                        snapshotIdSet = snapshotIdSet.set(this.lowerBound + i14);
                    }
                }
            }
            if (this.upperSet != 0) {
                while (i12 < 64) {
                    if ((this.upperSet & (1 << i12)) != 0) {
                        snapshotIdSet = snapshotIdSet.set(i12 + 64 + this.lowerBound);
                    }
                    i12++;
                }
            }
            return snapshotIdSet;
        }
        int[] iArr4 = snapshotIdSet.belowBound;
        if (iArr4 != null) {
            snapshotIdSet2 = this;
            for (int i15 : iArr4) {
                snapshotIdSet2 = snapshotIdSet2.set(i15);
            }
        } else {
            snapshotIdSet2 = this;
        }
        if (snapshotIdSet.lowerSet != 0) {
            for (int i16 = 0; i16 < 64; i16++) {
                if ((snapshotIdSet.lowerSet & (1 << i16)) != 0) {
                    snapshotIdSet2 = snapshotIdSet2.set(snapshotIdSet.lowerBound + i16);
                }
            }
        }
        if (snapshotIdSet.upperSet != 0) {
            while (i12 < 64) {
                if ((snapshotIdSet.upperSet & (1 << i12)) != 0) {
                    snapshotIdSet2 = snapshotIdSet2.set(i12 + 64 + snapshotIdSet.lowerBound);
                }
                i12++;
            }
        }
        return snapshotIdSet2;
    }

    @NotNull
    public final SnapshotIdSet set(int i10) {
        int i11;
        int[] intArray;
        int i12 = this.lowerBound;
        int i13 = i10 - i12;
        long j10 = 0;
        if (i13 >= 0 && i13 < 64) {
            long j11 = 1 << i13;
            long j12 = this.lowerSet;
            if ((j12 & j11) == 0) {
                return new SnapshotIdSet(this.upperSet, j12 | j11, i12, this.belowBound);
            }
        } else if (i13 >= 64 && i13 < 128) {
            long j13 = 1 << (i13 - 64);
            long j14 = this.upperSet;
            if ((j14 & j13) == 0) {
                return new SnapshotIdSet(j14 | j13, this.lowerSet, i12, this.belowBound);
            }
        } else if (i13 < 128) {
            int[] iArr = this.belowBound;
            if (iArr == null) {
                return new SnapshotIdSet(this.upperSet, this.lowerSet, i12, new int[]{i10});
            }
            int iBinarySearch = SnapshotIdSetKt.binarySearch(iArr, i10);
            if (iBinarySearch < 0) {
                int i14 = -(iBinarySearch + 1);
                int length = iArr.length;
                int[] iArr2 = new int[length + 1];
                n.copyInto(iArr, iArr2, 0, 0, i14);
                n.copyInto(iArr, iArr2, i14 + 1, i14, length);
                iArr2[i14] = i10;
                return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, iArr2);
            }
        } else if (!get(i10)) {
            long j15 = this.upperSet;
            long j16 = this.lowerSet;
            int i15 = this.lowerBound;
            int i16 = ((i10 + 1) / 64) * 64;
            ArrayList arrayList = null;
            long j17 = j16;
            long j18 = j15;
            while (true) {
                if (i15 >= i16) {
                    i11 = i15;
                    break;
                }
                if (j17 != j10) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        int[] iArr3 = this.belowBound;
                        if (iArr3 != null) {
                            for (int i17 : iArr3) {
                                arrayList.add(Integer.valueOf(i17));
                            }
                        }
                    }
                    for (int i18 = 0; i18 < 64; i18++) {
                        if (((1 << i18) & j17) != 0) {
                            arrayList.add(Integer.valueOf(i18 + i15));
                        }
                    }
                    j10 = 0;
                }
                if (j18 == j10) {
                    i11 = i16;
                    j17 = j10;
                    break;
                }
                i15 += 64;
                j17 = j18;
                j18 = j10;
            }
            if (arrayList == null || (intArray = b0.toIntArray(arrayList)) == null) {
                intArray = this.belowBound;
            }
            return new SnapshotIdSet(j18, j17, i11, intArray).set(i10);
        }
        return this;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(this, 10));
        Iterator<Integer> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().intValue()));
        }
        sb2.append(ListUtilsKt.fastJoinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
        sb2.append(']');
        return sb2.toString();
    }
}
