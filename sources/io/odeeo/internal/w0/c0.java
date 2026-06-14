package io.odeeo.internal.w0;

import java.io.Serializable;
import java.lang.Comparable;
import java.math.BigInteger;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c0<C extends Comparable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f75586a;

    public static final class b extends c0<BigInteger> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f75587b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final BigInteger f75588c = BigInteger.valueOf(Long.MIN_VALUE);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final BigInteger f75589d = BigInteger.valueOf(Long.MAX_VALUE);
        private static final long serialVersionUID = 0;

        public b() {
            super(true);
        }

        private Object readResolve() {
            return f75587b;
        }

        public String toString() {
            return "DiscreteDomain.bigIntegers()";
        }

        @Override // io.odeeo.internal.w0.c0
        public long distance(BigInteger bigInteger, BigInteger bigInteger2) {
            return bigInteger2.subtract(bigInteger).max(f75588c).min(f75589d).longValue();
        }

        @Override // io.odeeo.internal.w0.c0
        public BigInteger next(BigInteger bigInteger) {
            return bigInteger.add(BigInteger.ONE);
        }

        @Override // io.odeeo.internal.w0.c0
        public BigInteger previous(BigInteger bigInteger) {
            return bigInteger.subtract(BigInteger.ONE);
        }
    }

    public static final class c extends c0<Integer> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f75590b = new c();
        private static final long serialVersionUID = 0;

        public c() {
            super(true);
        }

        private Object readResolve() {
            return f75590b;
        }

        public String toString() {
            return "DiscreteDomain.integers()";
        }

        @Override // io.odeeo.internal.w0.c0
        public long distance(Integer num, Integer num2) {
            return ((long) num2.intValue()) - ((long) num.intValue());
        }

        @Override // io.odeeo.internal.w0.c0
        public Integer maxValue() {
            return Integer.MAX_VALUE;
        }

        @Override // io.odeeo.internal.w0.c0
        public Integer minValue() {
            return Integer.MIN_VALUE;
        }

        @Override // io.odeeo.internal.w0.c0
        public Integer next(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == Integer.MAX_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue + 1);
        }

        @Override // io.odeeo.internal.w0.c0
        public Integer previous(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == Integer.MIN_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue - 1);
        }
    }

    public static final class d extends c0<Long> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f75591b = new d();
        private static final long serialVersionUID = 0;

        public d() {
            super(true);
        }

        private Object readResolve() {
            return f75591b;
        }

        public String toString() {
            return "DiscreteDomain.longs()";
        }

        @Override // io.odeeo.internal.w0.c0
        public long distance(Long l10, Long l11) {
            long jLongValue = l11.longValue() - l10.longValue();
            if (l11.longValue() > l10.longValue() && jLongValue < 0) {
                return Long.MAX_VALUE;
            }
            if (l11.longValue() >= l10.longValue() || jLongValue <= 0) {
                return jLongValue;
            }
            return Long.MIN_VALUE;
        }

        @Override // io.odeeo.internal.w0.c0
        public Long maxValue() {
            return Long.MAX_VALUE;
        }

        @Override // io.odeeo.internal.w0.c0
        public Long minValue() {
            return Long.MIN_VALUE;
        }

        @Override // io.odeeo.internal.w0.c0
        public Long next(Long l10) {
            long jLongValue = l10.longValue();
            if (jLongValue == Long.MAX_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue + 1);
        }

        @Override // io.odeeo.internal.w0.c0
        public Long previous(Long l10) {
            long jLongValue = l10.longValue();
            if (jLongValue == Long.MIN_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue - 1);
        }
    }

    public static c0<BigInteger> bigIntegers() {
        return b.f75587b;
    }

    public static c0<Integer> integers() {
        return c.f75590b;
    }

    public static c0<Long> longs() {
        return d.f75591b;
    }

    public abstract long distance(C c10, C c11);

    public C maxValue() {
        throw new NoSuchElementException();
    }

    public C minValue() {
        throw new NoSuchElementException();
    }

    public abstract C next(C c10);

    public abstract C previous(C c10);

    public c0() {
        this(false);
    }

    public c0(boolean z10) {
        this.f75586a = z10;
    }
}
