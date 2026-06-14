package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.C3411b4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.h8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3517h8 extends FrameLayout implements H8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f37288b = "IronSourceAdContainer";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C3601m8 f37289a;

    /* JADX INFO: renamed from: com.ironsource.h8$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f37290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37291b;

        a(String str, String str2) {
            this.f37290a = str;
            this.f37291b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3517h8 c3517h8 = C3517h8.this;
            c3517h8.removeView(c3517h8.f37289a.getPresentingView());
            C3517h8.this.f37289a.a(this.f37290a, this.f37291b);
            C3517h8.this.f37289a = null;
        }
    }

    public C3517h8(Context context) {
        super(context);
    }

    @Override // com.ironsource.H8
    public void c(JSONObject jSONObject, String str, String str2) throws JSONException {
        this.f37289a.c(jSONObject, str, str2);
    }

    @Override // com.ironsource.H8
    public WebView getPresentingView() {
        return this.f37289a.getPresentingView();
    }

    public C3483f8 getSize() {
        C3601m8 c3601m8 = this.f37289a;
        return c3601m8 != null ? c3601m8.c() : new C3483f8();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        Logger.i(f37288b, "onVisibilityChanged: " + i10);
        C3601m8 c3601m8 = this.f37289a;
        if (c3601m8 == null) {
            return;
        }
        try {
            c3601m8.b().a(C3500g8.f37205k, i10, isShown());
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        Logger.i(f37288b, "onWindowVisibilityChanged: " + i10);
        C3601m8 c3601m8 = this.f37289a;
        if (c3601m8 == null) {
            return;
        }
        try {
            c3601m8.b().a(C3500g8.f37206l, i10, isShown());
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public C3517h8(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void b() throws Exception {
        JSONObject jSONObject;
        try {
            jSONObject = this.f37289a.b().a().getJSONObject(C3500g8.f37210p).getJSONObject(C3500g8.f37213s);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            jSONObject = new JSONObject();
        }
        jSONObject.put("adViewId", this.f37289a.a());
        this.f37289a.b().a(C3411b4.h.S, jSONObject);
    }

    public void a() throws Exception {
        C3601m8 c3601m8 = this.f37289a;
        if (c3601m8 == null || c3601m8.b() == null) {
            throw new Exception("mAdPresenter or mAdPresenter.getAdViewLogic() are null");
        }
        b();
    }

    public C3517h8(C3601m8 c3601m8, Context context) {
        super(context);
        setLayoutParams(new FrameLayout.LayoutParams(c3601m8.c().c(), c3601m8.c().a()));
        this.f37289a = c3601m8;
        addView(c3601m8.getPresentingView());
    }

    @Override // com.ironsource.H8
    public void a(JSONObject jSONObject, String str, String str2) {
        this.f37289a.a(jSONObject, str, str2);
    }

    @Override // com.ironsource.H8
    public synchronized void a(String str, String str2) {
        C3601m8 c3601m8 = this.f37289a;
        if (c3601m8 != null && c3601m8.b() != null && this.f37289a.getPresentingView() != null) {
            this.f37289a.b().e();
            S7.f35745a.d(new a(str, str2));
        }
    }

    @Override // com.ironsource.H8
    public void a(String str, String str2, String str3) {
        C3601m8 c3601m8 = this.f37289a;
        if (c3601m8 == null) {
            return;
        }
        c3601m8.a(str, str2, str3);
    }

    @Override // com.ironsource.H8
    public void b(JSONObject jSONObject, String str, String str2) {
        this.f37289a.b(jSONObject, str, str2);
    }
}
