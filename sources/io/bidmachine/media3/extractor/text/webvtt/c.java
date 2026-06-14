package io.bidmachine.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62435f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f62437h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f62444o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f62430a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f62431b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f62432c = Collections.emptySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f62433d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f62434e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f62436g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f62438i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f62439j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f62440k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f62441l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f62442m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f62443n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62445p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f62446q = false;

    private static int a(int i10, String str, String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    public int getBackgroundColor() {
        if (this.f62438i) {
            return this.f62437h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean getCombineUpright() {
        return this.f62446q;
    }

    public int getFontColor() {
        if (this.f62436g) {
            return this.f62435f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    @Nullable
    public String getFontFamily() {
        return this.f62434e;
    }

    public float getFontSize() {
        return this.f62444o;
    }

    public int getFontSizeUnit() {
        return this.f62443n;
    }

    public int getRubyPosition() {
        return this.f62445p;
    }

    public int getSpecificityScore(@Nullable String str, @Nullable String str2, Set<String> set, @Nullable String str3) {
        if (this.f62430a.isEmpty() && this.f62431b.isEmpty() && this.f62432c.isEmpty() && this.f62433d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iA = a(a(a(0, this.f62430a, str, 1073741824), this.f62431b, str2, 2), this.f62433d, str3, 4);
        if (iA == -1 || !set.containsAll(this.f62432c)) {
            return 0;
        }
        return iA + (this.f62432c.size() * 4);
    }

    public int getStyle() {
        int i10 = this.f62441l;
        if (i10 == -1 && this.f62442m == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f62442m == 1 ? 2 : 0);
    }

    public boolean hasBackgroundColor() {
        return this.f62438i;
    }

    public boolean hasFontColor() {
        return this.f62436g;
    }

    public boolean isLinethrough() {
        return this.f62439j == 1;
    }

    public boolean isUnderline() {
        return this.f62440k == 1;
    }

    public c setBackgroundColor(int i10) {
        this.f62437h = i10;
        this.f62438i = true;
        return this;
    }

    public c setBold(boolean z10) {
        this.f62441l = z10 ? 1 : 0;
        return this;
    }

    public c setCombineUpright(boolean z10) {
        this.f62446q = z10;
        return this;
    }

    public c setFontColor(int i10) {
        this.f62435f = i10;
        this.f62436g = true;
        return this;
    }

    public c setFontFamily(@Nullable String str) {
        this.f62434e = str == null ? null : Ascii.toLowerCase(str);
        return this;
    }

    public c setFontSize(float f10) {
        this.f62444o = f10;
        return this;
    }

    public c setFontSizeUnit(int i10) {
        this.f62443n = i10;
        return this;
    }

    public c setItalic(boolean z10) {
        this.f62442m = z10 ? 1 : 0;
        return this;
    }

    public c setLinethrough(boolean z10) {
        this.f62439j = z10 ? 1 : 0;
        return this;
    }

    public c setRubyPosition(int i10) {
        this.f62445p = i10;
        return this;
    }

    public void setTargetClasses(String[] strArr) {
        this.f62432c = new HashSet(Arrays.asList(strArr));
    }

    public void setTargetId(String str) {
        this.f62430a = str;
    }

    public void setTargetTagName(String str) {
        this.f62431b = str;
    }

    public void setTargetVoice(String str) {
        this.f62433d = str;
    }

    public c setUnderline(boolean z10) {
        this.f62440k = z10 ? 1 : 0;
        return this;
    }
}
