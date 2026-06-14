package com.helpshift.log;

import android.webkit.ConsoleMessage;

/* JADX INFO: loaded from: classes7.dex */
public class WebviewConsoleLogger {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31010a;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            f31010a = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31010a[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31010a[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31010a[ConsoleMessage.MessageLevel.LOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31010a[ConsoleMessage.MessageLevel.TIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static void log(ConsoleMessage.MessageLevel messageLevel, String str, String str2) {
        if (messageLevel == null) {
            HSLogger.d(str, str2);
            return;
        }
        int i10 = a.f31010a[messageLevel.ordinal()];
        if (i10 == 1) {
            HSLogger.e(str, str2);
        } else if (i10 != 2) {
            HSLogger.d(str, str2);
        } else {
            HSLogger.w(str, str2);
        }
    }
}
