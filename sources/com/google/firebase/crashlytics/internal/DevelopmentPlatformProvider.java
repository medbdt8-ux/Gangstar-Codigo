package com.google.firebase.crashlytics.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class DevelopmentPlatformProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f28724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DevelopmentPlatform f28725b = null;

    private class DevelopmentPlatform {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f28727b;

        private DevelopmentPlatform() {
            int resourcesIdentifier = CommonUtils.getResourcesIdentifier(DevelopmentPlatformProvider.this.f28724a, "com.google.firebase.crashlytics.unity_version", TypedValues.Custom.S_STRING);
            if (resourcesIdentifier == 0) {
                if (!DevelopmentPlatformProvider.this.c("flutter_assets/NOTICES.Z")) {
                    this.f28726a = null;
                    this.f28727b = null;
                    return;
                } else {
                    this.f28726a = "Flutter";
                    this.f28727b = null;
                    Logger.getLogger().v("Development platform is: Flutter");
                    return;
                }
            }
            this.f28726a = "Unity";
            String string = DevelopmentPlatformProvider.this.f28724a.getResources().getString(resourcesIdentifier);
            this.f28727b = string;
            Logger.getLogger().v("Unity Editor version is: " + string);
        }
    }

    public DevelopmentPlatformProvider(Context context) {
        this.f28724a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        if (this.f28724a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f28724a.getAssets().open(str);
            if (inputStreamOpen == null) {
                return true;
            }
            inputStreamOpen.close();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private DevelopmentPlatform d() {
        if (this.f28725b == null) {
            this.f28725b = new DevelopmentPlatform();
        }
        return this.f28725b;
    }

    public static boolean isUnity(Context context) {
        return CommonUtils.getResourcesIdentifier(context, "com.google.firebase.crashlytics.unity_version", TypedValues.Custom.S_STRING) != 0;
    }

    @Nullable
    public String getDevelopmentPlatform() {
        return d().f28726a;
    }

    @Nullable
    public String getDevelopmentPlatformVersion() {
        return d().f28727b;
    }
}
