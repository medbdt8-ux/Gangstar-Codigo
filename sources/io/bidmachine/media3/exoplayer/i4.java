package io.bidmachine.media3.exoplayer;

import io.bidmachine.media3.common.AdPlaybackState;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Util;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class i4 extends AbstractConcatenatedTimeline {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f59871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f59872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f59873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f59874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Timeline[] f59875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object[] f59876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HashMap f59877n;

    class a extends io.bidmachine.media3.exoplayer.source.u {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Timeline.Window f59878f;

        a(Timeline timeline) {
            super(timeline);
            this.f59878f = new Timeline.Window();
        }

        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
            Timeline.Period period2 = super.getPeriod(i10, period, z10);
            if (super.getWindow(period2.f57650c, this.f59878f).isLive()) {
                period2.set(period.f57648a, period.f57649b, period.f57650c, period.f57651d, period.f57652e, AdPlaybackState.f57168g, true);
            } else {
                period2.f57653f = true;
            }
            return period2;
        }
    }

    public i4(Collection<? extends r3> collection, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        this(m(collection), n(collection), y0Var);
    }

    private static Timeline[] m(Collection collection) {
        Timeline[] timelineArr = new Timeline[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            timelineArr[i10] = ((r3) it.next()).getTimeline();
            i10++;
        }
        return timelineArr;
    }

    private static Object[] n(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            objArr[i10] = ((r3) it.next()).getUid();
            i10++;
        }
        return objArr;
    }

    @Override // io.bidmachine.media3.exoplayer.AbstractConcatenatedTimeline
    protected int c(Object obj) {
        Integer num = (Integer) this.f59877n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public i4 copyWithPlaceholderTimeline(io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        Timeline[] timelineArr = new Timeline[this.f59875l.length];
        int i10 = 0;
        while (true) {
            Timeline[] timelineArr2 = this.f59875l;
            if (i10 >= timelineArr2.length) {
                return new i4(timelineArr, this.f59876m, y0Var);
            }
            timelineArr[i10] = new a(timelineArr2[i10]);
            i10++;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.AbstractConcatenatedTimeline
    protected int d(int i10) {
        return Util.binarySearchFloor(this.f59873j, i10 + 1, false, false);
    }

    @Override // io.bidmachine.media3.exoplayer.AbstractConcatenatedTimeline
    protected int e(int i10) {
        return Util.binarySearchFloor(this.f59874k, i10 + 1, false, false);
    }

    @Override // io.bidmachine.media3.exoplayer.AbstractConcatenatedTimeline
    protected Object f(int i10) {
        return this.f59876m[i10];
    }

    @Override // io.bidmachine.media3.exoplayer.AbstractConcatenatedTimeline
    protected int g(int i10) {
        return this.f59873j[i10];
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getPeriodCount() {
        return this.f59872i;
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getWindowCount() {
        return this.f59871h;
    }

    @Override // io.bidmachine.media3.exoplayer.AbstractConcatenatedTimeline
    protected int h(int i10) {
        return this.f59874k[i10];
    }

    @Override // io.bidmachine.media3.exoplayer.AbstractConcatenatedTimeline
    protected Timeline k(int i10) {
        return this.f59875l[i10];
    }

    List l() {
        return Arrays.asList(this.f59875l);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private i4(Timeline[] timelineArr, Object[] objArr, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        super(false, y0Var);
        int i10 = 0;
        int length = timelineArr.length;
        this.f59875l = timelineArr;
        this.f59873j = new int[length];
        this.f59874k = new int[length];
        this.f59876m = objArr;
        this.f59877n = new HashMap();
        int length2 = timelineArr.length;
        int windowCount = 0;
        int periodCount = 0;
        int i11 = 0;
        while (i10 < length2) {
            Timeline timeline = timelineArr[i10];
            this.f59875l[i11] = timeline;
            this.f59874k[i11] = windowCount;
            this.f59873j[i11] = periodCount;
            windowCount += timeline.getWindowCount();
            periodCount += this.f59875l[i11].getPeriodCount();
            this.f59877n.put(objArr[i11], Integer.valueOf(i11));
            i10++;
            i11++;
        }
        this.f59871h = windowCount;
        this.f59872i = periodCount;
    }
}
