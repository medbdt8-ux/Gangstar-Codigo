package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53211a;

    static {
        int[] iArr = new int[TJSegment.values().length];
        f53211a = iArr;
        try {
            iArr[TJSegment.NON_PAYER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f53211a[TJSegment.PAYER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f53211a[TJSegment.VIP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
