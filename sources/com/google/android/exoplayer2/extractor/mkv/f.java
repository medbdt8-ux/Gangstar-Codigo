package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import l2.g;

/* JADX INFO: loaded from: classes5.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f22210a = new q(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22211b;

    private long a(g gVar) throws IOException {
        int i10 = 0;
        gVar.peekFully(this.f22210a.getData(), 0, 1);
        int i11 = this.f22210a.getData()[0] & 255;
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
        gVar.peekFully(this.f22210a.getData(), 1, i13);
        while (i10 < i13) {
            i10++;
            i14 = (this.f22210a.getData()[i10] & 255) + (i14 << 8);
        }
        this.f22211b += i13 + 1;
        return i14;
    }

    public boolean sniff(g gVar) throws IOException {
        long length = gVar.getLength();
        long j10 = 1024;
        if (length != -1 && length <= 1024) {
            j10 = length;
        }
        int i10 = (int) j10;
        gVar.peekFully(this.f22210a.getData(), 0, 4);
        long unsignedInt = this.f22210a.readUnsignedInt();
        this.f22211b = 4;
        while (unsignedInt != 440786851) {
            int i11 = this.f22211b + 1;
            this.f22211b = i11;
            if (i11 == i10) {
                return false;
            }
            gVar.peekFully(this.f22210a.getData(), 0, 1);
            unsignedInt = ((unsignedInt << 8) & (-256)) | ((long) (this.f22210a.getData()[0] & 255));
        }
        long jA = a(gVar);
        long j11 = this.f22211b;
        if (jA == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j11 + jA >= length) {
            return false;
        }
        while (true) {
            int i12 = this.f22211b;
            long j12 = j11 + jA;
            if (i12 >= j12) {
                return ((long) i12) == j12;
            }
            if (a(gVar) == Long.MIN_VALUE) {
                return false;
            }
            long jA2 = a(gVar);
            if (jA2 < 0 || jA2 > 2147483647L) {
                break;
            }
            if (jA2 != 0) {
                int i13 = (int) jA2;
                gVar.advancePeekPosition(i13);
                this.f22211b += i13;
            }
        }
        return false;
    }
}
