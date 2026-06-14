package io.bidmachine.media3.extractor.ogg;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.ExtractorUtil;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f62135a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f62136b = new v(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62137c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f62138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f62139e;

    d() {
    }

    private int a(int i10) {
        int i11;
        int i12 = 0;
        this.f62138d = 0;
        do {
            int i13 = this.f62138d;
            int i14 = i10 + i13;
            e eVar = this.f62135a;
            if (i14 >= eVar.f62146g) {
                break;
            }
            int[] iArr = eVar.f62149j;
            this.f62138d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public e getPageHeader() {
        return this.f62135a;
    }

    public v getPayload() {
        return this.f62136b;
    }

    public boolean populate(e8.f fVar) throws IOException {
        int i10;
        Assertions.checkState(fVar != null);
        if (this.f62139e) {
            this.f62139e = false;
            this.f62136b.reset(0);
        }
        while (!this.f62139e) {
            if (this.f62137c < 0) {
                if (!this.f62135a.skipToNextPage(fVar) || !this.f62135a.populate(fVar, true)) {
                    return false;
                }
                e eVar = this.f62135a;
                int iA = eVar.f62147h;
                if ((eVar.f62141b & 1) == 1 && this.f62136b.limit() == 0) {
                    iA += a(0);
                    i10 = this.f62138d;
                } else {
                    i10 = 0;
                }
                if (!ExtractorUtil.skipFullyQuietly(fVar, iA)) {
                    return false;
                }
                this.f62137c = i10;
            }
            int iA2 = a(this.f62137c);
            int i11 = this.f62137c + this.f62138d;
            if (iA2 > 0) {
                v vVar = this.f62136b;
                vVar.ensureCapacity(vVar.limit() + iA2);
                if (!ExtractorUtil.readFullyQuietly(fVar, this.f62136b.getData(), this.f62136b.limit(), iA2)) {
                    return false;
                }
                v vVar2 = this.f62136b;
                vVar2.setLimit(vVar2.limit() + iA2);
                this.f62139e = this.f62135a.f62149j[i11 + (-1)] != 255;
            }
            if (i11 == this.f62135a.f62146g) {
                i11 = -1;
            }
            this.f62137c = i11;
        }
        return true;
    }

    public void reset() {
        this.f62135a.reset();
        this.f62136b.reset(0);
        this.f62137c = -1;
        this.f62139e = false;
    }

    public void trimPayload() {
        if (this.f62136b.getData().length == 65025) {
            return;
        }
        v vVar = this.f62136b;
        vVar.reset(Arrays.copyOf(vVar.getData(), Math.max(65025, this.f62136b.limit())), this.f62136b.limit());
    }
}
