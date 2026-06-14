package com.gameloft.glads;

import android.app.Activity;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;

/* JADX INFO: loaded from: classes5.dex */
public class RequestPermissionActivity extends Activity implements ActivityCompat.OnRequestPermissionsResultCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f20388a = false;

    public static native void nativeRequestPermissionResponse(boolean z10);

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f20388a = false;
        ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 701);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        nativeRequestPermissionResponse(f20388a);
    }

    @Override // android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (i10 != 701) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            f20388a = true;
        }
        finish();
    }
}
