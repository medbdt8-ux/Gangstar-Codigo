package a8;

import a8.f;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.exoplayer.source.SampleQueue;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f3332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SampleQueue[] f3333b;

    public c(int[] iArr, SampleQueue[] sampleQueueArr) {
        this.f3332a = iArr;
        this.f3333b = sampleQueueArr;
    }

    public int[] getWriteIndices() {
        int[] iArr = new int[this.f3333b.length];
        int i10 = 0;
        while (true) {
            SampleQueue[] sampleQueueArr = this.f3333b;
            if (i10 >= sampleQueueArr.length) {
                return iArr;
            }
            iArr[i10] = sampleQueueArr[i10].getWriteIndex();
            i10++;
        }
    }

    public void setSampleOffsetUs(long j10) {
        for (SampleQueue sampleQueue : this.f3333b) {
            sampleQueue.setSampleOffsetUs(j10);
        }
    }

    @Override // a8.f.b
    public io.bidmachine.media3.extractor.k track(int i10, int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = this.f3332a;
            if (i12 >= iArr.length) {
                Log.e("BaseMediaChunkOutput", "Unmatched track of type: " + i11);
                return new io.bidmachine.media3.extractor.c();
            }
            if (i11 == iArr[i12]) {
                return this.f3333b[i12];
            }
            i12++;
        }
    }
}
