package com.helpshift.log;

import android.util.Log;
import com.helpshift.log.ILogger;

/* JADX INFO: loaded from: classes7.dex */
public class b implements ILogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f31014a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31015a;

        static {
            int[] iArr = new int[ILogger.LEVEL.values().length];
            f31015a = iArr;
            try {
                iArr[ILogger.LEVEL.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31015a[ILogger.LEVEL.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31015a[ILogger.LEVEL.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public b(boolean z10) {
        this.f31014a = z10;
    }

    private void a(ILogger.LEVEL level, String str, String str2, Throwable th) {
        String str3 = str + " : " + str2;
        int i10 = a.f31015a[level.ordinal()];
        if (i10 == 1) {
            Log.e("Helpshift_PreInstall", str3, th);
            return;
        }
        if (i10 == 2) {
            Log.w("Helpshift_PreInstall", str3, th);
        } else if (i10 == 3 && this.f31014a) {
            Log.d("Helpshift_PreInstall", str3, th);
        }
    }

    @Override // com.helpshift.log.ILogger
    public void d(String str, String str2) {
        d(str, str2, null);
    }

    @Override // com.helpshift.log.ILogger
    public void e(String str, String str2) {
        e(str, str2, null);
    }

    @Override // com.helpshift.log.ILogger
    public String getStackTrace(Throwable th) {
        if (th == null) {
            return "";
        }
        return th.getMessage() + " \n " + Log.getStackTraceString(th);
    }

    @Override // com.helpshift.log.ILogger
    public void w(String str, String str2) {
        w(str, str2, null);
    }

    @Override // com.helpshift.log.ILogger
    public void d(String str, String str2, Throwable th) {
        a(ILogger.LEVEL.DEBUG, str, str2, th);
    }

    @Override // com.helpshift.log.ILogger
    public void e(String str, String str2, Throwable th) {
        a(ILogger.LEVEL.ERROR, str, str2, th);
    }

    @Override // com.helpshift.log.ILogger
    public void w(String str, String str2, Throwable th) {
        a(ILogger.LEVEL.WARN, str, str2, th);
    }
}
