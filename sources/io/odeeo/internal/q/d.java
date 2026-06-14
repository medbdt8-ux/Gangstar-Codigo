package io.odeeo.internal.q;

import io.odeeo.internal.i.k;
import io.odeeo.internal.s0.x;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f73980a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f73981b = new x(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f73982c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f73984e;

    public final int a(int i10) {
        int i11;
        int i12 = 0;
        this.f73983d = 0;
        do {
            int i13 = this.f73983d;
            int i14 = i10 + i13;
            e eVar = this.f73980a;
            if (i14 >= eVar.f73991g) {
                break;
            }
            int[] iArr = eVar.f73994j;
            this.f73983d = i13 + 1;
            i11 = iArr[i14];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public e getPageHeader() {
        return this.f73980a;
    }

    public x getPayload() {
        return this.f73981b;
    }

    public boolean populate(io.odeeo.internal.i.i iVar) throws IOException {
        int i10;
        io.odeeo.internal.s0.a.checkState(iVar != null);
        if (this.f73984e) {
            this.f73984e = false;
            this.f73981b.reset(0);
        }
        while (!this.f73984e) {
            if (this.f73982c < 0) {
                if (!this.f73980a.skipToNextPage(iVar) || !this.f73980a.populate(iVar, true)) {
                    return false;
                }
                e eVar = this.f73980a;
                int iA = eVar.f73992h;
                if ((eVar.f73986b & 1) == 1 && this.f73981b.limit() == 0) {
                    iA += a(0);
                    i10 = this.f73983d;
                } else {
                    i10 = 0;
                }
                if (!k.skipFullyQuietly(iVar, iA)) {
                    return false;
                }
                this.f73982c = i10;
            }
            int iA2 = a(this.f73982c);
            int i11 = this.f73982c + this.f73983d;
            if (iA2 > 0) {
                x xVar = this.f73981b;
                xVar.ensureCapacity(xVar.limit() + iA2);
                if (!k.readFullyQuietly(iVar, this.f73981b.getData(), this.f73981b.limit(), iA2)) {
                    return false;
                }
                x xVar2 = this.f73981b;
                xVar2.setLimit(xVar2.limit() + iA2);
                this.f73984e = this.f73980a.f73994j[i11 + (-1)] != 255;
            }
            if (i11 == this.f73980a.f73991g) {
                i11 = -1;
            }
            this.f73982c = i11;
        }
        return true;
    }

    public void reset() {
        this.f73980a.reset();
        this.f73981b.reset(0);
        this.f73982c = -1;
        this.f73984e = false;
    }

    public void trimPayload() {
        if (this.f73981b.getData().length == 65025) {
            return;
        }
        x xVar = this.f73981b;
        xVar.reset(Arrays.copyOf(xVar.getData(), Math.max(65025, this.f73981b.limit())), this.f73981b.limit());
    }
}
