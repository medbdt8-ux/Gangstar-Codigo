package io.odeeo.internal.k;

import io.odeeo.internal.i.a;
import io.odeeo.internal.i.i;
import io.odeeo.internal.i.m;
import io.odeeo.internal.i.p;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends io.odeeo.internal.i.a {

    public static final class b implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p f72728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final m.a f72730c;

        public final long a(i iVar) throws IOException {
            while (iVar.getPeekPosition() < iVar.getLength() - 6 && !m.checkFrameHeaderFromPeek(iVar, this.f72728a, this.f72729b, this.f72730c)) {
                iVar.advancePeekPosition(1);
            }
            if (iVar.getPeekPosition() < iVar.getLength() - 6) {
                return this.f72730c.f72538a;
            }
            iVar.advancePeekPosition((int) (iVar.getLength() - iVar.getPeekPosition()));
            return this.f72728a.f72551j;
        }

        @Override // io.odeeo.internal.i.a.f
        public /* bridge */ /* synthetic */ void onSeekFinished() {
            super.onSeekFinished();
        }

        @Override // io.odeeo.internal.i.a.f
        public a.e searchForTimestamp(i iVar, long j10) throws IOException {
            long position = iVar.getPosition();
            long jA = a(iVar);
            long peekPosition = iVar.getPeekPosition();
            iVar.advancePeekPosition(Math.max(6, this.f72728a.f72544c));
            long jA2 = a(iVar);
            return (jA > j10 || jA2 <= j10) ? jA2 <= j10 ? a.e.underestimatedResult(jA2, iVar.getPeekPosition()) : a.e.overestimatedResult(jA, position) : a.e.targetFoundResult(peekPosition);
        }

        public b(p pVar, int i10) {
            this.f72728a = pVar;
            this.f72729b = i10;
            this.f72730c = new m.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(final p pVar, int i10, long j10, long j11) {
        super(new a.d() { // from class: jb.a
            @Override // io.odeeo.internal.i.a.d
            public final long timeUsToTargetTime(long j12) {
                return pVar.getSampleNumber(j12);
            }
        }, new b(pVar, i10), pVar.getDurationUs(), 0L, pVar.f72551j, j10, j11, pVar.getApproxBytesPerFrame(), Math.max(6, pVar.f72544c));
        Objects.requireNonNull(pVar);
    }
}
