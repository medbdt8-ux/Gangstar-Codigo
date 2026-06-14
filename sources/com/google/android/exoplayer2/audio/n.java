package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f21564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f21566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f21567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f21568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f21569f;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f21570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f21571b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f21572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f21573d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f21574e;

        public a(AudioTrack audioTrack) {
            this.f21570a = audioTrack;
        }

        public long getTimestampPositionFrames() {
            return this.f21574e;
        }

        public long getTimestampSystemTimeUs() {
            return this.f21571b.nanoTime / 1000;
        }

        public boolean maybeUpdateTimestamp() {
            boolean timestamp = this.f21570a.getTimestamp(this.f21571b);
            if (timestamp) {
                long j10 = this.f21571b.framePosition;
                if (this.f21573d > j10) {
                    this.f21572c++;
                }
                this.f21573d = j10;
                this.f21574e = j10 + (this.f21572c << 32);
            }
            return timestamp;
        }
    }

    public n(AudioTrack audioTrack) {
        if (Util.f25287a >= 19) {
            this.f21564a = new a(audioTrack);
            reset();
        } else {
            this.f21564a = null;
            a(3);
        }
    }

    private void a(int i10) {
        this.f21565b = i10;
        if (i10 == 0) {
            this.f21568e = 0L;
            this.f21569f = -1L;
            this.f21566c = System.nanoTime() / 1000;
            this.f21567d = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (i10 == 1) {
            this.f21567d = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f21567d = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f21567d = 500000L;
        }
    }

    public void acceptTimestamp() {
        if (this.f21565b == 4) {
            reset();
        }
    }

    @TargetApi(19)
    public long getTimestampPositionFrames() {
        a aVar = this.f21564a;
        if (aVar != null) {
            return aVar.getTimestampPositionFrames();
        }
        return -1L;
    }

    @TargetApi(19)
    public long getTimestampSystemTimeUs() {
        a aVar = this.f21564a;
        if (aVar != null) {
            return aVar.getTimestampSystemTimeUs();
        }
        return -9223372036854775807L;
    }

    public boolean hasAdvancingTimestamp() {
        return this.f21565b == 2;
    }

    public boolean hasTimestamp() {
        int i10 = this.f21565b;
        return i10 == 1 || i10 == 2;
    }

    @TargetApi(19)
    public boolean maybePollTimestamp(long j10) {
        a aVar = this.f21564a;
        if (aVar == null || j10 - this.f21568e < this.f21567d) {
            return false;
        }
        this.f21568e = j10;
        boolean zMaybeUpdateTimestamp = aVar.maybeUpdateTimestamp();
        int i10 = this.f21565b;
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
            } else if (this.f21564a.getTimestampPositionFrames() > this.f21569f) {
                a(2);
            }
        } else if (zMaybeUpdateTimestamp) {
            if (this.f21564a.getTimestampSystemTimeUs() < this.f21566c) {
                return false;
            }
            this.f21569f = this.f21564a.getTimestampPositionFrames();
            a(1);
        } else if (j10 - this.f21566c > 500000) {
            a(3);
        }
        return zMaybeUpdateTimestamp;
    }

    public void rejectTimestamp() {
        a(4);
    }

    public void reset() {
        if (this.f21564a != null) {
            a(0);
        }
    }
}
