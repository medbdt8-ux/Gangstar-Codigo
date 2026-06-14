package j$.time.zone;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.ironsource.C3411b4;
import io.didomi.sdk.config.app.SyncConfiguration;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long[] f77266i = new long[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final e[] f77267j = new e[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final LocalDateTime[] f77268k = new LocalDateTime[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b[] f77269l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f77270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ZoneOffset[] f77271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f77272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LocalDateTime[] f77273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ZoneOffset[] f77274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e[] f77275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeZone f77276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient ConcurrentHashMap f77277h = new ConcurrentHashMap();

    public static f i(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        return new f(zoneOffset);
    }

    private f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, e[] eVarArr) {
        this.f77270a = jArr;
        this.f77271b = zoneOffsetArr;
        this.f77272c = jArr2;
        this.f77274e = zoneOffsetArr2;
        this.f77275f = eVarArr;
        if (jArr2.length == 0) {
            this.f77273d = f77268k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 < jArr2.length) {
                int i11 = i10 + 1;
                b bVar = new b(jArr2[i10], zoneOffsetArr2[i10], zoneOffsetArr2[i11]);
                if (bVar.Z()) {
                    arrayList.add(bVar.r());
                    arrayList.add(bVar.p());
                } else {
                    arrayList.add(bVar.p());
                    arrayList.add(bVar.r());
                }
                i10 = i11;
            }
            this.f77273d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f77276g = null;
    }

    private f(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.f77271b = zoneOffsetArr;
        long[] jArr = f77266i;
        this.f77270a = jArr;
        this.f77272c = jArr;
        this.f77273d = f77268k;
        this.f77274e = zoneOffsetArr;
        this.f77275f = f77267j;
        this.f77276g = null;
    }

    f(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {j(timeZone.getRawOffset())};
        this.f77271b = zoneOffsetArr;
        long[] jArr = f77266i;
        this.f77270a = jArr;
        this.f77272c = jArr;
        this.f77273d = f77268k;
        this.f77274e = zoneOffsetArr;
        this.f77275f = f77267j;
        this.f77276g = timeZone;
    }

    private static ZoneOffset j(int i10) {
        return ZoneOffset.h0(i10 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.f77276g != null ? (byte) 100 : (byte) 1, this);
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        long[] jArr = this.f77270a;
        objectOutput.writeInt(jArr.length);
        for (long j10 : jArr) {
            a.c(j10, objectOutput);
        }
        for (ZoneOffset zoneOffset : this.f77271b) {
            a.d(zoneOffset, objectOutput);
        }
        long[] jArr2 = this.f77272c;
        objectOutput.writeInt(jArr2.length);
        for (long j11 : jArr2) {
            a.c(j11, objectOutput);
        }
        for (ZoneOffset zoneOffset2 : this.f77274e) {
            a.d(zoneOffset2, objectOutput);
        }
        e[] eVarArr = this.f77275f;
        objectOutput.writeByte(eVarArr.length);
        for (e eVar : eVarArr) {
            eVar.writeExternal(objectOutput);
        }
    }

    final void l(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeUTF(this.f77276g.getID());
    }

    static f k(ObjectInput objectInput) throws IOException {
        int i10 = objectInput.readInt();
        long[] jArr = f77266i;
        long[] jArr2 = i10 == 0 ? jArr : new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            jArr2[i11] = a.a(objectInput);
        }
        int i12 = i10 + 1;
        ZoneOffset[] zoneOffsetArr = new ZoneOffset[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            zoneOffsetArr[i13] = a.b(objectInput);
        }
        int i14 = objectInput.readInt();
        if (i14 != 0) {
            jArr = new long[i14];
        }
        long[] jArr3 = jArr;
        for (int i15 = 0; i15 < i14; i15++) {
            jArr3[i15] = a.a(objectInput);
        }
        int i16 = i14 + 1;
        ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            zoneOffsetArr2[i17] = a.b(objectInput);
        }
        int i18 = objectInput.readByte();
        e[] eVarArr = i18 == 0 ? f77267j : new e[i18];
        for (int i19 = 0; i19 < i18; i19++) {
            eVarArr[i19] = e.b(objectInput);
        }
        return new f(jArr2, zoneOffsetArr, jArr3, zoneOffsetArr2, eVarArr);
    }

    public final ZoneOffset d(Instant instant) {
        TimeZone timeZone = this.f77276g;
        if (timeZone != null) {
            return j(timeZone.getOffset(instant.toEpochMilli()));
        }
        long[] jArr = this.f77272c;
        if (jArr.length == 0) {
            return this.f77271b[0];
        }
        long epochSecond = instant.getEpochSecond();
        int length = this.f77275f.length;
        ZoneOffset[] zoneOffsetArr = this.f77274e;
        if (length > 0 && epochSecond > jArr[jArr.length - 1]) {
            b[] bVarArrB = b(c(epochSecond, zoneOffsetArr[zoneOffsetArr.length - 1]));
            b bVar = null;
            for (int i10 = 0; i10 < bVarArrB.length; i10++) {
                bVar = bVarArrB[i10];
                if (epochSecond < bVar.R()) {
                    return bVar.V();
                }
            }
            return bVar.K();
        }
        int iBinarySearch = Arrays.binarySearch(jArr, epochSecond);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        return zoneOffsetArr[iBinarySearch + 1];
    }

    public final List g(LocalDateTime localDateTime) {
        Object objE = e(localDateTime);
        if (objE instanceof b) {
            return ((b) objE).W();
        }
        return Collections.singletonList((ZoneOffset) objE);
    }

    public final b f(LocalDateTime localDateTime) {
        Object objE = e(localDateTime);
        if (objE instanceof b) {
            return (b) objE;
        }
        return null;
    }

    private Object e(LocalDateTime localDateTime) {
        Object obj = null;
        ZoneOffset[] zoneOffsetArr = this.f77271b;
        int i10 = 0;
        TimeZone timeZone = this.f77276g;
        if (timeZone != null) {
            b[] bVarArrB = b(localDateTime.W());
            if (bVarArrB.length == 0) {
                return j(timeZone.getOffset(localDateTime.b0(zoneOffsetArr[0]) * 1000));
            }
            int length = bVarArrB.length;
            while (i10 < length) {
                b bVar = bVarArrB[i10];
                Object objA = a(localDateTime, bVar);
                if ((objA instanceof b) || objA.equals(bVar.V())) {
                    return objA;
                }
                i10++;
                obj = objA;
            }
            return obj;
        }
        if (this.f77272c.length == 0) {
            return zoneOffsetArr[0];
        }
        int length2 = this.f77275f.length;
        LocalDateTime[] localDateTimeArr = this.f77273d;
        if (length2 > 0 && localDateTime.Z(localDateTimeArr[localDateTimeArr.length - 1])) {
            b[] bVarArrB2 = b(localDateTime.W());
            int length3 = bVarArrB2.length;
            while (i10 < length3) {
                b bVar2 = bVarArrB2[i10];
                Object objA2 = a(localDateTime, bVar2);
                if ((objA2 instanceof b) || objA2.equals(bVar2.V())) {
                    return objA2;
                }
                i10++;
                obj = objA2;
            }
            return obj;
        }
        int iBinarySearch = Arrays.binarySearch(localDateTimeArr, localDateTime);
        ZoneOffset[] zoneOffsetArr2 = this.f77274e;
        if (iBinarySearch == -1) {
            return zoneOffsetArr2[0];
        }
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        } else if (iBinarySearch < localDateTimeArr.length - 1) {
            int i11 = iBinarySearch + 1;
            if (localDateTimeArr[iBinarySearch].equals(localDateTimeArr[i11])) {
                iBinarySearch = i11;
            }
        }
        if ((iBinarySearch & 1) == 0) {
            LocalDateTime localDateTime2 = localDateTimeArr[iBinarySearch];
            LocalDateTime localDateTime3 = localDateTimeArr[iBinarySearch + 1];
            int i12 = iBinarySearch / 2;
            ZoneOffset zoneOffset = zoneOffsetArr2[i12];
            ZoneOffset zoneOffset2 = zoneOffsetArr2[i12 + 1];
            if (zoneOffset2.e0() > zoneOffset.e0()) {
                return new b(localDateTime2, zoneOffset, zoneOffset2);
            }
            return new b(localDateTime3, zoneOffset, zoneOffset2);
        }
        return zoneOffsetArr2[(iBinarySearch / 2) + 1];
    }

    private static Object a(LocalDateTime localDateTime, b bVar) {
        LocalDateTime localDateTimeR = bVar.r();
        if (bVar.Z()) {
            if (localDateTime.c0(localDateTimeR)) {
                return bVar.V();
            }
            return localDateTime.c0(bVar.p()) ? bVar : bVar.K();
        }
        if (localDateTime.c0(localDateTimeR)) {
            return localDateTime.c0(bVar.p()) ? bVar.V() : bVar;
        }
        return bVar.K();
    }

    private b[] b(int i10) {
        long j10;
        Integer numValueOf = Integer.valueOf(i10);
        ConcurrentHashMap concurrentHashMap = this.f77277h;
        b[] bVarArr = (b[]) concurrentHashMap.get(numValueOf);
        if (bVarArr != null) {
            return bVarArr;
        }
        TimeZone timeZone = this.f77276g;
        if (timeZone != null) {
            b[] bVarArr2 = f77269l;
            if (i10 < 1800) {
                return bVarArr2;
            }
            long jB0 = LocalDateTime.d0(i10 - 1).b0(this.f77271b[0]);
            int offset = timeZone.getOffset(jB0 * 1000);
            long j11 = 31968000 + jB0;
            while (jB0 < j11) {
                long j12 = 7776000 + jB0;
                long j13 = jB0;
                if (offset != timeZone.getOffset(j12 * 1000)) {
                    jB0 = j13;
                    while (j12 - jB0 > 1) {
                        int i11 = offset;
                        long j14 = j11;
                        long jFloorDiv = Math.floorDiv(j12 + jB0, 2L);
                        if (timeZone.getOffset(jFloorDiv * 1000) == i11) {
                            jB0 = jFloorDiv;
                        } else {
                            j12 = jFloorDiv;
                        }
                        offset = i11;
                        j11 = j14;
                    }
                    j10 = j11;
                    int i12 = offset;
                    if (timeZone.getOffset(jB0 * 1000) == i12) {
                        jB0 = j12;
                    }
                    ZoneOffset zoneOffsetJ = j(i12);
                    offset = timeZone.getOffset(jB0 * 1000);
                    ZoneOffset zoneOffsetJ2 = j(offset);
                    if (c(jB0, zoneOffsetJ2) == i10) {
                        bVarArr2 = (b[]) Arrays.copyOf(bVarArr2, bVarArr2.length + 1);
                        bVarArr2[bVarArr2.length - 1] = new b(jB0, zoneOffsetJ, zoneOffsetJ2);
                    }
                } else {
                    j10 = j11;
                    jB0 = j12;
                }
                j11 = j10;
            }
            if (1916 <= i10 && i10 < 2100) {
                concurrentHashMap.putIfAbsent(numValueOf, bVarArr2);
            }
            return bVarArr2;
        }
        e[] eVarArr = this.f77275f;
        b[] bVarArr3 = new b[eVarArr.length];
        for (int i13 = 0; i13 < eVarArr.length; i13++) {
            bVarArr3[i13] = eVarArr[i13].a(i10);
        }
        if (i10 < 2100) {
            concurrentHashMap.putIfAbsent(numValueOf, bVarArr3);
        }
        return bVarArr3;
    }

    public final boolean h(Instant instant) {
        ZoneOffset zoneOffsetJ;
        TimeZone timeZone = this.f77276g;
        if (timeZone != null) {
            zoneOffsetJ = j(timeZone.getRawOffset());
        } else {
            int length = this.f77272c.length;
            ZoneOffset[] zoneOffsetArr = this.f77271b;
            if (length == 0) {
                zoneOffsetJ = zoneOffsetArr[0];
            } else {
                int iBinarySearch = Arrays.binarySearch(this.f77270a, instant.getEpochSecond());
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 2;
                }
                zoneOffsetJ = zoneOffsetArr[iBinarySearch + 1];
            }
        }
        return !zoneOffsetJ.equals(d(instant));
    }

    private static int c(long j10, ZoneOffset zoneOffset) {
        return j$.time.i.k0(Math.floorDiv(j10 + ((long) zoneOffset.e0()), SyncConfiguration.DEFAULT_FREQUENCY)).d0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Objects.equals(this.f77276g, fVar.f77276g) && Arrays.equals(this.f77270a, fVar.f77270a) && Arrays.equals(this.f77271b, fVar.f77271b) && Arrays.equals(this.f77272c, fVar.f77272c) && Arrays.equals(this.f77274e, fVar.f77274e) && Arrays.equals(this.f77275f, fVar.f77275f);
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f77276g) ^ Arrays.hashCode(this.f77270a)) ^ Arrays.hashCode(this.f77271b)) ^ Arrays.hashCode(this.f77272c)) ^ Arrays.hashCode(this.f77274e)) ^ Arrays.hashCode(this.f77275f);
    }

    public final String toString() {
        TimeZone timeZone = this.f77276g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + C3411b4.j.f36702e;
        }
        return "ZoneRules[currentStandardOffset=" + this.f77271b[r1.length - 1] + C3411b4.j.f36702e;
    }
}
