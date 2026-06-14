package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public class d extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19946a;

    public interface a {
        void receivedBroadcast();
    }

    public d(a aVar) {
        this.f19946a = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a aVar = this.f19946a;
        if (aVar != null) {
            aVar.receivedBroadcast();
        }
    }
}
