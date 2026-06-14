package v;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Bitmap.Config f82781e = Bitmap.Config.RGB_565;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f82782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f82783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap.Config f82784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f82785d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f82786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f82787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f82788c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f82789d;

        public a(int i10) {
            this(i10, i10);
        }

        d a() {
            return new d(this.f82786a, this.f82787b, this.f82788c, this.f82789d);
        }

        Bitmap.Config b() {
            return this.f82788c;
        }

        public a setConfig(@Nullable Bitmap.Config config) {
            this.f82788c = config;
            return this;
        }

        public a setWeight(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Weight must be > 0");
            }
            this.f82789d = i10;
            return this;
        }

        public a(int i10, int i11) {
            this.f82789d = 1;
            if (i10 <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            }
            if (i11 <= 0) {
                throw new IllegalArgumentException("Height must be > 0");
            }
            this.f82786a = i10;
            this.f82787b = i11;
        }
    }

    d(int i10, int i11, Bitmap.Config config, int i12) {
        this.f82784c = (Bitmap.Config) Preconditions.checkNotNull(config, "Config must not be null");
        this.f82782a = i10;
        this.f82783b = i11;
        this.f82785d = i12;
    }

    Bitmap.Config a() {
        return this.f82784c;
    }

    int b() {
        return this.f82783b;
    }

    int c() {
        return this.f82785d;
    }

    int d() {
        return this.f82782a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f82783b == dVar.f82783b && this.f82782a == dVar.f82782a && this.f82785d == dVar.f82785d && this.f82784c == dVar.f82784c;
    }

    public int hashCode() {
        return (((((this.f82782a * 31) + this.f82783b) * 31) + this.f82784c.hashCode()) * 31) + this.f82785d;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f82782a + ", height=" + this.f82783b + ", config=" + this.f82784c + ", weight=" + this.f82785d + '}';
    }
}
