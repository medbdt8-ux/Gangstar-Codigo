package com.google.android.exoplayer2.extractor.ts;

import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f22519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22520b = new com.google.android.exoplayer2.util.q(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22524f;

    public a0(z zVar) {
        this.f22519a = zVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g0
    public void consume(com.google.android.exoplayer2.util.q qVar, int i10) {
        boolean z10 = (i10 & 1) != 0;
        int position = z10 ? qVar.getPosition() + qVar.readUnsignedByte() : -1;
        if (this.f22524f) {
            if (!z10) {
                return;
            }
            this.f22524f = false;
            qVar.setPosition(position);
            this.f22522d = 0;
        }
        while (qVar.bytesLeft() > 0) {
            int i11 = this.f22522d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int unsignedByte = qVar.readUnsignedByte();
                    qVar.setPosition(qVar.getPosition() - 1);
                    if (unsignedByte == 255) {
                        this.f22524f = true;
                        return;
                    }
                }
                int iMin = Math.min(qVar.bytesLeft(), 3 - this.f22522d);
                qVar.readBytes(this.f22520b.getData(), this.f22522d, iMin);
                int i12 = this.f22522d + iMin;
                this.f22522d = i12;
                if (i12 == 3) {
                    this.f22520b.setPosition(0);
                    this.f22520b.setLimit(3);
                    this.f22520b.skipBytes(1);
                    int unsignedByte2 = this.f22520b.readUnsignedByte();
                    int unsignedByte3 = this.f22520b.readUnsignedByte();
                    this.f22523e = (unsignedByte2 & 128) != 0;
                    this.f22521c = (((unsignedByte2 & 15) << 8) | unsignedByte3) + 3;
                    int iCapacity = this.f22520b.capacity();
                    int i13 = this.f22521c;
                    if (iCapacity < i13) {
                        this.f22520b.ensureCapacity(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(i13, this.f22520b.capacity() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(qVar.bytesLeft(), this.f22521c - this.f22522d);
                qVar.readBytes(this.f22520b.getData(), this.f22522d, iMin2);
                int i14 = this.f22522d + iMin2;
                this.f22522d = i14;
                int i15 = this.f22521c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f22523e) {
                        this.f22520b.setLimit(i15);
                    } else {
                        if (Util.crc32(this.f22520b.getData(), 0, this.f22521c, -1) != 0) {
                            this.f22524f = true;
                            return;
                        }
                        this.f22520b.setLimit(this.f22521c - 4);
                    }
                    this.f22520b.setPosition(0);
                    this.f22519a.consume(this.f22520b);
                    this.f22522d = 0;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g0
    public void init(TimestampAdjuster timestampAdjuster, l2.h hVar, g0.d dVar) {
        this.f22519a.init(timestampAdjuster, hVar, dVar);
        this.f22524f = true;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g0
    public void seek() {
        this.f22524f = true;
    }
}
