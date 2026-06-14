package com.apm.insight.i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.apm.insight.runtime.o;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile UUID f6380a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f6381b = "";

    @SuppressLint({"MissingPermission", "HardwareIds"})
    private a(Context context) {
        String string;
        if (f6380a == null) {
            synchronized (a.class) {
                if (f6380a == null) {
                    String strC = o.a().c();
                    if (strC != null) {
                        f6380a = UUID.fromString(strC);
                    } else {
                        try {
                            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        } catch (Throwable unused) {
                            string = null;
                        }
                        try {
                            if (string != null) {
                                f6380a = UUID.nameUUIDFromBytes(string.getBytes("utf8"));
                            } else {
                                f6380a = UUID.randomUUID();
                            }
                        } catch (Throwable unused2) {
                        }
                        try {
                            o.a().b(f6380a.toString());
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
    }

    public static synchronized String a(Context context) {
        try {
            if (TextUtils.isEmpty(f6381b)) {
                new a(context);
                UUID uuid = f6380a;
                if (uuid != null) {
                    f6381b = uuid.toString();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6381b;
    }
}
