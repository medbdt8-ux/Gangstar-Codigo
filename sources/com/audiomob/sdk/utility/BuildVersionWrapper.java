package com.audiomob.sdk.utility;

import android.os.Build;
import com.audiomob.sdk.interfaces.utility.IBuildVersion;

/* JADX INFO: loaded from: classes3.dex */
public final class BuildVersionWrapper implements IBuildVersion {
    @Override // com.audiomob.sdk.interfaces.utility.IBuildVersion
    public int getSDKInt() {
        return Build.VERSION.SDK_INT;
    }
}
