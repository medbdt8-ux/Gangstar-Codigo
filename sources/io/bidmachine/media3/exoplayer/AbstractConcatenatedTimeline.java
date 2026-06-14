package io.bidmachine.media3.exoplayer;

import android.util.Pair;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractConcatenatedTimeline extends Timeline {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f58460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.source.y0 f58461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f58462g;

    public AbstractConcatenatedTimeline(boolean z10, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        this.f58462g = z10;
        this.f58461f = y0Var;
        this.f58460e = y0Var.getLength();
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

    private int i(int i10, boolean z10) {
        if (z10) {
            return this.f58461f.getNextIndex(i10);
        }
        if (i10 < this.f58460e - 1) {
            return i10 + 1;
        }
        return -1;
    }

    private int j(int i10, boolean z10) {
        if (z10) {
            return this.f58461f.getPreviousIndex(i10);
        }
        if (i10 > 0) {
            return i10 - 1;
        }
        return -1;
    }

    protected abstract int c(Object obj);

    protected abstract int d(int i10);

    protected abstract int e(int i10);

    protected abstract Object f(int i10);

    protected abstract int g(int i10);

    @Override // io.bidmachine.media3.common.Timeline
    public int getFirstWindowIndex(boolean z10) {
        if (this.f58460e == 0) {
            return -1;
        }
        if (this.f58462g) {
            z10 = false;
        }
        int firstIndex = z10 ? this.f58461f.getFirstIndex() : 0;
        while (k(firstIndex).isEmpty()) {
            firstIndex = i(firstIndex, z10);
            if (firstIndex == -1) {
                return -1;
            }
        }
        return h(firstIndex) + k(firstIndex).getFirstWindowIndex(z10);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public final int getIndexOfPeriod(Object obj) {
        int indexOfPeriod;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object childTimelineUidFromConcatenatedUid = getChildTimelineUidFromConcatenatedUid(obj);
        Object childPeriodUidFromConcatenatedUid = getChildPeriodUidFromConcatenatedUid(obj);
        int iC = c(childTimelineUidFromConcatenatedUid);
        if (iC == -1 || (indexOfPeriod = k(iC).getIndexOfPeriod(childPeriodUidFromConcatenatedUid)) == -1) {
            return -1;
        }
        return g(iC) + indexOfPeriod;
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getLastWindowIndex(boolean z10) {
        int i10 = this.f58460e;
        if (i10 == 0) {
            return -1;
        }
        if (this.f58462g) {
            z10 = false;
        }
        int lastIndex = z10 ? this.f58461f.getLastIndex() : i10 - 1;
        while (k(lastIndex).isEmpty()) {
            lastIndex = j(lastIndex, z10);
            if (lastIndex == -1) {
                return -1;
            }
        }
        return h(lastIndex) + k(lastIndex).getLastWindowIndex(z10);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getNextWindowIndex(int i10, int i11, boolean z10) {
        if (this.f58462g) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iE = e(i10);
        int iH = h(iE);
        int nextWindowIndex = k(iE).getNextWindowIndex(i10 - iH, i11 != 2 ? i11 : 0, z10);
        if (nextWindowIndex != -1) {
            return iH + nextWindowIndex;
        }
        int i12 = i(iE, z10);
        while (i12 != -1 && k(i12).isEmpty()) {
            i12 = i(i12, z10);
        }
        if (i12 != -1) {
            return h(i12) + k(i12).getFirstWindowIndex(z10);
        }
        if (i11 == 2) {
            return getFirstWindowIndex(z10);
        }
        return -1;
    }

    @Override // io.bidmachine.media3.common.Timeline
    public final Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
        int iD = d(i10);
        int iH = h(iD);
        k(iD).getPeriod(i10 - g(iD), period, z10);
        period.f57650c += iH;
        if (z10) {
            period.f57649b = getConcatenatedUid(f(iD), Assertions.checkNotNull(period.f57649b));
        }
        return period;
    }

    @Override // io.bidmachine.media3.common.Timeline
    public final Timeline.Period getPeriodByUid(Object obj, Timeline.Period period) {
        Object childTimelineUidFromConcatenatedUid = getChildTimelineUidFromConcatenatedUid(obj);
        Object childPeriodUidFromConcatenatedUid = getChildPeriodUidFromConcatenatedUid(obj);
        int iC = c(childTimelineUidFromConcatenatedUid);
        int iH = h(iC);
        k(iC).getPeriodByUid(childPeriodUidFromConcatenatedUid, period);
        period.f57650c += iH;
        period.f57649b = obj;
        return period;
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getPreviousWindowIndex(int i10, int i11, boolean z10) {
        if (this.f58462g) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iE = e(i10);
        int iH = h(iE);
        int previousWindowIndex = k(iE).getPreviousWindowIndex(i10 - iH, i11 != 2 ? i11 : 0, z10);
        if (previousWindowIndex != -1) {
            return iH + previousWindowIndex;
        }
        int iJ = j(iE, z10);
        while (iJ != -1 && k(iJ).isEmpty()) {
            iJ = j(iJ, z10);
        }
        if (iJ != -1) {
            return h(iJ) + k(iJ).getLastWindowIndex(z10);
        }
        if (i11 == 2) {
            return getLastWindowIndex(z10);
        }
        return -1;
    }

    @Override // io.bidmachine.media3.common.Timeline
    public final Object getUidOfPeriod(int i10) {
        int iD = d(i10);
        return getConcatenatedUid(f(iD), k(iD).getUidOfPeriod(i10 - g(iD)));
    }

    @Override // io.bidmachine.media3.common.Timeline
    public final Timeline.Window getWindow(int i10, Timeline.Window window, long j10) {
        int iE = e(i10);
        int iH = h(iE);
        int iG = g(iE);
        k(iE).getWindow(i10 - iH, window, j10);
        Object objF = f(iE);
        if (!Timeline.Window.f57655q.equals(window.f57665a)) {
            objF = getConcatenatedUid(objF, window.f57665a);
        }
        window.f57665a = objF;
        window.f57678n += iG;
        window.f57679o += iG;
        return window;
    }

    protected abstract int h(int i10);

    protected abstract Timeline k(int i10);
}
