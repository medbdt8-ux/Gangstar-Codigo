package io.bidmachine.media3.exoplayer.audio;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f58838d = new C0838b().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f58839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f58841c;

    /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.audio.b$b, reason: collision with other inner class name */
    public static final class C0838b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f58842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f58843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f58844c;

        public C0838b() {
        }

        public b build() {
            if (this.f58842a || !(this.f58843b || this.f58844c)) {
                return new b(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        public C0838b setIsFormatSupported(boolean z10) {
            this.f58842a = z10;
            return this;
        }

        public C0838b setIsGaplessSupported(boolean z10) {
            this.f58843b = z10;
            return this;
        }

        public C0838b setIsSpeedChangeSupported(boolean z10) {
            this.f58844c = z10;
            return this;
        }

        public C0838b(b bVar) {
            this.f58842a = bVar.f58839a;
            this.f58843b = bVar.f58840b;
            this.f58844c = bVar.f58841c;
        }
    }

    public C0838b buildUpon() {
        return new C0838b(this);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f58839a == bVar.f58839a && this.f58840b == bVar.f58840b && this.f58841c == bVar.f58841c;
    }

    public int hashCode() {
        return ((this.f58839a ? 1 : 0) << 2) + ((this.f58840b ? 1 : 0) << 1) + (this.f58841c ? 1 : 0);
    }

    private b(C0838b c0838b) {
        this.f58839a = c0838b.f58842a;
        this.f58840b = c0838b.f58843b;
        this.f58841c = c0838b.f58844c;
    }
}
