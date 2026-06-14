package com.mbridge.msdk.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.image.c;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes8.dex */
public class MBAdChoice extends MBImageView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f47190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f47191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f47192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f47193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CampaignEx f47194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.foundation.feedback.a f47195h;

    class a implements com.mbridge.msdk.foundation.feedback.a {
        a() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
        }
    }

    class b implements c {
        b() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            MBAdChoice.this.setImageBitmap(bitmap);
        }
    }

    public MBAdChoice(Context context) {
        super(context);
        this.f47191d = "";
        this.f47192e = "";
        this.f47193f = "";
        this.f47190c = context;
        b();
    }

    private boolean a(CampaignEx campaignEx) {
        this.f47194g = campaignEx;
        g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        c(campaignEx, gVarD);
        a(campaignEx, gVarD);
        b(campaignEx, gVarD);
        boolean z10 = (TextUtils.isEmpty(this.f47191d) || TextUtils.isEmpty(this.f47192e) || TextUtils.isEmpty(this.f47193f)) ? false : true;
        setImageUrl(this.f47191d);
        return z10;
    }

    private void b() {
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        setClickable(true);
    }

    private void c(CampaignEx campaignEx, g gVar) {
        this.f47194g = campaignEx;
        if (campaignEx == null) {
            if (gVar != null) {
                this.f47192e = gVar.c();
                return;
            }
            return;
        }
        String privacyUrl = campaignEx.getPrivacyUrl();
        this.f47192e = privacyUrl;
        if (TextUtils.isEmpty(privacyUrl)) {
            CampaignEx.a adchoice = campaignEx.getAdchoice();
            if (adchoice != null) {
                this.f47192e = adchoice.h();
            }
            if (TextUtils.isEmpty(this.f47192e) && gVar != null) {
                this.f47192e = gVar.c();
            }
            if (TextUtils.isEmpty(this.f47192e)) {
                this.f47192e = d.h().f42598g;
            }
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f47195h == null) {
            this.f47195h = new a();
        }
        v0.a(this.f47194g, this.f47195h, 4, "");
        return true;
    }

    public void setCampaign(Campaign campaign) {
        if (!(campaign instanceof CampaignEx)) {
            this.f47194g = null;
            return;
        }
        CampaignEx campaignEx = (CampaignEx) campaign;
        this.f47194g = campaignEx;
        if (a(campaignEx)) {
            a();
        }
    }

    public void setFeedbackDialogEventListener(com.mbridge.msdk.foundation.feedback.a aVar) {
        this.f47195h = aVar;
    }

    private void b(CampaignEx campaignEx, g gVar) {
        this.f47194g = campaignEx;
        if (campaignEx == null) {
            if (gVar != null) {
                this.f47193f = gVar.d();
                return;
            }
            return;
        }
        CampaignEx.a adchoice = campaignEx.getAdchoice();
        if (adchoice != null) {
            this.f47193f = adchoice.i();
        }
        if (!TextUtils.isEmpty(this.f47193f) || gVar == null) {
            return;
        }
        this.f47193f = gVar.d();
    }

    public MBAdChoice(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f47191d = "";
        this.f47192e = "";
        this.f47193f = "";
        this.f47190c = context;
        b();
    }

    private void a() {
        if (this.f47190c != null) {
            com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(this.f47191d, new b());
        }
    }

    private void a(CampaignEx campaignEx, g gVar) {
        this.f47194g = campaignEx;
        if (campaignEx == null) {
            if (gVar != null) {
                this.f47191d = gVar.b();
                return;
            }
            return;
        }
        CampaignEx.a adchoice = campaignEx.getAdchoice();
        if (adchoice != null) {
            this.f47191d = adchoice.g();
        }
        if (!TextUtils.isEmpty(this.f47191d) || gVar == null) {
            return;
        }
        this.f47191d = gVar.b();
    }

    public MBAdChoice(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f47191d = "";
        this.f47192e = "";
        this.f47193f = "";
        this.f47190c = context;
        b();
    }
}
