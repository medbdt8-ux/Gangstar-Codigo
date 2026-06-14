package com.fyber.inneractive.sdk.flow;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.fyber.inneractive.sdk.external.MediaView;
import com.fyber.inneractive.sdk.external.NativeAdContent;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 extends x implements NativeAdContent, com.fyber.inneractive.sdk.flow.nativead.u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f15950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f15951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f15952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f15953j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f15954k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Uri f15955l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Uri f15956m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public MediaView f15957n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Float f15958o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Float f15959p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f15960q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.fyber.inneractive.sdk.flow.nativead.r f15961r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public t0 f15962s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashMap f15963t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.fyber.inneractive.sdk.flow.nativead.j f15964u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.fyber.inneractive.sdk.flow.nativead.a f15965v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f15966w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f15967x;

    public w0(com.fyber.inneractive.sdk.config.s0 s0Var, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(s0Var, rVar);
        this.f15960q = new ArrayList();
        this.f15963t = new HashMap();
        this.f15966w = new ArrayList();
        this.f15967x = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.flow.w0.b(java.lang.String):void");
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final void bindMediaView(MediaView mediaView) {
        this.f15957n = mediaView;
        com.fyber.inneractive.sdk.flow.nativead.a aVar = this.f15965v;
        if (aVar != null) {
            aVar.bind(mediaView);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final void destroy() {
        t0 t0Var = this.f15962s;
        if (t0Var != null) {
            t0Var.destroy();
            this.f15962s = null;
        }
        com.fyber.inneractive.sdk.flow.nativead.j jVar = this.f15964u;
        if (jVar != null) {
            jVar.f15736b = null;
            jVar.f15737c.f15765a = null;
            this.f15964u = null;
        }
        if (this.f15965v != null) {
            this.f15965v = null;
        }
        for (View view : this.f15960q) {
            if (view != null) {
                view.setOnClickListener(null);
            }
        }
        for (View view2 : this.f15960q) {
            if (view2 != null) {
                view2.setOnTouchListener(null);
            }
        }
        this.f15961r = null;
        this.f15960q.clear();
        this.f15954k = null;
        this.f15958o = null;
        this.f15955l = null;
        this.f15950g = null;
        this.f15956m = null;
        this.f15957n = null;
        this.f15951h = null;
        this.f15953j = null;
        this.f15952i = null;
        this.f15959p = null;
        this.f15963t.clear();
        this.f15966w.clear();
        this.f15967x.clear();
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final boolean e() {
        return (this.f15956m == null && this.f15957n == null) ? false : true;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final String getAdCallToAction() {
        return this.f15952i;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final String getAdDescription() {
        return this.f15951h;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final String getAdTitle() {
        return this.f15950g;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final String getAdvertiserName() {
        return this.f15953j;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final Uri getAppIcon() {
        return this.f15955l;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final Float getMediaAspectRatio() {
        return this.f15959p;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final MediaView getMediaView() {
        return this.f15957n;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final String getPrice() {
        return this.f15954k;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final Float getRating() {
        return this.f15958o;
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public boolean isVideoAd() {
        return this.f15962s != null;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final void registerViewsForInteraction(ViewGroup viewGroup, MediaView mediaView, ImageView imageView, Collection collection) {
        this.f15960q.clear();
        if (collection != null) {
            this.f15960q.addAll(collection);
        }
        if (viewGroup != null && !this.f15960q.contains(viewGroup)) {
            this.f15960q.add(viewGroup);
        }
        if (mediaView != null && !this.f15960q.contains(mediaView)) {
            this.f15960q.add(mediaView);
        }
        if (imageView != null && !this.f15960q.contains(imageView)) {
            this.f15960q.add(imageView);
        }
        MediaView mediaView2 = this.f15957n;
        if (mediaView2 == null || mediaView2.getContext() == null) {
            IAlog.b("%sCould not attach NativeAdViewGestureDetector, MediaView or its context are null", "w0");
            return;
        }
        this.f15961r = new com.fyber.inneractive.sdk.flow.nativead.r(this.f15957n.getContext(), this);
        for (View view : this.f15960q) {
            if (view != null) {
                view.setOnTouchListener(this.f15961r);
            }
        }
    }
}
