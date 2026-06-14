package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes7.dex */
public final class jo {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private jn f2823;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f2821 = false;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Handler f2822 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private jh f2824 = new ji() { // from class: com.ironsource.adqualitysdk.sdk.i.jo.5
        @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            jo.m7288(jo.this);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            jo.m7288(jo.this);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            jo.m7291(jo.this, activity);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            jo.m7287(jo.this, activity);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            jo.m7288(jo.this);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            jo.m7288(jo.this);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            jo.m7288(jo.this);
        }
    };

    public jo(jn jnVar) {
        this.f2823 = jnVar;
        jg.m7241().m7247(this.f2824);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m7287(jo joVar, Activity activity) {
        if (joVar.f2821) {
            joVar.f2821 = false;
            jn jnVar = joVar.f2823;
            if (jnVar != null) {
                jnVar.mo4980(activity);
            }
        }
        joVar.f2822.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m7288(jo joVar) {
        joVar.f2822.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ boolean m7289(jo joVar) {
        joVar.f2821 = true;
        return true;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m7291(jo joVar, final Activity activity) {
        joVar.f2822.postDelayed(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jo.1
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                jo.m7289(jo.this);
                if (jo.this.f2823 != null) {
                    jo.this.f2823.mo4979(activity);
                }
            }
        }, 500L);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m7292() {
        this.f2822.removeCallbacksAndMessages(null);
        if (this.f2824 != null) {
            jg.m7241().m7245(this.f2824);
            this.f2824 = null;
        }
    }
}
