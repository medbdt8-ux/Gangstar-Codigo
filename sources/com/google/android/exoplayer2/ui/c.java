package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z2.b;

/* JADX INFO: loaded from: classes5.dex */
final class c extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f24716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f24717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24718c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f24719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CaptionStyleCompat f24720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f24721g;

    public c(Context context) {
        this(context, null);
    }

    private static z2.b a(z2.b bVar) {
        b.C1140b textAlignment = bVar.buildUpon().setPosition(-3.4028235E38f).setPositionAnchor(Integer.MIN_VALUE).setTextAlignment(null);
        if (bVar.f83467g == 0) {
            textAlignment.setLine(1.0f - bVar.f83466f, 0);
        } else {
            textAlignment.setLine((-bVar.f83466f) - 1.0f, 1);
        }
        int i10 = bVar.f83468h;
        if (i10 == 0) {
            textAlignment.setLineAnchor(2);
        } else if (i10 == 2) {
            textAlignment.setLineAnchor(0);
        }
        return textAlignment.build();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.f24717b;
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
        float fResolveTextSize = SubtitleViewUtils.resolveTextSize(this.f24718c, this.f24719e, height, i10);
        if (fResolveTextSize <= 0.0f) {
            return;
        }
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            z2.b bVarA = (z2.b) list.get(i11);
            if (bVarA.f83477q != Integer.MIN_VALUE) {
                bVarA = a(bVarA);
            }
            z2.b bVar = bVarA;
            int i12 = paddingBottom;
            ((j0) this.f24716a.get(i11)).draw(bVar, this.f24720f, fResolveTextSize, SubtitleViewUtils.resolveTextSize(bVar.f83475o, bVar.f83476p, height, i10), this.f24721g, canvas, paddingLeft, paddingTop, width, i12);
            i11++;
            size = size;
            i10 = i10;
            paddingBottom = i12;
            width = width;
        }
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.a
    public void update(List<z2.b> list, CaptionStyleCompat captionStyleCompat, float f10, int i10, float f11) {
        this.f24717b = list;
        this.f24720f = captionStyleCompat;
        this.f24719e = f10;
        this.f24718c = i10;
        this.f24721g = f11;
        while (this.f24716a.size() < list.size()) {
            this.f24716a.add(new j0(getContext()));
        }
        invalidate();
    }

    public c(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24716a = new ArrayList();
        this.f24717b = Collections.emptyList();
        this.f24718c = 0;
        this.f24719e = 0.0533f;
        this.f24720f = CaptionStyleCompat.f24440g;
        this.f24721g = 0.08f;
    }
}
