package io.bidmachine.media3.exoplayer;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f59956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f59957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f59958c;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f59959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f59960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f59961c;

        public l3 build() {
            return new l3(this);
        }

        public b setLastRebufferRealtimeMs(long j10) {
            Assertions.checkArgument(j10 >= 0 || j10 == -9223372036854775807L);
            this.f59961c = j10;
            return this;
        }

        public b setPlaybackPositionUs(long j10) {
            this.f59959a = j10;
            return this;
        }

        public b setPlaybackSpeed(float f10) {
            Assertions.checkArgument(f10 > 0.0f || f10 == -3.4028235E38f);
            this.f59960b = f10;
            return this;
        }

        public b() {
            this.f59959a = -9223372036854775807L;
            this.f59960b = -3.4028235E38f;
            this.f59961c = -9223372036854775807L;
        }

        private b(l3 l3Var) {
            this.f59959a = l3Var.f59956a;
            this.f59960b = l3Var.f59957b;
            this.f59961c = l3Var.f59958c;
        }
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l3)) {
            return false;
        }
        l3 l3Var = (l3) obj;
        return this.f59956a == l3Var.f59956a && this.f59957b == l3Var.f59957b && this.f59958c == l3Var.f59958c;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f59956a), Float.valueOf(this.f59957b), Long.valueOf(this.f59958c));
    }

    public boolean rebufferedSince(long j10) {
        long j11 = this.f59958c;
        return (j11 == -9223372036854775807L || j10 == -9223372036854775807L || j11 < j10) ? false : true;
    }

    private l3(b bVar) {
        this.f59956a = bVar.f59959a;
        this.f59957b = bVar.f59960b;
        this.f59958c = bVar.f59961c;
    }
}
