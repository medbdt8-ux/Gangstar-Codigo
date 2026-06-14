package com.gameloft.GLSocialLib;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import u1.a;

/* JADX INFO: loaded from: classes5.dex */
public class SocialPlugin implements a {
    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return SocialLib.onActivityResult(i10, i11, intent);
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        SocialLib.Initialize(activity, viewGroup);
    }

    @Override // u1.a
    public void onPostNativePause() {
    }

    @Override // u1.a
    public void onPostNativeResume() {
        SocialLib.onResume();
    }

    @Override // u1.a
    public void onPreNativePause() {
        SocialLib.onPause();
    }

    @Override // u1.a
    public void onPreNativeResume() {
    }
}
