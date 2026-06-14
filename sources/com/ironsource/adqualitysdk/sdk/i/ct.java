package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.util.Pair;
import android.widget.VideoView;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class ct extends cy {
    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static Object m6367(List<Object> list) {
        return ju.m7327((VideoView) cy.m6435(list, 0, VideoView.class));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Object m6368(List<Object> list) {
        Context context = (Context) cy.m6435(list, 0, Context.class);
        aj.m5011(aj.m5010(context), (BroadcastReceiver) cy.m6435(list, 1, BroadcastReceiver.class));
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Object m6370(List<Object> list) {
        return ((Pair) cy.m6435(list, 0, Pair.class)).first;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Object m6371(List<Object> list) {
        return aj.m5010((Context) cy.m6435(list, 0, Context.class));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Object m6372(List<Object> list) {
        return ((Pair) cy.m6435(list, 0, Pair.class)).second;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Object m6373(List<Object> list) {
        Context context = (Context) cy.m6435(list, 0, Context.class);
        aj.m5013(aj.m5010(context), (BroadcastReceiver) cy.m6435(list, 1, BroadcastReceiver.class), (IntentFilter) cy.m6435(list, 2, IntentFilter.class));
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static long m6369() {
        return jy.m7371();
    }
}
