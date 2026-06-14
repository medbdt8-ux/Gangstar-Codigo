package com.mbridge.msdk.splash.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.click.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a0;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public class BaseSplashPopView extends RelativeLayout {
    public static final int TYPE_POP_DEFAULT = 1;
    public static final int TYPE_POP_LARGE = 4;
    public static final int TYPE_POP_MEDIUM = 3;
    public static final int TYPE_POP_SMALL = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final AtomicInteger f44800v = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f44801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f44802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CampaignEx f44804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.mbridge.msdk.splash.middle.d f44805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f44806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f44807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f44808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f44809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f44810j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f44811k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f44812l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f44813m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Handler f44814n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f44815o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected com.mbridge.msdk.click.a f44816p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private j f44817q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Runnable f44818r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Runnable f44819s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    View.OnClickListener f44820t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    View.OnClickListener f44821u;

    class a implements j {
        a() {
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            u0.a(campaign, BaseSplashPopView.this);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            u0.a(campaign, BaseSplashPopView.this);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            int iA;
            int iA2;
            if (BaseSplashPopView.this.f44803c == 1) {
                int iMin = Math.min(BaseSplashPopView.this.getWidth(), BaseSplashPopView.this.getHeight());
                int iA3 = (v0.a(BaseSplashPopView.this.getContext(), 60.0f) - Math.min(Math.max(iMin / 4, 70), iMin)) / 2;
                iA = v0.a(BaseSplashPopView.this.getContext(), 23.0f) + iA3;
                iA2 = v0.a(BaseSplashPopView.this.getContext(), 10.0f) + iA3;
            } else {
                iA = 0;
                iA2 = 0;
            }
            u0.a(campaign, BaseSplashPopView.this, iA, iA2);
        }
    }

    class b implements com.mbridge.msdk.foundation.same.image.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f44823a;

        b(boolean z10) {
            this.f44823a = z10;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            q0.b("MBSplashPopView", str);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                Bitmap bitmapB = this.f44823a ? p0.b(bitmap) : p0.a(bitmap, 1, 16);
                ImageView imageView = BaseSplashPopView.this.f44806f;
                if (bitmapB != null) {
                    bitmap = bitmapB;
                }
                imageView.setImageBitmap(bitmap);
            } catch (Throwable th) {
                q0.b("MBSplashPopView", th.getMessage());
            }
        }
    }

    class c implements com.mbridge.msdk.foundation.same.image.c {
        c() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            q0.b("MBSplashPopView", str);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                BaseSplashPopView.this.f44808h.setImageBitmap(a0.a(bitmap, 10));
            } catch (Throwable th) {
                q0.b("MBSplashPopView", th.getMessage());
            }
        }
    }

    class d implements com.mbridge.msdk.foundation.same.image.c {
        d() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            q0.b("MBSplashPopView", str);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                BaseSplashPopView.this.f44807g.setImageBitmap(p0.a(bitmap, 1, 16));
            } catch (Throwable th) {
                q0.b("MBSplashPopView", th.getMessage());
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseSplashPopView.this.f44812l != null) {
                if (BaseSplashPopView.this.f44813m != 0) {
                    BaseSplashPopView.g(BaseSplashPopView.this);
                    BaseSplashPopView.this.f44812l.setText(String.valueOf(BaseSplashPopView.this.f44813m));
                    BaseSplashPopView baseSplashPopView = BaseSplashPopView.this;
                    baseSplashPopView.f44814n.postDelayed(baseSplashPopView.f44818r, 1000L);
                    return;
                }
                BaseSplashPopView.this.f44813m = -1;
                BaseSplashPopView.this.g();
                BaseSplashPopView baseSplashPopView2 = BaseSplashPopView.this;
                baseSplashPopView2.f44814n.removeCallbacks(baseSplashPopView2.f44818r);
                BaseSplashPopView baseSplashPopView3 = BaseSplashPopView.this;
                com.mbridge.msdk.splash.middle.d dVar = baseSplashPopView3.f44805e;
                if (dVar != null) {
                    dVar.a(new MBridgeIds(baseSplashPopView3.f44801a, baseSplashPopView3.f44802b), 5);
                }
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSplashPopView baseSplashPopView = BaseSplashPopView.this;
            com.mbridge.msdk.splash.middle.d dVar = baseSplashPopView.f44805e;
            if (dVar != null) {
                dVar.a(new MBridgeIds(baseSplashPopView.f44801a, baseSplashPopView.f44802b), BaseSplashPopView.this.getWidth(), BaseSplashPopView.this.getHeight(), BaseSplashPopView.this.f44803c);
            }
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseSplashPopView baseSplashPopView = BaseSplashPopView.this;
            if (baseSplashPopView.f44805e != null) {
                baseSplashPopView.b(baseSplashPopView.f44804d);
            }
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseSplashPopView baseSplashPopView;
            com.mbridge.msdk.splash.middle.d dVar;
            if (BaseSplashPopView.this.f44813m <= 0 && (dVar = (baseSplashPopView = BaseSplashPopView.this).f44805e) != null) {
                dVar.a(new MBridgeIds(baseSplashPopView.f44801a, baseSplashPopView.f44802b), 4);
            }
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f44831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f44832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f44833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CampaignEx f44834d;

        public i(String str, String str2, int i10, CampaignEx campaignEx) {
            this.f44831a = str;
            this.f44832b = str2;
            this.f44833c = i10;
            this.f44834d = campaignEx;
        }

        public CampaignEx a() {
            return this.f44834d;
        }

        public String b() {
            return this.f44831a;
        }

        public String c() {
            return this.f44832b;
        }

        public int d() {
            return this.f44833c;
        }
    }

    public BaseSplashPopView(Context context, i iVar, com.mbridge.msdk.splash.middle.d dVar) {
        super(context);
        this.f44803c = 1;
        this.f44813m = -1;
        this.f44814n = new Handler();
        this.f44815o = false;
        this.f44817q = new a();
        this.f44818r = new e();
        this.f44819s = new f();
        this.f44820t = new g();
        this.f44821u = new h();
        if (iVar == null) {
            throw new IllegalArgumentException("Parameters is NULL, can't gen view.");
        }
        this.f44802b = iVar.c();
        this.f44801a = iVar.b();
        this.f44803c = iVar.d();
        this.f44804d = iVar.a();
        this.f44805e = dVar;
        a();
    }

    static /* synthetic */ int g(BaseSplashPopView baseSplashPopView) {
        int i10 = baseSplashPopView.f44813m;
        baseSplashPopView.f44813m = i10 - 1;
        return i10;
    }

    public static int generateViewId() {
        AtomicInteger atomicInteger;
        int i10;
        int i11;
        do {
            atomicInteger = f44800v;
            i10 = atomicInteger.get();
            i11 = i10 + 1;
            if (i11 > 16777215) {
                i11 = 1;
            }
        } while (!atomicInteger.compareAndSet(i10, i11));
        return i10;
    }

    private void setBackgroundImage(String str) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(str, new c());
    }

    private void setForegroundImage(String str) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(str, new d());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f44805e != null) {
            postDelayed(this.f44819s, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    public void pauseCountDown() {
        this.f44815o = true;
        if (this.f44812l != null) {
            this.f44814n.removeCallbacks(this.f44818r);
        }
    }

    public void reStartCountDown() {
        if (this.f44815o) {
            this.f44815o = false;
            int i10 = this.f44813m;
            if (i10 == -1 || i10 == 0) {
                g();
                return;
            }
            TextView textView = this.f44812l;
            if (textView != null) {
                textView.setText(String.valueOf(i10));
                this.f44814n.postDelayed(this.f44818r, 1000L);
            }
        }
    }

    public void release() {
        try {
            this.f44814n.removeCallbacks(this.f44819s);
            this.f44814n.removeCallbacks(this.f44818r);
            this.f44818r = null;
            detachAllViewsFromParent();
            this.f44804d = null;
            this.f44805e = null;
        } catch (Exception e10) {
            q0.b("MBSplashPopView", e10.getMessage());
        }
    }

    public void setPopViewType(i iVar, com.mbridge.msdk.splash.middle.d dVar) {
        if (iVar == null) {
            throw new IllegalArgumentException("Parameters is NULL, can't gen view.");
        }
        this.f44802b = iVar.c();
        this.f44801a = iVar.b();
        this.f44803c = iVar.d();
        this.f44804d = iVar.a();
        this.f44805e = dVar;
        a();
    }

    public void startCountDown() {
        this.f44814n.removeCallbacks(this.f44818r);
        CampaignEx campaignEx = this.f44804d;
        if (campaignEx == null || this.f44803c != 1) {
            return;
        }
        int flbSkipTime = campaignEx.getFlbSkipTime();
        if (flbSkipTime <= 0) {
            g();
            return;
        }
        this.f44813m = flbSkipTime;
        TextView textView = this.f44812l;
        if (textView != null) {
            textView.setText(String.valueOf(flbSkipTime));
            this.f44814n.postDelayed(this.f44818r, 1000L);
        }
    }

    private void b() {
        String language;
        this.f44809i = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(v0.a(getContext(), 32.0f), v0.a(getContext(), 13.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(8, this.f44806f.getId());
        this.f44809i.setLayoutParams(layoutParams);
        try {
            language = getResources().getConfiguration().locale.getLanguage();
        } catch (Throwable th) {
            q0.b("MBSplashPopView", th.getMessage());
            language = "ZH";
        }
        this.f44809i.setBackgroundResource((language.toUpperCase().equals("CN") || language.toUpperCase().equals("ZH")) ? getResources().getIdentifier("mbridge_splash_pop_ad", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()) : getResources().getIdentifier("mbridge_splash_pop_ad_en", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        addView(this.f44809i);
    }

    private void c() {
        View imageView = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(v0.a(getContext(), 80.0f), v0.a(getContext(), 80.0f));
        layoutParams.addRule(9);
        layoutParams.topMargin = v0.a(getContext(), 16.0f);
        imageView.setId(generateViewId());
        imageView.setLayoutParams(layoutParams);
        imageView.setBackgroundResource(getResources().getIdentifier("mbridge_splash_popview_default", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        this.f44806f = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(v0.a(getContext(), 60.0f), v0.a(getContext(), 60.0f));
        layoutParams2.addRule(6, imageView.getId());
        layoutParams2.topMargin = v0.a(getContext(), 7.0f);
        layoutParams2.leftMargin = v0.a(getContext(), 10.0f);
        this.f44806f.setId(generateViewId());
        this.f44806f.setLayoutParams(layoutParams2);
        this.f44806f.setScaleType(ImageView.ScaleType.FIT_CENTER);
        CampaignEx campaignEx = this.f44804d;
        if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getIconUrl())) {
            a(this.f44804d.getIconUrl(), true);
        }
        this.f44812l = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(5, imageView.getId());
        layoutParams3.addRule(8, imageView.getId());
        layoutParams3.leftMargin = v0.a(getContext(), 62.0f);
        layoutParams3.bottomMargin = v0.a(getContext(), 70.0f);
        this.f44812l.setId(generateViewId());
        this.f44812l.setTextSize(10.0f);
        this.f44812l.setTextColor(-1);
        this.f44812l.setGravity(17);
        this.f44812l.setMinWidth(v0.a(getContext(), 16.0f));
        this.f44812l.setMaxHeight(v0.a(getContext(), 16.0f));
        this.f44812l.setLayoutParams(layoutParams3);
        this.f44812l.setBackgroundResource(getResources().getIdentifier("mbridge_cm_circle_50black", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        addView(imageView);
        addView(this.f44812l);
        addView(this.f44806f);
        CampaignEx campaignEx2 = this.f44804d;
        if (campaignEx2 != null && campaignEx2.getFlbSkipTime() <= 0) {
            g();
        }
        CampaignEx campaignEx3 = this.f44804d;
        if (campaignEx3 != null) {
            b1.a(this, campaignEx3.getLocalRequestId(), this.f44804d.getLocalAllowTrackClick());
        }
        setOnClickListener(this.f44820t);
        this.f44812l.setOnClickListener(this.f44821u);
    }

    private void d() {
        this.f44808h = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, v0.a(getContext(), 131.0f));
        layoutParams.addRule(10);
        layoutParams.addRule(14);
        this.f44808h.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f44808h.setId(generateViewId());
        this.f44808h.setLayoutParams(layoutParams);
        setBackgroundImage(this.f44804d.getImageUrl());
        this.f44807g = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, v0.a(getContext(), 131.0f));
        layoutParams2.addRule(10);
        layoutParams2.addRule(14);
        this.f44807g.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f44807g.setId(generateViewId());
        this.f44807g.setLayoutParams(layoutParams2);
        setForegroundImage(this.f44804d.getImageUrl());
        this.f44806f = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(v0.a(getContext(), 50.0f), v0.a(getContext(), 50.0f));
        layoutParams3.addRule(9);
        layoutParams3.addRule(3, this.f44808h.getId());
        layoutParams3.topMargin = 20;
        this.f44806f.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f44806f.setId(generateViewId());
        this.f44806f.setLayoutParams(layoutParams3);
        a(this.f44804d.getIconUrl(), false);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(1, this.f44806f.getId());
        layoutParams4.addRule(6, this.f44806f.getId());
        layoutParams4.addRule(8, this.f44806f.getId());
        layoutParams4.leftMargin = v0.a(getContext(), 8.0f);
        layoutParams4.rightMargin = v0.a(getContext(), 8.0f);
        relativeLayout.setLayoutParams(layoutParams4);
        relativeLayout.setGravity(16);
        TextView textView = new TextView(getContext());
        this.f44810j = textView;
        textView.setId(generateViewId());
        this.f44810j.setGravity(16);
        this.f44810j.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.f44810j.setTextSize(12.0f);
        this.f44810j.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        TextView textView2 = this.f44810j;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MARQUEE;
        textView2.setEllipsize(truncateAt);
        this.f44810j.setMarqueeRepeatLimit(-1);
        this.f44810j.setSelected(true);
        this.f44810j.setSingleLine(true);
        this.f44810j.setText(this.f44804d.getAppName());
        TextView textView3 = new TextView(getContext());
        this.f44811k = textView3;
        textView3.setId(generateViewId());
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(5, this.f44810j.getId());
        layoutParams5.addRule(3, this.f44810j.getId());
        layoutParams5.topMargin = v0.a(getContext(), 4.0f);
        layoutParams5.rightMargin = v0.a(getContext(), 36.0f);
        this.f44811k.setGravity(16);
        this.f44811k.setLayoutParams(layoutParams5);
        this.f44811k.setTextSize(8.0f);
        this.f44811k.setTextColor(-10066330);
        this.f44811k.setEllipsize(truncateAt);
        this.f44811k.setMarqueeRepeatLimit(-1);
        this.f44811k.setSelected(true);
        this.f44811k.setSingleLine(true);
        this.f44811k.setText(this.f44804d.getAppDesc());
        relativeLayout.addView(this.f44810j);
        relativeLayout.addView(this.f44811k);
        addView(this.f44808h);
        addView(this.f44807g);
        addView(this.f44806f);
        addView(relativeLayout);
        b();
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", 297);
        if (TextUtils.isEmpty(this.f44804d.getBidToken())) {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        }
        b1.a(this, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, this.f44804d.getBidToken(), eVar, this.f44804d, this.f44802b).t(), this.f44804d.getLocalAllowTrackClick());
        setOnClickListener(this.f44820t);
    }

    private void e() {
        int iA = v0.a(getContext(), 4.0f);
        this.f44806f = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(v0.a(getContext(), 50.0f), v0.a(getContext(), 50.0f));
        layoutParams.addRule(9);
        this.f44806f.setId(generateViewId());
        this.f44806f.setLayoutParams(layoutParams);
        this.f44806f.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f44806f.setPadding(iA, iA, iA, iA);
        a(this.f44804d.getIconUrl(), false);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(1, this.f44806f.getId());
        layoutParams2.addRule(6, this.f44806f.getId());
        layoutParams2.addRule(8, this.f44806f.getId());
        layoutParams2.leftMargin = v0.a(getContext(), 8.0f);
        layoutParams2.rightMargin = v0.a(getContext(), 8.0f);
        relativeLayout.setLayoutParams(layoutParams2);
        relativeLayout.setGravity(16);
        TextView textView = new TextView(getContext());
        this.f44810j = textView;
        textView.setId(generateViewId());
        this.f44810j.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.f44810j.setGravity(16);
        this.f44810j.setTextSize(12.0f);
        this.f44810j.setSelected(true);
        TextView textView2 = this.f44810j;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MARQUEE;
        textView2.setEllipsize(truncateAt);
        this.f44810j.setMarqueeRepeatLimit(-1);
        this.f44810j.setSingleLine(true);
        this.f44810j.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.f44810j.setText(this.f44804d.getAppName());
        TextView textView3 = new TextView(getContext());
        this.f44811k = textView3;
        textView3.setId(generateViewId());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(5, this.f44810j.getId());
        layoutParams3.addRule(3, this.f44810j.getId());
        layoutParams3.topMargin = v0.a(getContext(), 4.0f);
        layoutParams3.rightMargin = v0.a(getContext(), 36.0f);
        this.f44811k.setGravity(16);
        this.f44811k.setLayoutParams(layoutParams3);
        this.f44811k.setTextSize(8.0f);
        this.f44811k.setTextColor(-10066330);
        this.f44811k.setEllipsize(truncateAt);
        this.f44811k.setMarqueeRepeatLimit(-1);
        this.f44811k.setSelected(true);
        this.f44811k.setSingleLine(true);
        this.f44811k.setText(this.f44804d.getAppDesc());
        relativeLayout.addView(this.f44810j);
        relativeLayout.addView(this.f44811k);
        setBackgroundResource(getResources().getIdentifier("mbridge_shape_corners_bg", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        addView(this.f44806f);
        addView(relativeLayout);
        b();
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", 297);
        if (TextUtils.isEmpty(this.f44804d.getBidToken())) {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        }
        b1.a(this, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, this.f44804d.getBidToken(), eVar, this.f44804d, this.f44802b).t(), this.f44804d.getLocalAllowTrackClick());
        setOnClickListener(this.f44820t);
    }

    private void f() {
        int iA = v0.a(getContext(), 4.0f);
        this.f44806f = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(v0.a(getContext(), 28.0f), v0.a(getContext(), 28.0f));
        layoutParams.addRule(9);
        this.f44806f.setId(generateViewId());
        this.f44806f.setLayoutParams(layoutParams);
        this.f44806f.setPadding(iA, iA, iA, iA);
        this.f44806f.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        a(this.f44804d.getIconUrl(), false);
        TextView textView = new TextView(getContext());
        this.f44810j = textView;
        textView.setId(generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(1, this.f44806f.getId());
        layoutParams2.addRule(6, this.f44806f.getId());
        layoutParams2.addRule(8, this.f44806f.getId());
        layoutParams2.leftMargin = v0.a(getContext(), 4.0f);
        layoutParams2.rightMargin = v0.a(getContext(), 40.0f);
        this.f44810j.setLayoutParams(layoutParams2);
        this.f44810j.setGravity(16);
        this.f44810j.setTextSize(10.0f);
        this.f44810j.setSelected(true);
        this.f44810j.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        this.f44810j.setMarqueeRepeatLimit(-1);
        this.f44810j.setSingleLine(true);
        this.f44810j.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.f44810j.setText(this.f44804d.getAppName());
        setBackgroundResource(getResources().getIdentifier("mbridge_shape_corners_bg", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        addView(this.f44806f);
        addView(this.f44810j);
        b();
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", 297);
        if (TextUtils.isEmpty(this.f44804d.getBidToken())) {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        }
        b1.a(this, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, this.f44804d.getBidToken(), eVar, this.f44804d, this.f44802b).t(), this.f44804d.getLocalAllowTrackClick());
        setOnClickListener(this.f44820t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        TextView textView = this.f44812l;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = v0.a(getContext(), 16.0f);
            layoutParams.height = v0.a(getContext(), 16.0f);
            this.f44812l.setLayoutParams(layoutParams);
            this.f44812l.setText("");
            this.f44812l.setSelected(true);
            this.f44812l.setBackgroundResource(getResources().getIdentifier("mbridge_splash_popview_close", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        }
    }

    private void a() {
        if (this.f44804d == null) {
            return;
        }
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        int i10 = this.f44803c;
        if (i10 == 1) {
            c();
            return;
        }
        if (i10 == 2) {
            f();
        } else if (i10 == 3) {
            e();
        } else {
            if (i10 != 4) {
                return;
            }
            d();
        }
    }

    private void a(String str, boolean z10) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(str, new b(z10));
    }

    protected void a(CampaignEx campaignEx) {
        if (this.f44816p == null) {
            com.mbridge.msdk.click.a aVar = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f44802b);
            this.f44816p = aVar;
            aVar.a(this.f44817q);
        }
        campaignEx.setCampaignUnitId(this.f44802b);
        this.f44816p.a(campaignEx);
        if (!campaignEx.isReportClick()) {
            campaignEx.setReportClick(true);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), campaignEx);
        }
        com.mbridge.msdk.splash.middle.d dVar = this.f44805e;
        if (dVar != null) {
            dVar.a(new MBridgeIds(this.f44801a, this.f44802b));
            this.f44805e.a(new MBridgeIds(this.f44801a, this.f44802b), 6);
        }
    }

    protected void b(CampaignEx campaignEx) {
        com.mbridge.msdk.splash.report.a.a(campaignEx, this.f44802b);
    }

    public BaseSplashPopView(Context context) {
        super(context);
        this.f44803c = 1;
        this.f44813m = -1;
        this.f44814n = new Handler();
        this.f44815o = false;
        this.f44817q = new a();
        this.f44818r = new e();
        this.f44819s = new f();
        this.f44820t = new g();
        this.f44821u = new h();
        this.f44803c = 1;
        q0.c("MBSplashPopView", "Please call setPopViewType() to init.");
    }

    public BaseSplashPopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f44803c = 1;
        this.f44813m = -1;
        this.f44814n = new Handler();
        this.f44815o = false;
        this.f44817q = new a();
        this.f44818r = new e();
        this.f44819s = new f();
        this.f44820t = new g();
        this.f44821u = new h();
        this.f44803c = 1;
        q0.c("MBSplashPopView", "Please call setPopViewType() to init.");
    }

    public BaseSplashPopView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f44803c = 1;
        this.f44813m = -1;
        this.f44814n = new Handler();
        this.f44815o = false;
        this.f44817q = new a();
        this.f44818r = new e();
        this.f44819s = new f();
        this.f44820t = new g();
        this.f44821u = new h();
        this.f44803c = 1;
        q0.c("MBSplashPopView", "Please call setPopViewType() to init.");
    }

    @RequiresApi(api = 21)
    public BaseSplashPopView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f44803c = 1;
        this.f44813m = -1;
        this.f44814n = new Handler();
        this.f44815o = false;
        this.f44817q = new a();
        this.f44818r = new e();
        this.f44819s = new f();
        this.f44820t = new g();
        this.f44821u = new h();
        this.f44803c = 1;
        q0.c("MBSplashPopView", "Please call setPopViewType() to init.");
    }
}
