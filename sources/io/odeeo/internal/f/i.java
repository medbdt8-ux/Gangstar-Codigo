package io.odeeo.internal.f;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.work.WorkRequest;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final a f71698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f71699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f71700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f71701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f71702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f71703f;

    @RequiresApi(19)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioTrack f71704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AudioTimestamp f71705b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f71706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f71707d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f71708e;

        public a(AudioTrack audioTrack) {
            this.f71704a = audioTrack;
        }

        public long getTimestampPositionFrames() {
            return this.f71708e;
        }

        public long getTimestampSystemTimeUs() {
            return this.f71705b.nanoTime / 1000;
        }

        public boolean maybeUpdateTimestamp() {
            boolean timestamp = this.f71704a.getTimestamp(this.f71705b);
            if (timestamp) {
                long j10 = this.f71705b.framePosition;
                if (this.f71707d > j10) {
                    this.f71706c++;
                }
                this.f71707d = j10;
                this.f71708e = j10 + (this.f71706c << 32);
            }
            return timestamp;
        }
    }

    public i(AudioTrack audioTrack) {
        if (g0.f74881a >= 19) {
            this.f71698a = new a(audioTrack);
            reset();
        } else {
            this.f71698a = null;
            a(3);
        }
    }

    public final void a(int i10) {
        this.f71699b = i10;
        if (i10 == 0) {
            this.f71702e = 0L;
            this.f71703f = -1L;
            this.f71700c = System.nanoTime() / 1000;
            this.f71701d = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (i10 == 1) {
            this.f71701d = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f71701d = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f71701d = 500000L;
        }
    }

    public void acceptTimestamp() {
        if (this.f71699b == 4) {
            reset();
        }
    }

    @TargetApi(19)
    public long getTimestampPositionFrames() {
        a aVar = this.f71698a;
        if (aVar != null) {
            return aVar.getTimestampPositionFrames();
        }
        return -1L;
    }

    @TargetApi(19)
    public long getTimestampSystemTimeUs() {
        a aVar = this.f71698a;
        if (aVar != null) {
            return aVar.getTimestampSystemTimeUs();
        }
        return -9223372036854775807L;
    }

    public boolean hasAdvancingTimestamp() {
        return this.f71699b == 2;
    }

    public boolean hasTimestamp() {
        int i10 = this.f71699b;
        return i10 == 1 || i10 == 2;
    }

    @TargetApi(19)
    public boolean maybePollTimestamp(long j10) {
        a aVar = this.f71698a;
        if (aVar == null || j10 - this.f71702e < this.f71701d) {
            return false;
        }
        this.f71702e = j10;
        boolean zMaybeUpdateTimestamp = aVar.maybeUpdateTimestamp();
        int i10 = this.f71699b;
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
            } else if (this.f71698a.getTimestampPositionFrames() > this.f71703f) {
                a(2);
            }
        } else if (zMaybeUpdateTimestamp) {
            if (this.f71698a.getTimestampSystemTimeUs() < this.f71700c) {
                return false;
            }
            this.f71703f = this.f71698a.getTimestampPositionFrames();
            a(1);
        } else if (j10 - this.f71700c > 500000) {
            a(3);
        }
        return zMaybeUpdateTimestamp;
    }

    public void rejectTimestamp() {
        a(4);
    }

    public void reset() {
        if (this.f71698a != null) {
            a(0);
        }
    }
}
