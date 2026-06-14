package j$.time.zone;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.work.WorkInfo;
import io.didomi.sdk.config.app.SyncConfiguration;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.chrono.t;
import j$.time.l;
import j$.time.n;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f77257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f77258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j$.time.e f77259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f77260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f77261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f77262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ZoneOffset f77263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ZoneOffset f77264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ZoneOffset f77265i;

    e(n nVar, int i10, j$.time.e eVar, l lVar, boolean z10, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f77257a = nVar;
        this.f77258b = (byte) i10;
        this.f77259c = eVar;
        this.f77260d = lVar;
        this.f77261e = z10;
        this.f77262f = dVar;
        this.f77263g = zoneOffset;
        this.f77264h = zoneOffset2;
        this.f77265i = zoneOffset3;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    final void writeExternal(ObjectOutput objectOutput) {
        l lVar = this.f77260d;
        boolean z10 = this.f77261e;
        int iO0 = z10 ? SyncConfiguration.DEFAULT_FREQUENCY : lVar.o0();
        int iE0 = this.f77263g.e0();
        ZoneOffset zoneOffset = this.f77264h;
        int iE02 = zoneOffset.e0() - iE0;
        ZoneOffset zoneOffset2 = this.f77265i;
        int iE03 = zoneOffset2.e0() - iE0;
        int iW = iO0 % 3600 == 0 ? z10 ? 24 : lVar.W() : 31;
        int i10 = iE0 % TypedValues.Custom.TYPE_INT == 0 ? (iE0 / TypedValues.Custom.TYPE_INT) + 128 : 255;
        int i11 = (iE02 == 0 || iE02 == 1800 || iE02 == 3600) ? iE02 / 1800 : 3;
        int i12 = (iE03 == 0 || iE03 == 1800 || iE03 == 3600) ? iE03 / 1800 : 3;
        j$.time.e eVar = this.f77259c;
        objectOutput.writeInt((this.f77257a.p() << 28) + ((this.f77258b + 32) << 22) + ((eVar == null ? 0 : eVar.p()) << 19) + (iW << 14) + (this.f77262f.ordinal() << 12) + (i10 << 4) + (i11 << 2) + i12);
        if (iW == 31) {
            objectOutput.writeInt(iO0);
        }
        if (i10 == 255) {
            objectOutput.writeInt(iE0);
        }
        if (i11 == 3) {
            objectOutput.writeInt(zoneOffset.e0());
        }
        if (i12 == 3) {
            objectOutput.writeInt(zoneOffset2.e0());
        }
    }

    static e b(ObjectInput objectInput) {
        int i10 = objectInput.readInt();
        n nVarV = n.V(i10 >>> 28);
        int i11 = ((264241152 & i10) >>> 22) - 32;
        int i12 = (3670016 & i10) >>> 19;
        j$.time.e eVarR = i12 == 0 ? null : j$.time.e.r(i12);
        int i13 = (507904 & i10) >>> 14;
        d dVar = d.values()[(i10 & 12288) >>> 12];
        int i14 = (i10 & 4080) >>> 4;
        int i15 = (i10 & 12) >>> 2;
        int i16 = i10 & 3;
        l lVarG0 = i13 == 31 ? l.g0(objectInput.readInt()) : l.d0(i13 % 24);
        ZoneOffset zoneOffsetH0 = ZoneOffset.h0(i14 == 255 ? objectInput.readInt() : (i14 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) * TypedValues.Custom.TYPE_INT);
        ZoneOffset zoneOffsetH02 = i15 == 3 ? ZoneOffset.h0(objectInput.readInt()) : ZoneOffset.h0((i15 * 1800) + zoneOffsetH0.e0());
        ZoneOffset zoneOffsetH03 = i16 == 3 ? ZoneOffset.h0(objectInput.readInt()) : ZoneOffset.h0((i16 * 1800) + zoneOffsetH0.e0());
        boolean z10 = i13 == 24;
        Objects.requireNonNull(nVarV, "month");
        Objects.requireNonNull(lVarG0, "time");
        Objects.requireNonNull(dVar, "timeDefnition");
        if (i11 < -28 || i11 > 31 || i11 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z10 && !lVarG0.equals(l.f77166g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (lVarG0.Z() != 0) {
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        return new e(nVarV, i11, eVarR, lVarG0, z10, dVar, zoneOffsetH0, zoneOffsetH02, zoneOffsetH03);
    }

    public final b a(int i10) {
        j$.time.i iVarJ0;
        n nVar = this.f77257a;
        j$.time.e eVar = this.f77259c;
        byte b10 = this.f77258b;
        if (b10 < 0) {
            iVarJ0 = j$.time.i.j0(i10, nVar, nVar.C(t.f77032d.E(i10)) + 1 + b10);
            if (eVar != null) {
                iVarJ0 = iVarJ0.i(new j$.time.temporal.n(eVar.p(), 1));
            }
        } else {
            iVarJ0 = j$.time.i.j0(i10, nVar, b10);
            if (eVar != null) {
                iVarJ0 = iVarJ0.i(new j$.time.temporal.n(eVar.p(), 0));
            }
        }
        if (this.f77261e) {
            iVarJ0 = iVarJ0.n0(1L);
        }
        LocalDateTime localDateTimeF0 = LocalDateTime.f0(iVarJ0, this.f77260d);
        int i11 = c.f77255a[this.f77262f.ordinal()];
        ZoneOffset zoneOffset = this.f77264h;
        if (i11 == 1) {
            localDateTimeF0 = localDateTimeF0.j0(zoneOffset.e0() - ZoneOffset.UTC.e0());
        } else if (i11 == 2) {
            localDateTimeF0 = localDateTimeF0.j0(zoneOffset.e0() - this.f77263g.e0());
        }
        return new b(localDateTimeF0, zoneOffset, this.f77265i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f77257a == eVar.f77257a && this.f77258b == eVar.f77258b && this.f77259c == eVar.f77259c && this.f77262f == eVar.f77262f && this.f77260d.equals(eVar.f77260d) && this.f77261e == eVar.f77261e && this.f77263g.equals(eVar.f77263g) && this.f77264h.equals(eVar.f77264h) && this.f77265i.equals(eVar.f77265i);
    }

    public final int hashCode() {
        int iO0 = ((this.f77260d.o0() + (this.f77261e ? 1 : 0)) << 15) + (this.f77257a.ordinal() << 11) + ((this.f77258b + 32) << 5);
        j$.time.e eVar = this.f77259c;
        return ((this.f77263g.hashCode() ^ (this.f77262f.ordinal() + (iO0 + ((eVar == null ? 7 : eVar.ordinal()) << 2)))) ^ this.f77264h.hashCode()) ^ this.f77265i.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TransitionRule[");
        ZoneOffset zoneOffset = this.f77264h;
        ZoneOffset zoneOffset2 = this.f77265i;
        sb2.append(zoneOffset.compareTo(zoneOffset2) > 0 ? "Gap " : "Overlap ");
        sb2.append(zoneOffset);
        sb2.append(" to ");
        sb2.append(zoneOffset2);
        sb2.append(", ");
        n nVar = this.f77257a;
        byte b10 = this.f77258b;
        j$.time.e eVar = this.f77259c;
        if (eVar == null) {
            sb2.append(nVar.name());
            sb2.append(' ');
            sb2.append((int) b10);
        } else if (b10 == -1) {
            sb2.append(eVar.name());
            sb2.append(" on or before last day of ");
            sb2.append(nVar.name());
        } else if (b10 < 0) {
            sb2.append(eVar.name());
            sb2.append(" on or before last day minus ");
            sb2.append((-b10) - 1);
            sb2.append(" of ");
            sb2.append(nVar.name());
        } else {
            sb2.append(eVar.name());
            sb2.append(" on or after ");
            sb2.append(nVar.name());
            sb2.append(' ');
            sb2.append((int) b10);
        }
        sb2.append(" at ");
        sb2.append(this.f77261e ? "24:00" : this.f77260d.toString());
        sb2.append(" ");
        sb2.append(this.f77262f);
        sb2.append(", standard offset ");
        sb2.append(this.f77263g);
        sb2.append(']');
        return sb2.toString();
    }
}
