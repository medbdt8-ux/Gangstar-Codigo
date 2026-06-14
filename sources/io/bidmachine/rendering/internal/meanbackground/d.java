package io.bidmachine.rendering.internal.meanbackground;

/* JADX INFO: loaded from: classes9.dex */
public interface d {

    public static final class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64102a;

        public a(int i10) {
            this.f64102a = i10;
        }

        public int a() {
            return this.f64102a;
        }

        @Override // io.bidmachine.rendering.internal.meanbackground.d
        public int a(int i10, int i11, int i12) {
            return kotlin.ranges.m.coerceIn((int) (i12 * (Math.min(i10, i11) / a())), 1, Math.max(1, i12));
        }
    }

    int a(int i10, int i11, int i12);
}
