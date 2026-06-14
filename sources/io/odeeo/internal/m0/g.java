package io.odeeo.internal.m0;

import android.text.Layout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f73380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f73381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f73382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f73384e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f73390k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public String f73391l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public Layout.Alignment f73394o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public Layout.Alignment f73395p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public b f73397r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73385f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f73386g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f73387h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f73388i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f73389j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f73392m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f73393n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f73396q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f73398s = Float.MAX_VALUE;

    public final g a(@Nullable g gVar, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f73382c && gVar.f73382c) {
                setFontColor(gVar.f73381b);
            }
            if (this.f73387h == -1) {
                this.f73387h = gVar.f73387h;
            }
            if (this.f73388i == -1) {
                this.f73388i = gVar.f73388i;
            }
            if (this.f73380a == null && (str = gVar.f73380a) != null) {
                this.f73380a = str;
            }
            if (this.f73385f == -1) {
                this.f73385f = gVar.f73385f;
            }
            if (this.f73386g == -1) {
                this.f73386g = gVar.f73386g;
            }
            if (this.f73393n == -1) {
                this.f73393n = gVar.f73393n;
            }
            if (this.f73394o == null && (alignment2 = gVar.f73394o) != null) {
                this.f73394o = alignment2;
            }
            if (this.f73395p == null && (alignment = gVar.f73395p) != null) {
                this.f73395p = alignment;
            }
            if (this.f73396q == -1) {
                this.f73396q = gVar.f73396q;
            }
            if (this.f73389j == -1) {
                this.f73389j = gVar.f73389j;
                this.f73390k = gVar.f73390k;
            }
            if (this.f73397r == null) {
                this.f73397r = gVar.f73397r;
            }
            if (this.f73398s == Float.MAX_VALUE) {
                this.f73398s = gVar.f73398s;
            }
            if (z10 && !this.f73384e && gVar.f73384e) {
                setBackgroundColor(gVar.f73383d);
            }
            if (z10 && this.f73392m == -1 && (i10 = gVar.f73392m) != -1) {
                this.f73392m = i10;
            }
        }
        return this;
    }

    public g chain(@Nullable g gVar) {
        return a(gVar, true);
    }

    public int getBackgroundColor() {
        if (this.f73384e) {
            return this.f73383d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int getFontColor() {
        if (this.f73382c) {
            return this.f73381b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    @Nullable
    public String getFontFamily() {
        return this.f73380a;
    }

    public float getFontSize() {
        return this.f73390k;
    }

    public int getFontSizeUnit() {
        return this.f73389j;
    }

    @Nullable
    public String getId() {
        return this.f73391l;
    }

    @Nullable
    public Layout.Alignment getMultiRowAlign() {
        return this.f73395p;
    }

    public int getRubyPosition() {
        return this.f73393n;
    }

    public int getRubyType() {
        return this.f73392m;
    }

    public float getShearPercentage() {
        return this.f73398s;
    }

    public int getStyle() {
        int i10 = this.f73387h;
        if (i10 == -1 && this.f73388i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f73388i == 1 ? 2 : 0);
    }

    @Nullable
    public Layout.Alignment getTextAlign() {
        return this.f73394o;
    }

    public boolean getTextCombine() {
        return this.f73396q == 1;
    }

    @Nullable
    public b getTextEmphasis() {
        return this.f73397r;
    }

    public boolean hasBackgroundColor() {
        return this.f73384e;
    }

    public boolean hasFontColor() {
        return this.f73382c;
    }

    public g inherit(@Nullable g gVar) {
        return a(gVar, false);
    }

    public boolean isLinethrough() {
        return this.f73385f == 1;
    }

    public boolean isUnderline() {
        return this.f73386g == 1;
    }

    public g setBackgroundColor(int i10) {
        this.f73383d = i10;
        this.f73384e = true;
        return this;
    }

    public g setBold(boolean z10) {
        this.f73387h = z10 ? 1 : 0;
        return this;
    }

    public g setFontColor(int i10) {
        this.f73381b = i10;
        this.f73382c = true;
        return this;
    }

    public g setFontFamily(@Nullable String str) {
        this.f73380a = str;
        return this;
    }

    public g setFontSize(float f10) {
        this.f73390k = f10;
        return this;
    }

    public g setFontSizeUnit(int i10) {
        this.f73389j = i10;
        return this;
    }

    public g setId(@Nullable String str) {
        this.f73391l = str;
        return this;
    }

    public g setItalic(boolean z10) {
        this.f73388i = z10 ? 1 : 0;
        return this;
    }

    public g setLinethrough(boolean z10) {
        this.f73385f = z10 ? 1 : 0;
        return this;
    }

    public g setMultiRowAlign(@Nullable Layout.Alignment alignment) {
        this.f73395p = alignment;
        return this;
    }

    public g setRubyPosition(int i10) {
        this.f73393n = i10;
        return this;
    }

    public g setRubyType(int i10) {
        this.f73392m = i10;
        return this;
    }

    public g setShearPercentage(float f10) {
        this.f73398s = f10;
        return this;
    }

    public g setTextAlign(@Nullable Layout.Alignment alignment) {
        this.f73394o = alignment;
        return this;
    }

    public g setTextCombine(boolean z10) {
        this.f73396q = z10 ? 1 : 0;
        return this;
    }

    public g setTextEmphasis(@Nullable b bVar) {
        this.f73397r = bVar;
        return this;
    }

    public g setUnderline(boolean z10) {
        this.f73386g = z10 ? 1 : 0;
        return this;
    }
}
