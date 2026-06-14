package j$.time;

import androidx.media3.common.PlaybackException;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.facebook.internal.security.CertificateUtil;
import com.tapjoy.TapjoyCacheKt;
import com.vungle.ads.internal.signals.SignalManager;
import io.didomi.sdk.config.app.SyncConfiguration;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements j$.time.temporal.l, j$.time.temporal.m, Comparable, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f77164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f77165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f77166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final l[] f77167h = new l[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f77168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f77169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte f77170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f77171d;

    static {
        int i10 = 0;
        while (true) {
            l[] lVarArr = f77167h;
            if (i10 < lVarArr.length) {
                lVarArr[i10] = new l(i10, 0, 0, 0);
                i10++;
            } else {
                l lVar = lVarArr[0];
                f77166g = lVar;
                l lVar2 = lVarArr[12];
                f77164e = lVar;
                f77165f = new l(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public static l d0(int i10) {
        j$.time.temporal.a.HOUR_OF_DAY.d0(i10);
        return f77167h[i10];
    }

    public static l e0(int i10, int i11, int i12, int i13) {
        j$.time.temporal.a.HOUR_OF_DAY.d0(i10);
        j$.time.temporal.a.MINUTE_OF_HOUR.d0(i11);
        j$.time.temporal.a.SECOND_OF_MINUTE.d0(i12);
        j$.time.temporal.a.NANO_OF_SECOND.d0(i13);
        return C(i10, i11, i12, i13);
    }

    public static l g0(long j10) {
        j$.time.temporal.a.SECOND_OF_DAY.d0(j10);
        int i10 = (int) (j10 / 3600);
        long j11 = j10 - ((long) (i10 * 3600));
        int i11 = (int) (j11 / 60);
        return C(i10, i11, (int) (j11 - ((long) (i11 * 60))), 0);
    }

    public static l f0(long j10) {
        j$.time.temporal.a.NANO_OF_DAY.d0(j10);
        int i10 = (int) (j10 / 3600000000000L);
        long j11 = j10 - (((long) i10) * 3600000000000L);
        int i11 = (int) (j11 / 60000000000L);
        long j12 = j11 - (((long) i11) * 60000000000L);
        int i12 = (int) (j12 / 1000000000);
        return C(i10, i11, i12, (int) (j12 - (((long) i12) * 1000000000)));
    }

    public static l K(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        l lVar = (l) temporalAccessor.a(j$.time.temporal.r.c());
        if (lVar != null) {
            return lVar;
        }
        throw new c("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    private static l C(int i10, int i11, int i12, int i13) {
        if ((i11 | i12 | i13) == 0) {
            return f77167h[i10];
        }
        return new l(i10, i11, i12, i13);
    }

    private l(int i10, int i11, int i12, int i13) {
        this.f77168a = (byte) i10;
        this.f77169b = (byte) i11;
        this.f77170c = (byte) i12;
        this.f77171d = i13;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).e0();
        }
        return qVar != null && qVar.Z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return V(qVar);
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.NANO_OF_DAY) {
                return n0();
            }
            if (qVar == j$.time.temporal.a.MICRO_OF_DAY) {
                return n0() / 1000;
            }
            return V(qVar);
        }
        return qVar.r(this);
    }

    private int V(j$.time.temporal.q qVar) {
        int i10 = k.f77162a[((j$.time.temporal.a) qVar).ordinal()];
        byte b10 = this.f77169b;
        int i11 = this.f77171d;
        byte b11 = this.f77168a;
        switch (i10) {
            case 1:
                return i11;
            case 2:
                throw new j$.time.temporal.u("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return i11 / 1000;
            case 4:
                throw new j$.time.temporal.u("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return i11 / PlaybackException.CUSTOM_ERROR_CODE_BASE;
            case 6:
                return (int) (n0() / 1000000);
            case 7:
                return this.f77170c;
            case 8:
                return o0();
            case 9:
                return b10;
            case 10:
                return (b11 * 60) + b10;
            case 11:
                return b11 % 12;
            case 12:
                int i12 = b11 % 12;
                if (i12 % 12 == 0) {
                    return 12;
                }
                return i12;
            case 13:
                return b11;
            case 14:
                if (b11 == 0) {
                    return 24;
                }
                return b11;
            case 15:
                return b11 / 12;
            default:
                throw new j$.time.temporal.u(d.a("Unsupported field: ", qVar));
        }
    }

    public final int W() {
        return this.f77168a;
    }

    public final int c0() {
        return this.f77170c;
    }

    public final int Z() {
        return this.f77171d;
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(i iVar) {
        return (l) iVar.b(this);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public final l h(long j10, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (l) qVar.p(this, j10);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.d0(j10);
        int i10 = k.f77162a[aVar.ordinal()];
        byte b10 = this.f77169b;
        byte b11 = this.f77170c;
        int i11 = this.f77171d;
        byte b12 = this.f77168a;
        switch (i10) {
            case 1:
                return q0((int) j10);
            case 2:
                return f0(j10);
            case 3:
                return q0(((int) j10) * 1000);
            case 4:
                return f0(j10 * 1000);
            case 5:
                return q0(((int) j10) * PlaybackException.CUSTOM_ERROR_CODE_BASE);
            case 6:
                return f0(j10 * 1000000);
            case 7:
                int i12 = (int) j10;
                if (b11 == i12) {
                    return this;
                }
                j$.time.temporal.a.SECOND_OF_MINUTE.d0(i12);
                return C(b12, b10, i12, i11);
            case 8:
                return l0(j10 - ((long) o0()));
            case 9:
                int i13 = (int) j10;
                if (b10 == i13) {
                    return this;
                }
                j$.time.temporal.a.MINUTE_OF_HOUR.d0(i13);
                return C(b12, i13, b11, i11);
            case 10:
                return j0(j10 - ((long) ((b12 * 60) + b10)));
            case 11:
                return i0(j10 - ((long) (b12 % 12)));
            case 12:
                if (j10 == 12) {
                    j10 = 0;
                }
                return i0(j10 - ((long) (b12 % 12)));
            case 13:
                int i14 = (int) j10;
                if (b12 == i14) {
                    return this;
                }
                j$.time.temporal.a.HOUR_OF_DAY.d0(i14);
                return C(i14, b10, b11, i11);
            case 14:
                if (j10 == 24) {
                    j10 = 0;
                }
                int i15 = (int) j10;
                if (b12 == i15) {
                    return this;
                }
                j$.time.temporal.a.HOUR_OF_DAY.d0(i15);
                return C(i15, b10, b11, i11);
            case 15:
                return i0((j10 - ((long) (b12 / 12))) * 12);
            default:
                throw new j$.time.temporal.u(d.a("Unsupported field: ", qVar));
        }
    }

    public final l q0(int i10) {
        if (this.f77171d == i10) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.d0(i10);
        return C(this.f77168a, this.f77169b, this.f77170c, i10);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final l l(long j10, j$.time.temporal.t tVar) {
        if (tVar instanceof ChronoUnit) {
            switch (k.f77163b[((ChronoUnit) tVar).ordinal()]) {
                case 1:
                    return k0(j10);
                case 2:
                    return k0((j10 % 86400000000L) * 1000);
                case 3:
                    return k0((j10 % SignalManager.TWENTY_FOUR_HOURS_MILLIS) * 1000000);
                case 4:
                    return l0(j10);
                case 5:
                    return j0(j10);
                case 6:
                    return i0(j10);
                case 7:
                    return i0((j10 % 2) * 12);
                default:
                    throw new j$.time.temporal.u("Unsupported unit: " + tVar);
            }
        }
        return (l) tVar.p(this, j10);
    }

    public final l i0(long j10) {
        if (j10 == 0) {
            return this;
        }
        return C(((((int) (j10 % 24)) + this.f77168a) + 24) % 24, this.f77169b, this.f77170c, this.f77171d);
    }

    public final l j0(long j10) {
        if (j10 == 0) {
            return this;
        }
        int i10 = (this.f77168a * 60) + this.f77169b;
        int i11 = ((((int) (j10 % 1440)) + i10) + 1440) % 1440;
        return i10 == i11 ? this : C(i11 / 60, i11 % 60, this.f77170c, this.f77171d);
    }

    public final l l0(long j10) {
        if (j10 == 0) {
            return this;
        }
        int i10 = (this.f77169b * 60) + (this.f77168a * 3600) + this.f77170c;
        int i11 = ((((int) (j10 % TapjoyCacheKt.DEFAULT_TIME_TO_LIVE)) + i10) + SyncConfiguration.DEFAULT_FREQUENCY) % SyncConfiguration.DEFAULT_FREQUENCY;
        return i10 == i11 ? this : C(i11 / 3600, (i11 / 60) % 60, i11 % 60, this.f77171d);
    }

    public final l k0(long j10) {
        if (j10 == 0) {
            return this;
        }
        long jN0 = n0();
        long j11 = (((j10 % 86400000000000L) + jN0) + 86400000000000L) % 86400000000000L;
        return jN0 == j11 ? this : C((int) (j11 / 3600000000000L), (int) ((j11 / 60000000000L) % 60), (int) ((j11 / 1000000000) % 60), (int) (j11 % 1000000000));
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        return j10 == Long.MIN_VALUE ? l(Long.MAX_VALUE, tVar).l(1L, tVar) : l(-j10, tVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.a() || sVar == j$.time.temporal.r.g() || sVar == j$.time.temporal.r.f() || sVar == j$.time.temporal.r.d()) {
            return null;
        }
        if (sVar == j$.time.temporal.r.c()) {
            return this;
        }
        if (sVar == j$.time.temporal.r.b()) {
            return null;
        }
        if (sVar == j$.time.temporal.r.e()) {
            return ChronoUnit.NANOS;
        }
        return sVar.i(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.l b(j$.time.temporal.l lVar) {
        return lVar.h(n0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    public final int o0() {
        return (this.f77169b * 60) + (this.f77168a * 3600) + this.f77170c;
    }

    public final long n0() {
        return (((long) this.f77170c) * 1000000000) + (((long) this.f77169b) * 60000000000L) + (((long) this.f77168a) * 3600000000000L) + ((long) this.f77171d);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        int iCompare = Integer.compare(this.f77168a, lVar.f77168a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Integer.compare(this.f77169b, lVar.f77169b);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Integer.compare(this.f77170c, lVar.f77170c);
        return iCompare3 == 0 ? Integer.compare(this.f77171d, lVar.f77171d) : iCompare3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f77168a == lVar.f77168a && this.f77169b == lVar.f77169b && this.f77170c == lVar.f77170c && this.f77171d == lVar.f77171d;
    }

    public final int hashCode() {
        long jN0 = n0();
        return (int) (jN0 ^ (jN0 >>> 32));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(18);
        byte b10 = this.f77168a;
        sb2.append(b10 < 10 ? "0" : "");
        sb2.append((int) b10);
        String str = CertificateUtil.DELIMITER;
        byte b11 = this.f77169b;
        sb2.append(b11 < 10 ? ":0" : CertificateUtil.DELIMITER);
        sb2.append((int) b11);
        byte b12 = this.f77170c;
        int i10 = this.f77171d;
        if (b12 > 0 || i10 > 0) {
            if (b12 < 10) {
                str = ":0";
            }
            sb2.append(str);
            sb2.append((int) b12);
            if (i10 > 0) {
                sb2.append('.');
                if (i10 % PlaybackException.CUSTOM_ERROR_CODE_BASE == 0) {
                    sb2.append(Integer.toString((i10 / PlaybackException.CUSTOM_ERROR_CODE_BASE) + 1000).substring(1));
                } else if (i10 % 1000 == 0) {
                    sb2.append(Integer.toString((i10 / 1000) + PlaybackException.CUSTOM_ERROR_CODE_BASE).substring(1));
                } else {
                    sb2.append(Integer.toString(i10 + Http2Connection.DEGRADED_PONG_TIMEOUT_NS).substring(1));
                }
            }
        }
        return sb2.toString();
    }

    private Object writeReplace() {
        return new t((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void r0(DataOutput dataOutput) {
        byte b10 = this.f77170c;
        byte b11 = this.f77168a;
        byte b12 = this.f77169b;
        int i10 = this.f77171d;
        if (i10 != 0) {
            dataOutput.writeByte(b11);
            dataOutput.writeByte(b12);
            dataOutput.writeByte(b10);
            dataOutput.writeInt(i10);
            return;
        }
        if (b10 != 0) {
            dataOutput.writeByte(b11);
            dataOutput.writeByte(b12);
            dataOutput.writeByte(~b10);
        } else if (b12 == 0) {
            dataOutput.writeByte(~b11);
        } else {
            dataOutput.writeByte(b11);
            dataOutput.writeByte(~b12);
        }
    }

    static l m0(ObjectInput objectInput) throws IOException {
        int i10;
        int i11;
        int i12 = objectInput.readByte();
        int i13 = 0;
        if (i12 < 0) {
            i12 = ~i12;
            i10 = 0;
            i11 = 0;
        } else {
            byte b10 = objectInput.readByte();
            if (b10 < 0) {
                int i14 = ~b10;
                i11 = 0;
                i13 = i14;
                i10 = 0;
            } else {
                byte b11 = objectInput.readByte();
                if (b11 < 0) {
                    i10 = ~b11;
                } else {
                    i13 = objectInput.readInt();
                    i10 = b11;
                }
                i11 = i13;
                i13 = b10;
            }
        }
        return e0(i12, i13, i10, i11);
    }
}
