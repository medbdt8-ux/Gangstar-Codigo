package com.gameloft.android.ANMP.GloftGGHM;

/* JADX INFO: loaded from: classes5.dex */
public class DataStorageWrapper {
    public static void deleteSharedValue(String str) {
        DataSharing.deleteSharedValue(str);
    }

    public static String getSharedValue(String str) {
        return DataSharing.getSharedValue(str);
    }

    public static boolean isSharedValue(String str) {
        return DataSharing.isSharedValue(str);
    }

    public static void setSharedValue(String str, String str2) {
        DataSharing.setSharedValue(str, str2);
    }
}
