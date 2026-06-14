package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes5.dex */
public final class Log {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f25226b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f25227c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f25225a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f25228d = a.f25229a;

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25229a = new C0319a();

        /* JADX INFO: renamed from: com.google.android.exoplayer2.util.Log$a$a, reason: collision with other inner class name */
        class C0319a implements a {
            C0319a() {
            }

            @Override // com.google.android.exoplayer2.util.Log.a
            public void d(String str, String str2) {
                android.util.Log.d(str, str2);
            }

            @Override // com.google.android.exoplayer2.util.Log.a
            public void e(String str, String str2) {
                android.util.Log.e(str, str2);
            }

            @Override // com.google.android.exoplayer2.util.Log.a
            public void i(String str, String str2) {
                android.util.Log.i(str, str2);
            }

            @Override // com.google.android.exoplayer2.util.Log.a
            public void w(String str, String str2) {
                android.util.Log.w(str, str2);
            }
        }

        void d(String str, String str2);

        void e(String str, String str2);

        void i(String str, String str2);

        void w(String str, String str2);
    }

    private static String a(String str, Throwable th) {
        String throwableString = getThrowableString(th);
        if (TextUtils.isEmpty(throwableString)) {
            return str;
        }
        return str + "\n  " + throwableString.replace("\n", "\n  ") + '\n';
    }

    private static boolean b(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void d(@Size(max = 23) String str, String str2) {
        synchronized (f25225a) {
            try {
                if (f25226b == 0) {
                    f25228d.d(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(@Size(max = 23) String str, String str2) {
        synchronized (f25225a) {
            try {
                if (f25226b <= 3) {
                    f25228d.e(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int getLogLevel() {
        int i10;
        synchronized (f25225a) {
            i10 = f25226b;
        }
        return i10;
    }

    @Nullable
    public static String getThrowableString(@Nullable Throwable th) {
        synchronized (f25225a) {
            try {
                if (th == null) {
                    return null;
                }
                if (b(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f25227c) {
                    return android.util.Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void i(@Size(max = 23) String str, String str2) {
        synchronized (f25225a) {
            try {
                if (f25226b <= 1) {
                    f25228d.i(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setLogLevel(int i10) {
        synchronized (f25225a) {
            f25226b = i10;
        }
    }

    public static void setLogStackTraces(boolean z10) {
        synchronized (f25225a) {
            f25227c = z10;
        }
    }

    public static void setLogger(a aVar) {
        synchronized (f25225a) {
            f25228d = aVar;
        }
    }

    public static void w(@Size(max = 23) String str, String str2) {
        synchronized (f25225a) {
            try {
                if (f25226b <= 2) {
                    f25228d.w(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        d(str, a(str2, th));
    }

    public static void e(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        e(str, a(str2, th));
    }

    public static void i(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        i(str, a(str2, th));
    }

    public static void w(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        w(str, a(str2, th));
    }
}
