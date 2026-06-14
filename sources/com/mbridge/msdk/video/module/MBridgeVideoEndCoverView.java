package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.video.module.listener.impl.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class MBridgeVideoEndCoverView extends MBridgeBaseView {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f46511m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f46512n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f46513o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f46514p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f46515q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f46516r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f46517s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.mbridge.msdk.video.signal.factory.b f46518t;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeVideoEndCoverView.this.notifyListener.a(104, "");
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeVideoEndCoverView.this.g();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeVideoEndCoverView.this.g();
        }
    }

    public MBridgeVideoEndCoverView(Context context) {
        super(context);
        this.f46511m = "MBridgeVideoEndCoverView";
    }

    private boolean a(View view) {
        if (view == null) {
            return true;
        }
        try {
            this.f46513o = (ImageView) view.findViewById(findID("mbridge_vec_iv_icon"));
            this.f46514p = (ImageView) view.findViewById(findID("mbridge_vec_iv_close"));
            this.f46515q = (TextView) view.findViewById(findID("mbridge_vec_tv_title"));
            this.f46516r = (TextView) view.findViewById(findID("mbridge_vec_tv_desc"));
            this.f46517s = (TextView) view.findViewById(findID("mbridge_vec_btn"));
            return true;
        } catch (Throwable th) {
            q0.b("MBridgeVideoEndCoverView", th.getMessage());
            return false;
        }
    }

    private void e() {
        ImageView imageView;
        CampaignEx campaignEx = this.f46391b;
        if (campaignEx != null) {
            if (!TextUtils.isEmpty(campaignEx.getIconUrl()) && (imageView = this.f46513o) != null) {
                b1.a(imageView, this.f46391b.getLocalRequestId(), this.f46391b.getLocalAllowTrackClick());
                com.mbridge.msdk.foundation.same.image.b.a(this.f46390a.getApplicationContext()).a(this.f46391b.getIconUrl(), new j(this.f46513o, v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), 8.0f)));
            }
            TextView textView = this.f46515q;
            if (textView != null) {
                textView.setText(this.f46391b.getAppName());
            }
            TextView textView2 = this.f46517s;
            if (textView2 != null) {
                b1.a(textView2, this.f46391b.getLocalRequestId(), this.f46391b.getLocalAllowTrackClick());
                this.f46517s.setText(this.f46391b.getAdCall());
            }
            TextView textView3 = this.f46516r;
            if (textView3 != null) {
                textView3.setText(this.f46391b.getAppDesc());
            }
        }
    }

    private void f() {
        View view = this.f46512n;
        if (view == null) {
            init(this.f46390a);
            preLoadData(this.f46518t);
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) this.f46512n.getParent()).removeView(this.f46512n);
        }
        addView(this.f46512n);
        a(this.f46512n);
        d();
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    protected void d() {
        super.d();
        this.f46514p.setOnClickListener(new a());
        this.f46513o.setOnClickListener(new b());
        this.f46517s.setOnClickListener(new c());
    }

    protected void g() {
        JSONException e10;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONException e11;
        try {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(com.mbridge.msdk.foundation.same.a.f42460h, v0.b(com.mbridge.msdk.foundation.controller.c.n().d(), this.f46395f));
                    jSONObject2.put(com.mbridge.msdk.foundation.same.a.f42461i, v0.b(com.mbridge.msdk.foundation.controller.c.n().d(), this.f46396g));
                    jSONObject2.put(com.mbridge.msdk.foundation.same.a.f42465m, 0);
                    try {
                        this.f46393d = getContext().getResources().getConfiguration().orientation;
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                    jSONObject2.put(com.mbridge.msdk.foundation.same.a.f42463k, this.f46393d);
                    jSONObject2.put(com.mbridge.msdk.foundation.same.a.f42464l, v0.d(getContext()));
                } catch (JSONException e13) {
                    e11 = e13;
                    q0.b("MBridgeVideoEndCoverView", e11.getMessage());
                }
            } catch (JSONException e14) {
                jSONObject2 = jSONObject3;
                e11 = e14;
            }
            jSONObject = new JSONObject();
            try {
                jSONObject.put(com.mbridge.msdk.foundation.same.a.f42462j, jSONObject2);
            } catch (JSONException e15) {
                e10 = e15;
                e10.printStackTrace();
            }
        } catch (JSONException e16) {
            e10 = e16;
            jSONObject = null;
        }
        this.notifyListener.a(105, jSONObject);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_videoend_cover");
        if (i0.a(iFindLayout)) {
            View viewInflate = this.f46392c.inflate(iFindLayout, (ViewGroup) null);
            this.f46512n = viewInflate;
            if (viewInflate != null) {
                this.f46394e = a(viewInflate);
                addView(this.f46512n, -1, -1);
                d();
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f46395f = motionEvent.getRawX();
        this.f46396g = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.f46393d = configuration.orientation;
        removeView(this.f46512n);
        f();
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.f46518t = bVar;
        try {
            if (this.f46391b == null || !this.f46394e) {
                return;
            }
            e();
        } catch (Throwable th) {
            q0.a("MBridgeVideoEndCoverView", th.getMessage());
        }
    }

    public MBridgeVideoEndCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f46511m = "MBridgeVideoEndCoverView";
    }
}
