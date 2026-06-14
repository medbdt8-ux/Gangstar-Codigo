package org.slf4j;

/* JADX INFO: loaded from: classes10.dex */
public class LoggerFactoryFriend {
    public static void reset() {
        LoggerFactory.x();
    }

    public static void setDetectLoggerNameMismatch(boolean z10) {
        LoggerFactory.f81435d = z10;
    }
}
