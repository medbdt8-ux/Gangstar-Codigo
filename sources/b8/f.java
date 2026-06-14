package b8;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import io.bidmachine.media3.common.text.Cue;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f4947a = new ArrayList();

    private int a(long j10) {
        for (int i10 = 0; i10 < this.f4947a.size(); i10++) {
            if (j10 < ((v8.d) this.f4947a.get(i10)).f82869b) {
                return i10;
            }
        }
        return this.f4947a.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // b8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean addCues(v8.d r10, long r11) {
        /*
            r9 = this;
            long r0 = r10.f82869b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r4 = 1
            if (r0 == 0) goto Lf
            r0 = r4
            goto L10
        Lf:
            r0 = r1
        L10:
            io.bidmachine.media3.common.util.Assertions.checkArgument(r0)
            long r5 = r10.f82869b
            int r0 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r0 > 0) goto L25
            long r5 = r10.f82871d
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L23
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r0 >= 0) goto L25
        L23:
            r0 = r4
            goto L26
        L25:
            r0 = r1
        L26:
            java.util.ArrayList r2 = r9.f4947a
            int r2 = r2.size()
            int r2 = r2 - r4
        L2d:
            if (r2 < 0) goto L58
            long r5 = r10.f82869b
            java.util.ArrayList r3 = r9.f4947a
            java.lang.Object r3 = r3.get(r2)
            v8.d r3 = (v8.d) r3
            long r7 = r3.f82869b
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 < 0) goto L46
            java.util.ArrayList r11 = r9.f4947a
            int r2 = r2 + r4
            r11.add(r2, r10)
            return r0
        L46:
            java.util.ArrayList r3 = r9.f4947a
            java.lang.Object r3 = r3.get(r2)
            v8.d r3 = (v8.d) r3
            long r5 = r3.f82869b
            int r3 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r3 > 0) goto L55
            r0 = r1
        L55:
            int r2 = r2 + (-1)
            goto L2d
        L58:
            java.util.ArrayList r11 = r9.f4947a
            r11.add(r1, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.f.addCues(v8.d, long):boolean");
    }

    @Override // b8.a
    public void clear() {
        this.f4947a.clear();
    }

    @Override // b8.a
    public void discardCuesBeforeTimeUs(long j10) {
        int iA = a(j10);
        if (iA == 0) {
            return;
        }
        long j11 = ((v8.d) this.f4947a.get(iA - 1)).f82871d;
        if (j11 == -9223372036854775807L || j11 >= j10) {
            iA--;
        }
        this.f4947a.subList(0, iA).clear();
    }

    @Override // b8.a
    public ImmutableList<Cue> getCuesAtTimeUs(long j10) {
        int iA = a(j10);
        if (iA == 0) {
            return ImmutableList.of();
        }
        v8.d dVar = (v8.d) this.f4947a.get(iA - 1);
        long j11 = dVar.f82871d;
        return (j11 == -9223372036854775807L || j10 < j11) ? dVar.f82868a : ImmutableList.of();
    }

    @Override // b8.a
    public long getNextCueChangeTimeUs(long j10) {
        if (this.f4947a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j10 < ((v8.d) this.f4947a.get(0)).f82869b) {
            return ((v8.d) this.f4947a.get(0)).f82869b;
        }
        for (int i10 = 1; i10 < this.f4947a.size(); i10++) {
            v8.d dVar = (v8.d) this.f4947a.get(i10);
            if (j10 < dVar.f82869b) {
                long j11 = ((v8.d) this.f4947a.get(i10 - 1)).f82871d;
                return (j11 == -9223372036854775807L || j11 <= j10 || j11 >= dVar.f82869b) ? dVar.f82869b : j11;
            }
        }
        long j12 = ((v8.d) Iterables.getLast(this.f4947a)).f82871d;
        if (j12 == -9223372036854775807L || j10 >= j12) {
            return Long.MIN_VALUE;
        }
        return j12;
    }

    @Override // b8.a
    public long getPreviousCueChangeTimeUs(long j10) {
        if (this.f4947a.isEmpty() || j10 < ((v8.d) this.f4947a.get(0)).f82869b) {
            return -9223372036854775807L;
        }
        for (int i10 = 1; i10 < this.f4947a.size(); i10++) {
            long j11 = ((v8.d) this.f4947a.get(i10)).f82869b;
            if (j10 == j11) {
                return j11;
            }
            if (j10 < j11) {
                v8.d dVar = (v8.d) this.f4947a.get(i10 - 1);
                long j12 = dVar.f82871d;
                return (j12 == -9223372036854775807L || j12 > j10) ? dVar.f82869b : j12;
            }
        }
        v8.d dVar2 = (v8.d) Iterables.getLast(this.f4947a);
        long j13 = dVar2.f82871d;
        return (j13 == -9223372036854775807L || j10 < j13) ? dVar2.f82869b : j13;
    }
}
