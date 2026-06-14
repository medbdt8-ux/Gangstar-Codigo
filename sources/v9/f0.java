package v9;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f82912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f82913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f82914c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f82915a = 0.5f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f82916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f82917c;

        @NotNull
        public final f0 build() {
            return new f0(this.f82915a, this.f82916b, this.f82917c);
        }

        @NotNull
        public final a setIgnoreOverlap(boolean z10) {
            this.f82917c = z10;
            return this;
        }

        @NotNull
        public final a setIgnoreWindowFocus(boolean z10) {
            this.f82916b = z10;
            return this;
        }

        @NotNull
        public final a setVisibilityPercent(float f10) {
            this.f82915a = f10;
            return this;
        }
    }

    public f0() {
        this(0.0f, false, false, 7, null);
    }

    public final float getVisibilityPercent() {
        return this.f82912a;
    }

    public final boolean isIgnoreOverlap() {
        return this.f82914c;
    }

    public final boolean isIgnoreWindowFocus() {
        return this.f82913b;
    }

    public f0(float f10, boolean z10, boolean z11) {
        this.f82912a = f10;
        this.f82913b = z10;
        this.f82914c = z11;
    }

    public /* synthetic */ f0(float f10, boolean z10, boolean z11, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? 0.5f : f10, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11);
    }
}
