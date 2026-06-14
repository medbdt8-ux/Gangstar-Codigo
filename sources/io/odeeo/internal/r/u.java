package io.odeeo.internal.r;

import io.odeeo.internal.i.a;
import io.odeeo.internal.s0.g0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class u extends io.odeeo.internal.i.a {

    public static final class b implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.s0.e0 f74557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.s0.x f74558b;

        public final a.e a(io.odeeo.internal.s0.x xVar, long j10, long j11) {
            int position = -1;
            int position2 = -1;
            long j12 = -9223372036854775807L;
            while (xVar.bytesLeft() >= 4) {
                if (u.b(xVar.getData(), xVar.getPosition()) != 442) {
                    xVar.skipBytes(1);
                } else {
                    xVar.skipBytes(4);
                    long scrValueFromPack = v.readScrValueFromPack(xVar);
                    if (scrValueFromPack != -9223372036854775807L) {
                        long jAdjustTsTimestamp = this.f74557a.adjustTsTimestamp(scrValueFromPack);
                        if (jAdjustTsTimestamp > j10) {
                            return j12 == -9223372036854775807L ? a.e.overestimatedResult(jAdjustTsTimestamp, j11) : a.e.targetFoundResult(j11 + ((long) position2));
                        }
                        if (100000 + jAdjustTsTimestamp > j10) {
                            return a.e.targetFoundResult(j11 + ((long) xVar.getPosition()));
                        }
                        position2 = xVar.getPosition();
                        j12 = jAdjustTsTimestamp;
                    }
                    a(xVar);
                    position = xVar.getPosition();
                }
            }
            return j12 != -9223372036854775807L ? a.e.underestimatedResult(j12, j11 + ((long) position)) : a.e.f72473d;
        }

        @Override // io.odeeo.internal.i.a.f
        public void onSeekFinished() {
            this.f74558b.reset(g0.f74886f);
        }

        @Override // io.odeeo.internal.i.a.f
        public a.e searchForTimestamp(io.odeeo.internal.i.i iVar, long j10) throws IOException {
            long position = iVar.getPosition();
            int iMin = (int) Math.min(20000L, iVar.getLength() - position);
            this.f74558b.reset(iMin);
            iVar.peekFully(this.f74558b.getData(), 0, iMin);
            return a(this.f74558b, j10, position);
        }

        public b(io.odeeo.internal.s0.e0 e0Var) {
            this.f74557a = e0Var;
            this.f74558b = new io.odeeo.internal.s0.x();
        }

        public static void a(io.odeeo.internal.s0.x xVar) {
            int iB;
            int iLimit = xVar.limit();
            if (xVar.bytesLeft() < 10) {
                xVar.setPosition(iLimit);
                return;
            }
            xVar.skipBytes(9);
            int unsignedByte = xVar.readUnsignedByte() & 7;
            if (xVar.bytesLeft() < unsignedByte) {
                xVar.setPosition(iLimit);
                return;
            }
            xVar.skipBytes(unsignedByte);
            if (xVar.bytesLeft() >= 4) {
                if (u.b(xVar.getData(), xVar.getPosition()) == 443) {
                    xVar.skipBytes(4);
                    int unsignedShort = xVar.readUnsignedShort();
                    if (xVar.bytesLeft() < unsignedShort) {
                        xVar.setPosition(iLimit);
                        return;
                    }
                    xVar.skipBytes(unsignedShort);
                }
                while (xVar.bytesLeft() >= 4 && (iB = u.b(xVar.getData(), xVar.getPosition())) != 442 && iB != 441 && (iB >>> 8) == 1) {
                    xVar.skipBytes(4);
                    if (xVar.bytesLeft() < 2) {
                        xVar.setPosition(iLimit);
                        return;
                    }
                    xVar.setPosition(Math.min(xVar.limit(), xVar.getPosition() + xVar.readUnsignedShort()));
                }
                return;
            }
            xVar.setPosition(iLimit);
        }
    }

    public u(io.odeeo.internal.s0.e0 e0Var, long j10, long j11) {
        super(new a.b(), new b(e0Var), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    public static int b(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
