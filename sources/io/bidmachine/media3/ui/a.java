package io.bidmachine.media3.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class a extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f63135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f63136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f63137c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f63138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CaptionStyleCompat f63139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f63140g;

    public a(Context context) {
        this(context, null);
    }

    private static Cue a(Cue cue) {
        Cue.b textAlignment = cue.buildUpon().setPosition(-3.4028235E38f).setPositionAnchor(Integer.MIN_VALUE).setTextAlignment(null);
        if (cue.f57923f == 0) {
            textAlignment.setLine(1.0f - cue.f57922e, 0);
        } else {
            textAlignment.setLine((-cue.f57922e) - 1.0f, 1);
        }
        int i10 = cue.f57924g;
        if (i10 == 0) {
            textAlignment.setLineAnchor(2);
        } else if (i10 == 2) {
            textAlignment.setLineAnchor(0);
        }
        return textAlignment.build();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.f63136b;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i10 = paddingBottom - paddingTop;
        float fResolveTextSize = SubtitleViewUtils.resolveTextSize(this.f63137c, this.f63138e, height, i10);
        if (fResolveTextSize <= 0.0f) {
            return;
        }
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            Cue cueA = (Cue) list.get(i11);
            if (cueA.f57933p != Integer.MIN_VALUE) {
                cueA = a(cueA);
            }
            Cue cue = cueA;
            int i12 = paddingBottom;
            ((r0) this.f63135a.get(i11)).draw(cue, this.f63139f, fResolveTextSize, SubtitleViewUtils.resolveTextSize(cue.f57931n, cue.f57932o, height, i10), this.f63140g, canvas, paddingLeft, paddingTop, width, i12);
            i11++;
            size = size;
            i10 = i10;
            paddingBottom = i12;
            width = width;
        }
    }

    @Override // io.bidmachine.media3.ui.SubtitleView.a
    public void update(List<Cue> list, CaptionStyleCompat captionStyleCompat, float f10, int i10, float f11) {
        this.f63136b = list;
        this.f63139f = captionStyleCompat;
        this.f63138e = f10;
        this.f63137c = i10;
        this.f63140g = f11;
        while (this.f63135a.size() < list.size()) {
            this.f63135a.add(new r0(getContext()));
        }
        invalidate();
    }

    public a(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63135a = new ArrayList();
        this.f63136b = Collections.emptyList();
        this.f63137c = 0;
        this.f63138e = 0.0533f;
        this.f63139f = CaptionStyleCompat.f62929g;
        this.f63140g = 0.08f;
    }
}
