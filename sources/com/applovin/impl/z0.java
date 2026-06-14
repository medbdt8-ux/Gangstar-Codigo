package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u0;
import com.applovin.impl.v0;
import com.applovin.impl.x0;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.applovin.sdk.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f10111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10112b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f10114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f10115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private v0 f10116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u0.c f10117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private v0 f10118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Dialog f10119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f10120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f10121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f10122l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t0 f10113c = new t0();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private u0.b f10123m = new u0.b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.applovin.impl.b f10124n = new a();

    class a extends com.applovin.impl.b {
        a() {
        }

        @Override // com.applovin.impl.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            if ((activity instanceof AppLovinWebViewActivity) || z0.this.f10118h == null) {
                return;
            }
            if (z0.this.f10119i != null) {
                z0 z0Var = z0.this;
                if (!com.applovin.impl.d.d(z0Var.a(z0Var.f10119i))) {
                    z0.this.f10119i.dismiss();
                }
                z0.this.f10119i = null;
            }
            v0 v0Var = z0.this.f10118h;
            z0.this.f10118h = null;
            z0 z0Var2 = z0.this;
            z0Var2.a(z0Var2.f10116f, v0Var, activity);
        }
    }

    class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f10126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x0 f10127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v0 f10128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Activity f10129d;

        b(boolean z10, x0 x0Var, v0 v0Var, Activity activity) {
            this.f10126a = z10;
            this.f10127b = x0Var;
            this.f10128c = v0Var;
            this.f10129d = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            z0.this.f10118h = null;
            z0.this.f10119i = null;
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - z0.this.f10122l));
            CollectionUtils.putStringIfValid("details", String.valueOf(this.f10126a), mapHashMap);
            z0.this.f10111a.v0().d(d2.f7125p, mapHashMap);
            v0 v0VarA = z0.this.a(this.f10127b.a());
            if (v0VarA == null) {
                z0.this.a("Destination state for TOS/PP alert is null");
                return;
            }
            z0.this.a(this.f10128c, v0VarA, this.f10129d);
            if (v0VarA.d() != v0.b.ALERT) {
                dialogInterface.dismiss();
            }
        }
    }

    class c extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Uri f10131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f10132b;

        c(Uri uri, Activity activity) {
            this.f10131a = uri;
            this.f10132b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            n7.a(this.f10131a, this.f10132b, z0.this.f10111a);
        }
    }

    class d extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Uri f10134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f10135b;

        d(Uri uri, Activity activity) {
            this.f10134a = uri;
            this.f10135b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            n7.a(this.f10134a, this.f10135b, z0.this.f10111a);
        }
    }

    class e implements CmpServiceImpl.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f10137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v0 f10138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f10139c;

        e(long j10, v0 v0Var, Activity activity) {
            this.f10137a = j10;
            this.f10138b = v0Var;
            this.f10139c = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.e
        public void a(AppLovinCmpError appLovinCmpError) {
            z0.this.f10123m.a(appLovinCmpError);
            z0.this.a(appLovinCmpError, SystemClock.elapsedRealtime() - this.f10137a);
            z0.this.a(this.f10138b, this.f10139c, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    class f implements CmpServiceImpl.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f10141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v0 f10142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f10143c;

        f(long j10, v0 v0Var, Activity activity) {
            this.f10141a = j10;
            this.f10142b = v0Var;
            this.f10143c = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.e
        public void a(AppLovinCmpError appLovinCmpError) {
            z0.this.f10123m.a(appLovinCmpError);
            z0.this.a(appLovinCmpError, SystemClock.elapsedRealtime() - this.f10141a);
            z0.this.a(this.f10142b, this.f10143c, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    class g implements CmpServiceImpl.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f10145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v0 f10146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f10147c;

        g(long j10, v0 v0Var, Activity activity) {
            this.f10145a = j10;
            this.f10146b = v0Var;
            this.f10147c = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.f
        public void a(AppLovinCmpError appLovinCmpError) {
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - this.f10145a));
            if (appLovinCmpError != null) {
                z0.this.f10123m.a(appLovinCmpError);
                mapHashMap.putAll(z0.this.a(appLovinCmpError));
                z0.this.f10111a.v0().d(d2.f7135u, mapHashMap);
            } else {
                z0.this.f10123m.c();
                z0.this.f10111a.v0().d(d2.f7137v, mapHashMap);
            }
            z0.this.b(this.f10146b, this.f10147c);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v0 f10149a;

        h(v0 v0Var) {
            this.f10149a = v0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            z0 z0Var = z0.this;
            z0Var.a(z0Var.f10116f, this.f10149a, z0.this.f10111a.u0());
        }
    }

    public z0(com.applovin.impl.sdk.k kVar) {
        this.f10111a = kVar;
        this.f10112b = ((Integer) kVar.a(x4.f9803a7)).intValue();
    }

    private void c(final v0 v0Var, final Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sg
            @Override // java.lang.Runnable
            public final void run() {
                this.f9511a.a(v0Var, activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(v0 v0Var, Activity activity) {
        a(v0Var, activity, (Boolean) null);
    }

    private void b() {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - this.f10120j));
        CollectionUtils.putStringIfValid("details", this.f10113c.toString(), mapHashMap);
        this.f10111a.v0().d(d2.f7139w, mapHashMap);
        this.f10114d = null;
        this.f10116f = null;
        this.f10120j = 0L;
        this.f10121k = 0L;
        this.f10122l = 0L;
        this.f10113c.a();
        this.f10111a.e().b(this.f10124n);
        u0.c cVar = this.f10117g;
        if (cVar != null) {
            cVar.a(this.f10123m);
            this.f10117g = null;
        }
        this.f10123m = new u0.b();
    }

    public void a(Activity activity, u0.c cVar) {
        a(v0.a.IS_AL_GDPR.b(), activity, cVar);
    }

    public void a(int i10, Activity activity, u0.c cVar) {
        if (this.f10114d != null) {
            this.f10111a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10111a.O().a("ConsentFlowStateMachine", "Unable to start states: " + this.f10114d);
            }
            this.f10111a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10111a.O().a("ConsentFlowStateMachine", "Consent flow already in progress for states: " + this.f10114d);
            }
            cVar.a(new u0.b(new s0(s0.f8907d, "Consent flow is already in progress.")));
            return;
        }
        List listA = a1.a(this.f10111a);
        this.f10114d = listA;
        this.f10115e = String.valueOf(listA);
        this.f10117g = cVar;
        v0 v0VarA = a(i10);
        this.f10111a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f10111a.O().a("ConsentFlowStateMachine", "Starting consent flow with states: " + this.f10114d + "\nInitial state: " + v0VarA);
        }
        com.applovin.impl.sdk.k.a(activity).a(this.f10124n);
        this.f10111a.v0().a(d2.f7121n);
        this.f10120j = SystemClock.elapsedRealtime();
        a((v0) null, v0VarA, activity);
    }

    public boolean a() {
        return this.f10114d != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(v0 v0Var, Activity activity, Boolean bool) {
        a(v0Var, a(v0Var.a(bool)), activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(v0 v0Var, v0 v0Var2, Activity activity) {
        this.f10116f = v0Var;
        c(v0Var2, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(v0 v0Var, final Activity activity) {
        boolean z10;
        SpannableString spannableString;
        boolean z11;
        if (v0Var == null) {
            a("Consent flow state is null");
            return;
        }
        this.f10111a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f10111a.O().a("ConsentFlowStateMachine", "Transitioning to state: " + v0Var);
        }
        long jElapsedRealtime = this.f10116f != null ? SystemClock.elapsedRealtime() - this.f10121k : 0L;
        this.f10121k = SystemClock.elapsedRealtime();
        this.f10113c.a(v0Var, jElapsedRealtime);
        if (v0Var.d() == v0.b.ALERT) {
            if (com.applovin.impl.d.d(activity)) {
                a(v0Var);
                return;
            }
            this.f10111a.F().trackEvent("cf_start");
            w0 w0Var = (w0) v0Var;
            this.f10118h = w0Var;
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setCancelable(false);
            Uri uriH = this.f10111a.x().h();
            final boolean z12 = uriH != null;
            for (x0 x0Var : w0Var.f()) {
                b bVar = new b(z12, x0Var, v0Var, activity);
                if (x0Var.c() == x0.a.POSITIVE) {
                    builder.setPositiveButton(x0Var.d(), bVar);
                } else if (x0Var.c() == x0.a.NEGATIVE) {
                    builder.setNegativeButton(x0Var.d(), bVar);
                } else {
                    builder.setNeutralButton(x0Var.d(), bVar);
                }
            }
            String strH = w0Var.h();
            if (StringUtils.isValidString(strH)) {
                spannableString = new SpannableString(strH);
                String strA = com.applovin.impl.sdk.k.a(R.string.applovin_terms_of_service_text);
                String strA2 = com.applovin.impl.sdk.k.a(R.string.applovin_privacy_policy_text);
                if (StringUtils.containsAtLeastOneSubstring(strH, Arrays.asList(strA, strA2))) {
                    if (z12) {
                        z11 = true;
                        StringUtils.addLinks(spannableString, Pattern.compile(strA), new c(uriH, activity), true);
                    } else {
                        z11 = true;
                    }
                    StringUtils.addLinks(spannableString, Pattern.compile(strA2), new d(this.f10111a.x().f(), activity), z11);
                }
            } else {
                spannableString = null;
            }
            final AlertDialog alertDialogCreate = builder.setTitle(spannableString).setMessage(w0Var.g()).create();
            alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.applovin.impl.rg
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    this.f8902a.a(alertDialogCreate, activity, z12, dialogInterface);
                }
            });
            this.f10119i = alertDialogCreate;
            alertDialogCreate.show();
            this.f10123m.d();
            return;
        }
        if (v0Var.d() == v0.b.POST_ALERT) {
            if (this.f10111a.x().k() && this.f10111a.x().m()) {
                if (com.applovin.impl.d.d(activity)) {
                    a(v0Var);
                    return;
                } else {
                    this.f10111a.v0().a(d2.f7127q);
                    this.f10111a.s().loadCmp(activity, new e(SystemClock.elapsedRealtime(), v0Var, activity));
                    return;
                }
            }
            a(v0Var, activity, Boolean.FALSE);
            return;
        }
        if (v0Var.d() == v0.b.EVENT) {
            y0 y0Var = (y0) v0Var;
            String strG = y0Var.g();
            Map<String, ?> mapF = y0Var.f();
            if (mapF == null) {
                mapF = new HashMap<>(1);
            }
            mapF.put("flow_type", "unified");
            this.f10111a.F().trackEvent(strG, mapF);
            b(y0Var, activity);
            return;
        }
        if (v0Var.d() == v0.b.CMP_LOAD) {
            if (com.applovin.impl.d.d(activity)) {
                a(v0Var);
                return;
            } else if (this.f10111a.x().m()) {
                this.f10111a.s().preloadCmp(activity);
                a(v0Var, activity, Boolean.FALSE);
                return;
            } else {
                this.f10111a.v0().a(d2.f7127q);
                this.f10111a.s().loadCmp(activity, new f(SystemClock.elapsedRealtime(), v0Var, activity));
                return;
            }
        }
        if (v0Var.d() == v0.b.CMP_SHOW) {
            if (com.applovin.impl.d.d(activity)) {
                a(v0Var);
                return;
            }
            if (!this.f10111a.x().m()) {
                this.f10111a.F().trackEvent("cf_start");
            }
            this.f10111a.v0().a(d2.f7133t);
            this.f10111a.s().showCmp(activity, new g(SystemClock.elapsedRealtime(), v0Var, activity));
            return;
        }
        if (v0Var.d() == v0.b.DECISION) {
            v0.a aVarA = v0Var.a();
            if (aVarA == v0.a.IS_AL_GDPR) {
                boolean zK = this.f10111a.x().k();
                this.f10113c.a(v0Var, zK, jElapsedRealtime);
                a(v0Var, activity, Boolean.valueOf(zK));
                return;
            } else if (aVarA == v0.a.IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT) {
                z10 = !this.f10111a.z0() || ((Boolean) this.f10111a.a(z4.f10173t, Boolean.FALSE)).booleanValue();
                this.f10113c.a(v0Var, z10, jElapsedRealtime);
                a(v0Var, activity, Boolean.valueOf(z10));
                return;
            } else {
                if (aVarA != v0.a.HAS_TERMS_OF_SERVICE_URI) {
                    a("Invalid consent flow decision type: " + aVarA);
                    return;
                }
                z10 = this.f10111a.x().h() != null;
                this.f10113c.a(v0Var, z10, jElapsedRealtime);
                a(v0Var, activity, Boolean.valueOf(z10));
                return;
            }
        }
        if (v0Var.d() == v0.b.REINIT) {
            b();
            return;
        }
        a("Invalid consent flow destination state: " + v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AlertDialog alertDialog, Activity activity, boolean z10, DialogInterface dialogInterface) {
        TextView textView = (TextView) alertDialog.findViewById(alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", null, null));
        textView.setLinkTextColor(textView.getCurrentTextColor());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setMaxLines(this.f10112b);
        textView.setMinHeight(AppLovinSdkUtils.dpToPx(activity, 48));
        this.f10122l = SystemClock.elapsedRealtime();
        this.f10111a.v0().d(d2.f7123o, CollectionUtils.hashMap("details", String.valueOf(z10)));
    }

    private void a(v0 v0Var) {
        this.f10113c.b();
        AppLovinSdkUtils.runOnUiThreadDelayed(new h(v0Var), TimeUnit.SECONDS.toMillis(1L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        l1.a(str, new Object[0]);
        this.f10111a.D().a(d2.O0, str, CollectionUtils.hashMap("details", "Last started states: " + this.f10115e + "\nLast successful state: " + this.f10116f));
        this.f10113c.b(str);
        u0.b bVar = this.f10123m;
        if (bVar != null) {
            bVar.a(new s0(s0.f8908e, str));
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public v0 a(int i10) {
        List<v0> list = this.f10114d;
        if (list == null) {
            return null;
        }
        for (v0 v0Var : list) {
            if (i10 == v0Var.c()) {
                return v0Var;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity a(Dialog dialog) {
        Context context = dialog.getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if (baseContext instanceof Activity) {
            return (Activity) baseContext;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppLovinCmpError appLovinCmpError, long j10) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(j10));
        if (appLovinCmpError == null) {
            this.f10111a.v0().d(d2.f7129r, mapHashMap);
        } else {
            mapHashMap.putAll(a(appLovinCmpError));
            this.f10111a.v0().d(d2.f7131s, mapHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap a(AppLovinCmpError appLovinCmpError) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("error_message", appLovinCmpError.getMessage());
        CollectionUtils.putStringIfValid("mediated_network_error_message", appLovinCmpError.getCmpMessage(), mapHashMap);
        CollectionUtils.putStringIfValid("error_code", String.valueOf(appLovinCmpError.getCode().getValue()), mapHashMap);
        CollectionUtils.putStringIfValid("mediated_network_error_code", String.valueOf(appLovinCmpError.getCmpCode()), mapHashMap);
        return mapHashMap;
    }
}
