package com.tapjoy;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.WebView;
import com.tapjoy.TapjoyLog;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TapjoyLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f53189a;

    @NotNull
    public static final TapjoyLog INSTANCE = new TapjoyLog();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static TJLogLevel f53190b = TJLogLevel.ERROR;

    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TJLogLevel.values().length];
            try {
                iArr[TJLogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TJLogLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TJLogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TJLogLevel.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void a() {
        d("Enabling WebView debugging");
        WebView.setWebContentsDebuggingEnabled(true);
    }

    public static final void d(@Nullable String str) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.DEBUG;
        if (str == null) {
            str = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, str);
    }

    public static final void e(@Nullable String str) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.ERROR;
        if (str == null) {
            str = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, str);
    }

    @NotNull
    public static final TJLogLevel getLoggingLevel() {
        return f53190b;
    }

    public static final void i(@Nullable String str) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.INFO;
        if (str == null) {
            str = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, str);
    }

    public static final void setDebugEnabled(boolean z10) {
        f53189a = z10;
        if (TapjoyAppSettings.INSTANCE.getLoggingLevel() != null) {
            d("setLoggingLevel -- log setting already persisted");
        } else {
            f53190b = f53189a ? TJLogLevel.DEBUG : TJLogLevel.INFO;
        }
    }

    public static final void setLoggingLevel(@NotNull TJLogLevel level, boolean z10) {
        Intrinsics.checkNotNullParameter(level, "level");
        if (!z10 && TapjoyAppSettings.INSTANCE.getLoggingLevel() != null) {
            d("setLoggingLevel -- log setting already persisted");
            return;
        }
        f53190b = level;
        if (level == TJLogLevel.DEBUG) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: q5.o0
                @Override // java.lang.Runnable
                public final void run() {
                    TapjoyLog.a();
                }
            });
        }
        d("logThreshold=" + f53190b);
    }

    public static final void w(@Nullable String str) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.WARNING;
        if (str == null) {
            str = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, str);
    }

    public final boolean isLoggingEnabled() {
        return f53189a;
    }

    public final void setLoggingEnabled(boolean z10) {
        f53189a = z10;
    }

    public static void a(TJLogLevel tJLogLevel, String str) {
        int i10;
        if (f53190b.ordinal() < tJLogLevel.ordinal()) {
            return;
        }
        int i11 = 6;
        if (str.length() > 4096) {
            int length = str.length() / 4096;
            if (length < 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                int i13 = i12 * 4096;
                int i14 = i12 + 1;
                int length2 = i14 * 4096;
                if (length2 > str.length()) {
                    length2 = str.length();
                }
                int i15 = WhenMappings.$EnumSwitchMapping$0[tJLogLevel.ordinal()];
                if (i15 == 1) {
                    i10 = 6;
                } else if (i15 == 2) {
                    i10 = 5;
                } else if (i15 == 3) {
                    i10 = 4;
                } else {
                    if (i15 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i10 = 3;
                }
                String strSubstring = str.substring(i13, length2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Log.println(i10, "TapjoyLog", strSubstring);
                if (i12 == length) {
                    return;
                } else {
                    i12 = i14;
                }
            }
        } else {
            int i16 = WhenMappings.$EnumSwitchMapping$0[tJLogLevel.ordinal()];
            if (i16 != 1) {
                if (i16 == 2) {
                    i11 = 5;
                } else if (i16 == 3) {
                    i11 = 4;
                } else {
                    if (i16 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i11 = 3;
                }
            }
            Log.println(i11, "TapjoyLog", str);
        }
    }
}
