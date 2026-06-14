package io.bidmachine.media3.exoplayer.upstream.experimental;

import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.f;
import io.bidmachine.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes9.dex */
public class SlidingWeightedAverageBandwidthStatistic implements d8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f61073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f61074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f61075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f61076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f61077e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f61078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final double f61079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f61080c;

        public a(long j10, double d10, long j11) {
            this.f61078a = j10;
            this.f61079b = d10;
            this.f61080c = j11;
        }
    }

    public interface b {
        boolean shouldEvictSample(Deque<a> deque);
    }

    public SlidingWeightedAverageBandwidthStatistic() {
        this(getMaxCountEvictionFunction(10L));
    }

    static b c(final long j10, final f fVar) {
        return new b() { // from class: d8.b
            @Override // io.bidmachine.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic.b
            public final boolean shouldEvictSample(Deque deque) {
                return SlidingWeightedAverageBandwidthStatistic.d(j10, fVar, deque);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(long j10, f fVar, Deque deque) {
        return !deque.isEmpty() && ((a) Util.castNonNull((a) deque.peek())).f61080c + j10 < fVar.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean e(long j10, Deque deque) {
        return ((long) deque.size()) >= j10;
    }

    public static b getAgeBasedEvictionFunction(long j10) {
        return c(j10, f.f58065a);
    }

    public static b getMaxCountEvictionFunction(final long j10) {
        return new b() { // from class: d8.c
            @Override // io.bidmachine.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic.b
            public final boolean shouldEvictSample(Deque deque) {
                return SlidingWeightedAverageBandwidthStatistic.e(j10, deque);
            }
        };
    }

    @Override // d8.a
    public void addSample(long j10, long j11) {
        while (this.f61074b.shouldEvictSample(this.f61073a)) {
            a aVar = (a) this.f61073a.remove();
            double d10 = this.f61076d;
            double d11 = aVar.f61078a;
            double d12 = aVar.f61079b;
            this.f61076d = d10 - (d11 * d12);
            this.f61077e -= d12;
        }
        a aVar2 = new a((j10 * 8000000) / j11, Math.sqrt(j10), this.f61075c.elapsedRealtime());
        this.f61073a.add(aVar2);
        double d13 = this.f61076d;
        double d14 = aVar2.f61078a;
        double d15 = aVar2.f61079b;
        this.f61076d = d13 + (d14 * d15);
        this.f61077e += d15;
    }

    @Override // d8.a
    public long getBandwidthEstimate() {
        if (this.f61073a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        return (long) (this.f61076d / this.f61077e);
    }

    @Override // d8.a
    public void reset() {
        this.f61073a.clear();
        this.f61076d = 0.0d;
        this.f61077e = 0.0d;
    }

    public SlidingWeightedAverageBandwidthStatistic(b bVar) {
        this(bVar, f.f58065a);
    }

    SlidingWeightedAverageBandwidthStatistic(b bVar, f fVar) {
        this.f61073a = new ArrayDeque();
        this.f61074b = bVar;
        this.f61075c = fVar;
    }
}
