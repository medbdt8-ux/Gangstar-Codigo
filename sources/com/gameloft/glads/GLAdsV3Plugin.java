package com.gameloft.glads;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public class GLAdsV3Plugin implements u1.a {
    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return GLAdsV3.onActivityResult(i10, i11, intent);
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        GLAdsV3.Initialize(activity, viewGroup);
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
