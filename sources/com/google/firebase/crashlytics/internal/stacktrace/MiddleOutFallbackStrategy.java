package com.google.firebase.crashlytics.internal.stacktrace;

/* JADX INFO: loaded from: classes5.dex */
public class MiddleOutFallbackStrategy implements StackTraceTrimmingStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StackTraceTrimmingStrategy[] f29550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MiddleOutStrategy f29551c;

    public MiddleOutFallbackStrategy(int i10, StackTraceTrimmingStrategy... stackTraceTrimmingStrategyArr) {
        this.f29549a = i10;
        this.f29550b = stackTraceTrimmingStrategyArr;
        this.f29551c = new MiddleOutStrategy(i10);
    }

    @Override // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    public StackTraceElement[] getTrimmedStackTrace(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f29549a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] trimmedStackTrace = stackTraceElementArr;
        for (StackTraceTrimmingStrategy stackTraceTrimmingStrategy : this.f29550b) {
            if (trimmedStackTrace.length <= this.f29549a) {
                break;
            }
            trimmedStackTrace = stackTraceTrimmingStrategy.getTrimmedStackTrace(stackTraceElementArr);
        }
        return trimmedStackTrace.length > this.f29549a ? this.f29551c.getTrimmedStackTrace(trimmedStackTrace) : trimmedStackTrace;
    }
}
