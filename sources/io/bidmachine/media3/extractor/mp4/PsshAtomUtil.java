package io.bidmachine.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.extractor.mp4.Atom;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.v;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public final class PsshAtomUtil {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f62026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f62028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final UUID[] f62029d;

        a(UUID uuid, int i10, byte[] bArr, UUID[] uuidArr) {
            this.f62026a = uuid;
            this.f62027b = i10;
            this.f62028c = bArr;
            this.f62029d = uuidArr;
        }
    }

    public static byte[] buildPsshAtom(UUID uuid, @Nullable byte[] bArr) {
        return buildPsshAtom(uuid, null, bArr);
    }

    public static boolean isPsshAtom(byte[] bArr) {
        return parsePsshAtom(bArr) != null;
    }

    @Nullable
    public static a parsePsshAtom(byte[] bArr) {
        UUID[] uuidArr;
        v vVar = new v(bArr);
        if (vVar.limit() < 32) {
            return null;
        }
        vVar.setPosition(0);
        int iBytesLeft = vVar.bytesLeft();
        int i10 = vVar.readInt();
        if (i10 != iBytesLeft) {
            Log.w("PsshAtomUtil", "Advertised atom size (" + i10 + ") does not match buffer size: " + iBytesLeft);
            return null;
        }
        int i11 = vVar.readInt();
        if (i11 != 1886614376) {
            Log.w("PsshAtomUtil", "Atom type is not pssh: " + i11);
            return null;
        }
        int fullBoxVersion = BoxParser.parseFullBoxVersion(vVar.readInt());
        if (fullBoxVersion > 1) {
            Log.w("PsshAtomUtil", "Unsupported pssh version: " + fullBoxVersion);
            return null;
        }
        UUID uuid = new UUID(vVar.readLong(), vVar.readLong());
        if (fullBoxVersion == 1) {
            int unsignedIntToInt = vVar.readUnsignedIntToInt();
            uuidArr = new UUID[unsignedIntToInt];
            for (int i12 = 0; i12 < unsignedIntToInt; i12++) {
                uuidArr[i12] = new UUID(vVar.readLong(), vVar.readLong());
            }
        } else {
            uuidArr = null;
        }
        int unsignedIntToInt2 = vVar.readUnsignedIntToInt();
        int iBytesLeft2 = vVar.bytesLeft();
        if (unsignedIntToInt2 == iBytesLeft2) {
            byte[] bArr2 = new byte[unsignedIntToInt2];
            vVar.readBytes(bArr2, 0, unsignedIntToInt2);
            return new a(uuid, fullBoxVersion, bArr2, uuidArr);
        }
        Log.w("PsshAtomUtil", "Atom data size (" + unsignedIntToInt2 + ") does not match the bytes left: " + iBytesLeft2);
        return null;
    }

    @Nullable
    public static byte[] parseSchemeSpecificData(byte[] bArr, UUID uuid) {
        a psshAtom = parsePsshAtom(bArr);
        if (psshAtom == null) {
            return null;
        }
        if (uuid.equals(psshAtom.f62026a)) {
            return psshAtom.f62028c;
        }
        Log.w("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + psshAtom.f62026a + ".");
        return null;
    }

    @Nullable
    public static UUID parseUuid(byte[] bArr) {
        a psshAtom = parsePsshAtom(bArr);
        if (psshAtom == null) {
            return null;
        }
        return psshAtom.f62026a;
    }

    public static int parseVersion(byte[] bArr) {
        a psshAtom = parsePsshAtom(bArr);
        if (psshAtom == null) {
            return -1;
        }
        return psshAtom.f62027b;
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
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }
}
