package com.gameloft.android.ANMP.GloftGGHM;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import com.gameloft.glads.GLAdsV3;

/* JADX INFO: loaded from: classes5.dex */
public class GameSpecPlugin implements u1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GameSpecific f19331a = null;

    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return GLAdsV3.onActivityResult(i10, i11, intent);
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        this.f19331a = new GameSpecific(activity);
        GameSpecific.NativeSetActivity(activity);
    }

    @Override // u1.a
    public void onPostNativePause() {
        this.f19331a.pause();
    }

    @Override // u1.a
    public void onPostNativeResume() {
    }

    @Override // u1.a
    public void onPreNativePause() {
    }

    @Override // u1.a
    public void onPreNativeResume() {
        this.f19331a.resume();
    }
}
