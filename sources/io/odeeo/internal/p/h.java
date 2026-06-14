package io.odeeo.internal.p;

import androidx.annotation.Nullable;
import androidx.media3.extractor.mp4.Atom;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.x;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f73740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f73742c;

        public a(UUID uuid, int i10, byte[] bArr) {
            this.f73740a = uuid;
            this.f73741b = i10;
            this.f73742c = bArr;
        }
    }

    @Nullable
    public static a a(byte[] bArr) {
        x xVar = new x(bArr);
        if (xVar.limit() < 32) {
            return null;
        }
        xVar.setPosition(0);
        if (xVar.readInt() != xVar.bytesLeft() + 4 || xVar.readInt() != 1886614376) {
            return null;
        }
        int fullAtomVersion = io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt());
        if (fullAtomVersion > 1) {
            p.w("PsshAtomUtil", "Unsupported pssh version: " + fullAtomVersion);
            return null;
        }
        UUID uuid = new UUID(xVar.readLong(), xVar.readLong());
        if (fullAtomVersion == 1) {
            xVar.skipBytes(xVar.readUnsignedIntToInt() * 16);
        }
        int unsignedIntToInt = xVar.readUnsignedIntToInt();
        if (unsignedIntToInt != xVar.bytesLeft()) {
            return null;
        }
        byte[] bArr2 = new byte[unsignedIntToInt];
        xVar.readBytes(bArr2, 0, unsignedIntToInt);
        return new a(uuid, fullAtomVersion, bArr2);
    }

    public static byte[] buildPsshAtom(UUID uuid, @Nullable byte[] bArr) {
        return buildPsshAtom(uuid, null, bArr);
    }

    public static boolean isPsshAtom(byte[] bArr) {
        return a(bArr) != null;
    }

    @Nullable
    public static byte[] parseSchemeSpecificData(byte[] bArr, UUID uuid) {
        a aVarA = a(bArr);
        if (aVarA == null) {
            return null;
        }
        if (uuid.equals(aVarA.f73740a)) {
            return aVarA.f73742c;
        }
        p.w("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarA.f73740a + ".");
        return null;
    }

    @Nullable
    public static UUID parseUuid(byte[] bArr) {
        a aVarA = a(bArr);
        if (aVarA == null) {
            return null;
        }
        return aVarA.f73740a;
    }

    public static int parseVersion(byte[] bArr) {
        a aVarA = a(bArr);
        if (aVarA == null) {
            return -1;
        }
        return aVarA.f73741b;
    }

    public static byte[] buildPsshAtom(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(Atom.TYPE_pssh);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }
}
