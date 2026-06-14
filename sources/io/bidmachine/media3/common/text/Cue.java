package io.bidmachine.media3.common.text;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class Cue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f57918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f57919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f57920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f57921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f57922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f57924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f57925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f57926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f57927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f57928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f57929l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f57930m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f57931n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f57932o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f57933p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f57934q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Cue f57909r = new b().setText("").build();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f57910s = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f57911t = Util.intToStringMaxRadix(17);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f57912u = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f57913v = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f57914w = Util.intToStringMaxRadix(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f57915x = Util.intToStringMaxRadix(18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f57916y = Util.intToStringMaxRadix(4);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f57917z = Util.intToStringMaxRadix(5);
    private static final String A = Util.intToStringMaxRadix(6);
    private static final String B = Util.intToStringMaxRadix(7);
    private static final String C = Util.intToStringMaxRadix(8);
    private static final String D = Util.intToStringMaxRadix(9);
    private static final String E = Util.intToStringMaxRadix(10);
    private static final String F = Util.intToStringMaxRadix(11);
    private static final String G = Util.intToStringMaxRadix(12);
    private static final String H = Util.intToStringMaxRadix(13);
    private static final String I = Util.intToStringMaxRadix(14);
    private static final String J = Util.intToStringMaxRadix(15);
    private static final String K = Util.intToStringMaxRadix(16);

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f57935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f57936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Layout.Alignment f57937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Layout.Alignment f57938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f57939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f57940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57941g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f57942h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f57943i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f57944j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f57945k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f57946l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f57947m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f57948n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f57949o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f57950p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f57951q;

        public Cue build() {
            return new Cue(this.f57935a, this.f57937c, this.f57938d, this.f57936b, this.f57939e, this.f57940f, this.f57941g, this.f57942h, this.f57943i, this.f57944j, this.f57945k, this.f57946l, this.f57947m, this.f57948n, this.f57949o, this.f57950p, this.f57951q);
        }

        public b clearWindowColor() {
            this.f57948n = false;
            return this;
        }

        @Nullable
        public Bitmap getBitmap() {
            return this.f57936b;
        }

        public float getBitmapHeight() {
            return this.f57947m;
        }

        public float getLine() {
            return this.f57939e;
        }

        public int getLineAnchor() {
            return this.f57941g;
        }

        public int getLineType() {
            return this.f57940f;
        }

        public float getPosition() {
            return this.f57942h;
        }

        public int getPositionAnchor() {
            return this.f57943i;
        }

        public float getSize() {
            return this.f57946l;
        }

        @Nullable
        public CharSequence getText() {
            return this.f57935a;
        }

        @Nullable
        public Layout.Alignment getTextAlignment() {
            return this.f57937c;
        }

        public float getTextSize() {
            return this.f57945k;
        }

        public int getTextSizeType() {
            return this.f57944j;
        }

        public int getVerticalType() {
            return this.f57950p;
        }

        @ColorInt
        public int getWindowColor() {
            return this.f57949o;
        }

        public boolean isWindowColorSet() {
            return this.f57948n;
        }

        public b setBitmap(Bitmap bitmap) {
            this.f57936b = bitmap;
            return this;
        }

        public b setBitmapHeight(float f10) {
            this.f57947m = f10;
            return this;
        }

        public b setLine(float f10, int i10) {
            this.f57939e = f10;
            this.f57940f = i10;
            return this;
        }

        public b setLineAnchor(int i10) {
            this.f57941g = i10;
            return this;
        }

        public b setMultiRowAlignment(@Nullable Layout.Alignment alignment) {
            this.f57938d = alignment;
            return this;
        }

        public b setPosition(float f10) {
            this.f57942h = f10;
            return this;
        }

        public b setPositionAnchor(int i10) {
            this.f57943i = i10;
            return this;
        }

        public b setShearDegrees(float f10) {
            this.f57951q = f10;
            return this;
        }

        public b setSize(float f10) {
            this.f57946l = f10;
            return this;
        }

        public b setText(CharSequence charSequence) {
            this.f57935a = charSequence;
            return this;
        }

        public b setTextAlignment(@Nullable Layout.Alignment alignment) {
            this.f57937c = alignment;
            return this;
        }

        public b setTextSize(float f10, int i10) {
            this.f57945k = f10;
            this.f57944j = i10;
            return this;
        }

        public b setVerticalType(int i10) {
            this.f57950p = i10;
            return this;
        }

        public b setWindowColor(@ColorInt int i10) {
            this.f57949o = i10;
            this.f57948n = true;
            return this;
        }

        public b() {
            this.f57935a = null;
            this.f57936b = null;
            this.f57937c = null;
            this.f57938d = null;
            this.f57939e = -3.4028235E38f;
            this.f57940f = Integer.MIN_VALUE;
            this.f57941g = Integer.MIN_VALUE;
            this.f57942h = -3.4028235E38f;
            this.f57943i = Integer.MIN_VALUE;
            this.f57944j = Integer.MIN_VALUE;
            this.f57945k = -3.4028235E38f;
            this.f57946l = -3.4028235E38f;
            this.f57947m = -3.4028235E38f;
            this.f57948n = false;
            this.f57949o = ViewCompat.MEASURED_STATE_MASK;
            this.f57950p = Integer.MIN_VALUE;
        }

        private b(Cue cue) {
            this.f57935a = cue.f57918a;
            this.f57936b = cue.f57921d;
            this.f57937c = cue.f57919b;
            this.f57938d = cue.f57920c;
            this.f57939e = cue.f57922e;
            this.f57940f = cue.f57923f;
            this.f57941g = cue.f57924g;
            this.f57942h = cue.f57925h;
            this.f57943i = cue.f57926i;
            this.f57944j = cue.f57931n;
            this.f57945k = cue.f57932o;
            this.f57946l = cue.f57927j;
            this.f57947m = cue.f57928k;
            this.f57948n = cue.f57929l;
            this.f57949o = cue.f57930m;
            this.f57950p = cue.f57933p;
            this.f57951q = cue.f57934q;
        }
    }

    private Bundle a() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f57918a;
        if (charSequence != null) {
            bundle.putCharSequence(f57910s, charSequence);
            CharSequence charSequence2 = this.f57918a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<Bundle> arrayListBundleCustomSpans = CustomSpanBundler.bundleCustomSpans((Spanned) charSequence2);
                if (!arrayListBundleCustomSpans.isEmpty()) {
                    bundle.putParcelableArrayList(f57911t, arrayListBundleCustomSpans);
                }
            }
        }
        bundle.putSerializable(f57912u, this.f57919b);
        bundle.putSerializable(f57913v, this.f57920c);
        bundle.putFloat(f57916y, this.f57922e);
        bundle.putInt(f57917z, this.f57923f);
        bundle.putInt(A, this.f57924g);
        bundle.putFloat(B, this.f57925h);
        bundle.putInt(C, this.f57926i);
        bundle.putInt(D, this.f57931n);
        bundle.putFloat(E, this.f57932o);
        bundle.putFloat(F, this.f57927j);
        bundle.putFloat(G, this.f57928k);
        bundle.putBoolean(I, this.f57929l);
        bundle.putInt(H, this.f57930m);
        bundle.putInt(J, this.f57933p);
        bundle.putFloat(K, this.f57934q);
        return bundle;
    }

    public static Cue fromBundle(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f57910s);
        if (charSequence != null) {
            bVar.setText(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f57911t);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    CustomSpanBundler.unbundleAndApplyCustomSpan((Bundle) it.next(), spannableStringValueOf);
                }
                bVar.setText(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f57912u);
        if (alignment != null) {
            bVar.setTextAlignment(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f57913v);
        if (alignment2 != null) {
            bVar.setMultiRowAlignment(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f57914w);
        if (bitmap != null) {
            bVar.setBitmap(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f57915x);
            if (byteArray != null) {
                bVar.setBitmap(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f57916y;
        if (bundle.containsKey(str)) {
            String str2 = f57917z;
            if (bundle.containsKey(str2)) {
                bVar.setLine(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = A;
        if (bundle.containsKey(str3)) {
            bVar.setLineAnchor(bundle.getInt(str3));
        }
        String str4 = B;
        if (bundle.containsKey(str4)) {
            bVar.setPosition(bundle.getFloat(str4));
        }
        String str5 = C;
        if (bundle.containsKey(str5)) {
            bVar.setPositionAnchor(bundle.getInt(str5));
        }
        String str6 = E;
        if (bundle.containsKey(str6)) {
            String str7 = D;
            if (bundle.containsKey(str7)) {
                bVar.setTextSize(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = F;
        if (bundle.containsKey(str8)) {
            bVar.setSize(bundle.getFloat(str8));
        }
        String str9 = G;
        if (bundle.containsKey(str9)) {
            bVar.setBitmapHeight(bundle.getFloat(str9));
        }
        String str10 = H;
        if (bundle.containsKey(str10)) {
            bVar.setWindowColor(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(I, false)) {
            bVar.clearWindowColor();
        }
        String str11 = J;
        if (bundle.containsKey(str11)) {
            bVar.setVerticalType(bundle.getInt(str11));
        }
        String str12 = K;
        if (bundle.containsKey(str12)) {
            bVar.setShearDegrees(bundle.getFloat(str12));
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
        if (obj == null || Cue.class != obj.getClass()) {
            return false;
        }
        Cue cue = (Cue) obj;
        return TextUtils.equals(this.f57918a, cue.f57918a) && this.f57919b == cue.f57919b && this.f57920c == cue.f57920c && ((bitmap = this.f57921d) != null ? !((bitmap2 = cue.f57921d) == null || !bitmap.sameAs(bitmap2)) : cue.f57921d == null) && this.f57922e == cue.f57922e && this.f57923f == cue.f57923f && this.f57924g == cue.f57924g && this.f57925h == cue.f57925h && this.f57926i == cue.f57926i && this.f57927j == cue.f57927j && this.f57928k == cue.f57928k && this.f57929l == cue.f57929l && this.f57930m == cue.f57930m && this.f57931n == cue.f57931n && this.f57932o == cue.f57932o && this.f57933p == cue.f57933p && this.f57934q == cue.f57934q;
    }

    public int hashCode() {
        return Objects.hash(this.f57918a, this.f57919b, this.f57920c, this.f57921d, Float.valueOf(this.f57922e), Integer.valueOf(this.f57923f), Integer.valueOf(this.f57924g), Float.valueOf(this.f57925h), Integer.valueOf(this.f57926i), Float.valueOf(this.f57927j), Float.valueOf(this.f57928k), Boolean.valueOf(this.f57929l), Integer.valueOf(this.f57930m), Integer.valueOf(this.f57931n), Float.valueOf(this.f57932o), Integer.valueOf(this.f57933p), Float.valueOf(this.f57934q));
    }

    public Bundle toBinderBasedBundle() {
        Bundle bundleA = a();
        Bitmap bitmap = this.f57921d;
        if (bitmap != null) {
            bundleA.putParcelable(f57914w, bitmap);
        }
        return bundleA;
    }

    @Deprecated
    public Bundle toBundle() {
        return toBinderBasedBundle();
    }

    public Bundle toSerializableBundle() {
        Bundle bundleA = a();
        if (this.f57921d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Assertions.checkState(this.f57921d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleA.putByteArray(f57915x, byteArrayOutputStream.toByteArray());
        }
        return bundleA;
    }

    private Cue(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15) {
        if (charSequence == null) {
            Assertions.checkNotNull(bitmap);
        } else {
            Assertions.checkArgument(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f57918a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f57918a = charSequence.toString();
        } else {
            this.f57918a = null;
        }
        this.f57919b = alignment;
        this.f57920c = alignment2;
        this.f57921d = bitmap;
        this.f57922e = f10;
        this.f57923f = i10;
        this.f57924g = i11;
        this.f57925h = f11;
        this.f57926i = i12;
        this.f57927j = f13;
        this.f57928k = f14;
        this.f57929l = z10;
        this.f57930m = i14;
        this.f57931n = i13;
        this.f57932o = f12;
        this.f57933p = i15;
        this.f57934q = f15;
    }
}
