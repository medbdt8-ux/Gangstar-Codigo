package io.bidmachine.media3.exoplayer.audio;

import com.google.common.primitives.UnsignedBytes;
import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.extractor.OpusUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f58948d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f58949e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f58950a = AudioProcessor.f57801a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58952c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58951b = 2;

    private ByteBuffer a(ByteBuffer byteBuffer, byte[] bArr) {
        int i10;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i11 = iLimit - iPosition;
        int i12 = (i11 + 255) / 255;
        int length = i12 + 27 + i11;
        if (this.f58951b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f58948d.length;
            length += f58949e.length + length2;
            i10 = length2;
        } else {
            i10 = 0;
        }
        ByteBuffer byteBufferB = b(length);
        if (this.f58951b == 2) {
            if (bArr != null) {
                c(byteBufferB, bArr);
            } else {
                byteBufferB.put(f58948d);
            }
            byteBufferB.put(f58949e);
        }
        int packetAudioSampleCount = this.f58952c + OpusUtil.parsePacketAudioSampleCount(byteBuffer);
        this.f58952c = packetAudioSampleCount;
        d(byteBufferB, packetAudioSampleCount, this.f58951b, i12, false);
        for (int i13 = 0; i13 < i12; i13++) {
            if (i11 >= 255) {
                byteBufferB.put((byte) -1);
                i11 -= 255;
            } else {
                byteBufferB.put((byte) i11);
                i11 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferB.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferB.flip();
        if (this.f58951b == 2) {
            byte[] bArrArray = byteBufferB.array();
            int iArrayOffset = byteBufferB.arrayOffset() + i10;
            byte[] bArr2 = f58949e;
            byteBufferB.putInt(i10 + bArr2.length + 22, Util.crc32(bArrArray, iArrayOffset + bArr2.length, byteBufferB.limit() - byteBufferB.position(), 0));
        } else {
            byteBufferB.putInt(22, Util.crc32(byteBufferB.array(), byteBufferB.arrayOffset(), byteBufferB.limit() - byteBufferB.position(), 0));
        }
        this.f58951b++;
        return byteBufferB;
    }

    private ByteBuffer b(int i10) {
        if (this.f58950a.capacity() < i10) {
            this.f58950a = ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f58950a.clear();
        }
        return this.f58950a;
    }

    private void c(ByteBuffer byteBuffer, byte[] bArr) {
        d(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(UnsignedBytes.checkedCast(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, Util.crc32(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    private void d(ByteBuffer byteBuffer, long j10, int i10, int i11, boolean z10) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z10 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j10);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i10);
        byteBuffer.putInt(0);
        byteBuffer.put(UnsignedBytes.checkedCast(i11));
    }

    public void packetize(DecoderInputBuffer decoderInputBuffer, List<byte[]> list) {
        Assertions.checkNotNull(decoderInputBuffer.f58454e);
        if (decoderInputBuffer.f58454e.limit() - decoderInputBuffer.f58454e.position() == 0) {
            return;
        }
        this.f58950a = a(decoderInputBuffer.f58454e, (this.f58951b == 2 && (list.size() == 1 || list.size() == 3)) ? list.get(0) : null);
        decoderInputBuffer.clear();
        decoderInputBuffer.ensureSpaceForWrite(this.f58950a.remaining());
        decoderInputBuffer.f58454e.put(this.f58950a);
        decoderInputBuffer.flip();
    }

    public void reset() {
        this.f58950a = AudioProcessor.f57801a;
        this.f58952c = 0;
        this.f58951b = 2;
    }
}
