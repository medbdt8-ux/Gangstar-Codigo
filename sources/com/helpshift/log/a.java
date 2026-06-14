package com.helpshift.log;

import android.util.Log;
import com.helpshift.log.ILogger;

/* JADX INFO: loaded from: classes7.dex */
public class a implements ILogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f31011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LogCollector f31012b;

    /* JADX INFO: renamed from: com.helpshift.log.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0372a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31013a;

        static {
            int[] iArr = new int[ILogger.LEVEL.values().length];
            f31013a = iArr;
            try {
                iArr[ILogger.LEVEL.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31013a[ILogger.LEVEL.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31013a[ILogger.LEVEL.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a(boolean z10) {
        this.f31011a = z10;
    }

    private void a(ILogger.LEVEL level, String str, String str2, Throwable th) {
        String str3 = str + " : " + str2;
        if (!this.f31011a) {
            if (level == ILogger.LEVEL.ERROR) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(th == null ? "" : th.getMessage());
                Log.e("Helpshift", sb2.toString());
                return;
            }
            return;
        }
        int i10 = C0372a.f31013a[level.ordinal()];
        if (i10 == 1) {
            Log.e("Helpshift", str3, th);
        } else if (i10 == 2) {
            Log.w("Helpshift", str3, th);
        } else if (i10 == 3) {
            Log.d("Helpshift", str3, th);
        }
        LogCollector logCollector = this.f31012b;
        if (logCollector != null) {
            logCollector.collectLog("Helpshift", str3, th, level);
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

    public void setLogCollector(LogCollector logCollector) {
        this.f31012b = logCollector;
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
