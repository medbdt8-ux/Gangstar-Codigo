package io.bidmachine.media3.ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes9.dex */
public final class CaptionStyleCompat {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CaptionStyleCompat f62929g = new CaptionStyleCompat(-1, ViewCompat.MEASURED_STATE_MASK, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f62931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f62932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f62933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f62934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f62935f;

    public CaptionStyleCompat(int i10, int i11, int i12, int i13, int i14, @Nullable Typeface typeface) {
        this.f62930a = i10;
        this.f62931b = i11;
        this.f62932c = i12;
        this.f62933d = i13;
        this.f62934e = i14;
        this.f62935f = typeface;
    }

    public static CaptionStyleCompat createFromCaptionStyle(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f62929g.f62930a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f62929g.f62931b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f62929g.f62932c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f62929g.f62933d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f62929g.f62934e, captionStyle.getTypeface());
    }
}
