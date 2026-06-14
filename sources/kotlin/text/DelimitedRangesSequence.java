package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class DelimitedRangesSequence implements kotlin.sequences.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f78196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f78197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f78198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final oc.p f78199d;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f78200a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f78202c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IntRange f78203e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f78204f;

        a() {
            int iCoerceIn = kotlin.ranges.m.coerceIn(DelimitedRangesSequence.this.f78197b, 0, DelimitedRangesSequence.this.f78196a.length());
            this.f78201b = iCoerceIn;
            this.f78202c = iCoerceIn;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.f78202c
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.f78200a = r1
                r0 = 0
                r6.f78203e = r0
                goto L9e
            Lc:
                kotlin.text.DelimitedRangesSequence r0 = kotlin.text.DelimitedRangesSequence.this
                int r0 = kotlin.text.DelimitedRangesSequence.access$getLimit$p(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.f78204f
                int r0 = r0 + r3
                r6.f78204f = r0
                kotlin.text.DelimitedRangesSequence r4 = kotlin.text.DelimitedRangesSequence.this
                int r4 = kotlin.text.DelimitedRangesSequence.access$getLimit$p(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.f78202c
                kotlin.text.DelimitedRangesSequence r4 = kotlin.text.DelimitedRangesSequence.this
                java.lang.CharSequence r4 = kotlin.text.DelimitedRangesSequence.access$getInput$p(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r6.f78201b
                kotlin.text.DelimitedRangesSequence r4 = kotlin.text.DelimitedRangesSequence.this
                java.lang.CharSequence r4 = kotlin.text.DelimitedRangesSequence.access$getInput$p(r4)
                int r4 = kotlin.text.j.getLastIndex(r4)
                r0.<init>(r1, r4)
                r6.f78203e = r0
                r6.f78202c = r2
                goto L9c
            L47:
                kotlin.text.DelimitedRangesSequence r0 = kotlin.text.DelimitedRangesSequence.this
                oc.p r0 = kotlin.text.DelimitedRangesSequence.access$getGetNextMatch$p(r0)
                kotlin.text.DelimitedRangesSequence r4 = kotlin.text.DelimitedRangesSequence.this
                java.lang.CharSequence r4 = kotlin.text.DelimitedRangesSequence.access$getInput$p(r4)
                int r5 = r6.f78202c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L77
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r6.f78201b
                kotlin.text.DelimitedRangesSequence r4 = kotlin.text.DelimitedRangesSequence.this
                java.lang.CharSequence r4 = kotlin.text.DelimitedRangesSequence.access$getInput$p(r4)
                int r4 = kotlin.text.j.getLastIndex(r4)
                r0.<init>(r1, r4)
                r6.f78203e = r0
                r6.f78202c = r2
                goto L9c
            L77:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f78201b
                kotlin.ranges.IntRange r4 = kotlin.ranges.m.until(r4, r2)
                r6.f78203e = r4
                int r2 = r2 + r0
                r6.f78201b = r2
                if (r0 != 0) goto L99
                r1 = r3
            L99:
                int r2 = r2 + r1
                r6.f78202c = r2
            L9c:
                r6.f78200a = r3
            L9e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.DelimitedRangesSequence.a.a():void");
        }

        public final int getCounter() {
            return this.f78204f;
        }

        public final int getCurrentStartIndex() {
            return this.f78201b;
        }

        public final IntRange getNextItem() {
            return this.f78203e;
        }

        public final int getNextSearchIndex() {
            return this.f78202c;
        }

        public final int getNextState() {
            return this.f78200a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f78200a == -1) {
                a();
            }
            return this.f78200a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setCounter(int i10) {
            this.f78204f = i10;
        }

        public final void setCurrentStartIndex(int i10) {
            this.f78201b = i10;
        }

        public final void setNextItem(IntRange intRange) {
            this.f78203e = intRange;
        }

        public final void setNextSearchIndex(int i10) {
            this.f78202c = i10;
        }

        public final void setNextState(int i10) {
            this.f78200a = i10;
        }

        @Override // java.util.Iterator
        public IntRange next() {
            if (this.f78200a == -1) {
                a();
            }
            if (this.f78200a == 0) {
                throw new NoSuchElementException();
            }
            IntRange intRange = this.f78203e;
            Intrinsics.checkNotNull(intRange, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f78203e = null;
            this.f78200a = -1;
            return intRange;
        }
    }

    public DelimitedRangesSequence(@NotNull CharSequence input, int i10, int i11, @NotNull oc.p getNextMatch) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(getNextMatch, "getNextMatch");
        this.f78196a = input;
        this.f78197b = i10;
        this.f78198c = i11;
        this.f78199d = getNextMatch;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<IntRange> iterator() {
        return new a();
    }
}
