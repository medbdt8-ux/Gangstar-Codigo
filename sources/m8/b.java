package m8;

import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.u;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import l8.c;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends c {
    private static r b(u uVar) {
        uVar.skipBits(12);
        int bytePosition = (uVar.getBytePosition() + uVar.readBits(12)) - 4;
        uVar.skipBits(44);
        uVar.skipBytes(uVar.readBits(12));
        uVar.skipBits(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String bytesAsString = null;
            if (uVar.getBytePosition() >= bytePosition) {
                break;
            }
            uVar.skipBits(48);
            int bits = uVar.readBits(8);
            uVar.skipBits(4);
            int bytePosition2 = uVar.getBytePosition() + uVar.readBits(12);
            String bytesAsString2 = null;
            while (uVar.getBytePosition() < bytePosition2) {
                int bits2 = uVar.readBits(8);
                int bits3 = uVar.readBits(8);
                int bytePosition3 = uVar.getBytePosition() + bits3;
                if (bits2 == 2) {
                    int bits4 = uVar.readBits(16);
                    uVar.skipBits(8);
                    if (bits4 == 3) {
                        while (uVar.getBytePosition() < bytePosition3) {
                            bytesAsString = uVar.readBytesAsString(uVar.readBits(8), StandardCharsets.US_ASCII);
                            int bits5 = uVar.readBits(8);
                            for (int i10 = 0; i10 < bits5; i10++) {
                                uVar.skipBytes(uVar.readBits(8));
                            }
                        }
                    }
                } else if (bits2 == 21) {
                    bytesAsString2 = uVar.readBytesAsString(bits3, StandardCharsets.US_ASCII);
                }
                uVar.setPosition(bytePosition3 * 8);
            }
            uVar.setPosition(bytePosition2 * 8);
            if (bytesAsString != null && bytesAsString2 != null) {
                arrayList.add(new a(bits, bytesAsString + bytesAsString2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new r(arrayList);
    }

    @Override // l8.c
    protected r a(l8.b bVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return b(new u(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
