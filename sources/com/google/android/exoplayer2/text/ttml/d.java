package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24147e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f24153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f24154l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Layout.Alignment f24157o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Layout.Alignment f24158p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextEmphasis f24160r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24148f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24149g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24150h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f24151i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f24152j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f24155m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f24156n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f24159q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f24161s = Float.MAX_VALUE;

    private d a(d dVar, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (dVar != null) {
            if (!this.f24145c && dVar.f24145c) {
                setFontColor(dVar.f24144b);
            }
            if (this.f24150h == -1) {
                this.f24150h = dVar.f24150h;
            }
            if (this.f24151i == -1) {
                this.f24151i = dVar.f24151i;
            }
            if (this.f24143a == null && (str = dVar.f24143a) != null) {
                this.f24143a = str;
            }
            if (this.f24148f == -1) {
                this.f24148f = dVar.f24148f;
            }
            if (this.f24149g == -1) {
                this.f24149g = dVar.f24149g;
            }
            if (this.f24156n == -1) {
                this.f24156n = dVar.f24156n;
            }
            if (this.f24157o == null && (alignment2 = dVar.f24157o) != null) {
                this.f24157o = alignment2;
            }
            if (this.f24158p == null && (alignment = dVar.f24158p) != null) {
                this.f24158p = alignment;
            }
            if (this.f24159q == -1) {
                this.f24159q = dVar.f24159q;
            }
            if (this.f24152j == -1) {
                this.f24152j = dVar.f24152j;
                this.f24153k = dVar.f24153k;
            }
            if (this.f24160r == null) {
                this.f24160r = dVar.f24160r;
            }
            if (this.f24161s == Float.MAX_VALUE) {
                this.f24161s = dVar.f24161s;
            }
            if (z10 && !this.f24147e && dVar.f24147e) {
                setBackgroundColor(dVar.f24146d);
            }
            if (z10 && this.f24155m == -1 && (i10 = dVar.f24155m) != -1) {
                this.f24155m = i10;
            }
        }
        return this;
    }

    public d chain(@Nullable d dVar) {
        return a(dVar, true);
    }

    public int getBackgroundColor() {
        if (this.f24147e) {
            return this.f24146d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int getFontColor() {
        if (this.f24145c) {
            return this.f24144b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    @Nullable
    public String getFontFamily() {
        return this.f24143a;
    }

    public float getFontSize() {
        return this.f24153k;
    }

    public int getFontSizeUnit() {
        return this.f24152j;
    }

    @Nullable
    public String getId() {
        return this.f24154l;
    }

    @Nullable
    public Layout.Alignment getMultiRowAlign() {
        return this.f24158p;
    }

    public int getRubyPosition() {
        return this.f24156n;
    }

    public int getRubyType() {
        return this.f24155m;
    }

    public float getShearPercentage() {
        return this.f24161s;
    }

    public int getStyle() {
        int i10 = this.f24150h;
        if (i10 == -1 && this.f24151i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f24151i == 1 ? 2 : 0);
    }

    @Nullable
    public Layout.Alignment getTextAlign() {
        return this.f24157o;
    }

    public boolean getTextCombine() {
        return this.f24159q == 1;
    }

    @Nullable
    public TextEmphasis getTextEmphasis() {
        return this.f24160r;
    }

    public boolean hasBackgroundColor() {
        return this.f24147e;
    }

    public boolean hasFontColor() {
        return this.f24145c;
    }

    public d inherit(@Nullable d dVar) {
        return a(dVar, false);
    }

    public boolean isLinethrough() {
        return this.f24148f == 1;
    }

    public boolean isUnderline() {
        return this.f24149g == 1;
    }

    public d setBackgroundColor(int i10) {
        this.f24146d = i10;
        this.f24147e = true;
        return this;
    }

    public d setBold(boolean z10) {
        this.f24150h = z10 ? 1 : 0;
        return this;
    }

    public d setFontColor(int i10) {
        this.f24144b = i10;
        this.f24145c = true;
        return this;
    }

    public d setFontFamily(@Nullable String str) {
        this.f24143a = str;
        return this;
    }

    public d setFontSize(float f10) {
        this.f24153k = f10;
        return this;
    }

    public d setFontSizeUnit(int i10) {
        this.f24152j = i10;
        return this;
    }

    public d setId(@Nullable String str) {
        this.f24154l = str;
        return this;
    }

    public d setItalic(boolean z10) {
        this.f24151i = z10 ? 1 : 0;
        return this;
    }

    public d setLinethrough(boolean z10) {
        this.f24148f = z10 ? 1 : 0;
        return this;
    }

    public d setMultiRowAlign(@Nullable Layout.Alignment alignment) {
        this.f24158p = alignment;
        return this;
    }

    public d setRubyPosition(int i10) {
        this.f24156n = i10;
        return this;
    }

    public d setRubyType(int i10) {
        this.f24155m = i10;
        return this;
    }

    public d setShearPercentage(float f10) {
        this.f24161s = f10;
        return this;
    }

    public d setTextAlign(@Nullable Layout.Alignment alignment) {
        this.f24157o = alignment;
        return this;
    }

    public d setTextCombine(boolean z10) {
        this.f24159q = z10 ? 1 : 0;
        return this;
    }

    public d setTextEmphasis(@Nullable TextEmphasis textEmphasis) {
        this.f24160r = textEmphasis;
        return this;
    }

    public d setUnderline(boolean z10) {
        this.f24149g = z10 ? 1 : 0;
        return this;
    }
}
