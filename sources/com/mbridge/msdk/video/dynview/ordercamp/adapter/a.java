package com.mbridge.msdk.video.dynview.ordercamp.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.dycreator.baseview.MBFrameLayout;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.image.c;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.foundation.tools.z;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.io.File;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class a extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f46209a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f46210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<CampaignEx> f46211c;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.ordercamp.adapter.a$a, reason: collision with other inner class name */
    class C0569a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageView f46212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f46213b;

        C0569a(ImageView imageView, boolean z10) {
            this.f46212a = imageView;
            this.f46213b = z10;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            if (this.f46213b) {
                this.f46212a.setVisibility(8);
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                this.f46212a.setImageBitmap(bitmap);
            } catch (Throwable th) {
                q0.b("OrderCampAdapter", th.getMessage());
            }
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        RelativeLayout f46215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        MBRotationView f46216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        MBridgeImageView f46217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        RoundImageView f46218d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f46219e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f46220f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        TextView f46221g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        TextView f46222h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        MBridgeLevelLayoutView f46223i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        ImageView f46224j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        ImageView f46225k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        MBCusRoundImageView f46226l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        MBCusRoundImageView f46227m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        MBStarLevelLayoutView f46228n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        MBHeatLevelLayoutView f46229o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        MBFrameLayout f46230p;

        b() {
        }
    }

    public a(List<CampaignEx> list) {
        this.f46211c = list;
    }

    private void a(int i10, ViewGroup viewGroup) {
        List<CampaignEx> list = this.f46211c;
        if (list == null || this.f46210b == null || list.size() == 0) {
            return;
        }
        MBridgeImageView mBridgeImageView = this.f46210b.f46217c;
        if (mBridgeImageView != null) {
            a(mBridgeImageView, this.f46211c.get(i10).getImageUrl(), false);
        }
        ImageView imageView = this.f46210b.f46225k;
        if (imageView != null) {
            a(imageView, this.f46211c.get(i10).getImageUrl(), false);
        }
        RoundImageView roundImageView = this.f46210b.f46218d;
        if (roundImageView != null) {
            roundImageView.setBorderRadius(25);
            a(this.f46210b.f46218d, this.f46211c.get(i10).getIconUrl(), true);
        }
        double rating = this.f46211c.get(i10).getRating();
        if (rating <= 0.0d) {
            rating = 5.0d;
        }
        MBridgeLevelLayoutView mBridgeLevelLayoutView = this.f46210b.f46223i;
        if (mBridgeLevelLayoutView != null) {
            mBridgeLevelLayoutView.setRatingAndUser(rating, this.f46211c.get(i10).getNumberRating());
            this.f46210b.f46223i.setOrientation(0);
        }
        MBRotationView mBRotationView = this.f46210b.f46216b;
        if (mBRotationView != null) {
            mBRotationView.setWidthRatio(1.0f);
            this.f46210b.f46216b.setHeightRatio(1.0f);
            this.f46210b.f46216b.setAutoscroll(false);
        }
        MBridgeImageView mBridgeImageView2 = this.f46210b.f46217c;
        if (mBridgeImageView2 != null) {
            mBridgeImageView2.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
        }
    }

    private View b(int i10) throws Throwable {
        View viewA;
        String cMPTEntryUrl;
        String str;
        try {
            List<CampaignEx> list = this.f46211c;
            cMPTEntryUrl = "";
            if (list == null || list.get(i10) == null) {
                str = "501";
            } else {
                str = this.f46211c.get(i10).getMof_tplid() + "";
                cMPTEntryUrl = this.f46211c.get(i10).getCMPTEntryUrl();
            }
        } catch (Exception e10) {
            q0.b("OrderCampAdapter", e10.getMessage());
            viewA = null;
        }
        if (TextUtils.isEmpty(cMPTEntryUrl)) {
            return a();
        }
        int iF = m0.F(com.mbridge.msdk.foundation.controller.c.n().d());
        String strA = z.a(0, str, cMPTEntryUrl);
        if (TextUtils.isEmpty(strA)) {
            return a();
        }
        File file = new File(strA + File.separator + "template_config.json");
        if (file.isFile() && file.exists()) {
            List<String> listA = o0.a(strA, "template_" + str + "_" + iF + "_item");
            if (listA == null) {
                return a();
            }
            viewA = a(i10, listA);
            return this.f46209a ? viewA : a();
        }
        return a();
    }

    private int c(String str) {
        return i0.a(com.mbridge.msdk.foundation.controller.c.n().d().getApplicationContext(), str, "id");
    }

    public int d(String str) {
        return i0.a(com.mbridge.msdk.foundation.controller.c.n().d().getApplicationContext(), str, "layout");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<CampaignEx> list = this.f46211c;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.f46211c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        List<CampaignEx> list = this.f46211c;
        if (list != null) {
            return list.get(i10);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) throws Throwable {
        try {
            if (view == null) {
                view = b(i10);
            } else {
                this.f46210b = (b) view.getTag();
            }
            a(view);
            if (this.f46209a) {
                b(i10, viewGroup);
            } else {
                a(i10, viewGroup);
            }
            a(i10);
        } catch (Exception e10) {
            q0.b("OrderCampAdapter", e10.getMessage());
        }
        List<CampaignEx> list = this.f46211c;
        if (list != null && list.size() > i10) {
            b1.a(view, this.f46211c.get(i10).getLocalRequestId(), this.f46211c.get(i10).getLocalAllowTrackClick());
        }
        return view;
    }

    private void b(int i10, ViewGroup viewGroup) {
        List<CampaignEx> list = this.f46211c;
        if (list == null || this.f46210b == null || list.size() == 0) {
            return;
        }
        MBCusRoundImageView mBCusRoundImageView = this.f46210b.f46226l;
        if (mBCusRoundImageView != null) {
            mBCusRoundImageView.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
            a(this.f46210b.f46226l, this.f46211c.get(i10).getImageUrl(), false);
        }
        ImageView imageView = this.f46210b.f46225k;
        if (imageView != null) {
            a(imageView, this.f46211c.get(i10).getImageUrl(), false);
        }
        MBCusRoundImageView mBCusRoundImageView2 = this.f46210b.f46227m;
        if (mBCusRoundImageView2 != null) {
            mBCusRoundImageView2.setBorder(50, 20, -1);
            a(this.f46210b.f46227m, this.f46211c.get(i10).getIconUrl(), true);
        }
        double rating = this.f46211c.get(i10).getRating();
        if (rating <= 0.0d) {
            rating = 5.0d;
        }
        MBStarLevelLayoutView mBStarLevelLayoutView = this.f46210b.f46228n;
        if (mBStarLevelLayoutView != null) {
            mBStarLevelLayoutView.setRating((int) rating);
            this.f46210b.f46228n.setOrientation(0);
        }
        MBHeatLevelLayoutView mBHeatLevelLayoutView = this.f46210b.f46229o;
        if (mBHeatLevelLayoutView != null) {
            mBHeatLevelLayoutView.setHeatCount(this.f46211c.get(i10).getNumberRating());
        }
    }

    private View a(int i10, List<String> list) {
        int iF = m0.F(com.mbridge.msdk.foundation.controller.c.n().d());
        h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        View viewCreateDynamicView = DynamicViewCreator.getInstance().createDynamicView(new DyOption.Builder().campaignEx(this.f46211c.get(i10)).fileDirs(list).dyAdType(DyAdType.REWARD).orientation(iF).adChoiceLink(v0.a(this.f46211c.get(i10))).build());
        if (viewCreateDynamicView != null) {
            this.f46209a = true;
            b bVar = new b();
            this.f46210b = bVar;
            bVar.f46226l = (MBCusRoundImageView) viewCreateDynamicView.findViewById(b("mbridge_lv_iv"));
            this.f46210b.f46225k = (ImageView) viewCreateDynamicView.findViewById(b("mbridge_lv_iv_burl"));
            this.f46210b.f46227m = (MBCusRoundImageView) viewCreateDynamicView.findViewById(b("mbridge_lv_icon_iv"));
            this.f46210b.f46228n = (MBStarLevelLayoutView) viewCreateDynamicView.findViewById(b("mbridge_lv_sv_starlevel"));
            this.f46210b.f46230p = (MBFrameLayout) viewCreateDynamicView.findViewById(b("mbridge_lv_ration"));
            viewCreateDynamicView.setTag(this.f46210b);
        }
        return viewCreateDynamicView;
    }

    private int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    private View a() {
        View viewInflate = LayoutInflater.from(com.mbridge.msdk.foundation.controller.c.n().d()).inflate(d("mbridge_order_layout_item"), (ViewGroup) null);
        b bVar = new b();
        this.f46210b = bVar;
        bVar.f46217c = (MBridgeImageView) viewInflate.findViewById(c("mbridge_lv_iv"));
        this.f46210b.f46225k = (ImageView) viewInflate.findViewById(c("mbridge_lv_iv_burl"));
        this.f46210b.f46218d = (RoundImageView) viewInflate.findViewById(c("mbridge_lv_icon_iv"));
        this.f46210b.f46223i = (MBridgeLevelLayoutView) viewInflate.findViewById(c("mbridge_lv_sv_starlevel"));
        this.f46210b.f46216b = (MBRotationView) viewInflate.findViewById(c("mbridge_lv_ration"));
        viewInflate.setTag(this.f46210b);
        return viewInflate;
    }

    private void a(View view) {
        this.f46210b.f46215a = (RelativeLayout) view.findViewById(a("mbridge_lv_item_rl"));
        this.f46210b.f46219e = (TextView) view.findViewById(a("mbridge_lv_title_tv"));
        this.f46210b.f46221g = (TextView) view.findViewById(a("mbridge_lv_tv_install"));
        this.f46210b.f46229o = (MBHeatLevelLayoutView) view.findViewById(a("mbridge_lv_sv_heat_level"));
        this.f46210b.f46220f = (TextView) view.findViewById(a("mbridge_lv_desc_tv"));
        this.f46210b.f46224j = (ImageView) view.findViewById(a("mbridge_iv_flag"));
        this.f46210b.f46222h = (TextView) view.findViewById(a("mbridge_order_viewed_tv"));
    }

    private void a(ImageView imageView, String str, boolean z10) {
        if (imageView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.mbridge.msdk.foundation.same.image.b.a(imageView.getContext()).a(str, new C0569a(imageView, z10));
        } else if (z10) {
            imageView.setVisibility(8);
        }
    }

    private void a(int i10) {
        b bVar = this.f46210b;
        if (bVar != null) {
            if (bVar.f46219e != null) {
                this.f46210b.f46219e.setText(this.f46211c.get(i10).getAppName());
            }
            if (this.f46210b.f46220f != null) {
                this.f46210b.f46220f.setText(this.f46211c.get(i10).getAppDesc());
            }
            if (this.f46210b.f46221g != null) {
                String adCall = this.f46211c.get(i10).getAdCall();
                if (this.f46210b.f46221g instanceof MBridgeTextView) {
                    ((MBridgeTextView) this.f46210b.f46221g).setObjectAnimator(new com.mbridge.msdk.video.dynview.ui.b().a(this.f46210b.f46221g));
                }
                this.f46210b.f46221g.setText(adCall);
            }
            if (this.f46210b.f46224j != null) {
                try {
                    String language = Locale.getDefault().getLanguage();
                    Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
                    if (contextD != null) {
                        if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                            this.f46210b.f46224j.setImageDrawable(contextD.getResources().getDrawable(contextD.getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", com.mbridge.msdk.foundation.controller.c.n().i())));
                        } else {
                            this.f46210b.f46224j.setImageDrawable(contextD.getResources().getDrawable(contextD.getResources().getIdentifier("mbridge_reward_flag_en", "drawable", com.mbridge.msdk.foundation.controller.c.n().i())));
                        }
                    }
                } catch (Exception e10) {
                    q0.b("OrderCampAdapter", e10.getMessage());
                }
                v0.a(2, this.f46210b.f46224j, this.f46211c.get(i10), com.mbridge.msdk.foundation.controller.c.n().d(), false, null);
            }
            if (this.f46210b.f46222h != null) {
                try {
                    this.f46210b.f46222h.setText(com.mbridge.msdk.foundation.controller.c.n().d().getResources().getString(com.mbridge.msdk.foundation.controller.c.n().d().getResources().getIdentifier("mbridge_reward_viewed_text_str", TypedValues.Custom.S_STRING, com.mbridge.msdk.foundation.controller.c.n().i())));
                    this.f46210b.f46222h.setVisibility(0);
                } catch (Exception e11) {
                    q0.b("OrderCampAdapter", e11.getMessage());
                }
            }
        }
    }

    private int a(String str) {
        if (this.f46209a) {
            return b(str);
        }
        return c(str);
    }
}
