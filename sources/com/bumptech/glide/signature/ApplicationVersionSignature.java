package com.bumptech.glide.signature;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import i0.a;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import s.b;

/* JADX INFO: loaded from: classes.dex */
public final class ApplicationVersionSignature {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap f11243a = new ConcurrentHashMap();

    private static PackageInfo a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e10);
            return null;
        }
    }

    private static String b(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    private static b c(Context context) {
        return new a(b(a(context)));
    }

    @NonNull
    public static b obtain(@NonNull Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap concurrentMap = f11243a;
        b bVar = (b) concurrentMap.get(packageName);
        if (bVar != null) {
            return bVar;
        }
        b bVarC = c(context);
        b bVar2 = (b) concurrentMap.putIfAbsent(packageName, bVarC);
        return bVar2 == null ? bVarC : bVar2;
    }
}
