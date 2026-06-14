package com.ironsource.mediationsdk.logger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class IronSourceLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f38119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38120b;

    public class IronSourceLogLevel {
        public static final int ERROR = 3;
        public static final int GENERAL = 4;
        public static final int INFO = 1;
        public static final int VERBOSE = 0;
        public static final int WARNING = 2;

        public IronSourceLogLevel() {
        }
    }

    public enum IronSourceTag {
        API,
        ADAPTER_API,
        CALLBACK,
        ADAPTER_CALLBACK,
        NETWORK,
        INTERNAL,
        NATIVE,
        EVENT
    }

    IronSourceLogger(String str) {
        this.f38120b = str;
        this.f38119a = 0;
    }

    int a() {
        return this.f38119a;
    }

    String b() {
        return this.f38120b;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IronSourceLogger)) {
            return false;
        }
        IronSourceLogger ironSourceLogger = (IronSourceLogger) obj;
        String str = this.f38120b;
        return str != null && str.equals(ironSourceLogger.f38120b);
    }

    public abstract void log(IronSourceTag ironSourceTag, String str, int i10);

    public abstract void logException(IronSourceTag ironSourceTag, String str, Throwable th);

    public void setDebugLevel(int i10) {
        this.f38119a = i10;
    }

    IronSourceLogger(String str, int i10) {
        this.f38120b = str;
        this.f38119a = i10;
    }
}
