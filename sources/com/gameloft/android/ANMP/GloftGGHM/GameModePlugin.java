package com.gameloft.android.ANMP.GloftGGHM;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public class GameModePlugin implements u1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f19329b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19330a = null;

    private int a() {
        if (Build.VERSION.SDK_INT >= 31) {
            return c.a(this.f19330a.getSystemService(b.a())).getGameMode();
        }
        return 0;
    }

    public static int getCachedGameMode() {
        return f19329b;
    }

    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        this.f19330a = activity.getApplicationContext();
        f19329b = a();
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
        f19329b = a();
    }
}
