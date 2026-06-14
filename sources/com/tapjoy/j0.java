package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53496a;

    static {
        int[] iArr = new int[TJStatus.values().length];
        f53496a = iArr;
        try {
            iArr[TJStatus.FALSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f53496a[TJStatus.TRUE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
