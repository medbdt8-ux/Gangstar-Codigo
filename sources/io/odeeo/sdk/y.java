package io.odeeo.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f76949c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final IntentFilter f76950d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f76951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public b f76952b;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public static final class b extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.f1.d f76953a;

        public b(@NotNull io.odeeo.internal.f1.d listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f76953a = listener;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Bundle extras = intent.getExtras();
            Integer numValueOf = extras == null ? null : Integer.valueOf(extras.getInt("android.media.EXTRA_VOLUME_STREAM_TYPE"));
            if (numValueOf != null && numValueOf.intValue() == 3) {
                this.f76953a.onAudioVolumeChanged();
            }
        }
    }

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        f76950d = intentFilter;
    }

    public y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76951a = context;
    }

    public final synchronized void register(@NotNull io.odeeo.internal.f1.d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f76952b != null) {
            unregister();
        }
        b bVar = new b(listener);
        this.f76952b = bVar;
        this.f76951a.registerReceiver(bVar, f76950d);
    }

    public final synchronized void unregister() {
        b bVar = this.f76952b;
        if (bVar != null) {
            this.f76951a.unregisterReceiver(bVar);
            this.f76952b = null;
        }
    }
}
