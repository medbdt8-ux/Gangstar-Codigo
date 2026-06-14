package io.odeeo.internal.o0;

import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ColorInt
    public int f73544f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f73546h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f73553o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f73539a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f73540b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set<String> f73541c = Collections.emptySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f73542d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f73543e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f73545g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f73547i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f73548j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f73549k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f73550l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f73551m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f73552n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f73554p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f73555q = false;

    public static int a(int i10, String str, @Nullable String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    public int getBackgroundColor() {
        if (this.f73547i) {
            return this.f73546h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean getCombineUpright() {
        return this.f73555q;
    }

    public int getFontColor() {
        if (this.f73545g) {
            return this.f73544f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    @Nullable
    public String getFontFamily() {
        return this.f73543e;
    }

    public float getFontSize() {
        return this.f73553o;
    }

    public int getFontSizeUnit() {
        return this.f73552n;
    }

    public int getRubyPosition() {
        return this.f73554p;
    }

    public int getSpecificityScore(@Nullable String str, @Nullable String str2, Set<String> set, @Nullable String str3) {
        if (this.f73539a.isEmpty() && this.f73540b.isEmpty() && this.f73541c.isEmpty() && this.f73542d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iA = a(a(a(0, this.f73539a, str, 1073741824), this.f73540b, str2, 2), this.f73542d, str3, 4);
        if (iA == -1 || !set.containsAll(this.f73541c)) {
            return 0;
        }
        return iA + (this.f73541c.size() * 4);
    }

    public int getStyle() {
        int i10 = this.f73550l;
        if (i10 == -1 && this.f73551m == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f73551m == 1 ? 2 : 0);
    }

    public boolean hasBackgroundColor() {
        return this.f73547i;
    }

    public boolean hasFontColor() {
        return this.f73545g;
    }

    public boolean isLinethrough() {
        return this.f73548j == 1;
    }

    public boolean isUnderline() {
        return this.f73549k == 1;
    }

    public d setBackgroundColor(int i10) {
        this.f73546h = i10;
        this.f73547i = true;
        return this;
    }

    public d setBold(boolean z10) {
        this.f73550l = z10 ? 1 : 0;
        return this;
    }

    public d setCombineUpright(boolean z10) {
        this.f73555q = z10;
        return this;
    }

    public d setFontColor(int i10) {
        this.f73544f = i10;
        this.f73545g = true;
        return this;
    }

    public d setFontFamily(@Nullable String str) {
        this.f73543e = str == null ? null : io.odeeo.internal.v0.c.toLowerCase(str);
        return this;
    }

    public d setFontSize(float f10) {
        this.f73553o = f10;
        return this;
    }

    public d setFontSizeUnit(int i10) {
        this.f73552n = i10;
        return this;
    }

    public d setItalic(boolean z10) {
        this.f73551m = z10 ? 1 : 0;
        return this;
    }

    public d setLinethrough(boolean z10) {
        this.f73548j = z10 ? 1 : 0;
        return this;
    }

    public d setRubyPosition(int i10) {
        this.f73554p = i10;
        return this;
    }

    public void setTargetClasses(String[] strArr) {
        this.f73541c = new HashSet(Arrays.asList(strArr));
    }

    public void setTargetId(String str) {
        this.f73539a = str;
    }

    public void setTargetTagName(String str) {
        this.f73540b = str;
    }

    public void setTargetVoice(String str) {
        this.f73542d = str;
    }

    public d setUnderline(boolean z10) {
        this.f73549k = z10 ? 1 : 0;
        return this;
    }
}
