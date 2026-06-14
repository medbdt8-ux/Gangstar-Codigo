package io.bidmachine.media3.extractor.mkv;

import io.bidmachine.media3.common.util.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f61852a = new v(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f61853b;

    private long a(e8.f fVar) throws IOException {
        int i10 = 0;
        fVar.peekFully(this.f61852a.getData(), 0, 1);
        int i11 = this.f61852a.getData()[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        fVar.peekFully(this.f61852a.getData(), 1, i13);
        while (i10 < i13) {
            i10++;
            i14 = (this.f61852a.getData()[i10] & 255) + (i14 << 8);
        }
        this.f61853b += i13 + 1;
        return i14;
    }

    public boolean sniff(e8.f fVar) throws IOException {
        long length = fVar.getLength();
        long j10 = 1024;
        if (length != -1 && length <= 1024) {
            j10 = length;
        }
        int i10 = (int) j10;
        fVar.peekFully(this.f61852a.getData(), 0, 4);
        long unsignedInt = this.f61852a.readUnsignedInt();
        this.f61853b = 4;
        while (unsignedInt != 440786851) {
            int i11 = this.f61853b + 1;
            this.f61853b = i11;
            if (i11 == i10) {
                return false;
            }
            fVar.peekFully(this.f61852a.getData(), 0, 1);
            unsignedInt = ((unsignedInt << 8) & (-256)) | ((long) (this.f61852a.getData()[0] & 255));
        }
        long jA = a(fVar);
        long j11 = this.f61853b;
        if (jA == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j11 + jA >= length) {
            return false;
        }
        while (true) {
            int i12 = this.f61853b;
            long j12 = j11 + jA;
            if (i12 >= j12) {
                return ((long) i12) == j12;
            }
            if (a(fVar) == Long.MIN_VALUE) {
                return false;
            }
            long jA2 = a(fVar);
            if (jA2 < 0 || jA2 > 2147483647L) {
                break;
            }
            if (jA2 != 0) {
                int i13 = (int) jA2;
                fVar.advancePeekPosition(i13);
                this.f61853b += i13;
            }
        }
        return false;
    }
}
