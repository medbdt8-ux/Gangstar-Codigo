package z2;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f83460s = new C1140b().setText("").build();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final g.a f83461t = new g.a() { // from class: z2.a
        @Override // com.google.android.exoplayer2.g.a
        public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
            return b.b(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f83462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f83463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f83464c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bitmap f83465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f83466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f83467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f83468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f83469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f83470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f83471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f83472l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f83473m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f83474n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f83475o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f83476p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f83477q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f83478r;

    /* JADX INFO: renamed from: z2.b$b, reason: collision with other inner class name */
    public static final class C1140b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f83479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f83480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Layout.Alignment f83481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Layout.Alignment f83482d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f83483e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f83484f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f83485g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f83486h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f83487i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f83488j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f83489k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f83490l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f83491m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f83492n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f83493o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f83494p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f83495q;

        public b build() {
            return new b(this.f83479a, this.f83481c, this.f83482d, this.f83480b, this.f83483e, this.f83484f, this.f83485g, this.f83486h, this.f83487i, this.f83488j, this.f83489k, this.f83490l, this.f83491m, this.f83492n, this.f83493o, this.f83494p, this.f83495q);
        }

        public C1140b clearWindowColor() {
            this.f83492n = false;
            return this;
        }

        @Nullable
        public Bitmap getBitmap() {
            return this.f83480b;
        }

        public float getBitmapHeight() {
            return this.f83491m;
        }

        public float getLine() {
            return this.f83483e;
        }

        public int getLineAnchor() {
            return this.f83485g;
        }

        public int getLineType() {
            return this.f83484f;
        }

        public float getPosition() {
            return this.f83486h;
        }

        public int getPositionAnchor() {
            return this.f83487i;
        }

        public float getSize() {
            return this.f83490l;
        }

        @Nullable
        public CharSequence getText() {
            return this.f83479a;
        }

        @Nullable
        public Layout.Alignment getTextAlignment() {
            return this.f83481c;
        }

        public float getTextSize() {
            return this.f83489k;
        }

        public int getTextSizeType() {
            return this.f83488j;
        }

        public int getVerticalType() {
            return this.f83494p;
        }

        @ColorInt
        public int getWindowColor() {
            return this.f83493o;
        }

        public boolean isWindowColorSet() {
            return this.f83492n;
        }

        public C1140b setBitmap(Bitmap bitmap) {
            this.f83480b = bitmap;
            return this;
        }

        public C1140b setBitmapHeight(float f10) {
            this.f83491m = f10;
            return this;
        }

        public C1140b setLine(float f10, int i10) {
            this.f83483e = f10;
            this.f83484f = i10;
            return this;
        }

        public C1140b setLineAnchor(int i10) {
            this.f83485g = i10;
            return this;
        }

        public C1140b setMultiRowAlignment(@Nullable Layout.Alignment alignment) {
            this.f83482d = alignment;
            return this;
        }

        public C1140b setPosition(float f10) {
            this.f83486h = f10;
            return this;
        }

        public C1140b setPositionAnchor(int i10) {
            this.f83487i = i10;
            return this;
        }

        public C1140b setShearDegrees(float f10) {
            this.f83495q = f10;
            return this;
        }

        public C1140b setSize(float f10) {
            this.f83490l = f10;
            return this;
        }

        public C1140b setText(CharSequence charSequence) {
            this.f83479a = charSequence;
            return this;
        }

        public C1140b setTextAlignment(@Nullable Layout.Alignment alignment) {
            this.f83481c = alignment;
            return this;
        }

        public C1140b setTextSize(float f10, int i10) {
            this.f83489k = f10;
            this.f83488j = i10;
            return this;
        }

        public C1140b setVerticalType(int i10) {
            this.f83494p = i10;
            return this;
        }

        public C1140b setWindowColor(@ColorInt int i10) {
            this.f83493o = i10;
            this.f83492n = true;
            return this;
        }

        public C1140b() {
            this.f83479a = null;
            this.f83480b = null;
            this.f83481c = null;
            this.f83482d = null;
            this.f83483e = -3.4028235E38f;
            this.f83484f = Integer.MIN_VALUE;
            this.f83485g = Integer.MIN_VALUE;
            this.f83486h = -3.4028235E38f;
            this.f83487i = Integer.MIN_VALUE;
            this.f83488j = Integer.MIN_VALUE;
            this.f83489k = -3.4028235E38f;
            this.f83490l = -3.4028235E38f;
            this.f83491m = -3.4028235E38f;
            this.f83492n = false;
            this.f83493o = ViewCompat.MEASURED_STATE_MASK;
            this.f83494p = Integer.MIN_VALUE;
        }

        private C1140b(b bVar) {
            this.f83479a = bVar.f83462a;
            this.f83480b = bVar.f83465e;
            this.f83481c = bVar.f83463b;
            this.f83482d = bVar.f83464c;
            this.f83483e = bVar.f83466f;
            this.f83484f = bVar.f83467g;
            this.f83485g = bVar.f83468h;
            this.f83486h = bVar.f83469i;
            this.f83487i = bVar.f83470j;
            this.f83488j = bVar.f83475o;
            this.f83489k = bVar.f83476p;
            this.f83490l = bVar.f83471k;
            this.f83491m = bVar.f83472l;
            this.f83492n = bVar.f83473m;
            this.f83493o = bVar.f83474n;
            this.f83494p = bVar.f83477q;
            this.f83495q = bVar.f83478r;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b b(Bundle bundle) {
        C1140b c1140b = new C1140b();
        CharSequence charSequence = bundle.getCharSequence(c(0));
        if (charSequence != null) {
            c1140b.setText(charSequence);
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(c(1));
        if (alignment != null) {
            c1140b.setTextAlignment(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(c(2));
        if (alignment2 != null) {
            c1140b.setMultiRowAlignment(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(c(3));
        if (bitmap != null) {
            c1140b.setBitmap(bitmap);
        }
        if (bundle.containsKey(c(4)) && bundle.containsKey(c(5))) {
            c1140b.setLine(bundle.getFloat(c(4)), bundle.getInt(c(5)));
        }
        if (bundle.containsKey(c(6))) {
            c1140b.setLineAnchor(bundle.getInt(c(6)));
        }
        if (bundle.containsKey(c(7))) {
            c1140b.setPosition(bundle.getFloat(c(7)));
        }
        if (bundle.containsKey(c(8))) {
            c1140b.setPositionAnchor(bundle.getInt(c(8)));
        }
        if (bundle.containsKey(c(10)) && bundle.containsKey(c(9))) {
            c1140b.setTextSize(bundle.getFloat(c(10)), bundle.getInt(c(9)));
        }
        if (bundle.containsKey(c(11))) {
            c1140b.setSize(bundle.getFloat(c(11)));
        }
        if (bundle.containsKey(c(12))) {
            c1140b.setBitmapHeight(bundle.getFloat(c(12)));
        }
        if (bundle.containsKey(c(13))) {
            c1140b.setWindowColor(bundle.getInt(c(13)));
        }
        if (!bundle.getBoolean(c(14), false)) {
            c1140b.clearWindowColor();
        }
        if (bundle.containsKey(c(15))) {
            c1140b.setVerticalType(bundle.getInt(c(15)));
        }
        if (bundle.containsKey(c(16))) {
            c1140b.setShearDegrees(bundle.getFloat(c(16)));
        }
        return c1140b.build();
    }

    private static String c(int i10) {
        return Integer.toString(i10, 36);
    }

    public C1140b buildUpon() {
        return new C1140b();
    }

    public boolean equals(@Nullable Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return TextUtils.equals(this.f83462a, bVar.f83462a) && this.f83463b == bVar.f83463b && this.f83464c == bVar.f83464c && ((bitmap = this.f83465e) != null ? !((bitmap2 = bVar.f83465e) == null || !bitmap.sameAs(bitmap2)) : bVar.f83465e == null) && this.f83466f == bVar.f83466f && this.f83467g == bVar.f83467g && this.f83468h == bVar.f83468h && this.f83469i == bVar.f83469i && this.f83470j == bVar.f83470j && this.f83471k == bVar.f83471k && this.f83472l == bVar.f83472l && this.f83473m == bVar.f83473m && this.f83474n == bVar.f83474n && this.f83475o == bVar.f83475o && this.f83476p == bVar.f83476p && this.f83477q == bVar.f83477q && this.f83478r == bVar.f83478r;
    }

    public int hashCode() {
        return Objects.hashCode(this.f83462a, this.f83463b, this.f83464c, this.f83465e, Float.valueOf(this.f83466f), Integer.valueOf(this.f83467g), Integer.valueOf(this.f83468h), Float.valueOf(this.f83469i), Integer.valueOf(this.f83470j), Float.valueOf(this.f83471k), Float.valueOf(this.f83472l), Boolean.valueOf(this.f83473m), Integer.valueOf(this.f83474n), Integer.valueOf(this.f83475o), Float.valueOf(this.f83476p), Integer.valueOf(this.f83477q), Float.valueOf(this.f83478r));
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence(c(0), this.f83462a);
        bundle.putSerializable(c(1), this.f83463b);
        bundle.putSerializable(c(2), this.f83464c);
        bundle.putParcelable(c(3), this.f83465e);
        bundle.putFloat(c(4), this.f83466f);
        bundle.putInt(c(5), this.f83467g);
        bundle.putInt(c(6), this.f83468h);
        bundle.putFloat(c(7), this.f83469i);
        bundle.putInt(c(8), this.f83470j);
        bundle.putInt(c(9), this.f83475o);
        bundle.putFloat(c(10), this.f83476p);
        bundle.putFloat(c(11), this.f83471k);
        bundle.putFloat(c(12), this.f83472l);
        bundle.putBoolean(c(14), this.f83473m);
        bundle.putInt(c(13), this.f83474n);
        bundle.putInt(c(15), this.f83477q);
        bundle.putFloat(c(16), this.f83478r);
        return bundle;
    }

    @Deprecated
    public b(CharSequence charSequence) {
        this(charSequence, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f);
    }

    @Deprecated
    public b(CharSequence charSequence, @Nullable Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12) {
        this(charSequence, alignment, f10, i10, i11, f11, i12, f12, false, ViewCompat.MEASURED_STATE_MASK);
    }

    @Deprecated
    public b(CharSequence charSequence, @Nullable Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, int i13, float f13) {
        this(charSequence, alignment, null, null, f10, i10, i11, f11, i12, i13, f13, f12, -3.4028235E38f, false, ViewCompat.MEASURED_STATE_MASK, Integer.MIN_VALUE, 0.0f);
    }

    @Deprecated
    public b(CharSequence charSequence, @Nullable Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13) {
        this(charSequence, alignment, null, null, f10, i10, i11, f11, i12, Integer.MIN_VALUE, -3.4028235E38f, f12, -3.4028235E38f, z10, i13, Integer.MIN_VALUE, 0.0f);
    }

    private b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15) {
        if (charSequence == null) {
            Assertions.checkNotNull(bitmap);
        } else {
            Assertions.checkArgument(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f83462a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f83462a = charSequence.toString();
        } else {
            this.f83462a = null;
        }
        this.f83463b = alignment;
        this.f83464c = alignment2;
        this.f83465e = bitmap;
        this.f83466f = f10;
        this.f83467g = i10;
        this.f83468h = i11;
        this.f83469i = f11;
        this.f83470j = i12;
        this.f83471k = f13;
        this.f83472l = f14;
        this.f83473m = z10;
        this.f83474n = i14;
        this.f83475o = i13;
        this.f83476p = f12;
        this.f83477q = i15;
        this.f83478r = f15;
    }
}
