package io.bidmachine.rendering.internal.meanbackground;

import io.bidmachine.util.ColorUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f64097a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Integer f64098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f64099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f64100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f64101d;

        public a(Integer num, float f10, float f11, float f12) {
            this.f64098a = num;
            this.f64099b = f10;
            this.f64100c = f11;
            this.f64101d = f12;
        }

        public final float a() {
            return this.f64099b;
        }

        public final Integer b() {
            return this.f64098a;
        }

        public final float c() {
            return this.f64101d;
        }

        public final float d() {
            return this.f64100c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f64098a, aVar.f64098a) && Float.compare(this.f64099b, aVar.f64099b) == 0 && Float.compare(this.f64100c, aVar.f64100c) == 0 && Float.compare(this.f64101d, aVar.f64101d) == 0;
        }

        public int hashCode() {
            Integer num = this.f64098a;
            return ((((((num == null ? 0 : num.hashCode()) * 31) + Float.hashCode(this.f64099b)) * 31) + Float.hashCode(this.f64100c)) * 31) + Float.hashCode(this.f64101d);
        }

        public String toString() {
            return "Config(backgroundColor=" + this.f64098a + ", alphaThreshold=" + this.f64099b + ", tolerance=" + this.f64100c + ", brightnessThreshold=" + this.f64101d + ')';
        }
    }

    public c(a config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f64097a = config;
    }

    public final boolean a(int i10, boolean z10) {
        return !(z10 && this.f64097a.b() == null) ? this.f64097a.b() == null ? ColorUtils.f64792a.brightness(i10) < this.f64097a.c() : ColorUtils.f64792a.dist(i10, this.f64097a.b().intValue()) <= this.f64097a.d() : ColorUtils.f64792a.alphaNormalized(i10) <= this.f64097a.a();
    }
}
