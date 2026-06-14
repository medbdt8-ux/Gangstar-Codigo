package q2;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable;
import com.google.android.exoplayer2.util.p;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p2.c;
import p2.e;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends e {
    private static Metadata b(p pVar) {
        pVar.skipBits(12);
        int bytePosition = (pVar.getBytePosition() + pVar.readBits(12)) - 4;
        pVar.skipBits(44);
        pVar.skipBytes(pVar.readBits(12));
        pVar.skipBits(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String bytesAsString = null;
            if (pVar.getBytePosition() >= bytePosition) {
                break;
            }
            pVar.skipBits(48);
            int bits = pVar.readBits(8);
            pVar.skipBits(4);
            int bytePosition2 = pVar.getBytePosition() + pVar.readBits(12);
            String bytesAsString2 = null;
            while (pVar.getBytePosition() < bytePosition2) {
                int bits2 = pVar.readBits(8);
                int bits3 = pVar.readBits(8);
                int bytePosition3 = pVar.getBytePosition() + bits3;
                if (bits2 == 2) {
                    int bits4 = pVar.readBits(16);
                    pVar.skipBits(8);
                    if (bits4 == 3) {
                        while (pVar.getBytePosition() < bytePosition3) {
                            bytesAsString = pVar.readBytesAsString(pVar.readBits(8), com.google.common.base.a.f26135a);
                            int bits5 = pVar.readBits(8);
                            for (int i10 = 0; i10 < bits5; i10++) {
                                pVar.skipBytes(pVar.readBits(8));
                            }
                        }
                    }
                } else if (bits2 == 21) {
                    bytesAsString2 = pVar.readBytesAsString(bits3, com.google.common.base.a.f26135a);
                }
                pVar.setPosition(bytePosition3 * 8);
            }
            pVar.setPosition(bytePosition2 * 8);
            if (bytesAsString != null && bytesAsString2 != null) {
                arrayList.add(new AppInfoTable(bits, bytesAsString + bytesAsString2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // p2.e
    protected Metadata a(c cVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return b(new p(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
