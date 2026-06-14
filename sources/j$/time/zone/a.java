package j$.time.zone;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import j$.time.ZoneOffset;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
final class a implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f77249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Serializable f77250b;

    public a() {
    }

    a(byte b10, Serializable serializable) {
        this.f77249a = b10;
        this.f77250b = serializable;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b10 = this.f77249a;
        Serializable serializable = this.f77250b;
        objectOutput.writeByte(b10);
        if (b10 == 1) {
            ((f) serializable).writeExternal(objectOutput);
            return;
        }
        if (b10 == 2) {
            ((b) serializable).writeExternal(objectOutput);
        } else if (b10 == 3) {
            ((e) serializable).writeExternal(objectOutput);
        } else {
            if (b10 == 100) {
                ((f) serializable).l(objectOutput);
                return;
            }
            throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Serializable serializableK;
        byte b10 = objectInput.readByte();
        this.f77249a = b10;
        if (b10 == 1) {
            serializableK = f.k(objectInput);
        } else if (b10 == 2) {
            long jA = a(objectInput);
            ZoneOffset zoneOffsetB = b(objectInput);
            ZoneOffset zoneOffsetB2 = b(objectInput);
            if (zoneOffsetB.equals(zoneOffsetB2)) {
                throw new IllegalArgumentException("Offsets must not be equal");
            }
            serializableK = new b(jA, zoneOffsetB, zoneOffsetB2);
        } else if (b10 == 3) {
            serializableK = e.b(objectInput);
        } else {
            if (b10 != 100) {
                throw new StreamCorruptedException("Unknown serialized type");
            }
            serializableK = new f(TimeZone.getTimeZone(objectInput.readUTF()));
        }
        this.f77250b = serializableK;
    }

    private Object readResolve() {
        return this.f77250b;
    }

    static void d(ZoneOffset zoneOffset, ObjectOutput objectOutput) {
        int iE0 = zoneOffset.e0();
        int i10 = iE0 % TypedValues.Custom.TYPE_INT == 0 ? iE0 / TypedValues.Custom.TYPE_INT : 127;
        objectOutput.writeByte(i10);
        if (i10 == 127) {
            objectOutput.writeInt(iE0);
        }
    }

    static ZoneOffset b(ObjectInput objectInput) throws IOException {
        byte b10 = objectInput.readByte();
        return b10 == 127 ? ZoneOffset.h0(objectInput.readInt()) : ZoneOffset.h0(b10 * 900);
    }

    static void c(long j10, ObjectOutput objectOutput) {
        if (j10 >= -4575744000L && j10 < 10413792000L && j10 % 900 == 0) {
            int i10 = (int) ((j10 + 4575744000L) / 900);
            objectOutput.writeByte((i10 >>> 16) & 255);
            objectOutput.writeByte((i10 >>> 8) & 255);
            objectOutput.writeByte(i10 & 255);
            return;
        }
        objectOutput.writeByte(255);
        objectOutput.writeLong(j10);
    }

    static long a(ObjectInput objectInput) {
        int i10 = objectInput.readByte() & 255;
        if (i10 == 255) {
            return objectInput.readLong();
        }
        return (((long) (((i10 << 16) + ((objectInput.readByte() & 255) << 8)) + (objectInput.readByte() & 255))) * 900) - 4575744000L;
    }
}
