package io.bidmachine.media3.common.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes9.dex */
public final class Log {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f58007b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f58008c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f58006a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f58009d = a.f58010a;

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f58010a = new C0830a();

        /* JADX INFO: renamed from: io.bidmachine.media3.common.util.Log$a$a, reason: collision with other inner class name */
        class C0830a implements a {
            C0830a() {
            }

            @Override // io.bidmachine.media3.common.util.Log.a
            public void d(String str, String str2, @Nullable Throwable th) {
                android.util.Log.d(str, Log.appendThrowableString(str2, th));
            }

            @Override // io.bidmachine.media3.common.util.Log.a
            public void e(String str, String str2, @Nullable Throwable th) {
                android.util.Log.e(str, Log.appendThrowableString(str2, th));
            }

            @Override // io.bidmachine.media3.common.util.Log.a
            public void i(String str, String str2, @Nullable Throwable th) {
                android.util.Log.i(str, Log.appendThrowableString(str2, th));
            }

            @Override // io.bidmachine.media3.common.util.Log.a
            public void w(String str, String str2, @Nullable Throwable th) {
                android.util.Log.w(str, Log.appendThrowableString(str2, th));
            }
        }

        void d(String str, String str2, @Nullable Throwable th);

        void e(String str, String str2, @Nullable Throwable th);

        void i(String str, String str2, @Nullable Throwable th);

        void w(String str, String str2, @Nullable Throwable th);
    }

    private static boolean a(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static String appendThrowableString(String str, @Nullable Throwable th) {
        String throwableString = getThrowableString(th);
        if (TextUtils.isEmpty(throwableString)) {
            return str;
        }
        return str + "\n  " + throwableString.replace("\n", "\n  ") + '\n';
    }

    public static void d(@Size(max = 23) String str, String str2) {
        synchronized (f58006a) {
            try {
                if (f58007b == 0) {
                    f58009d.d(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(@Size(max = 23) String str, String str2) {
        synchronized (f58006a) {
            try {
                if (f58007b <= 3) {
                    f58009d.e(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int getLogLevel() {
        int i10;
        synchronized (f58006a) {
            i10 = f58007b;
        }
        return i10;
    }

    @Nullable
    public static String getThrowableString(@Nullable Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (f58006a) {
            try {
                if (a(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f58008c) {
                    return android.util.Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void i(@Size(max = 23) String str, String str2) {
        synchronized (f58006a) {
            try {
                if (f58007b <= 1) {
                    f58009d.i(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setLogLevel(int i10) {
        synchronized (f58006a) {
            f58007b = i10;
        }
    }

    public static void setLogStackTraces(boolean z10) {
        synchronized (f58006a) {
            f58008c = z10;
        }
    }

    public static void setLogger(a aVar) {
        synchronized (f58006a) {
            f58009d = aVar;
        }
    }

    public static void w(@Size(max = 23) String str, String str2) {
        synchronized (f58006a) {
            try {
                if (f58007b <= 2) {
                    f58009d.w(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        synchronized (f58006a) {
            try {
                if (f58007b == 0) {
                    f58009d.d(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void e(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        synchronized (f58006a) {
            try {
                if (f58007b <= 3) {
                    f58009d.e(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void i(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        synchronized (f58006a) {
            try {
                if (f58007b <= 1) {
                    f58009d.i(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void w(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        synchronized (f58006a) {
            try {
                if (f58007b <= 2) {
                    f58009d.w(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
