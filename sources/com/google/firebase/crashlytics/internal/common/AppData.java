package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AppData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f28749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f28752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f28753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DevelopmentPlatformProvider f28754h;

    public AppData(String str, String str2, List<BuildIdInfo> list, String str3, String str4, String str5, String str6, DevelopmentPlatformProvider developmentPlatformProvider) {
        this.f28747a = str;
        this.f28748b = str2;
        this.f28749c = list;
        this.f28750d = str3;
        this.f28751e = str4;
        this.f28752f = str5;
        this.f28753g = str6;
        this.f28754h = developmentPlatformProvider;
    }

    private static String a(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }

    public static AppData create(Context context, IdManager idManager, String str, String str2, List<BuildIdInfo> list, DevelopmentPlatformProvider developmentPlatformProvider) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String installerPackageName = idManager.getInstallerPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strA = a(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new AppData(str, str2, list, installerPackageName, packageName, strA, str3, developmentPlatformProvider);
    }
}
