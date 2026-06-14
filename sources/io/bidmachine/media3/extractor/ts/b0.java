package io.bidmachine.media3.extractor.ts;

import androidx.core.view.InputDeviceCompat;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.ts.i0;

/* JADX INFO: loaded from: classes9.dex */
public final class b0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f62527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62528b = new io.bidmachine.media3.common.util.v(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f62530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f62531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f62532f;

    public b0(a0 a0Var) {
        this.f62527a = a0Var;
    }

    @Override // io.bidmachine.media3.extractor.ts.i0
    public void consume(io.bidmachine.media3.common.util.v vVar, int i10) {
        boolean z10 = (i10 & 1) != 0;
        int position = z10 ? vVar.getPosition() + vVar.readUnsignedByte() : -1;
        if (this.f62532f) {
            if (!z10) {
                return;
            }
            this.f62532f = false;
            vVar.setPosition(position);
            this.f62530d = 0;
        }
        while (vVar.bytesLeft() > 0) {
            int i11 = this.f62530d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int unsignedByte = vVar.readUnsignedByte();
                    vVar.setPosition(vVar.getPosition() - 1);
                    if (unsignedByte == 255) {
                        this.f62532f = true;
                        return;
                    }
                }
                int iMin = Math.min(vVar.bytesLeft(), 3 - this.f62530d);
                vVar.readBytes(this.f62528b.getData(), this.f62530d, iMin);
                int i12 = this.f62530d + iMin;
                this.f62530d = i12;
                if (i12 == 3) {
                    this.f62528b.setPosition(0);
                    this.f62528b.setLimit(3);
                    this.f62528b.skipBytes(1);
                    int unsignedByte2 = this.f62528b.readUnsignedByte();
                    int unsignedByte3 = this.f62528b.readUnsignedByte();
                    this.f62531e = (unsignedByte2 & 128) != 0;
                    this.f62529c = (((unsignedByte2 & 15) << 8) | unsignedByte3) + 3;
                    int iCapacity = this.f62528b.capacity();
                    int i13 = this.f62529c;
                    if (iCapacity < i13) {
                        this.f62528b.ensureCapacity(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(i13, this.f62528b.capacity() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(vVar.bytesLeft(), this.f62529c - this.f62530d);
                vVar.readBytes(this.f62528b.getData(), this.f62530d, iMin2);
                int i14 = this.f62530d + iMin2;
                this.f62530d = i14;
                int i15 = this.f62529c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f62531e) {
                        this.f62528b.setLimit(i15);
                    } else {
                        if (Util.crc32(this.f62528b.getData(), 0, this.f62529c, -1) != 0) {
                            this.f62532f = true;
                            return;
                        }
                        this.f62528b.setLimit(this.f62529c - 4);
                    }
                    this.f62528b.setPosition(0);
                    this.f62527a.consume(this.f62528b);
                    this.f62530d = 0;
                }
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.i0
    public void init(TimestampAdjuster timestampAdjuster, e8.g gVar, i0.d dVar) {
        this.f62527a.init(timestampAdjuster, gVar, dVar);
        this.f62532f = true;
    }

    @Override // io.bidmachine.media3.extractor.ts.i0
    public void seek() {
        this.f62532f = true;
    }
}
