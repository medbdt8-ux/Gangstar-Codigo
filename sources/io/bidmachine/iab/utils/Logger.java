package io.bidmachine.iab.utils;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class Logger {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static LogLevel f56764c = LogLevel.error;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f56766b = new CopyOnWriteArrayList();

    public enum LogLevel {
        debug(1),
        info(2),
        warning(3),
        error(4),
        none(5);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f56773a;

        LogLevel(int i10) {
            this.f56773a = i10;
        }

        public int getValue() {
            return this.f56773a;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f56774a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            f56774a = iArr;
            try {
                iArr[LogLevel.debug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56774a[LogLevel.error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56774a[LogLevel.warning.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public Logger(@NonNull String str) {
        this.f56765a = str;
    }

    private static String a(String str, String str2) {
        return String.format("[%s] %s", str, str2);
    }

    private static String b(String str, String str2, Object... objArr) {
        String strA = a(str, str2);
        if (objArr == null || objArr.length == 0) {
            return strA;
        }
        try {
            return String.format(strA, objArr);
        } catch (Throwable unused) {
            return strA;
        }
    }

    private void c(LogLevel logLevel, String str) {
        int i10 = a.f56774a[logLevel.ordinal()];
        if (i10 == 1) {
            Log.d(this.f56765a, str);
        } else if (i10 == 2) {
            Log.e(this.f56765a, str);
        } else {
            if (i10 != 3) {
                return;
            }
            Log.w(this.f56765a, str);
        }
    }

    private boolean f(LogLevel logLevel) {
        return h(logLevel) || e();
    }

    private void g(LogLevel logLevel, String str) {
        Iterator it = this.f56766b.iterator();
        if (it.hasNext()) {
            coil.intercept.a.a(it.next());
            throw null;
        }
    }

    private boolean h(LogLevel logLevel) {
        LogLevel logLevel2 = f56764c;
        return logLevel2 != null && logLevel2.getValue() <= logLevel.getValue();
    }

    public void addLogListener(@Nullable io.bidmachine.iab.utils.a aVar) {
        if (aVar != null) {
            this.f56766b.add(aVar);
        }
    }

    public boolean canSendDLog() {
        return f(LogLevel.debug);
    }

    public boolean canSendELog() {
        return f(LogLevel.error);
    }

    public boolean canSendWLog() {
        return f(LogLevel.warning);
    }

    public void d(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        d(LogLevel.debug, str, str2, objArr);
    }

    public void e(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        d(LogLevel.error, str, str2, objArr);
    }

    @Nullable
    public LogLevel getLoggingLevel() {
        return f56764c;
    }

    public boolean removeLogListener(@Nullable io.bidmachine.iab.utils.a aVar) {
        return aVar != null && this.f56766b.remove(aVar);
    }

    public void setLoggingLevel(@Nullable LogLevel logLevel) {
        Log.d(this.f56765a, String.format("Changing logging level. From: %s, To: %s", f56764c, logLevel));
        f56764c = logLevel;
    }

    public void w(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        d(LogLevel.warning, str, str2, objArr);
    }

    private void d(LogLevel logLevel, String str, String str2, Object... objArr) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        boolean zH = h(logLevel);
        boolean zE = e();
        if (zH || zE) {
            String strB = b(str, str2, objArr);
            if (zH) {
                c(logLevel, strB);
            }
            if (zE) {
                g(logLevel, strB);
            }
        }
    }

    public void e(@NonNull String str, @NonNull Throwable th) {
        d(LogLevel.error, str, th.toString(), new Object[0]);
    }

    private boolean e() {
        return !this.f56766b.isEmpty();
    }
}
