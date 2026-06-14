package com.gameloft.adsmanager;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import u1.a;

/* JADX INFO: loaded from: classes5.dex */
public class AdsManagerPlugin implements a {
    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        AdsManager.Init(activity, viewGroup);
    }

    @Override // u1.a
    public void onPostNativePause() {
    }

    @Override // u1.a
    public void onPostNativeResume() {
    }

    @Override // u1.a
    public void onPreNativePause() {
    }

    @Override // u1.a
    public void onPreNativeResume() {
    }
}
