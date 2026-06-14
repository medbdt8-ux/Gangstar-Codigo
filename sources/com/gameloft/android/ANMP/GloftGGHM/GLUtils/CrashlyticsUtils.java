package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.content.Context;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.AndroidUtils;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class CrashlyticsUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static FirebaseCrashlytics f19167a;

    private static class CrashlyticsThrowable extends Throwable {
        StackTraceElement[] elements;

        public CrashlyticsThrowable(String str) {
            String[] strArrSplit = str.split(Pattern.quote("////"));
            int length = strArrSplit.length / 4;
            this.elements = new StackTraceElement[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 4;
                this.elements[i10] = new StackTraceElement(strArrSplit[i11], strArrSplit[i11 + 1], strArrSplit[i11 + 2], Integer.parseInt(strArrSplit[i11 + 3]));
            }
        }

        @Override // java.lang.Throwable
        public StackTraceElement[] getStackTrace() {
            return this.elements;
        }
    }

    public static void ForceCrashJava() {
        if (IsInitialized()) {
            throw new RuntimeException("Test Crash");
        }
    }

    public static void Init(Context context) {
        try {
            f19167a = FirebaseCrashlytics.getInstance();
        } catch (Exception unused) {
        }
    }

    public static boolean IsEnabled() {
        return AndroidUtils.GetPreferenceBool("CrashlyticsEnabled", "CrashlyticsPrefs", false);
    }

    public static boolean IsInitialized() {
        return f19167a != null;
    }

    public static void LevelEnd(String str, float f10, boolean z10, String str2) {
        try {
            IsInitialized();
        } catch (Exception unused) {
        }
    }

    public static void LevelStart(String str, String str2) {
        try {
            IsInitialized();
        } catch (Exception unused) {
        }
    }

    public static void LogCustomEventWithName(String str, String str2) {
        try {
            IsInitialized();
        } catch (Exception unused) {
        }
    }

    public static void LogCustomException(String str) {
        try {
            if (IsInitialized()) {
                f19167a.recordException(new CrashlyticsThrowable(str));
            }
        } catch (Exception unused) {
        }
    }

    public static void LogException(String str) {
        try {
            if (IsInitialized()) {
                f19167a.recordException(new Exception(str));
            }
        } catch (Exception unused) {
        }
    }

    public static void SendLog(String str) {
        try {
            if (IsInitialized()) {
                f19167a.log(str);
            }
        } catch (Exception unused) {
        }
    }

    public static void SetAnonymous(String str) {
        SetKeyString("anonymous", str);
    }

    public static void SetCrashlyticsCollectionEnabled(boolean z10) {
        if (IsInitialized()) {
            f19167a.setCrashlyticsCollectionEnabled(z10);
        }
    }

    public static void SetDeviceGPU(String str) {
        SetKeyString("gpu", str);
    }

    public static void SetDeviceModel(String str) {
        SetKeyString("model", str);
    }

    public static void SetKeyBool(String str, boolean z10) {
        try {
            if (IsInitialized()) {
                f19167a.setCustomKey(str, z10);
            }
        } catch (Exception unused) {
        }
    }

    public static void SetKeyDouble(String str, double d10) {
        try {
            if (IsInitialized()) {
                f19167a.setCustomKey(str, d10);
            }
        } catch (Exception unused) {
        }
    }

    public static void SetKeyFloat(String str, float f10) {
        try {
            if (IsInitialized()) {
                f19167a.setCustomKey(str, f10);
            }
        } catch (Exception unused) {
        }
    }

    public static void SetKeyInt(String str, int i10) {
        try {
            if (IsInitialized()) {
                f19167a.setCustomKey(str, i10);
            }
        } catch (Exception unused) {
        }
    }

    public static void SetKeyString(String str, String str2) {
        try {
            if (IsInitialized()) {
                f19167a.setCustomKey(str, str2);
            }
        } catch (Exception unused) {
        }
    }

    public static void SetUserId(String str) {
        try {
            if (IsInitialized()) {
                f19167a.setUserId(str);
            }
        } catch (Exception unused) {
        }
    }
}
