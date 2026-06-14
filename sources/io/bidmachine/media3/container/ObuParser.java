package io.bidmachine.media3.container;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.u;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class ObuParser {

    public static final class FrameHeader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f58236a;

        private FrameHeader(SequenceHeader sequenceHeader, b bVar) throws NotYetImplementedException {
            int i10 = bVar.f58243a;
            Assertions.checkArgument(i10 == 6 || i10 == 3);
            byte[] bArr = new byte[Math.min(4, bVar.f58244b.remaining())];
            bVar.f58244b.asReadOnlyBuffer().get(bArr);
            u uVar = new u(bArr);
            ObuParser.e(sequenceHeader.f58237a);
            if (uVar.readBit()) {
                this.f58236a = false;
                return;
            }
            int bits = uVar.readBits(2);
            boolean bit = uVar.readBit();
            ObuParser.e(sequenceHeader.f58238b);
            if (!bit) {
                this.f58236a = true;
                return;
            }
            boolean bit2 = (bits == 3 || bits == 0) ? true : uVar.readBit();
            uVar.skipBit();
            ObuParser.e(!sequenceHeader.f58240d);
            if (uVar.readBit()) {
                ObuParser.e(!sequenceHeader.f58241e);
                uVar.skipBit();
            }
            ObuParser.e(sequenceHeader.f58239c);
            if (bits != 3) {
                uVar.skipBit();
            }
            uVar.skipBits(sequenceHeader.f58242f);
            if (bits != 2 && bits != 0 && !bit2) {
                uVar.skipBits(3);
            }
            this.f58236a = ((bits == 3 || bits == 0) ? 255 : uVar.readBits(8)) != 0;
        }

        @Nullable
        public static FrameHeader parse(SequenceHeader sequenceHeader, b bVar) {
            try {
                return new FrameHeader(sequenceHeader, bVar);
            } catch (NotYetImplementedException unused) {
                return null;
            }
        }

        public boolean isDependedOn() {
            return this.f58236a;
        }
    }

    private static class NotYetImplementedException extends Exception {
        private NotYetImplementedException() {
        }
    }

    public static final class SequenceHeader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f58237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f58238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f58239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f58240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f58241e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f58242f;

        private SequenceHeader(b bVar) throws NotYetImplementedException {
            Assertions.checkArgument(bVar.f58243a == 1);
            byte[] bArr = new byte[bVar.f58244b.remaining()];
            bVar.f58244b.asReadOnlyBuffer().get(bArr);
            u uVar = new u(bArr);
            uVar.skipBits(4);
            boolean bit = uVar.readBit();
            this.f58237a = bit;
            ObuParser.e(bit);
            if (uVar.readBit()) {
                a(uVar);
                boolean bit2 = uVar.readBit();
                this.f58238b = bit2;
                if (bit2) {
                    uVar.skipBits(47);
                }
            } else {
                this.f58238b = false;
            }
            boolean bit3 = uVar.readBit();
            int bits = uVar.readBits(5);
            for (int i10 = 0; i10 <= bits; i10++) {
                uVar.skipBits(12);
                if (uVar.readBits(5) > 7) {
                    uVar.skipBit();
                }
                ObuParser.e(this.f58238b);
                if (bit3 && uVar.readBit()) {
                    uVar.skipBits(4);
                }
            }
            int bits2 = uVar.readBits(4);
            int bits3 = uVar.readBits(4);
            uVar.skipBits(bits2 + 1);
            uVar.skipBits(bits3 + 1);
            boolean bit4 = uVar.readBit();
            this.f58239c = bit4;
            ObuParser.e(bit4);
            uVar.skipBits(3);
            uVar.skipBits(4);
            boolean bit5 = uVar.readBit();
            if (bit5) {
                uVar.skipBits(2);
            }
            if (uVar.readBit()) {
                this.f58240d = true;
            } else {
                this.f58240d = uVar.readBit();
            }
            if (!this.f58240d || uVar.readBit()) {
                this.f58241e = true;
            } else {
                this.f58241e = uVar.readBit();
            }
            if (bit5) {
                this.f58242f = uVar.readBits(3) + 1;
            } else {
                this.f58242f = 0;
            }
        }

        private static void a(u uVar) {
            uVar.skipBits(64);
            if (uVar.readBit()) {
                ObuParser.d(uVar);
            }
        }

        @Nullable
        public static SequenceHeader parse(b bVar) {
            try {
                return new SequenceHeader(bVar);
            } catch (NotYetImplementedException unused) {
                return null;
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ByteBuffer f58244b;

        private b(int i10, ByteBuffer byteBuffer) {
            this.f58243a = i10;
            this.f58244b = byteBuffer;
        }
    }

    private static int c(ByteBuffer byteBuffer) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            byte b10 = byteBuffer.get();
            i10 |= (b10 & 127) << (i11 * 7);
            if ((b10 & 128) == 0) {
                break;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(u uVar) {
        int i10 = 0;
        while (!uVar.readBit()) {
            i10++;
        }
        if (i10 < 32) {
            uVar.skipBits(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(boolean z10) throws NotYetImplementedException {
        if (z10) {
            throw new NotYetImplementedException();
        }
    }

    public static List<b> split(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            byte b10 = byteBufferAsReadOnlyBuffer.get();
            int i10 = (b10 >> 3) & 15;
            if (((b10 >> 2) & 1) != 0) {
                byteBufferAsReadOnlyBuffer.get();
            }
            int iC = ((b10 >> 1) & 1) != 0 ? c(byteBufferAsReadOnlyBuffer) : byteBufferAsReadOnlyBuffer.remaining();
            ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
            byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iC);
            arrayList.add(new b(i10, byteBufferDuplicate));
            byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iC);
        }
        return arrayList;
    }
}
