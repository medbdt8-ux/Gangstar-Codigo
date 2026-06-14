package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.annotation.Dimension;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z2.b;

/* JADX INFO: loaded from: classes5.dex */
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f24685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CaptionStyleCompat f24686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24687c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f24688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f24689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f24692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f24693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f24694k;

    interface a {
        void update(List<z2.b> list, CaptionStyleCompat captionStyleCompat, float f10, int i10, float f11);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private z2.b a(z2.b bVar) {
        b.C1140b c1140bBuildUpon = bVar.buildUpon();
        if (!this.f24690g) {
            SubtitleViewUtils.removeAllEmbeddedStyling(c1140bBuildUpon);
        } else if (!this.f24691h) {
            SubtitleViewUtils.removeEmbeddedFontSizes(c1140bBuildUpon);
        }
        return c1140bBuildUpon.build();
    }

    private void b(int i10, float f10) {
        this.f24687c = i10;
        this.f24688e = f10;
        c();
    }

    private void c() {
        this.f24693j.update(getCuesWithStylingPreferencesApplied(), this.f24686b, this.f24688e, this.f24687c, this.f24689f);
    }

    private List<z2.b> getCuesWithStylingPreferencesApplied() {
        if (this.f24690g && this.f24691h) {
            return this.f24685a;
        }
        ArrayList arrayList = new ArrayList(this.f24685a.size());
        for (int i10 = 0; i10 < this.f24685a.size(); i10++) {
            arrayList.add(a((z2.b) this.f24685a.get(i10)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (Util.f25287a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private CaptionStyleCompat getUserCaptionStyle() {
        if (Util.f25287a < 19 || isInEditMode()) {
            return CaptionStyleCompat.f24440g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? CaptionStyleCompat.f24440g : CaptionStyleCompat.createFromCaptionStyle(captioningManager.getUserStyle());
    }

    private <T extends View & a> void setView(T t10) {
        removeView(this.f24694k);
        View view = this.f24694k;
        if (view instanceof p0) {
            ((p0) view).destroy();
        }
        this.f24694k = t10;
        this.f24693j = t10;
        addView(t10);
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f24691h = z10;
        c();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.f24690g = z10;
        c();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f24689f = f10;
        c();
    }

    public void setCues(@Nullable List<z2.b> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f24685a = list;
        c();
    }

    public void setFixedTextSize(@Dimension int i10, float f10) {
        Context context = getContext();
        b(2, TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    public void setFractionalTextSize(float f10) {
        setFractionalTextSize(f10, false);
    }

    public void setStyle(CaptionStyleCompat captionStyleCompat) {
        this.f24686b = captionStyleCompat;
        c();
    }

    public void setUserDefaultStyle() {
        setStyle(getUserCaptionStyle());
    }

    public void setUserDefaultTextSize() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setViewType(int i10) {
        if (this.f24692i == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new c(getContext()));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new p0(getContext()));
        }
        this.f24692i = i10;
    }

    public SubtitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24685a = Collections.emptyList();
        this.f24686b = CaptionStyleCompat.f24440g;
        this.f24687c = 0;
        this.f24688e = 0.0533f;
        this.f24689f = 0.08f;
        this.f24690g = true;
        this.f24691h = true;
        c cVar = new c(context);
        this.f24693j = cVar;
        this.f24694k = cVar;
        addView(cVar);
        this.f24692i = 1;
    }

    public void setFractionalTextSize(float f10, boolean z10) {
        b(z10 ? 1 : 0, f10);
    }
}
