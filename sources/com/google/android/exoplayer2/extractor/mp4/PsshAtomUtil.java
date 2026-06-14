package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.q;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class PsshAtomUtil {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final UUID f22292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f22294c;

        public a(UUID uuid, int i10, byte[] bArr) {
            this.f22292a = uuid;
            this.f22293b = i10;
            this.f22294c = bArr;
        }
    }

    private static a a(byte[] bArr) {
        q qVar = new q(bArr);
        if (qVar.limit() < 32) {
            return null;
        }
        qVar.setPosition(0);
        if (qVar.readInt() != qVar.bytesLeft() + 4 || qVar.readInt() != 1886614376) {
            return null;
        }
        int fullAtomVersion = Atom.parseFullAtomVersion(qVar.readInt());
        if (fullAtomVersion > 1) {
            Log.w("PsshAtomUtil", "Unsupported pssh version: " + fullAtomVersion);
            return null;
        }
        UUID uuid = new UUID(qVar.readLong(), qVar.readLong());
        if (fullAtomVersion == 1) {
            qVar.skipBytes(qVar.readUnsignedIntToInt() * 16);
        }
        int unsignedIntToInt = qVar.readUnsignedIntToInt();
        if (unsignedIntToInt != qVar.bytesLeft()) {
            return null;
        }
        byte[] bArr2 = new byte[unsignedIntToInt];
        qVar.readBytes(bArr2, 0, unsignedIntToInt);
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
        if (uuid.equals(aVarA.f22292a)) {
            return aVarA.f22294c;
        }
        Log.w("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarA.f22292a + ".");
        return null;
    }

    @Nullable
    public static UUID parseUuid(byte[] bArr) {
        a aVarA = a(bArr);
        if (aVarA == null) {
            return null;
        }
        return aVarA.f22292a;
    }

    public static int parseVersion(byte[] bArr) {
        a aVarA = a(bArr);
        if (aVarA == null) {
            return -1;
        }
        return aVarA.f22293b;
    }

    public static byte[] buildPsshAtom(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(androidx.media3.extractor.mp4.Atom.TYPE_pssh);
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
