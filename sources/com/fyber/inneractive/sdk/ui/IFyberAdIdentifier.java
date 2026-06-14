package com.fyber.inneractive.sdk.ui;

import android.view.ViewGroup;
import com.fyber.inneractive.sdk.config.global.r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class IFyberAdIdentifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ClickListener f18747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f18754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f18755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f18756j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Corner f18757k = Corner.BOTTOM_LEFT;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.config.global.features.a f18758l;

    public interface ClickListener {
        void a();
    }

    public enum Corner {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT
    }

    public IFyberAdIdentifier(r rVar) {
        this.f18748b = 0;
        this.f18749c = 0;
        this.f18750d = 0;
        this.f18751e = 0;
        this.f18752f = 0;
        this.f18753g = null;
        this.f18754h = "";
        this.f18755i = "";
        this.f18756j = false;
        this.f18758l = com.fyber.inneractive.sdk.config.global.features.b.f15312e;
        if (rVar != null) {
            com.fyber.inneractive.sdk.config.global.features.b bVar = (com.fyber.inneractive.sdk.config.global.features.b) rVar.a(com.fyber.inneractive.sdk.config.global.features.b.class);
            Integer numA = bVar.a("ad_identifier_text_size_w");
            this.f18748b = numA != null ? numA.intValue() : 110;
            Integer numA2 = bVar.a("ad_identifier_text_size_h");
            this.f18749c = numA2 != null ? numA2.intValue() : 18;
            Integer numA3 = bVar.a("ad_identifier_image_size_w");
            this.f18750d = numA3 != null ? numA3.intValue() : 18;
            Integer numA4 = bVar.a("ad_identifier_image_size_h");
            this.f18751e = numA4 != null ? numA4.intValue() : 18;
            Integer numA5 = bVar.a("ad_identifier_text_size");
            this.f18752f = numA5 != null ? numA5.intValue() : 8;
            this.f18753g = bVar.a("ad_identifier_tint_color", "#75DCDCDC");
            this.f18758l = bVar.c();
            this.f18754h = bVar.a("ad_identifier_text", "Tap for more information");
            this.f18755i = bVar.a("ad_identifier_icon_url", null);
            this.f18756j = true;
        }
    }

    public abstract void a(ViewGroup viewGroup);
}
