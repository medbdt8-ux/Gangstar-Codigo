package io.bidmachine.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.annotation.Dimension;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.text.Cue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f63109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CaptionStyleCompat f63110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f63111c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f63112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f63113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f63114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f63115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f63116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f63117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f63118k;

    interface a {
        void update(List<Cue> list, CaptionStyleCompat captionStyleCompat, float f10, int i10, float f11);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private Cue a(Cue cue) {
        Cue.b bVarBuildUpon = cue.buildUpon();
        if (!this.f63114g) {
            SubtitleViewUtils.removeAllEmbeddedStyling(bVarBuildUpon);
        } else if (!this.f63115h) {
            SubtitleViewUtils.removeEmbeddedFontSizes(bVarBuildUpon);
        }
        return bVarBuildUpon.build();
    }

    private void b(int i10, float f10) {
        this.f63111c = i10;
        this.f63112e = f10;
        c();
    }

    private void c() {
        this.f63117j.update(getCuesWithStylingPreferencesApplied(), this.f63110b, this.f63112e, this.f63111c, this.f63113f);
    }

    private List<Cue> getCuesWithStylingPreferencesApplied() {
        if (this.f63114g && this.f63115h) {
            return this.f63109a;
        }
        ArrayList arrayList = new ArrayList(this.f63109a.size());
        for (int i10 = 0; i10 < this.f63109a.size(); i10++) {
            arrayList.add(a((Cue) this.f63109a.get(i10)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private CaptionStyleCompat getUserCaptionStyle() {
        if (isInEditMode()) {
            return CaptionStyleCompat.f62929g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? CaptionStyleCompat.f62929g : CaptionStyleCompat.createFromCaptionStyle(captioningManager.getUserStyle());
    }

    private <T extends View & a> void setView(T t10) {
        removeView(this.f63118k);
        View view = this.f63118k;
        if (view instanceof x0) {
            ((x0) view).destroy();
        }
        this.f63118k = t10;
        this.f63117j = t10;
        addView(t10);
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f63115h = z10;
        c();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.f63114g = z10;
        c();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f63113f = f10;
        c();
    }

    public void setCues(@Nullable List<Cue> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f63109a = list;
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
        this.f63110b = captionStyleCompat;
        c();
    }

    public void setUserDefaultStyle() {
        setStyle(getUserCaptionStyle());
    }

    public void setUserDefaultTextSize() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setViewType(int i10) {
        if (this.f63116i == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new io.bidmachine.media3.ui.a(getContext()));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new x0(getContext()));
        }
        this.f63116i = i10;
    }

    public SubtitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63109a = Collections.emptyList();
        this.f63110b = CaptionStyleCompat.f62929g;
        this.f63111c = 0;
        this.f63112e = 0.0533f;
        this.f63113f = 0.08f;
        this.f63114g = true;
        this.f63115h = true;
        io.bidmachine.media3.ui.a aVar = new io.bidmachine.media3.ui.a(context);
        this.f63117j = aVar;
        this.f63118k = aVar;
        addView(aVar);
        this.f63116i = 1;
    }

    public void setFractionalTextSize(float f10, boolean z10) {
        b(z10 ? 1 : 0, f10);
    }
}
