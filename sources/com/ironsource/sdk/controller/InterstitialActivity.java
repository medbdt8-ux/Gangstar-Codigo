package com.ironsource.sdk.controller;

import android.os.Bundle;
import com.ironsource.C3411b4;
import com.ironsource.sdk.utils.Logger;

/* JADX INFO: loaded from: classes7.dex */
public class InterstitialActivity extends ControllerActivity {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f38986s = "InterstitialActivity";

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.i(f38986s, "onCreate");
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Logger.i(f38986s, C3411b4.i.f36681t0);
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Logger.i(f38986s, C3411b4.i.f36683u0);
    }
}
