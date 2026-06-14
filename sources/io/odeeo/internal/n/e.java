package io.odeeo.internal.n;

import io.odeeo.internal.i.i;
import io.odeeo.internal.s0.x;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f73479a = new x(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f73480b;

    public final long a(i iVar) throws IOException {
        int i10 = 0;
        iVar.peekFully(this.f73479a.getData(), 0, 1);
        int i11 = this.f73479a.getData()[0] & 255;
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
        iVar.peekFully(this.f73479a.getData(), 1, i13);
        while (i10 < i13) {
            i10++;
            i14 = (this.f73479a.getData()[i10] & 255) + (i14 << 8);
        }
        this.f73480b += i13 + 1;
        return i14;
    }

    public boolean sniff(i iVar) throws IOException {
        long length = iVar.getLength();
        long j10 = 1024;
        if (length != -1 && length <= 1024) {
            j10 = length;
        }
        int i10 = (int) j10;
        iVar.peekFully(this.f73479a.getData(), 0, 4);
        long unsignedInt = this.f73479a.readUnsignedInt();
        this.f73480b = 4;
        while (unsignedInt != 440786851) {
            int i11 = this.f73480b + 1;
            this.f73480b = i11;
            if (i11 == i10) {
                return false;
            }
            iVar.peekFully(this.f73479a.getData(), 0, 1);
            unsignedInt = ((unsignedInt << 8) & (-256)) | ((long) (this.f73479a.getData()[0] & 255));
        }
        long jA = a(iVar);
        long j11 = this.f73480b;
        if (jA == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j11 + jA >= length) {
            return false;
        }
        while (true) {
            long j12 = this.f73480b;
            long j13 = j11 + jA;
            if (j12 >= j13) {
                return j12 == j13;
            }
            if (a(iVar) == Long.MIN_VALUE) {
                return false;
            }
            long jA2 = a(iVar);
            if (jA2 < 0 || jA2 > 2147483647L) {
                break;
            }
            if (jA2 != 0) {
                int i12 = (int) jA2;
                iVar.advancePeekPosition(i12);
                this.f73480b += i12;
            }
        }
        return false;
    }
}
