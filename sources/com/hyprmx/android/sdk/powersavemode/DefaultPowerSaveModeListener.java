package com.hyprmx.android.sdk.powersavemode;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.webview.i;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes7.dex */
@TargetApi(21)
public final class DefaultPowerSaveModeListener extends BroadcastReceiver implements d, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PowerManager f32145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f32146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IntentFilter f32147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f32149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f32150g;

    public DefaultPowerSaveModeListener(Context context, PowerManager powerManager, s scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(powerManager, "powerManager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f32144a = context;
        this.f32145b = powerManager;
        this.f32146c = CoroutineScopeKt.plus(scope, new CoroutineName("DefaultPowerSaveModeListener"));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        this.f32147d = intentFilter;
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new a(this, null), 3, null);
        a();
    }

    public final void a() {
        HyprMXLog.d("Enabling PowerSaveModeListener " + this);
        this.f32148e = true;
        try {
            this.f32144a.registerReceiver(this, this.f32147d);
        } catch (IllegalArgumentException unused) {
            HyprMXLog.e("Receiver " + this + " is already registered!");
        }
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f32146c.getCoroutineContext();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        HyprMXLog.d("android.os.action.POWER_SAVE_MODE_CHANGED event received");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new b(this, null), 3, null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void removeWebview() {
        this.f32149f = null;
    }
}
