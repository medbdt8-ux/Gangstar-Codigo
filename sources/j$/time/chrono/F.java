package j$.time.chrono;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;

/* JADX INFO: loaded from: classes2.dex */
final class F implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f76989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f76990b;

    public F() {
    }

    F(byte b10, Object obj) {
        this.f76989a = b10;
        this.f76990b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b10 = this.f76989a;
        Object obj = this.f76990b;
        objectOutput.writeByte(b10);
        switch (b10) {
            case 1:
                objectOutput.writeUTF(((AbstractC4091a) obj).s());
                return;
            case 2:
                ((C4097g) obj).writeExternal(objectOutput);
                return;
            case 3:
                ((l) obj).writeExternal(objectOutput);
                return;
            case 4:
                y yVar = (y) obj;
                yVar.getClass();
                objectOutput.writeInt(yVar.g(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(yVar.g(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(yVar.g(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 5:
                ((z) obj).C(objectOutput);
                return;
            case 6:
                ((r) obj).writeExternal(objectOutput);
                return;
            case 7:
                D d10 = (D) obj;
                d10.getClass();
                objectOutput.writeInt(d10.g(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(d10.g(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(d10.g(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 8:
                J j10 = (J) obj;
                j10.getClass();
                objectOutput.writeInt(j10.g(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(j10.g(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(j10.g(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 9:
                ((C4098h) obj).writeExternal(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object objR;
        byte b10 = objectInput.readByte();
        this.f76989a = b10;
        switch (b10) {
            case 1:
                int i10 = AbstractC4091a.f76998c;
                objR = AbstractC4091a.r(objectInput.readUTF());
                break;
            case 2:
                objR = ((InterfaceC4092b) objectInput.readObject()).M((j$.time.l) objectInput.readObject());
                break;
            case 3:
                objR = ((InterfaceC4095e) objectInput.readObject()).I((ZoneOffset) objectInput.readObject()).J((ZoneId) objectInput.readObject());
                break;
            case 4:
                j$.time.i iVar = y.f77037d;
                int i11 = objectInput.readInt();
                byte b11 = objectInput.readByte();
                byte b12 = objectInput.readByte();
                w.f77035d.getClass();
                objR = new y(j$.time.i.i0(i11, b11, b12));
                break;
            case 5:
                z zVar = z.f77041d;
                objR = z.w(objectInput.readByte());
                break;
            case 6:
                p pVar = (p) objectInput.readObject();
                int i12 = objectInput.readInt();
                byte b13 = objectInput.readByte();
                byte b14 = objectInput.readByte();
                pVar.getClass();
                objR = r.Z(pVar, i12, b13, b14);
                break;
            case 7:
                int i13 = objectInput.readInt();
                byte b15 = objectInput.readByte();
                byte b16 = objectInput.readByte();
                B.f76985d.getClass();
                objR = new D(j$.time.i.i0(i13 + 1911, b15, b16));
                break;
            case 8:
                int i14 = objectInput.readInt();
                byte b17 = objectInput.readByte();
                byte b18 = objectInput.readByte();
                H.f76992d.getClass();
                objR = new J(j$.time.i.i0(i14 - 543, b17, b18));
                break;
            case 9:
                int i15 = C4098h.f77003e;
                objR = new C4098h(AbstractC4091a.r(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.f76990b = objR;
    }

    private Object readResolve() {
        return this.f76990b;
    }
}
