package com.google.android.gms.internal.games_v2;

/* JADX INFO: loaded from: classes6.dex */
public final class zzz {
    public static String zza(int i10) {
        if (i10 == 0) {
            return "DAILY";
        }
        if (i10 == 1) {
            return "WEEKLY";
        }
        if (i10 == 2) {
            return "ALL_TIME";
        }
        throw new IllegalArgumentException("Unknown time span " + i10);
    }
}
