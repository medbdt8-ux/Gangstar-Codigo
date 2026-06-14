package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f22458a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f22459b = new q(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22460c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22462e;

    d() {
    }

    private int a(int i10) {
        int i11;
        int i12 = 0;
        this.f22461d = 0;
        do {
            int i13 = this.f22461d;
            int i14 = i10 + i13;
            e eVar = this.f22458a;
            if (i14 >= eVar.f22469g) {
                break;
            }
            int[] iArr = eVar.f22472j;
            this.f22461d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public e getPageHeader() {
        return this.f22458a;
    }

    public q getPayload() {
        return this.f22459b;
    }

    public boolean populate(l2.g gVar) throws IOException {
        int i10;
        Assertions.checkState(gVar != null);
        if (this.f22462e) {
            this.f22462e = false;
            this.f22459b.reset(0);
        }
        while (!this.f22462e) {
            if (this.f22460c < 0) {
                if (!this.f22458a.skipToNextPage(gVar) || !this.f22458a.populate(gVar, true)) {
                    return false;
                }
                e eVar = this.f22458a;
                int iA = eVar.f22470h;
                if ((eVar.f22464b & 1) == 1 && this.f22459b.limit() == 0) {
                    iA += a(0);
                    i10 = this.f22461d;
                } else {
                    i10 = 0;
                }
                if (!ExtractorUtil.skipFullyQuietly(gVar, iA)) {
                    return false;
                }
                this.f22460c = i10;
            }
            int iA2 = a(this.f22460c);
            int i11 = this.f22460c + this.f22461d;
            if (iA2 > 0) {
                q qVar = this.f22459b;
                qVar.ensureCapacity(qVar.limit() + iA2);
                if (!ExtractorUtil.readFullyQuietly(gVar, this.f22459b.getData(), this.f22459b.limit(), iA2)) {
                    return false;
                }
                q qVar2 = this.f22459b;
                qVar2.setLimit(qVar2.limit() + iA2);
                this.f22462e = this.f22458a.f22472j[i11 + (-1)] != 255;
            }
            if (i11 == this.f22458a.f22469g) {
                i11 = -1;
            }
            this.f22460c = i11;
        }
        return true;
    }

    public void reset() {
        this.f22458a.reset();
        this.f22459b.reset(0);
        this.f22460c = -1;
        this.f22462e = false;
    }

    public void trimPayload() {
        if (this.f22459b.getData().length == 65025) {
            return;
        }
        q qVar = this.f22459b;
        qVar.reset(Arrays.copyOf(qVar.getData(), Math.max(65025, this.f22459b.limit())), this.f22459b.limit());
    }
}
