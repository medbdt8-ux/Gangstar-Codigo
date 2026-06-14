package io.bidmachine.media3.extractor.text.ttml;

import android.text.Layout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f62374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f62375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f62376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f62377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f62378e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f62384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f62385l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Layout.Alignment f62388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Layout.Alignment f62389p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextEmphasis f62391r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f62393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f62394u;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62379f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f62380g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f62381h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62382i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f62383j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f62386m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f62387n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62390q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f62392s = Float.MAX_VALUE;

    private d a(d dVar, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (dVar != null) {
            if (!this.f62376c && dVar.f62376c) {
                setFontColor(dVar.f62375b);
            }
            if (this.f62381h == -1) {
                this.f62381h = dVar.f62381h;
            }
            if (this.f62382i == -1) {
                this.f62382i = dVar.f62382i;
            }
            if (this.f62374a == null && (str = dVar.f62374a) != null) {
                this.f62374a = str;
            }
            if (this.f62379f == -1) {
                this.f62379f = dVar.f62379f;
            }
            if (this.f62380g == -1) {
                this.f62380g = dVar.f62380g;
            }
            if (this.f62387n == -1) {
                this.f62387n = dVar.f62387n;
            }
            if (this.f62388o == null && (alignment2 = dVar.f62388o) != null) {
                this.f62388o = alignment2;
            }
            if (this.f62389p == null && (alignment = dVar.f62389p) != null) {
                this.f62389p = alignment;
            }
            if (this.f62390q == -1) {
                this.f62390q = dVar.f62390q;
            }
            if (this.f62383j == -1) {
                this.f62383j = dVar.f62383j;
                this.f62384k = dVar.f62384k;
            }
            if (this.f62391r == null) {
                this.f62391r = dVar.f62391r;
            }
            if (this.f62392s == Float.MAX_VALUE) {
                this.f62392s = dVar.f62392s;
            }
            if (this.f62393t == null) {
                this.f62393t = dVar.f62393t;
            }
            if (this.f62394u == null) {
                this.f62394u = dVar.f62394u;
            }
            if (z10 && !this.f62378e && dVar.f62378e) {
                setBackgroundColor(dVar.f62377d);
            }
            if (z10 && this.f62386m == -1 && (i10 = dVar.f62386m) != -1) {
                this.f62386m = i10;
            }
        }
        return this;
    }

    public d chain(@Nullable d dVar) {
        return a(dVar, true);
    }

    public int getBackgroundColor() {
        if (this.f62378e) {
            return this.f62377d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    @Nullable
    public String getExtent() {
        return this.f62394u;
    }

    public int getFontColor() {
        if (this.f62376c) {
            return this.f62375b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    @Nullable
    public String getFontFamily() {
        return this.f62374a;
    }

    public float getFontSize() {
        return this.f62384k;
    }

    public int getFontSizeUnit() {
        return this.f62383j;
    }

    @Nullable
    public String getId() {
        return this.f62385l;
    }

    @Nullable
    public Layout.Alignment getMultiRowAlign() {
        return this.f62389p;
    }

    @Nullable
    public String getOrigin() {
        return this.f62393t;
    }

    public int getRubyPosition() {
        return this.f62387n;
    }

    public int getRubyType() {
        return this.f62386m;
    }

    public float getShearPercentage() {
        return this.f62392s;
    }

    public int getStyle() {
        int i10 = this.f62381h;
        if (i10 == -1 && this.f62382i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f62382i == 1 ? 2 : 0);
    }

    @Nullable
    public Layout.Alignment getTextAlign() {
        return this.f62388o;
    }

    public boolean getTextCombine() {
        return this.f62390q == 1;
    }

    @Nullable
    public TextEmphasis getTextEmphasis() {
        return this.f62391r;
    }

    public boolean hasBackgroundColor() {
        return this.f62378e;
    }

    public boolean hasFontColor() {
        return this.f62376c;
    }

    public d inherit(@Nullable d dVar) {
        return a(dVar, false);
    }

    public boolean isLinethrough() {
        return this.f62379f == 1;
    }

    public boolean isUnderline() {
        return this.f62380g == 1;
    }

    public d setBackgroundColor(int i10) {
        this.f62377d = i10;
        this.f62378e = true;
        return this;
    }

    public d setBold(boolean z10) {
        this.f62381h = z10 ? 1 : 0;
        return this;
    }

    public d setExtent(@Nullable String str) {
        this.f62394u = str;
        return this;
    }

    public d setFontColor(int i10) {
        this.f62375b = i10;
        this.f62376c = true;
        return this;
    }

    public d setFontFamily(@Nullable String str) {
        this.f62374a = str;
        return this;
    }

    public d setFontSize(float f10) {
        this.f62384k = f10;
        return this;
    }

    public d setFontSizeUnit(int i10) {
        this.f62383j = i10;
        return this;
    }

    public d setId(@Nullable String str) {
        this.f62385l = str;
        return this;
    }

    public d setItalic(boolean z10) {
        this.f62382i = z10 ? 1 : 0;
        return this;
    }

    public d setLinethrough(boolean z10) {
        this.f62379f = z10 ? 1 : 0;
        return this;
    }

    public d setMultiRowAlign(@Nullable Layout.Alignment alignment) {
        this.f62389p = alignment;
        return this;
    }

    public d setOrigin(@Nullable String str) {
        this.f62393t = str;
        return this;
    }

    public d setRubyPosition(int i10) {
        this.f62387n = i10;
        return this;
    }

    public d setRubyType(int i10) {
        this.f62386m = i10;
        return this;
    }

    public d setShearPercentage(float f10) {
        this.f62392s = f10;
        return this;
    }

    public d setTextAlign(@Nullable Layout.Alignment alignment) {
        this.f62388o = alignment;
        return this;
    }

    public d setTextCombine(boolean z10) {
        this.f62390q = z10 ? 1 : 0;
        return this;
    }

    public d setTextEmphasis(@Nullable TextEmphasis textEmphasis) {
        this.f62391r = textEmphasis;
        return this;
    }

    public d setUnderline(boolean z10) {
        this.f62380g = z10 ? 1 : 0;
        return this;
    }
}
