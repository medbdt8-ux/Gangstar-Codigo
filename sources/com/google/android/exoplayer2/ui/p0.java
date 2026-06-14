package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class p0 extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f24898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WebView f24899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f24900c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CaptionStyleCompat f24901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f24902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f24904h;

    class a extends WebView {
        a(p0 p0Var, Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24905a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f24905a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24905a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24905a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public p0(Context context) {
        this(context, null);
    }

    private static int a(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String b(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i10 = b.f24905a[alignment.ordinal()];
        return i10 != 1 ? i10 != 2 ? "center" : "end" : "start";
    }

    private static String c(CaptionStyleCompat captionStyleCompat) {
        int i10 = captionStyleCompat.f24444d;
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "unset" : Util.formatInvariant("-0.05em -0.05em 0.15em %s", HtmlUtils.toCssRgba(captionStyleCompat.f24445e)) : Util.formatInvariant("0.06em 0.08em 0.15em %s", HtmlUtils.toCssRgba(captionStyleCompat.f24445e)) : Util.formatInvariant("0.1em 0.12em 0.15em %s", HtmlUtils.toCssRgba(captionStyleCompat.f24445e)) : Util.formatInvariant("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", HtmlUtils.toCssRgba(captionStyleCompat.f24445e));
    }

    private String d(int i10, float f10) {
        float fResolveTextSize = SubtitleViewUtils.resolveTextSize(i10, f10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fResolveTextSize == -3.4028235E38f ? "unset" : Util.formatInvariant("%.2fpx", Float.valueOf(fResolveTextSize / getContext().getResources().getDisplayMetrics().density));
    }

    private static String e(int i10) {
        return i10 != 1 ? i10 != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    private static String f(z2.b bVar) {
        float f10 = bVar.f83478r;
        if (f10 == 0.0f) {
            return "";
        }
        int i10 = bVar.f83477q;
        return Util.formatInvariant("%s(%.2fdeg)", (i10 == 2 || i10 == 1) ? "skewY" : "skewX", Float.valueOf(f10));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void g() {
        /*
            Method dump skipped, instruction units count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.p0.g():void");
    }

    public void destroy() {
        this.f24899b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.f24900c.isEmpty()) {
            return;
        }
        g();
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.a
    public void update(List<z2.b> list, CaptionStyleCompat captionStyleCompat, float f10, int i10, float f11) {
        this.f24901e = captionStyleCompat;
        this.f24902f = f10;
        this.f24903g = i10;
        this.f24904h = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            z2.b bVar = list.get(i11);
            if (bVar.f83465e != null) {
                arrayList.add(bVar);
            } else {
                arrayList2.add(bVar);
            }
        }
        if (!this.f24900c.isEmpty() || !arrayList2.isEmpty()) {
            this.f24900c = arrayList2;
            g();
        }
        this.f24898a.update(arrayList, captionStyleCompat, f10, i10, f11);
        invalidate();
    }

    public p0(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24900c = Collections.emptyList();
        this.f24901e = CaptionStyleCompat.f24440g;
        this.f24902f = 0.0533f;
        this.f24903g = 0;
        this.f24904h = 0.08f;
        c cVar = new c(context, attributeSet);
        this.f24898a = cVar;
        a aVar = new a(this, context, attributeSet);
        this.f24899b = aVar;
        aVar.setBackgroundColor(0);
        addView(cVar);
        addView(aVar);
    }
}
