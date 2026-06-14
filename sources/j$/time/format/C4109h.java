package j$.time.format;

import androidx.work.WorkRequest;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.temporal.TemporalAccessor;
import java.util.Locale;

/* JADX INFO: renamed from: j$.time.format.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C4109h implements InterfaceC4107f {
    @Override // j$.time.format.InterfaceC4107f
    public final boolean p(z zVar, StringBuilder sb2) {
        Long lE = zVar.e(j$.time.temporal.a.INSTANT_SECONDS);
        TemporalAccessor temporalAccessorD = zVar.d();
        j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
        Long lValueOf = temporalAccessorD.d(aVar) ? Long.valueOf(zVar.d().e(aVar)) : null;
        int i10 = 0;
        if (lE == null) {
            return false;
        }
        long jLongValue = lE.longValue();
        int iC0 = aVar.c0(lValueOf != null ? lValueOf.longValue() : 0L);
        if (jLongValue >= -62167219200L) {
            long j10 = jLongValue - 253402300800L;
            long jFloorDiv = Math.floorDiv(j10, 315569520000L) + 1;
            LocalDateTime localDateTimeG0 = LocalDateTime.g0(Math.floorMod(j10, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
            if (jFloorDiv > 0) {
                sb2.append('+');
                sb2.append(jFloorDiv);
            }
            sb2.append(localDateTimeG0);
            if (localDateTimeG0.V() == 0) {
                sb2.append(":00");
            }
        } else {
            long j11 = jLongValue + 62167219200L;
            long j12 = j11 / 315569520000L;
            long j13 = j11 % 315569520000L;
            LocalDateTime localDateTimeG02 = LocalDateTime.g0(j13 - 62167219200L, 0, ZoneOffset.UTC);
            int length = sb2.length();
            sb2.append(localDateTimeG02);
            if (localDateTimeG02.V() == 0) {
                sb2.append(":00");
            }
            if (j12 < 0) {
                if (localDateTimeG02.W() == -10000) {
                    sb2.replace(length, length + 2, Long.toString(j12 - 1));
                } else if (j13 == 0) {
                    sb2.insert(length, j12);
                } else {
                    sb2.insert(length + 1, Math.abs(j12));
                }
            }
        }
        if (iC0 > 0) {
            sb2.append('.');
            int i11 = 100000000;
            while (true) {
                if (iC0 <= 0 && i10 % 3 == 0 && i10 >= -2) {
                    break;
                }
                int i12 = iC0 / i11;
                sb2.append((char) (i12 + 48));
                iC0 -= i12 * i11;
                i11 /= 10;
                i10++;
            }
        }
        sb2.append('Z');
        return true;
    }

    @Override // j$.time.format.InterfaceC4107f
    public final int r(w wVar, CharSequence charSequence, int i10) {
        int i11;
        int i12;
        v vVar = new v();
        vVar.a(DateTimeFormatter.ISO_LOCAL_DATE);
        vVar.e('T');
        j$.time.temporal.a aVar = j$.time.temporal.a.HOUR_OF_DAY;
        vVar.o(aVar, 2);
        vVar.e(':');
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MINUTE_OF_HOUR;
        vVar.o(aVar2, 2);
        vVar.e(':');
        j$.time.temporal.a aVar3 = j$.time.temporal.a.SECOND_OF_MINUTE;
        vVar.o(aVar3, 2);
        j$.time.temporal.a aVar4 = j$.time.temporal.a.NANO_OF_SECOND;
        int i13 = 0;
        vVar.b(aVar4, 0, 9, true);
        vVar.e('Z');
        C4106e c4106eG = vVar.y(Locale.getDefault()).g();
        w wVarD = wVar.d();
        int iR = c4106eG.r(wVarD, charSequence, i10);
        if (iR < 0) {
            return iR;
        }
        long jLongValue = wVarD.j(j$.time.temporal.a.YEAR).longValue();
        int iIntValue = wVarD.j(j$.time.temporal.a.MONTH_OF_YEAR).intValue();
        int iIntValue2 = wVarD.j(j$.time.temporal.a.DAY_OF_MONTH).intValue();
        int iIntValue3 = wVarD.j(aVar).intValue();
        int iIntValue4 = wVarD.j(aVar2).intValue();
        Long lJ = wVarD.j(aVar3);
        Long lJ2 = wVarD.j(aVar4);
        int iIntValue5 = lJ != null ? lJ.intValue() : 0;
        int iIntValue6 = lJ2 != null ? lJ2.intValue() : 0;
        if (iIntValue3 == 24 && iIntValue4 == 0 && iIntValue5 == 0 && iIntValue6 == 0) {
            i11 = 0;
            i12 = iIntValue5;
            i13 = 1;
        } else if (iIntValue3 == 23 && iIntValue4 == 59 && iIntValue5 == 60) {
            wVar.p();
            i11 = iIntValue3;
            i12 = 59;
        } else {
            i11 = iIntValue3;
            i12 = iIntValue5;
        }
        try {
            return wVar.o(aVar4, iIntValue6, i10, wVar.o(j$.time.temporal.a.INSTANT_SECONDS, Math.multiplyExact(jLongValue / WorkRequest.MIN_BACKOFF_MILLIS, 315569520000L) + LocalDateTime.e0(((int) jLongValue) % 10000, iIntValue, iIntValue2, i11, iIntValue4, i12).i0(i13).b0(ZoneOffset.UTC), i10, iR));
        } catch (RuntimeException unused) {
            return ~i10;
        }
    }

    public final String toString() {
        return "Instant()";
    }
}
