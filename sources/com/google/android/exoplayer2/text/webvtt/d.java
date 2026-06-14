package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24203f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24205h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f24212o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24198a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24199b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f24200c = Collections.emptySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24201d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24202e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24204g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24206i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f24207j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f24208k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f24209l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f24210m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f24211n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f24213p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f24214q = false;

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
        if (this.f24206i) {
            return this.f24205h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean getCombineUpright() {
        return this.f24214q;
    }

    public int getFontColor() {
        if (this.f24204g) {
            return this.f24203f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    @Nullable
    public String getFontFamily() {
        return this.f24202e;
    }

    public float getFontSize() {
        return this.f24212o;
    }

    public int getFontSizeUnit() {
        return this.f24211n;
    }

    public int getRubyPosition() {
        return this.f24213p;
    }

    public int getSpecificityScore(@Nullable String str, @Nullable String str2, Set<String> set, @Nullable String str3) {
        if (this.f24198a.isEmpty() && this.f24199b.isEmpty() && this.f24200c.isEmpty() && this.f24201d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iA = a(a(a(0, this.f24198a, str, 1073741824), this.f24199b, str2, 2), this.f24201d, str3, 4);
        if (iA == -1 || !set.containsAll(this.f24200c)) {
            return 0;
        }
        return iA + (this.f24200c.size() * 4);
    }

    public int getStyle() {
        int i10 = this.f24209l;
        if (i10 == -1 && this.f24210m == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f24210m == 1 ? 2 : 0);
    }

    public boolean hasBackgroundColor() {
        return this.f24206i;
    }

    public boolean hasFontColor() {
        return this.f24204g;
    }

    public boolean isLinethrough() {
        return this.f24207j == 1;
    }

    public boolean isUnderline() {
        return this.f24208k == 1;
    }

    public d setBackgroundColor(int i10) {
        this.f24205h = i10;
        this.f24206i = true;
        return this;
    }

    public d setBold(boolean z10) {
        this.f24209l = z10 ? 1 : 0;
        return this;
    }

    public d setCombineUpright(boolean z10) {
        this.f24214q = z10;
        return this;
    }

    public d setFontColor(int i10) {
        this.f24203f = i10;
        this.f24204g = true;
        return this;
    }

    public d setFontFamily(@Nullable String str) {
        this.f24202e = str == null ? null : Ascii.toLowerCase(str);
        return this;
    }

    public d setFontSize(float f10) {
        this.f24212o = f10;
        return this;
    }

    public d setFontSizeUnit(int i10) {
        this.f24211n = i10;
        return this;
    }

    public d setItalic(boolean z10) {
        this.f24210m = z10 ? 1 : 0;
        return this;
    }

    public d setLinethrough(boolean z10) {
        this.f24207j = z10 ? 1 : 0;
        return this;
    }

    public d setRubyPosition(int i10) {
        this.f24213p = i10;
        return this;
    }

    public void setTargetClasses(String[] strArr) {
        this.f24200c = new HashSet(Arrays.asList(strArr));
    }

    public void setTargetId(String str) {
        this.f24198a = str;
    }

    public void setTargetTagName(String str) {
        this.f24199b = str;
    }

    public void setTargetVoice(String str) {
        this.f24201d = str;
    }

    public d setUnderline(boolean z10) {
        this.f24208k = z10 ? 1 : 0;
        return this;
    }
}
