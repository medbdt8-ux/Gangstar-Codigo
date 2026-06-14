package io.bidmachine.media3.extractor.text.cea;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.text.SubtitleDecoderException;
import io.bidmachine.media3.extractor.text.cea.d;
import java.util.ArrayDeque;
import q7.e;
import v8.h;
import v8.i;
import v8.k;
import v8.l;

/* JADX INFO: loaded from: classes9.dex */
abstract class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f62262a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f62263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f62264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f62265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f62266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f62267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f62268g;

    private static final class b extends k implements Comparable {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f62269l;

        private b() {
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            if (isEndOfStream() != bVar.isEndOfStream()) {
                return isEndOfStream() ? 1 : -1;
            }
            long j10 = this.f58456g - bVar.f58456g;
            if (j10 == 0) {
                j10 = this.f62269l - bVar.f62269l;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends l {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private e.a f62270h;

        public c(e.a aVar) {
            this.f62270h = aVar;
        }

        @Override // q7.e
        public final void release() {
            this.f62270h.releaseOutputBuffer(this);
        }
    }

    public d() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f62262a.add(new b());
        }
        this.f62263b = new ArrayDeque();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f62263b.add(new c(new e.a() { // from class: io.bidmachine.media3.extractor.text.cea.c
                @Override // q7.e.a
                public final void releaseOutputBuffer(q7.e eVar) {
                    this.f62261a.g((d.c) eVar);
                }
            }));
        }
        this.f62264c = new ArrayDeque();
        this.f62268g = -9223372036854775807L;
    }

    private void f(b bVar) {
        bVar.clear();
        this.f62262a.add(bVar);
    }

    protected abstract h a();

    protected abstract void b(k kVar);

    protected final l c() {
        return (l) this.f62263b.pollFirst();
    }

    protected final long d() {
        return this.f62266e;
    }

    protected abstract boolean e();

    @Override // v8.i, q7.d
    public void flush() {
        this.f62267f = 0L;
        this.f62266e = 0L;
        while (!this.f62264c.isEmpty()) {
            f((b) Util.castNonNull((b) this.f62264c.poll()));
        }
        b bVar = this.f62265d;
        if (bVar != null) {
            f(bVar);
            this.f62265d = null;
        }
    }

    protected void g(l lVar) {
        lVar.clear();
        this.f62263b.add(lVar);
    }

    @Override // v8.i, q7.d
    public abstract String getName();

    @Override // v8.i, q7.d
    public void release() {
    }

    @Override // v8.i, q7.d
    public final void setOutputStartTimeUs(long j10) {
        this.f62268g = j10;
    }

    @Override // v8.i
    public void setPositionUs(long j10) {
        this.f62266e = j10;
    }

    @Override // v8.i, q7.d
    @Nullable
    public k dequeueInputBuffer() throws SubtitleDecoderException {
        Assertions.checkState(this.f62265d == null);
        if (this.f62262a.isEmpty()) {
            return null;
        }
        b bVar = (b) this.f62262a.pollFirst();
        this.f62265d = bVar;
        return bVar;
    }

    @Override // v8.i, q7.d
    @Nullable
    public l dequeueOutputBuffer() throws SubtitleDecoderException {
        if (this.f62263b.isEmpty()) {
            return null;
        }
        while (!this.f62264c.isEmpty() && ((b) Util.castNonNull((b) this.f62264c.peek())).f58456g <= this.f62266e) {
            b bVar = (b) Util.castNonNull((b) this.f62264c.poll());
            if (bVar.isEndOfStream()) {
                l lVar = (l) Util.castNonNull((l) this.f62263b.pollFirst());
                lVar.addFlag(4);
                f(bVar);
                return lVar;
            }
            b(bVar);
            if (e()) {
                h hVarA = a();
                l lVar2 = (l) Util.castNonNull((l) this.f62263b.pollFirst());
                lVar2.setContent(bVar.f58456g, hVarA, Long.MAX_VALUE);
                f(bVar);
                return lVar2;
            }
            f(bVar);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    @Override // v8.i, q7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void queueInputBuffer(v8.k r7) throws io.bidmachine.media3.extractor.text.SubtitleDecoderException {
        /*
            r6 = this;
            io.bidmachine.media3.extractor.text.cea.d$b r0 = r6.f62265d
            if (r7 != r0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            io.bidmachine.media3.common.util.Assertions.checkArgument(r0)
            io.bidmachine.media3.extractor.text.cea.d$b r7 = (io.bidmachine.media3.extractor.text.cea.d.b) r7
            boolean r0 = r7.isEndOfStream()
            if (r0 != 0) goto L2d
            long r0 = r7.f58456g
            r2 = -9223372036854775808
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L2d
            long r2 = r6.f62268g
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L2d
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L2d
            r6.f(r7)
            goto L3c
        L2d:
            long r0 = r6.f62267f
            r2 = 1
            long r2 = r2 + r0
            r6.f62267f = r2
            io.bidmachine.media3.extractor.text.cea.d.b.c(r7, r0)
            java.util.ArrayDeque r0 = r6.f62264c
            r0.add(r7)
        L3c:
            r7 = 0
            r6.f62265d = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.text.cea.d.queueInputBuffer(v8.k):void");
    }
}
