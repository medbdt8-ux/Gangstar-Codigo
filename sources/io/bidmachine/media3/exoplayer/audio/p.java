package io.bidmachine.media3.exoplayer.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.work.WorkRequest;

/* JADX INFO: loaded from: classes9.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f58884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f58886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f58887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f58888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f58889f;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f58890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f58891b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f58892c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f58893d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f58894e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f58895f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f58896g;

        public a(AudioTrack audioTrack) {
            this.f58890a = audioTrack;
        }

        public void expectTimestampFramePositionReset() {
            this.f58895f = true;
        }

        public long getTimestampPositionFrames() {
            return this.f58894e;
        }

        public long getTimestampSystemTimeUs() {
            return this.f58891b.nanoTime / 1000;
        }

        public boolean maybeUpdateTimestamp() {
            boolean timestamp = this.f58890a.getTimestamp(this.f58891b);
            if (timestamp) {
                long j10 = this.f58891b.framePosition;
                long j11 = this.f58893d;
                if (j11 > j10) {
                    if (this.f58895f) {
                        this.f58896g += j11;
                        this.f58895f = false;
                    } else {
                        this.f58892c++;
                    }
                }
                this.f58893d = j10;
                this.f58894e = j10 + this.f58896g + (this.f58892c << 32);
            }
            return timestamp;
        }
    }

    public p(AudioTrack audioTrack) {
        this.f58884a = new a(audioTrack);
        reset();
    }

    private void a(int i10) {
        this.f58885b = i10;
        if (i10 == 0) {
            this.f58888e = 0L;
            this.f58889f = -1L;
            this.f58886c = System.nanoTime() / 1000;
            this.f58887d = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (i10 == 1) {
            this.f58887d = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f58887d = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f58887d = 500000L;
        }
    }

    public void acceptTimestamp() {
        if (this.f58885b == 4) {
            reset();
        }
    }

    public void expectTimestampFramePositionReset() {
        a aVar = this.f58884a;
        if (aVar != null) {
            aVar.expectTimestampFramePositionReset();
        }
    }

    public long getTimestampPositionFrames() {
        a aVar = this.f58884a;
        if (aVar != null) {
            return aVar.getTimestampPositionFrames();
        }
        return -1L;
    }

    public long getTimestampSystemTimeUs() {
        a aVar = this.f58884a;
        if (aVar != null) {
            return aVar.getTimestampSystemTimeUs();
        }
        return -9223372036854775807L;
    }

    public boolean hasAdvancingTimestamp() {
        return this.f58885b == 2;
    }

    public boolean hasTimestamp() {
        int i10 = this.f58885b;
        return i10 == 1 || i10 == 2;
    }

    public boolean maybePollTimestamp(long j10) {
        a aVar = this.f58884a;
        if (aVar == null || j10 - this.f58888e < this.f58887d) {
            return false;
        }
        this.f58888e = j10;
        boolean zMaybeUpdateTimestamp = aVar.maybeUpdateTimestamp();
        int i10 = this.f58885b;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zMaybeUpdateTimestamp) {
                        reset();
                    }
                } else if (!zMaybeUpdateTimestamp) {
                    reset();
                }
            } else if (!zMaybeUpdateTimestamp) {
                reset();
            } else if (this.f58884a.getTimestampPositionFrames() > this.f58889f) {
                a(2);
            }
        } else if (zMaybeUpdateTimestamp) {
            if (this.f58884a.getTimestampSystemTimeUs() < this.f58886c) {
                return false;
            }
            this.f58889f = this.f58884a.getTimestampPositionFrames();
            a(1);
        } else if (j10 - this.f58886c > 500000) {
            a(3);
        }
        return zMaybeUpdateTimestamp;
    }

    public void rejectTimestamp() {
        a(4);
    }

    public void reset() {
        if (this.f58884a != null) {
            a(0);
        }
    }
}
