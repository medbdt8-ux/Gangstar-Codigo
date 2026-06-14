package io.didomi.iabtcf.encoder;

import io.didomi.iabtcf.decoder.utils.FieldDefs;
import io.didomi.iabtcf.decoder.utils.IntIterable;
import io.didomi.iabtcf.decoder.utils.IntIterator;
import java.util.BitSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
class VendorFieldEncoder {
    private boolean defaultConsent;
    private boolean emitIsRangeEncoding;
    private boolean emitMaxVendorId;
    private boolean emitRangeEncoding;
    private int maxVendorId;
    private final BitSet vendors;

    public VendorFieldEncoder() {
        this(new BitSet(), 0, false, false, true, true);
    }

    public VendorFieldEncoder add(int i10) {
        if (i10 > 0) {
            this.vendors.set(i10 - 1);
            return this;
        }
        throw new IndexOutOfBoundsException("vendorId < 1: " + i10);
    }

    public BitWriter build() {
        return build(false);
    }

    public BitWriter buildV1() {
        return build(true);
    }

    public VendorFieldEncoder defaultConsent(boolean z10) {
        this.defaultConsent = z10;
        return this;
    }

    public VendorFieldEncoder emitIsRangeEncoding(boolean z10) {
        this.emitIsRangeEncoding = z10;
        return this;
    }

    public VendorFieldEncoder emitMaxVendorId(boolean z10) {
        this.emitMaxVendorId = z10;
        return this;
    }

    public VendorFieldEncoder emitRangeEncoding(boolean z10) {
        this.emitRangeEncoding = z10;
        return this;
    }

    VendorFieldEncoder setMaxVendorId(int i10) {
        this.maxVendorId = i10;
        return this;
    }

    public VendorFieldEncoder(VendorFieldEncoder vendorFieldEncoder) {
        BitSet bitSet;
        if (vendorFieldEncoder.vendors.length() == 0) {
            bitSet = new BitSet();
        } else {
            BitSet bitSet2 = vendorFieldEncoder.vendors;
            bitSet = bitSet2.get(0, bitSet2.length());
        }
        this(bitSet, vendorFieldEncoder.maxVendorId, vendorFieldEncoder.defaultConsent, vendorFieldEncoder.emitRangeEncoding, vendorFieldEncoder.emitMaxVendorId, vendorFieldEncoder.emitIsRangeEncoding);
    }

    private BitWriter build(boolean z10) {
        BitWriter bitWriter = new BitWriter();
        if (this.vendors.length() == 0) {
            bitWriter.writeV(0L, FieldDefs.CORE_VENDOR_MAX_VENDOR_ID);
            bitWriter.write(false, FieldDefs.CORE_VENDOR_IS_RANGE_ENCODING);
            return bitWriter;
        }
        this.maxVendorId = Math.max(this.vendors.length(), this.maxVendorId);
        BitWriter bitWriter2 = new BitWriter();
        int iNextSetBit = this.vendors.get(0) ? 0 : this.vendors.nextSetBit(0);
        int i10 = 0;
        while (true) {
            int iNextClearBit = this.vendors.nextClearBit(iNextSetBit);
            if (iNextClearBit - iNextSetBit == 1) {
                bitWriter2.write(false, FieldDefs.CORE_VENDOR_IS_RANGE_ENCODING);
                bitWriter2.writeV(iNextSetBit + 1, FieldDefs.START_OR_ONLY_VENDOR_ID);
            } else {
                bitWriter2.write(true, FieldDefs.CORE_VENDOR_IS_RANGE_ENCODING);
                bitWriter2.writeV(iNextSetBit + 1, FieldDefs.START_OR_ONLY_VENDOR_ID);
                bitWriter2.writeV(iNextClearBit, FieldDefs.END_VENDOR_ID);
            }
            i10++;
            iNextSetBit = this.vendors.nextSetBit(iNextClearBit);
            if (iNextSetBit <= 0 || (bitWriter2.length() >= this.vendors.length() && !this.emitRangeEncoding)) {
                break;
            }
        }
        if (this.emitMaxVendorId) {
            bitWriter.writeV(this.maxVendorId, FieldDefs.CORE_VENDOR_MAX_VENDOR_ID);
        }
        if (bitWriter2.length() < this.vendors.length() || this.emitRangeEncoding) {
            if (this.emitIsRangeEncoding) {
                bitWriter.write(true, FieldDefs.IS_A_RANGE);
            }
            if (z10) {
                bitWriter.write(this.defaultConsent, FieldDefs.V1_VENDOR_DEFAULT_CONSENT);
            }
            bitWriter.writeV(i10, FieldDefs.NUM_ENTRIES);
            bitWriter.write(bitWriter2);
        } else {
            bitWriter.write(false, FieldDefs.IS_A_RANGE);
            int length = this.vendors.length() % 64;
            if (length == 0) {
                length = 64;
            }
            long[] longArray = this.vendors.toLongArray();
            for (int i11 = 0; i11 < longArray.length - 1; i11++) {
                bitWriter.write(Long.reverse(longArray[i11]), 64);
            }
            bitWriter.write(Long.reverse(longArray[longArray.length - 1]) >>> (64 - length), length);
            bitWriter.enforcePrecision(this.maxVendorId - this.vendors.length());
        }
        return bitWriter;
    }

    public VendorFieldEncoder add(Iterable<Integer> iterable) {
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next().intValue());
        }
        return this;
    }

    public VendorFieldEncoder add(int... iArr) {
        for (int i10 : iArr) {
            add(i10);
        }
        return this;
    }

    private VendorFieldEncoder(BitSet bitSet, int i10, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.vendors = bitSet;
        this.maxVendorId = i10;
        this.defaultConsent = z10;
        this.emitRangeEncoding = z11;
        this.emitMaxVendorId = z12;
        this.emitIsRangeEncoding = z13;
    }

    public VendorFieldEncoder add(IntIterable intIterable) {
        IntIterator intIterator = intIterable.intIterator();
        while (intIterator.hasNext()) {
            add(intIterator.nextInt());
        }
        return this;
    }
}
