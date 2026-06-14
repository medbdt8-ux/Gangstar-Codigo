package io.didomi.iabtcf.encoder;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.didomi.iabtcf.decoder.utils.Base64;
import io.didomi.iabtcf.decoder.utils.FieldDefs;
import io.didomi.iabtcf.decoder.utils.IntIterable;
import io.didomi.iabtcf.decoder.utils.IntIterator;
import io.didomi.iabtcf.utils.PrimitiveIterator;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.BitSet;
import java.util.Date;

/* JADX INFO: loaded from: classes9.dex */
class BitWriter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long[] LONG_MASKS = new long[65];
    private int bitsRemaining;
    private final OfLongIterable buffer;
    private long pending;
    private int precision;

    static {
        for (int i10 = 0; i10 < 64; i10++) {
            LONG_MASKS[i10] = (1 << i10) - 1;
        }
        LONG_MASKS[64] = -1;
    }

    public BitWriter() {
        this(0);
    }

    protected void enforcePrecision(int i10) {
        if (i10 <= 0) {
            return;
        }
        for (int i11 = 0; i11 < i10 / 64; i11++) {
            write(0L, 64);
        }
        write(0L, i10 % 64);
    }

    public int length() {
        int size = (this.buffer.size() * 64) + (64 - this.bitsRemaining);
        int i10 = this.precision;
        if (i10 < 0) {
            i10 = 0;
        }
        return size + i10;
    }

    public String toBase64() {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(toByteArray());
    }

    public byte[] toByteArray() {
        enforcePrecision();
        int i10 = (71 - this.bitsRemaining) >>> 3;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((this.buffer.size() * 8) + i10);
        PrimitiveIterator.OfLong ofLongLongIterator = this.buffer.longIterator();
        while (ofLongLongIterator.hasNext()) {
            byteBufferAllocate.putLong(ofLongLongIterator.nextLong());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            byteBufferAllocate.put((byte) (this.pending >>> (56 - (i11 * 8))));
        }
        return byteBufferAllocate.array();
    }

    public void write(boolean z10) {
        write(z10 ? 1L : 0L, 1);
    }

    public void writeV(long j10, FieldDefs fieldDefs) {
        Bounds.checkBounds(j10, fieldDefs);
        write(j10, fieldDefs);
    }

    public BitWriter(int i10) {
        this.buffer = new OfLongIterable();
        this.bitsRemaining = 64;
        this.pending = 0L;
        this.precision = 0;
        if (i10 < 0) {
            throw new IllegalArgumentException("precision must be non-negative");
        }
        this.precision = i10;
    }

    public void write(boolean z10, FieldDefs fieldDefs) {
        write(z10);
    }

    public void write(String str) {
        for (byte b10 : str.toUpperCase().getBytes(Charset.forName(C.ASCII_NAME))) {
            writeV(b10 - 65, FieldDefs.CHAR);
        }
    }

    private void enforcePrecision() {
        enforcePrecision(this.precision);
        this.precision = 0;
    }

    public void write(String str, FieldDefs fieldDefs) {
        write(str);
    }

    public void write(IntIterable intIterable, FieldDefs fieldDefs) {
        write(intIterable, fieldDefs.getLength());
    }

    public void write(Date date, FieldDefs fieldDefs) {
        write(date.getTime() / 100, fieldDefs);
    }

    public void write(IntIterable intIterable, int i10) {
        if (i10 >= 0) {
            BitWriter bitWriter = new BitWriter(i10);
            BitSet bitSet = new BitSet();
            IntIterator intIterator = intIterable.intIterator();
            while (intIterator.hasNext()) {
                int iNextInt = intIterator.nextInt();
                if (iNextInt <= 0) {
                    throw new IndexOutOfBoundsException("invalid index: " + iNextInt);
                }
                if (iNextInt <= i10) {
                    bitSet.set(iNextInt - 1);
                }
            }
            for (int i11 = 0; i11 < i10; i11++) {
                bitWriter.write(bitSet.get(i11));
            }
            write(bitWriter);
            return;
        }
        throw new IllegalArgumentException("length must be non-negative");
    }

    public void write(Date date) {
        write(date, FieldDefs.TIMESTAMP);
    }

    public void write(long j10, FieldDefs fieldDefs) {
        write(j10, fieldDefs.getLength());
    }

    public void write(long j10, int i10) {
        if (i10 == 0) {
            return;
        }
        if (i10 >= 0 && i10 <= 64) {
            long j11 = j10 & LONG_MASKS[i10];
            int i11 = this.bitsRemaining - i10;
            this.bitsRemaining = i11;
            this.precision -= i10;
            if (i11 > 0) {
                this.pending = (j11 << i11) | this.pending;
                return;
            }
            this.buffer.add(this.pending | (j11 >>> (-i11)));
            int i12 = this.bitsRemaining + 64;
            this.bitsRemaining = i12;
            this.pending = i12 == 64 ? 0L : j11 << i12;
            return;
        }
        throw new IllegalArgumentException("length is invalid: " + i10);
    }

    public void write(BitWriter bitWriter) {
        PrimitiveIterator.OfLong ofLongLongIterator = bitWriter.buffer.longIterator();
        while (ofLongLongIterator.hasNext()) {
            write(ofLongLongIterator.nextLong(), 64);
        }
        long j10 = bitWriter.pending;
        int i10 = bitWriter.bitsRemaining;
        write(j10 >>> i10, 64 - i10);
        enforcePrecision(bitWriter.precision);
    }
}
