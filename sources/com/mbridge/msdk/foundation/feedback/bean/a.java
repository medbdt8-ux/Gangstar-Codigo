package com.mbridge.msdk.foundation.feedback.bean;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.setting.b;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.FeedbackRadioGroup;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    private static int A = -1;
    private static String B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CampaignEx f42420c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FeedBackButton f42422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f42423f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f42426i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MBFeedBackDialog f42427j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Dialog f42428k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private JSONArray f42429l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f42434q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<g> f42435r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f42438u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f42418a = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f42421d = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f42424g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f42425h = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f42430m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f42431n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f42432o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f42433p = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f42436s = v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), 20.0f);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f42437t = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.mbridge.msdk.widget.dialog.b f42439v = new C0497a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f42440w = A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f42441x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f42442y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f42443z = -1;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.feedback.bean.a$a, reason: collision with other inner class name */
    class C0497a implements com.mbridge.msdk.widget.dialog.b {
        C0497a() {
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void a() {
            a.this.m();
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void b() {
            a.this.l();
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void c() {
            a.this.n();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.p();
        }
    }

    class c implements com.mbridge.msdk.widget.dialog.b {
        c() {
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void a() {
            a.this.m();
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void b() {
            a.this.l();
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void c() {
            a.this.n();
        }
    }

    class d implements CompoundButton.OnCheckedChangeListener {
        d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            if (z10) {
                String unused = a.B = (String) compoundButton.getText();
            }
            if (a.this.f42427j != null) {
                a.this.f42427j.setCancelButtonClickable(!TextUtils.isEmpty(a.B));
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (a.this.f42428k == null || !a.this.f42428k.isShowing()) {
                    return;
                }
                a.this.f42428k.dismiss();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.p();
        }
    }

    public a(String str) {
        this.f42435r = new ArrayList();
        this.f42426i = str;
        if (this.f42435r == null) {
            this.f42435r = new ArrayList();
        }
        d();
        e();
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        com.mbridge.msdk.foundation.feedback.b.b().a(this.f42426i, 1, 4, B, this.f42421d);
        List<g> list = this.f42435r;
        if (list != null) {
            for (g gVar : list) {
                if (gVar != null) {
                    gVar.b();
                }
            }
        }
        o();
        B = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        com.mbridge.msdk.foundation.feedback.b.b().a(this.f42426i, 0, 4, B, this.f42421d);
        List<g> list = this.f42435r;
        if (list != null) {
            for (g gVar : list) {
                if (gVar != null) {
                    gVar.a();
                }
            }
        }
        B = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        com.mbridge.msdk.foundation.feedback.b.b().a(this.f42426i, 0, 4, B, this.f42421d);
        Context contextF = com.mbridge.msdk.foundation.controller.c.n().f();
        if (contextF == null) {
            contextF = com.mbridge.msdk.foundation.controller.c.n().d();
        }
        List<g> list = this.f42435r;
        if (list != null) {
            for (g gVar : list) {
                if (gVar != null) {
                    gVar.a();
                }
            }
        }
        a(contextF);
        B = "";
    }

    private void o() {
        if (TextUtils.isEmpty(this.f42437t)) {
            return;
        }
        try {
            Activity activityA = com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.n().d());
            if (activityA != null) {
                View viewInflate = LayoutInflater.from(activityA).inflate(i0.a(activityA, "mbridge_cm_feedback_notice_layout", "layout"), (ViewGroup) null);
                Dialog dialog = new Dialog(activityA, 3);
                this.f42428k = dialog;
                dialog.requestWindowFeature(1);
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                Window window = this.f42428k.getWindow();
                layoutParams.copyFrom(window.getAttributes());
                layoutParams.width = -2;
                layoutParams.height = -2;
                this.f42428k.setContentView(viewInflate);
                this.f42428k.show();
                window.setAttributes(layoutParams);
                viewInflate.postDelayed(new e(), 2000L);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void f() {
        FeedBackButton feedBackButton = this.f42422e;
        if (feedBackButton != null) {
            feedBackButton.setOnClickListener(null);
            this.f42422e.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.f42422e.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f42422e);
            }
        }
        MBFeedBackDialog mBFeedBackDialog = this.f42427j;
        if (mBFeedBackDialog != null) {
            mBFeedBackDialog.cancel();
            this.f42427j.setListener(null);
        }
        this.f42427j = null;
        this.f42435r = null;
        this.f42422e = null;
        this.f42439v = null;
    }

    public void g() {
        MBFeedBackDialog mBFeedBackDialog = this.f42427j;
        if (mBFeedBackDialog == null || !mBFeedBackDialog.isShowing()) {
            return;
        }
        this.f42427j.cancel();
    }

    public CampaignEx h() {
        return this.f42420c;
    }

    public FeedBackButton i() {
        if (this.f42422e == null) {
            e();
        }
        return this.f42422e;
    }

    public int j() {
        return this.f42434q;
    }

    public int k() {
        return this.f42438u;
    }

    public void p() {
        try {
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f42426i, 0, 1, B, this.f42421d);
            Activity activityA = com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.n().d());
            MBFeedBackDialog mBFeedBackDialog = this.f42427j;
            if (mBFeedBackDialog == null || mBFeedBackDialog.getContext() != activityA) {
                c();
            }
            Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
            FeedBackButton feedBackButton = this.f42422e;
            if (feedBackButton != null) {
                contextD = feedBackButton.getContext();
            }
            boolean zA = com.mbridge.msdk.foundation.feedback.b.b().a(this.f42426i, contextD, this.f42427j);
            a(zA ? 2 : 3);
            if (zA) {
                return;
            }
            a(contextD);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void c() {
        try {
            if (com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.n().d()) != null) {
                com.mbridge.msdk.setting.g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
                if (gVarD == null) {
                    gVarD = h.b().a();
                }
                b.C0547b c0547bZ = gVarD.z();
                if (c0547bZ == null) {
                    q0.c("", "feedback fbk is null");
                    return;
                }
                d();
                this.f42427j = new MBFeedBackDialog(com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.n().d()), this.f42439v);
                FeedbackRadioGroup feedbackRadioGroupA = a(c0547bZ);
                this.f42427j.setCancelText(c0547bZ.d());
                this.f42427j.setConfirmText(c0547bZ.a());
                this.f42427j.setPrivacyText(c0547bZ.c());
                this.f42437t = c0547bZ.e();
                this.f42427j.setTitle(c0547bZ.f());
                this.f42427j.setContent(feedbackRadioGroupA);
                this.f42427j.setCancelButtonClickable(!TextUtils.isEmpty(B));
                a(feedbackRadioGroupA, c0547bZ);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void d() {
        if (this.f42439v == null) {
            this.f42439v = new c();
        }
    }

    private void e() {
        Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
        if (contextD != null) {
            try {
                FeedBackButton feedBackButton = new FeedBackButton(contextD);
                this.f42422e = feedBackButton;
                int i10 = 8;
                if (this.f42440w != 8) {
                    i10 = 0;
                }
                feedBackButton.setVisibility(i10);
                this.f42422e.setOnClickListener(new b());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public void b(String str) {
        this.f42421d = str;
    }

    public static class g implements com.mbridge.msdk.widget.dialog.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.foundation.feedback.a f42450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42451b;

        public g(String str, com.mbridge.msdk.foundation.feedback.a aVar) {
            this.f42450a = aVar;
            this.f42451b = str;
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void a() {
            com.mbridge.msdk.foundation.feedback.b.f42413f = false;
            com.mbridge.msdk.foundation.feedback.a aVar = this.f42450a;
            if (aVar != null) {
                aVar.close();
            }
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void b() {
            com.mbridge.msdk.foundation.feedback.b.f42413f = false;
            com.mbridge.msdk.foundation.feedback.a aVar = this.f42450a;
            if (aVar != null) {
                aVar.a(a.B);
            }
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void c() {
            com.mbridge.msdk.foundation.feedback.a aVar = this.f42450a;
            if (aVar != null) {
                aVar.close();
            }
        }

        public void a(int i10) {
            if (this.f42450a == null || i10 != 2) {
                return;
            }
            com.mbridge.msdk.foundation.feedback.b.f42413f = true;
            this.f42450a.a();
        }
    }

    private void b() {
        FeedBackButton feedBackButton = this.f42422e;
        if (feedBackButton != null) {
            int i10 = this.f42442y;
            if (i10 > -1) {
                feedBackButton.setX(i10);
            }
            int i11 = this.f42443z;
            if (i11 > -1) {
                this.f42422e.setY(i11);
            }
            float f10 = this.f42418a;
            if (f10 >= 0.0f) {
                this.f42422e.setAlpha(f10);
                this.f42422e.setEnabled(this.f42418a != 0.0f);
            }
            ViewGroup.LayoutParams layoutParams = this.f42422e.getLayoutParams();
            int i12 = this.f42441x;
            if (i12 > 0) {
                this.f42422e.setWidth(i12);
                if (layoutParams != null) {
                    layoutParams.width = this.f42441x;
                }
            }
            int i13 = this.f42425h;
            if (i13 > 0) {
                this.f42422e.setHeight(i13);
                if (layoutParams != null) {
                    layoutParams.height = this.f42425h;
                }
            }
            if (layoutParams != null) {
                this.f42422e.setLayoutParams(layoutParams);
            }
            try {
                if (!TextUtils.isEmpty(this.f42423f)) {
                    this.f42422e.setTextColor(Color.parseColor(this.f42423f));
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            float f11 = this.f42424g;
            if (f11 > 0.0f) {
                this.f42422e.setTextSize(f11);
            }
            JSONArray jSONArray = this.f42429l;
            if (jSONArray != null && jSONArray.length() == 4) {
                Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
                this.f42422e.setPadding(v0.a(contextD, (float) this.f42429l.optDouble(0)), v0.a(contextD, (float) this.f42429l.optDouble(1)), v0.a(contextD, (float) this.f42429l.optDouble(2)), v0.a(contextD, (float) this.f42429l.optDouble(3)));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i14 = this.f42436s;
            if (i14 > 0) {
                gradientDrawable.setCornerRadius(i14);
            }
            if (!TextUtils.isEmpty(this.f42419b)) {
                gradientDrawable.setColor(Color.parseColor(this.f42419b));
            } else {
                gradientDrawable.setColor(Color.parseColor(FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
            }
            this.f42422e.setBackground(gradientDrawable);
        }
    }

    public void a(g gVar) {
        if (this.f42435r == null) {
            this.f42435r = new ArrayList();
        }
        this.f42435r.add(gVar);
    }

    public void d(int i10) {
        this.f42440w = i10;
        FeedBackButton feedBackButton = this.f42422e;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(i10);
        }
    }

    public void a(CampaignEx campaignEx) {
        this.f42420c = campaignEx;
    }

    private void a(int i10) {
        if (i10 == 2) {
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f42426i, 0, 2, B, this.f42421d);
        } else {
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f42426i, 0, 3, B, this.f42421d);
        }
        List<g> list = this.f42435r;
        if (list != null) {
            for (g gVar : list) {
                if (gVar != null) {
                    gVar.a(i10);
                }
            }
        }
    }

    private void a(Context context) {
        if (context != null) {
            try {
                com.mbridge.msdk.click.c.e(context, v0.a(this.f42420c));
            } catch (Exception unused) {
                com.mbridge.msdk.click.c.c(context, v0.a(this.f42420c));
            }
        }
    }

    private FeedbackRadioGroup a(b.C0547b c0547b) {
        JSONArray jSONArrayB = c0547b.b();
        Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
        if (jSONArrayB == null || jSONArrayB.length() <= 0 || contextD == null) {
            return null;
        }
        FeedbackRadioGroup feedbackRadioGroup = new FeedbackRadioGroup(contextD);
        feedbackRadioGroup.setOrientation(0);
        return feedbackRadioGroup;
    }

    public void c(int i10) {
        this.f42438u = i10;
    }

    private void a(FeedbackRadioGroup feedbackRadioGroup, b.C0547b c0547b) {
        ColorStateList colorStateList;
        JSONArray jSONArrayB = c0547b.b();
        Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
        if (jSONArrayB == null || jSONArrayB.length() <= 0 || contextD == null) {
            return;
        }
        i0.a(contextD, "mbridge_cm_feedback_choice_btn_bg", "drawable");
        Resources resourcesA = i0.a(contextD);
        int iA = i0.a(contextD, "mbridge_cm_feedback_rb_text_color_color_list", "color");
        if (resourcesA != null) {
            try {
                colorStateList = resourcesA.getColorStateList(iA);
            } catch (Exception e10) {
                e10.printStackTrace();
                colorStateList = null;
            }
        } else {
            colorStateList = null;
        }
        int iA2 = v0.a(contextD, 1.0f);
        int iA3 = v0.a(contextD, 1.0f);
        int iA4 = v0.a(contextD, 1.0f);
        for (int i10 = 0; i10 < jSONArrayB.length(); i10++) {
            String strOptString = jSONArrayB.optString(i10);
            RadioButton radioButton = new RadioButton(contextD);
            radioButton.setButtonTintList(colorStateList);
            radioButton.setText(strOptString);
            if (colorStateList != null) {
                radioButton.setTextColor(colorStateList);
            }
            radioButton.setCompoundDrawablePadding(iA2);
            radioButton.setPadding(iA2, iA3, iA2, iA3);
            radioButton.setEllipsize(TextUtils.TruncateAt.END);
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-1, -2);
            int i11 = iA4 / 4;
            layoutParams.setMargins(iA4, i11, iA4, i11);
            a(radioButton);
            feedbackRadioGroup.addView(radioButton, layoutParams);
        }
    }

    public void b(int i10) {
        this.f42434q = i10;
    }

    private void a(RadioButton radioButton) {
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(new d());
        }
    }

    public void a(FeedBackButton feedBackButton) {
        FeedBackButton feedBackButton2 = this.f42422e;
        if (feedBackButton2 != null) {
            feedBackButton2.setVisibility(8);
        }
        if (feedBackButton != null) {
            feedBackButton.setAlpha(this.f42418a);
            feedBackButton.setEnabled(this.f42418a != 0.0f);
            feedBackButton.setVisibility(this.f42440w != 8 ? 0 : 8);
            this.f42422e = feedBackButton;
            CampaignEx campaignEx = this.f42420c;
            if (campaignEx != null && !campaignEx.isDynamicView()) {
                b();
            }
            feedBackButton.setOnClickListener(new f());
        }
    }

    public void a(int i10, int i11, int i12, int i13, int i14, float f10, String str, String str2, float f11, JSONArray jSONArray) {
        if (i10 > -1) {
            this.f42442y = i10;
        }
        if (i11 > -1) {
            this.f42443z = i11;
        }
        if (i12 > -1) {
            this.f42441x = i12;
        }
        if (i13 > -1) {
            this.f42425h = i13;
        }
        if (f11 > -1.0f) {
            this.f42424g = f11;
        }
        if (jSONArray != null) {
            this.f42429l = jSONArray;
        }
        this.f42423f = str;
        this.f42419b = str2;
        this.f42418a = f10;
        this.f42436s = i14;
        b();
    }
}
