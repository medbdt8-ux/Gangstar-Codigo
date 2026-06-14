package io.odeeo.internal.r;

import androidx.media3.extractor.ts.TsExtractor;
import io.odeeo.internal.i.a;
import io.odeeo.internal.s0.g0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class a0 extends io.odeeo.internal.i.a {

    public static final class a implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.s0.e0 f74237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.s0.x f74238b = new io.odeeo.internal.s0.x();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f74239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f74240d;

        public a(int i10, io.odeeo.internal.s0.e0 e0Var, int i11) {
            this.f74239c = i10;
            this.f74237a = e0Var;
            this.f74240d = i11;
        }

        public final a.e a(io.odeeo.internal.s0.x xVar, long j10, long j11) {
            int iFindSyncBytePosition;
            int iFindSyncBytePosition2;
            int iLimit = xVar.limit();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (xVar.bytesLeft() >= 188 && (iFindSyncBytePosition2 = (iFindSyncBytePosition = e0.findSyncBytePosition(xVar.getData(), xVar.getPosition(), iLimit)) + TsExtractor.TS_PACKET_SIZE) <= iLimit) {
                long pcrFromPacket = e0.readPcrFromPacket(xVar, iFindSyncBytePosition, this.f74239c);
                if (pcrFromPacket != -9223372036854775807L) {
                    long jAdjustTsTimestamp = this.f74237a.adjustTsTimestamp(pcrFromPacket);
                    if (jAdjustTsTimestamp > j10) {
                        return j14 == -9223372036854775807L ? a.e.overestimatedResult(jAdjustTsTimestamp, j11) : a.e.targetFoundResult(j11 + j13);
                    }
                    if (100000 + jAdjustTsTimestamp > j10) {
                        return a.e.targetFoundResult(j11 + ((long) iFindSyncBytePosition));
                    }
                    j13 = iFindSyncBytePosition;
                    j14 = jAdjustTsTimestamp;
                }
                xVar.setPosition(iFindSyncBytePosition2);
                j12 = iFindSyncBytePosition2;
            }
            return j14 != -9223372036854775807L ? a.e.underestimatedResult(j14, j11 + j12) : a.e.f72473d;
        }

        @Override // io.odeeo.internal.i.a.f
        public void onSeekFinished() {
            this.f74238b.reset(g0.f74886f);
        }

        @Override // io.odeeo.internal.i.a.f
        public a.e searchForTimestamp(io.odeeo.internal.i.i iVar, long j10) throws IOException {
            long position = iVar.getPosition();
            int iMin = (int) Math.min(this.f74240d, iVar.getLength() - position);
            this.f74238b.reset(iMin);
            iVar.peekFully(this.f74238b.getData(), 0, iMin);
            return a(this.f74238b, j10, position);
        }
    }

    public a0(io.odeeo.internal.s0.e0 e0Var, long j10, long j11, int i10, int i11) {
        super(new a.b(), new a(i10, e0Var, i11), j10, 0L, j10 + 1, 0L, j11, 188L, 940);
    }
}
