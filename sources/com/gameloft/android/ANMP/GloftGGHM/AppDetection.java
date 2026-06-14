package com.gameloft.android.ANMP.GloftGGHM;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AppDetection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f19133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f19134b;

    private static List<ApplicationInfo> getApplications() {
        Context context = f19133a;
        return context != null ? context.getPackageManager().getInstalledApplications(128) : new ArrayList();
    }

    public static ArrayList<String> getGameloftPackages() {
        List<PackageInfo> packages = getPackages();
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < packages.size(); i10++) {
            PackageInfo packageInfo = packages.get(i10);
            if (packageInfo.versionName != null) {
                String str = packageInfo.packageName;
                if (str.startsWith("com.gameloft")) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public static String[] getInstalledPackages() {
        if (f19134b == null) {
            f19134b = getNonSystemPackageNames();
        }
        List list = f19134b;
        return (String[]) list.toArray(new String[list.size()]);
    }

    public static ArrayList<String> getNonSystemPackageNames() {
        List<ApplicationInfo> applications = getApplications();
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < applications.size(); i10++) {
            ApplicationInfo applicationInfo = applications.get(i10);
            if ((applicationInfo.flags & 1) == 0) {
                arrayList.add(applicationInfo.packageName);
            }
        }
        return arrayList;
    }

    private static List<PackageInfo> getPackages() {
        Context context = f19133a;
        return context != null ? context.getPackageManager().getInstalledPackages(0) : new ArrayList();
    }

    public static void init(Context context) {
        f19133a = context;
    }

    public static boolean isAppInstalled(String str) {
        if (f19134b == null) {
            f19134b = getNonSystemPackageNames();
        }
        return f19134b.contains(str);
    }
}
