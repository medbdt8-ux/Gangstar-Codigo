package io.bidmachine.media3.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class x0 extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.ui.a f63337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WebView f63338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f63339c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CaptionStyleCompat f63340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f63341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f63343h;

    class a extends WebView {
        a(Context context, AttributeSet attributeSet) {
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
        static final /* synthetic */ int[] f63345a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f63345a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63345a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63345a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public x0(Context context) {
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
        int i10 = b.f63345a[alignment.ordinal()];
        return i10 != 1 ? i10 != 2 ? "center" : "end" : "start";
    }

    private static String c(CaptionStyleCompat captionStyleCompat) {
        int i10 = captionStyleCompat.f62933d;
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "unset" : Util.formatInvariant("-0.05em -0.05em 0.15em %s", HtmlUtils.toCssRgba(captionStyleCompat.f62934e)) : Util.formatInvariant("0.06em 0.08em 0.15em %s", HtmlUtils.toCssRgba(captionStyleCompat.f62934e)) : Util.formatInvariant("0.1em 0.12em 0.15em %s", HtmlUtils.toCssRgba(captionStyleCompat.f62934e)) : Util.formatInvariant("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", HtmlUtils.toCssRgba(captionStyleCompat.f62934e));
    }

    private String d(int i10, float f10) {
        float fResolveTextSize = SubtitleViewUtils.resolveTextSize(i10, f10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fResolveTextSize == -3.4028235E38f ? "unset" : Util.formatInvariant("%.2fpx", Float.valueOf(fResolveTextSize / getContext().getResources().getDisplayMetrics().density));
    }

    private static String e(int i10) {
        return i10 != 1 ? i10 != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    private static String f(Cue cue) {
        float f10 = cue.f57934q;
        if (f10 == 0.0f) {
            return "";
        }
        int i10 = cue.f57933p;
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
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.ui.x0.g():void");
    }

    public void destroy() {
        this.f63338b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.f63339c.isEmpty()) {
            return;
        }
        g();
    }

    @Override // io.bidmachine.media3.ui.SubtitleView.a
    public void update(List<Cue> list, CaptionStyleCompat captionStyleCompat, float f10, int i10, float f11) {
        this.f63340e = captionStyleCompat;
        this.f63341f = f10;
        this.f63342g = i10;
        this.f63343h = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            Cue cue = list.get(i11);
            if (cue.f57921d != null) {
                arrayList.add(cue);
            } else {
                arrayList2.add(cue);
            }
        }
        if (!this.f63339c.isEmpty() || !arrayList2.isEmpty()) {
            this.f63339c = arrayList2;
            g();
        }
        this.f63337a.update(arrayList, captionStyleCompat, f10, i10, f11);
        invalidate();
    }

    public x0(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63339c = Collections.emptyList();
        this.f63340e = CaptionStyleCompat.f62929g;
        this.f63341f = 0.0533f;
        this.f63342g = 0;
        this.f63343h = 0.08f;
        io.bidmachine.media3.ui.a aVar = new io.bidmachine.media3.ui.a(context, attributeSet);
        this.f63337a = aVar;
        a aVar2 = new a(context, attributeSet);
        this.f63338b = aVar2;
        aVar2.setBackgroundColor(0);
        addView(aVar);
        addView(aVar2);
    }
}
