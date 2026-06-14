package com.gameloft.android.ANMP.GloftGGHM;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import com.anzu.sdk.Anzu;

/* JADX INFO: loaded from: classes5.dex */
public class AnzuPlugin implements u1.a {
    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        try {
            Anzu.SetContext(activity.getApplication());
        } catch (Throwable unused) {
        }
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
