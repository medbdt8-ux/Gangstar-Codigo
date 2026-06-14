package com.tapjoy;

import com.tapjoy.TJCloseButton;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53540a;

    static {
        int[] iArr = new int[TJCloseButton.ClosePosition.values().length];
        f53540a = iArr;
        try {
            iArr[TJCloseButton.ClosePosition.TOP_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f53540a[TJCloseButton.ClosePosition.TOP_CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f53540a[TJCloseButton.ClosePosition.TOP_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f53540a[TJCloseButton.ClosePosition.CENTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f53540a[TJCloseButton.ClosePosition.BOTTOM_LEFT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f53540a[TJCloseButton.ClosePosition.BOTTOM_CENTER.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f53540a[TJCloseButton.ClosePosition.BOTTOM_RIGHT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
