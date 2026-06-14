package j$.time;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.io.StreamCorruptedException;

/* JADX INFO: loaded from: classes2.dex */
final class t implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f77185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f77186b;

    public t() {
    }

    t(byte b10, Object obj) {
        this.f77185a = b10;
        this.f77186b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b10 = this.f77185a;
        Object obj = this.f77186b;
        objectOutput.writeByte(b10);
        switch (b10) {
            case 1:
                ((Duration) obj).writeExternal(objectOutput);
                return;
            case 2:
                ((Instant) obj).W(objectOutput);
                return;
            case 3:
                ((i) obj).w0(objectOutput);
                return;
            case 4:
                ((l) obj).r0(objectOutput);
                return;
            case 5:
                ((LocalDateTime) obj).p0(objectOutput);
                return;
            case 6:
                ((ZonedDateTime) obj).e0(objectOutput);
                return;
            case 7:
                ((y) obj).e0(objectOutput);
                return;
            case 8:
                ((ZoneOffset) obj).k0(objectOutput);
                return;
            case 9:
                ((r) obj).writeExternal(objectOutput);
                return;
            case 10:
                ((OffsetDateTime) obj).writeExternal(objectOutput);
                return;
            case 11:
                ((v) obj).W(objectOutput);
                return;
            case 12:
                ((x) obj).d0(objectOutput);
                return;
            case 13:
                ((p) obj).C(objectOutput);
                return;
            case 14:
                ((s) obj).writeExternal(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        byte b10 = objectInput.readByte();
        this.f77185a = b10;
        this.f77186b = b(b10, objectInput);
    }

    static Serializable a(ObjectInput objectInput) {
        return b(objectInput.readByte(), objectInput);
    }

    private static Serializable b(byte b10, ObjectInput objectInput) throws StreamCorruptedException {
        switch (b10) {
            case 1:
                Duration duration = Duration.ZERO;
                return Duration.V(objectInput.readLong(), objectInput.readInt());
            case 2:
                Instant instant = Instant.f76963c;
                return Instant.ofEpochSecond(objectInput.readLong(), objectInput.readInt());
            case 3:
                i iVar = i.f77156d;
                return i.i0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return l.m0(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.f76966c;
                i iVar2 = i.f77156d;
                return LocalDateTime.f0(i.i0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.m0(objectInput));
            case 6:
                return ZonedDateTime.Z(objectInput);
            case 7:
                int i10 = y.f77246d;
                return ZoneId.V(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.j0(objectInput);
            case 9:
                return r.K(objectInput);
            case 10:
                return OffsetDateTime.V(objectInput);
            case 11:
                int i11 = v.f77240b;
                return v.r(objectInput.readInt());
            case 12:
                return x.W(objectInput);
            case 13:
                return p.r(objectInput);
            case 14:
                return s.c(objectInput);
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.f77186b;
    }
}
