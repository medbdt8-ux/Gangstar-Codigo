package io.odeeo.internal.f0;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import io.odeeo.internal.d.g;
import io.odeeo.internal.v0.p;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements io.odeeo.internal.d.g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f71875r = new b().setText("").build();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final g.a<a> f71876s = new g.a() { // from class: eb.a
        @Override // io.odeeo.internal.d.g.a
        public final g fromBundle(Bundle bundle) {
            return io.odeeo.internal.f0.a.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final CharSequence f71877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Layout.Alignment f71878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Layout.Alignment f71879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Bitmap f71880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f71881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f71882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f71883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f71884h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f71885i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f71886j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f71887k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f71888l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f71889m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f71890n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f71891o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f71892p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f71893q;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public CharSequence f71894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Bitmap f71895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Layout.Alignment f71896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public Layout.Alignment f71897d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f71898e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f71899f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f71900g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f71901h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f71902i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f71903j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f71904k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f71905l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f71906m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f71907n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @ColorInt
        public int f71908o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f71909p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f71910q;

        public a build() {
            return new a(this.f71894a, this.f71896c, this.f71897d, this.f71895b, this.f71898e, this.f71899f, this.f71900g, this.f71901h, this.f71902i, this.f71903j, this.f71904k, this.f71905l, this.f71906m, this.f71907n, this.f71908o, this.f71909p, this.f71910q);
        }

        public b clearWindowColor() {
            this.f71907n = false;
            return this;
        }

        @Nullable
        public Bitmap getBitmap() {
            return this.f71895b;
        }

        public float getBitmapHeight() {
            return this.f71906m;
        }

        public float getLine() {
            return this.f71898e;
        }

        public int getLineAnchor() {
            return this.f71900g;
        }

        public int getLineType() {
            return this.f71899f;
        }

        public float getPosition() {
            return this.f71901h;
        }

        public int getPositionAnchor() {
            return this.f71902i;
        }

        public float getSize() {
            return this.f71905l;
        }

        @Nullable
        public CharSequence getText() {
            return this.f71894a;
        }

        @Nullable
        public Layout.Alignment getTextAlignment() {
            return this.f71896c;
        }

        public float getTextSize() {
            return this.f71904k;
        }

        public int getTextSizeType() {
            return this.f71903j;
        }

        public int getVerticalType() {
            return this.f71909p;
        }

        @ColorInt
        public int getWindowColor() {
            return this.f71908o;
        }

        public boolean isWindowColorSet() {
            return this.f71907n;
        }

        public b setBitmap(Bitmap bitmap) {
            this.f71895b = bitmap;
            return this;
        }

        public b setBitmapHeight(float f10) {
            this.f71906m = f10;
            return this;
        }

        public b setLine(float f10, int i10) {
            this.f71898e = f10;
            this.f71899f = i10;
            return this;
        }

        public b setLineAnchor(int i10) {
            this.f71900g = i10;
            return this;
        }

        public b setMultiRowAlignment(@Nullable Layout.Alignment alignment) {
            this.f71897d = alignment;
            return this;
        }

        public b setPosition(float f10) {
            this.f71901h = f10;
            return this;
        }

        public b setPositionAnchor(int i10) {
            this.f71902i = i10;
            return this;
        }

        public b setShearDegrees(float f10) {
            this.f71910q = f10;
            return this;
        }

        public b setSize(float f10) {
            this.f71905l = f10;
            return this;
        }

        public b setText(CharSequence charSequence) {
            this.f71894a = charSequence;
            return this;
        }

        public b setTextAlignment(@Nullable Layout.Alignment alignment) {
            this.f71896c = alignment;
            return this;
        }

        public b setTextSize(float f10, int i10) {
            this.f71904k = f10;
            this.f71903j = i10;
            return this;
        }

        public b setVerticalType(int i10) {
            this.f71909p = i10;
            return this;
        }

        public b setWindowColor(@ColorInt int i10) {
            this.f71908o = i10;
            this.f71907n = true;
            return this;
        }

        public b() {
            this.f71894a = null;
            this.f71895b = null;
            this.f71896c = null;
            this.f71897d = null;
            this.f71898e = -3.4028235E38f;
            this.f71899f = Integer.MIN_VALUE;
            this.f71900g = Integer.MIN_VALUE;
            this.f71901h = -3.4028235E38f;
            this.f71902i = Integer.MIN_VALUE;
            this.f71903j = Integer.MIN_VALUE;
            this.f71904k = -3.4028235E38f;
            this.f71905l = -3.4028235E38f;
            this.f71906m = -3.4028235E38f;
            this.f71907n = false;
            this.f71908o = ViewCompat.MEASURED_STATE_MASK;
            this.f71909p = Integer.MIN_VALUE;
        }

        public b(a aVar) {
            this.f71894a = aVar.f71877a;
            this.f71895b = aVar.f71880d;
            this.f71896c = aVar.f71878b;
            this.f71897d = aVar.f71879c;
            this.f71898e = aVar.f71881e;
            this.f71899f = aVar.f71882f;
            this.f71900g = aVar.f71883g;
            this.f71901h = aVar.f71884h;
            this.f71902i = aVar.f71885i;
            this.f71903j = aVar.f71890n;
            this.f71904k = aVar.f71891o;
            this.f71905l = aVar.f71886j;
            this.f71906m = aVar.f71887k;
            this.f71907n = aVar.f71888l;
            this.f71908o = aVar.f71889m;
            this.f71909p = aVar.f71892p;
            this.f71910q = aVar.f71893q;
        }
    }

    public static final a a(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(a(0));
        if (charSequence != null) {
            bVar.setText(charSequence);
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(a(1));
        if (alignment != null) {
            bVar.setTextAlignment(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(a(2));
        if (alignment2 != null) {
            bVar.setMultiRowAlignment(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(a(3));
        if (bitmap != null) {
            bVar.setBitmap(bitmap);
        }
        if (bundle.containsKey(a(4)) && bundle.containsKey(a(5))) {
            bVar.setLine(bundle.getFloat(a(4)), bundle.getInt(a(5)));
        }
        if (bundle.containsKey(a(6))) {
            bVar.setLineAnchor(bundle.getInt(a(6)));
        }
        if (bundle.containsKey(a(7))) {
            bVar.setPosition(bundle.getFloat(a(7)));
        }
        if (bundle.containsKey(a(8))) {
            bVar.setPositionAnchor(bundle.getInt(a(8)));
        }
        if (bundle.containsKey(a(10)) && bundle.containsKey(a(9))) {
            bVar.setTextSize(bundle.getFloat(a(10)), bundle.getInt(a(9)));
        }
        if (bundle.containsKey(a(11))) {
            bVar.setSize(bundle.getFloat(a(11)));
        }
        if (bundle.containsKey(a(12))) {
            bVar.setBitmapHeight(bundle.getFloat(a(12)));
        }
        if (bundle.containsKey(a(13))) {
            bVar.setWindowColor(bundle.getInt(a(13)));
        }
        if (!bundle.getBoolean(a(14), false)) {
            bVar.clearWindowColor();
        }
        if (bundle.containsKey(a(15))) {
            bVar.setVerticalType(bundle.getInt(a(15)));
        }
        if (bundle.containsKey(a(16))) {
            bVar.setShearDegrees(bundle.getFloat(a(16)));
        }
        return bVar.build();
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@Nullable Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return TextUtils.equals(this.f71877a, aVar.f71877a) && this.f71878b == aVar.f71878b && this.f71879c == aVar.f71879c && ((bitmap = this.f71880d) != null ? !((bitmap2 = aVar.f71880d) == null || !bitmap.sameAs(bitmap2)) : aVar.f71880d == null) && this.f71881e == aVar.f71881e && this.f71882f == aVar.f71882f && this.f71883g == aVar.f71883g && this.f71884h == aVar.f71884h && this.f71885i == aVar.f71885i && this.f71886j == aVar.f71886j && this.f71887k == aVar.f71887k && this.f71888l == aVar.f71888l && this.f71889m == aVar.f71889m && this.f71890n == aVar.f71890n && this.f71891o == aVar.f71891o && this.f71892p == aVar.f71892p && this.f71893q == aVar.f71893q;
    }

    public int hashCode() {
        return p.hashCode(this.f71877a, this.f71878b, this.f71879c, this.f71880d, Float.valueOf(this.f71881e), Integer.valueOf(this.f71882f), Integer.valueOf(this.f71883g), Float.valueOf(this.f71884h), Integer.valueOf(this.f71885i), Float.valueOf(this.f71886j), Float.valueOf(this.f71887k), Boolean.valueOf(this.f71888l), Integer.valueOf(this.f71889m), Integer.valueOf(this.f71890n), Float.valueOf(this.f71891o), Integer.valueOf(this.f71892p), Float.valueOf(this.f71893q));
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence(a(0), this.f71877a);
        bundle.putSerializable(a(1), this.f71878b);
        bundle.putSerializable(a(2), this.f71879c);
        bundle.putParcelable(a(3), this.f71880d);
        bundle.putFloat(a(4), this.f71881e);
        bundle.putInt(a(5), this.f71882f);
        bundle.putInt(a(6), this.f71883g);
        bundle.putFloat(a(7), this.f71884h);
        bundle.putInt(a(8), this.f71885i);
        bundle.putInt(a(9), this.f71890n);
        bundle.putFloat(a(10), this.f71891o);
        bundle.putFloat(a(11), this.f71886j);
        bundle.putFloat(a(12), this.f71887k);
        bundle.putBoolean(a(14), this.f71888l);
        bundle.putInt(a(13), this.f71889m);
        bundle.putInt(a(15), this.f71892p);
        bundle.putFloat(a(16), this.f71893q);
        return bundle;
    }

    @Deprecated
    public a(CharSequence charSequence) {
        this(charSequence, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f);
    }

    @Deprecated
    public a(CharSequence charSequence, @Nullable Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12) {
        this(charSequence, alignment, f10, i10, i11, f11, i12, f12, false, ViewCompat.MEASURED_STATE_MASK);
    }

    @Deprecated
    public a(CharSequence charSequence, @Nullable Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, int i13, float f13) {
        this(charSequence, alignment, null, null, f10, i10, i11, f11, i12, i13, f13, f12, -3.4028235E38f, false, ViewCompat.MEASURED_STATE_MASK, Integer.MIN_VALUE, 0.0f);
    }

    @Deprecated
    public a(CharSequence charSequence, @Nullable Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13) {
        this(charSequence, alignment, null, null, f10, i10, i11, f11, i12, Integer.MIN_VALUE, -3.4028235E38f, f12, -3.4028235E38f, z10, i13, Integer.MIN_VALUE, 0.0f);
    }

    public a(@Nullable CharSequence charSequence, @Nullable Layout.Alignment alignment, @Nullable Layout.Alignment alignment2, @Nullable Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15) {
        if (charSequence == null) {
            io.odeeo.internal.s0.a.checkNotNull(bitmap);
        } else {
            io.odeeo.internal.s0.a.checkArgument(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f71877a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f71877a = charSequence.toString();
        } else {
            this.f71877a = null;
        }
        this.f71878b = alignment;
        this.f71879c = alignment2;
        this.f71880d = bitmap;
        this.f71881e = f10;
        this.f71882f = i10;
        this.f71883g = i11;
        this.f71884h = f11;
        this.f71885i = i12;
        this.f71886j = f13;
        this.f71887k = f14;
        this.f71888l = z10;
        this.f71889m = i14;
        this.f71890n = i13;
        this.f71891o = f12;
        this.f71892p = i15;
        this.f71893q = f15;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}
