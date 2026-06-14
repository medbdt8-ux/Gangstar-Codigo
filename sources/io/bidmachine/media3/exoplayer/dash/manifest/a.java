package io.bidmachine.media3.exoplayer.dash.manifest;

import androidx.annotation.Nullable;
import com.google.common.math.BigIntegerMath;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Util;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import s7.h;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final h f59166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f59167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f59168c;

    /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.dash.manifest.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0839a extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f59169d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f59170e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List f59171f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f59172g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f59173h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final long f59174i;

        public AbstractC0839a(@Nullable h hVar, long j10, long j11, long j12, long j13, @Nullable List<d> list, long j14, long j15, long j16) {
            super(hVar, j10, j11);
            this.f59169d = j12;
            this.f59170e = j13;
            this.f59171f = list;
            this.f59174i = j14;
            this.f59172g = j15;
            this.f59173h = j16;
        }

        public long getAvailableSegmentCount(long j10, long j11) {
            long segmentCount = getSegmentCount(j10);
            return segmentCount != -1 ? segmentCount : (int) (getSegmentNum((j11 - this.f59173h) + this.f59174i, j10) - getFirstAvailableSegmentNum(j10, j11));
        }

        public long getFirstAvailableSegmentNum(long j10, long j11) {
            if (getSegmentCount(j10) == -1) {
                long j12 = this.f59172g;
                if (j12 != -9223372036854775807L) {
                    return Math.max(getFirstSegmentNum(), getSegmentNum((j11 - this.f59173h) - j12, j10));
                }
            }
            return getFirstSegmentNum();
        }

        public long getFirstSegmentNum() {
            return this.f59169d;
        }

        public long getNextSegmentAvailableTimeUs(long j10, long j11) {
            if (this.f59171f != null) {
                return -9223372036854775807L;
            }
            long firstAvailableSegmentNum = getFirstAvailableSegmentNum(j10, j11) + getAvailableSegmentCount(j10, j11);
            return (getSegmentTimeUs(firstAvailableSegmentNum) + getSegmentDurationUs(firstAvailableSegmentNum, j10)) - this.f59174i;
        }

        public abstract long getSegmentCount(long j10);

        public final long getSegmentDurationUs(long j10, long j11) {
            List list = this.f59171f;
            if (list != null) {
                return (((d) list.get((int) (j10 - this.f59169d))).f59180b * 1000000) / this.f59167b;
            }
            long segmentCount = getSegmentCount(j11);
            return (segmentCount == -1 || j10 != (getFirstSegmentNum() + segmentCount) - 1) ? (this.f59170e * 1000000) / this.f59167b : j11 - getSegmentTimeUs(j10);
        }

        public long getSegmentNum(long j10, long j11) {
            long firstSegmentNum = getFirstSegmentNum();
            long segmentCount = getSegmentCount(j11);
            if (segmentCount == 0) {
                return firstSegmentNum;
            }
            if (this.f59171f == null) {
                long j12 = this.f59169d + (j10 / ((this.f59170e * 1000000) / this.f59167b));
                return j12 < firstSegmentNum ? firstSegmentNum : segmentCount == -1 ? j12 : Math.min(j12, (firstSegmentNum + segmentCount) - 1);
            }
            long j13 = (segmentCount + firstSegmentNum) - 1;
            long j14 = firstSegmentNum;
            while (j14 <= j13) {
                long j15 = ((j13 - j14) / 2) + j14;
                long segmentTimeUs = getSegmentTimeUs(j15);
                if (segmentTimeUs < j10) {
                    j14 = j15 + 1;
                } else {
                    if (segmentTimeUs <= j10) {
                        return j15;
                    }
                    j13 = j15 - 1;
                }
            }
            return j14 == firstSegmentNum ? j14 : j13;
        }

        public final long getSegmentTimeUs(long j10) {
            List list = this.f59171f;
            return Util.scaleLargeTimestamp(list != null ? ((d) list.get((int) (j10 - this.f59169d))).f59179a - this.f59168c : (j10 - this.f59169d) * this.f59170e, 1000000L, this.f59167b);
        }

        public abstract h getSegmentUrl(Representation representation, long j10);

        public boolean isExplicit() {
            return this.f59171f != null;
        }
    }

    public static final class b extends AbstractC0839a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final List f59175j;

        public b(h hVar, long j10, long j11, long j12, long j13, @Nullable List<d> list, long j14, @Nullable List<h> list2, long j15, long j16) {
            super(hVar, j10, j11, j12, j13, list, j14, j15, j16);
            this.f59175j = list2;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.a.AbstractC0839a
        public long getSegmentCount(long j10) {
            return this.f59175j.size();
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.a.AbstractC0839a
        public h getSegmentUrl(Representation representation, long j10) {
            return (h) this.f59175j.get((int) (j10 - this.f59169d));
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.a.AbstractC0839a
        public boolean isExplicit() {
            return true;
        }
    }

    public static final class c extends AbstractC0839a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final UrlTemplate f59176j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final UrlTemplate f59177k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final long f59178l;

        public c(h hVar, long j10, long j11, long j12, long j13, long j14, @Nullable List<d> list, long j15, @Nullable UrlTemplate urlTemplate, @Nullable UrlTemplate urlTemplate2, long j16, long j17) {
            super(hVar, j10, j11, j12, j14, list, j15, j16, j17);
            this.f59176j = urlTemplate;
            this.f59177k = urlTemplate2;
            this.f59178l = j13;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.a
        @Nullable
        public h getInitialization(Representation representation) {
            UrlTemplate urlTemplate = this.f59176j;
            if (urlTemplate == null) {
                return super.getInitialization(representation);
            }
            Format format = representation.f59150b;
            return new h(urlTemplate.buildUri(format.f57295a, 0L, format.f57304j, 0L), 0L, -1L);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.a.AbstractC0839a
        public long getSegmentCount(long j10) {
            if (this.f59171f != null) {
                return r0.size();
            }
            long j11 = this.f59178l;
            if (j11 != -1) {
                return (j11 - this.f59169d) + 1;
            }
            if (j10 != -9223372036854775807L) {
                return BigIntegerMath.divide(BigInteger.valueOf(j10).multiply(BigInteger.valueOf(this.f59167b)), BigInteger.valueOf(this.f59170e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.a.AbstractC0839a
        public h getSegmentUrl(Representation representation, long j10) {
            List list = this.f59171f;
            long j11 = list != null ? ((d) list.get((int) (j10 - this.f59169d))).f59179a : (j10 - this.f59169d) * this.f59170e;
            UrlTemplate urlTemplate = this.f59177k;
            Format format = representation.f59150b;
            return new h(urlTemplate.buildUri(format.f57295a, j10, format.f57304j, j11), 0L, -1L);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f59179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f59180b;

        public d(long j10, long j11) {
            this.f59179a = j10;
            this.f59180b = j11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f59179a == dVar.f59179a && this.f59180b == dVar.f59180b;
        }

        public int hashCode() {
            return (((int) this.f59179a) * 31) + ((int) this.f59180b);
        }
    }

    public a(@Nullable h hVar, long j10, long j11) {
        this.f59166a = hVar;
        this.f59167b = j10;
        this.f59168c = j11;
    }

    @Nullable
    public h getInitialization(Representation representation) {
        return this.f59166a;
    }

    public long getPresentationTimeOffsetUs() {
        return Util.scaleLargeTimestamp(this.f59168c, 1000000L, this.f59167b);
    }

    public static class e extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f59181d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f59182e;

        public e(@Nullable h hVar, long j10, long j11, long j12, long j13) {
            super(hVar, j10, j11);
            this.f59181d = j12;
            this.f59182e = j13;
        }

        @Nullable
        public h getIndex() {
            long j10 = this.f59182e;
            if (j10 <= 0) {
                return null;
            }
            return new h(null, this.f59181d, j10);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }
}
