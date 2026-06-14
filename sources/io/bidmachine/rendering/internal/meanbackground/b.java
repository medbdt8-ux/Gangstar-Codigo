package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f64087a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f64089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f64090c;

        public a(int i10, int i11, d samplingStrategy) {
            Intrinsics.checkNotNullParameter(samplingStrategy, "samplingStrategy");
            this.f64088a = i10;
            this.f64089b = i11;
            this.f64090c = samplingStrategy;
        }

        public final int a(Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            return this.f64090c.a(rect.width(), rect.height(), this.f64088a);
        }

        public final int b(Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            return this.f64090c.a(rect.width(), rect.height(), this.f64089b);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f64088a == aVar.f64088a && this.f64089b == aVar.f64089b && Intrinsics.areEqual(this.f64090c, aVar.f64090c);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f64088a) * 31) + Integer.hashCode(this.f64089b)) * 31) + this.f64090c.hashCode();
        }

        public String toString() {
            return "Config(maxOffsetPx=" + this.f64088a + ", maxSampleSizePx=" + this.f64089b + ", samplingStrategy=" + this.f64090c + ')';
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.b$b, reason: collision with other inner class name */
    public enum EnumC0878b {
        TopLeft,
        TopRight,
        BottomLeft,
        BottomRight
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64096a;

        static {
            int[] iArr = new int[EnumC0878b.values().length];
            try {
                iArr[EnumC0878b.TopLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0878b.TopRight.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0878b.BottomLeft.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0878b.BottomRight.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f64096a = iArr;
        }
    }

    public b(a config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f64087a = config;
    }

    public final List a(Rect contentBounds) {
        Intrinsics.checkNotNullParameter(contentBounds, "contentBounds");
        if (contentBounds.isEmpty()) {
            return b0.emptyList();
        }
        EnumC0878b[] enumC0878bArrValues = EnumC0878b.values();
        ArrayList arrayList = new ArrayList(enumC0878bArrValues.length);
        for (EnumC0878b enumC0878b : enumC0878bArrValues) {
            arrayList.add(a(enumC0878b, contentBounds, this.f64087a.a(contentBounds), this.f64087a.b(contentBounds)));
        }
        return arrayList;
    }

    private final Rect a(EnumC0878b enumC0878b, Rect rect, int i10, int i11) {
        int i12 = c.f64096a[enumC0878b.ordinal()];
        if (i12 == 1) {
            int i13 = rect.left + i10;
            int i14 = rect.top + i10;
            return new Rect(i13, i14, i13 + i11, i11 + i14);
        }
        if (i12 == 2) {
            int i15 = rect.right - i10;
            int i16 = rect.top + i10;
            return new Rect(i15 - i11, i16, i15, i11 + i16);
        }
        if (i12 == 3) {
            int i17 = rect.left + i10;
            int i18 = rect.bottom - i10;
            return new Rect(i17, i18 - i11, i11 + i17, i18);
        }
        if (i12 == 4) {
            int i19 = rect.right - i10;
            int i20 = rect.bottom - i10;
            return new Rect(i19 - i11, i20 - i11, i19, i20);
        }
        throw new NoWhenBranchMatchedException();
    }
}
