package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractConcatenatedTimeline extends s3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21017c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.s0 f21018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f21019f;

    public AbstractConcatenatedTimeline(boolean z10, com.google.android.exoplayer2.source.s0 s0Var) {
        this.f21019f = z10;
        this.f21018e = s0Var;
        this.f21017c = s0Var.getLength();
    }

    public static Object getChildPeriodUidFromConcatenatedUid(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object getChildTimelineUidFromConcatenatedUid(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object getConcatenatedUid(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    private int l(int i10, boolean z10) {
        if (z10) {
            return this.f21018e.getNextIndex(i10);
        }
        if (i10 < this.f21017c - 1) {
            return i10 + 1;
        }
        return -1;
    }

    private int m(int i10, boolean z10) {
        if (z10) {
            return this.f21018e.getPreviousIndex(i10);
        }
        if (i10 > 0) {
            return i10 - 1;
        }
        return -1;
    }

    protected abstract int f(Object obj);

    protected abstract int g(int i10);

    @Override // com.google.android.exoplayer2.s3
    public int getFirstWindowIndex(boolean z10) {
        if (this.f21017c == 0) {
            return -1;
        }
        if (this.f21019f) {
            z10 = false;
        }
        int firstIndex = z10 ? this.f21018e.getFirstIndex() : 0;
        while (n(firstIndex).isEmpty()) {
            firstIndex = l(firstIndex, z10);
            if (firstIndex == -1) {
                return -1;
            }
        }
        return k(firstIndex) + n(firstIndex).getFirstWindowIndex(z10);
    }

    @Override // com.google.android.exoplayer2.s3
    public final int getIndexOfPeriod(Object obj) {
        int indexOfPeriod;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object childTimelineUidFromConcatenatedUid = getChildTimelineUidFromConcatenatedUid(obj);
        Object childPeriodUidFromConcatenatedUid = getChildPeriodUidFromConcatenatedUid(obj);
        int iF = f(childTimelineUidFromConcatenatedUid);
        if (iF == -1 || (indexOfPeriod = n(iF).getIndexOfPeriod(childPeriodUidFromConcatenatedUid)) == -1) {
            return -1;
        }
        return j(iF) + indexOfPeriod;
    }

    @Override // com.google.android.exoplayer2.s3
    public int getLastWindowIndex(boolean z10) {
        int i10 = this.f21017c;
        if (i10 == 0) {
            return -1;
        }
        if (this.f21019f) {
            z10 = false;
        }
        int lastIndex = z10 ? this.f21018e.getLastIndex() : i10 - 1;
        while (n(lastIndex).isEmpty()) {
            lastIndex = m(lastIndex, z10);
            if (lastIndex == -1) {
                return -1;
            }
        }
        return k(lastIndex) + n(lastIndex).getLastWindowIndex(z10);
    }

    @Override // com.google.android.exoplayer2.s3
    public int getNextWindowIndex(int i10, int i11, boolean z10) {
        if (this.f21019f) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iH = h(i10);
        int iK = k(iH);
        int nextWindowIndex = n(iH).getNextWindowIndex(i10 - iK, i11 != 2 ? i11 : 0, z10);
        if (nextWindowIndex != -1) {
            return iK + nextWindowIndex;
        }
        int iL = l(iH, z10);
        while (iL != -1 && n(iL).isEmpty()) {
            iL = l(iL, z10);
        }
        if (iL != -1) {
            return k(iL) + n(iL).getFirstWindowIndex(z10);
        }
        if (i11 == 2) {
            return getFirstWindowIndex(z10);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.s3
    public final s3.b getPeriod(int i10, s3.b bVar, boolean z10) {
        int iG = g(i10);
        int iK = k(iG);
        n(iG).getPeriod(i10 - j(iG), bVar, z10);
        bVar.f23549c += iK;
        if (z10) {
            bVar.f23548b = getConcatenatedUid(i(iG), Assertions.checkNotNull(bVar.f23548b));
        }
        return bVar;
    }

    @Override // com.google.android.exoplayer2.s3
    public final s3.b getPeriodByUid(Object obj, s3.b bVar) {
        Object childTimelineUidFromConcatenatedUid = getChildTimelineUidFromConcatenatedUid(obj);
        Object childPeriodUidFromConcatenatedUid = getChildPeriodUidFromConcatenatedUid(obj);
        int iF = f(childTimelineUidFromConcatenatedUid);
        int iK = k(iF);
        n(iF).getPeriodByUid(childPeriodUidFromConcatenatedUid, bVar);
        bVar.f23549c += iK;
        bVar.f23548b = obj;
        return bVar;
    }

    @Override // com.google.android.exoplayer2.s3
    public int getPreviousWindowIndex(int i10, int i11, boolean z10) {
        if (this.f21019f) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iH = h(i10);
        int iK = k(iH);
        int previousWindowIndex = n(iH).getPreviousWindowIndex(i10 - iK, i11 != 2 ? i11 : 0, z10);
        if (previousWindowIndex != -1) {
            return iK + previousWindowIndex;
        }
        int iM = m(iH, z10);
        while (iM != -1 && n(iM).isEmpty()) {
            iM = m(iM, z10);
        }
        if (iM != -1) {
            return k(iM) + n(iM).getLastWindowIndex(z10);
        }
        if (i11 == 2) {
            return getLastWindowIndex(z10);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.s3
    public final Object getUidOfPeriod(int i10) {
        int iG = g(i10);
        return getConcatenatedUid(i(iG), n(iG).getUidOfPeriod(i10 - j(iG)));
    }

    @Override // com.google.android.exoplayer2.s3
    public final s3.d getWindow(int i10, s3.d dVar, long j10) {
        int iH = h(i10);
        int iK = k(iH);
        int iJ = j(iH);
        n(iH).getWindow(i10 - iK, dVar, j10);
        Object objI = i(iH);
        if (!s3.d.f23558s.equals(dVar.f23562a)) {
            objI = getConcatenatedUid(objI, dVar.f23562a);
        }
        dVar.f23562a = objI;
        dVar.f23576p += iJ;
        dVar.f23577q += iJ;
        return dVar;
    }

    protected abstract int h(int i10);

    protected abstract Object i(int i10);

    protected abstract int j(int i10);

    protected abstract int k(int i10);

    protected abstract s3 n(int i10);
}
