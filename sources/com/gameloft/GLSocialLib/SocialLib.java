package com.gameloft.GLSocialLib;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import com.gameloft.GLSocialLib.GameAPI.GameAPIAndroidGLSocialLib;

/* JADX INFO: loaded from: classes5.dex */
public class SocialLib {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static GameAPIAndroidGLSocialLib f19091a;

    public static void Initialize(Activity activity, ViewGroup viewGroup) {
        f19091a = new GameAPIAndroidGLSocialLib(activity, viewGroup);
    }

    public static boolean onActivityResult(int i10, int i11, Intent intent) {
        ConsoleAndroidGLSocialLib.Log_Debug("SocialLib::onActivityResult requestCode " + i10);
        ConsoleAndroidGLSocialLib.Log_Debug("SocialLib::onActivityResult resultCode " + i11);
        if (i10 == 9001) {
            f19091a.onActivityResult(i10, i11, intent);
            return true;
        }
        if (i10 == 1001) {
            f19091a.onActivityResult(i10, i11, intent);
            return true;
        }
        if (i10 == 1002) {
            f19091a.onActivityResult(i10, i11, intent);
            return true;
        }
        if (i10 != 1004) {
            return false;
        }
        f19091a.onActivityResult(i10, i11, intent);
        return true;
    }

    public static void onPause() {
    }

    public static void onResume() {
        f19091a.onResume();
    }
}
