package com.bytedance.sdk.openadsdk.activity;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public class TTBaseLandingPageActivity extends TTBaseActivity {
    private long qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private long f12446ud;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        long j10 = this.qdl;
        if (j10 > 0) {
            com.bytedance.sdk.openadsdk.utils.mzz.qdl(j10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f12446ud > 0) {
            this.qdl += SystemClock.elapsedRealtime() - this.f12446ud;
            this.f12446ud = 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (com.bytedance.sdk.openadsdk.utils.mzz.lnr()) {
            this.f12446ud = SystemClock.elapsedRealtime();
        }
    }
}
