package com.google.android.exoplayer2.ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class CaptionStyleCompat {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CaptionStyleCompat f24440g = new CaptionStyleCompat(-1, ViewCompat.MEASURED_STATE_MASK, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f24445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f24446f;

    public CaptionStyleCompat(int i10, int i11, int i12, int i13, int i14, @Nullable Typeface typeface) {
        this.f24441a = i10;
        this.f24442b = i11;
        this.f24443c = i12;
        this.f24444d = i13;
        this.f24445e = i14;
        this.f24446f = typeface;
    }

    private static CaptionStyleCompat a(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    private static CaptionStyleCompat b(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f24440g.f24441a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f24440g.f24442b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f24440g.f24443c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f24440g.f24444d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f24440g.f24445e, captionStyle.getTypeface());
    }

    @RequiresApi(19)
    public static CaptionStyleCompat createFromCaptionStyle(CaptioningManager.CaptionStyle captionStyle) {
        return Util.f25287a >= 21 ? b(captionStyle) : a(captionStyle);
    }
}
