package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import io.bidmachine.util.ColorUtils;
import io.bidmachine.util.MathUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f64151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f64152b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f64154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f64155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f64156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final InterfaceC0880a f64157e;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.i$a$a, reason: collision with other inner class name */
        public interface InterfaceC0880a {

            /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.i$a$a$a, reason: collision with other inner class name */
            public static final class C0881a implements InterfaceC0880a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0881a f64158a = new C0881a();

                private C0881a() {
                }

                @Override // io.bidmachine.rendering.internal.meanbackground.i.a.InterfaceC0880a
                public int a(int i10, int i11, int i12, int i13, int i14) {
                    return kotlin.math.b.roundToInt(MathUtils.lerp(i13, i14, (i10 * i11) / (i12 * i12)));
                }
            }

            int a(int i10, int i11, int i12, int i13, int i14);
        }

        public a(int i10, int i11, int i12, int i13, InterfaceC0880a samplingStrategy) {
            Intrinsics.checkNotNullParameter(samplingStrategy, "samplingStrategy");
            this.f64153a = i10;
            this.f64154b = i11;
            this.f64155c = i12;
            this.f64156d = i13;
            this.f64157e = samplingStrategy;
        }

        public final int a() {
            return this.f64153a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f64153a == aVar.f64153a && this.f64154b == aVar.f64154b && this.f64155c == aVar.f64155c && this.f64156d == aVar.f64156d && Intrinsics.areEqual(this.f64157e, aVar.f64157e);
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.f64153a) * 31) + Integer.hashCode(this.f64154b)) * 31) + Integer.hashCode(this.f64155c)) * 31) + Integer.hashCode(this.f64156d)) * 31) + this.f64157e.hashCode();
        }

        public String toString() {
            return "Config(defaultColor=" + this.f64153a + ", maxDimensionPx=" + this.f64154b + ", minSampleStepPx=" + this.f64155c + ", maxSampleStepPx=" + this.f64156d + ", samplingStrategy=" + this.f64157e + ')';
        }

        public final int a(Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            return this.f64157e.a(rect.width(), rect.height(), this.f64154b, this.f64155c, this.f64156d);
        }
    }

    public i(a config, m pixelsExtractor) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pixelsExtractor, "pixelsExtractor");
        this.f64151a = config;
        this.f64152b = pixelsExtractor;
    }

    public final int a(Bitmap bitmap, Rect rect) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Rect rectClampRect = io.bidmachine.util.a.f64833a.clampRect(bitmap, rect);
        if (rectClampRect == null) {
            return this.f64151a.a();
        }
        return ColorUtils.f64792a.avg(this.f64152b.a(bitmap, rectClampRect), bitmap.hasAlpha(), this.f64151a.a(rectClampRect));
    }
}
