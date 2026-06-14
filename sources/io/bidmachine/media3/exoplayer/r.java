package io.bidmachine.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Handler;
import android.os.Looper;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.e;
import io.bidmachine.media3.exoplayer.g5;
import io.bidmachine.media3.exoplayer.r;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
final class r implements g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g5 f60390a;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements g5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AudioManager f60391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AudioDeviceCallback f60392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private io.bidmachine.media3.common.util.e f60393c;

        class a extends AudioDeviceCallback {
            a() {
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.f60393c.setStateInBackground(Boolean.valueOf(b.this.f()));
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.f60393c.setStateInBackground(Boolean.valueOf(b.this.f()));
            }
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean f() {
            for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) Assertions.checkStateNotNull(this.f60391a)).getDevices(2)) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i10 = Util.f58026a;
                if (i10 >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i10 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i10 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i10 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g() {
            AudioManager audioManager = this.f60391a;
            if (audioManager != null) {
                audioManager.unregisterAudioDeviceCallback((AudioDeviceCallback) Assertions.checkNotNull(this.f60392b));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void h(g5.a aVar, Boolean bool, Boolean bool2) {
            aVar.onSelectedOutputSuitabilityChanged(bool2.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(Context context) {
            AudioManager audioManager;
            Assertions.checkNotNull(this.f60393c);
            if (Util.isWear(context) && (audioManager = (AudioManager) context.getSystemService("audio")) != null) {
                this.f60391a = audioManager;
                a aVar = new a();
                this.f60392b = aVar;
                audioManager.registerAudioDeviceCallback(aVar, new Handler((Looper) Assertions.checkNotNull(Looper.myLooper())));
                this.f60393c.setStateInBackground(Boolean.valueOf(f()));
            }
        }

        @Override // io.bidmachine.media3.exoplayer.g5
        public void disable() {
            ((io.bidmachine.media3.common.util.e) Assertions.checkNotNull(this.f60393c)).runInBackground(new Runnable() { // from class: io.bidmachine.media3.exoplayer.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60408a.g();
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.g5
        public void enable(final g5.a aVar, final Context context, Looper looper, Looper looper2, io.bidmachine.media3.common.util.f fVar) {
            io.bidmachine.media3.common.util.e eVar = new io.bidmachine.media3.common.util.e(Boolean.TRUE, looper2, looper, fVar, new e.a() { // from class: io.bidmachine.media3.exoplayer.t
                @Override // io.bidmachine.media3.common.util.e.a
                public final void onStateChanged(Object obj, Object obj2) {
                    r.b.h(aVar, (Boolean) obj, (Boolean) obj2);
                }
            });
            this.f60393c = eVar;
            eVar.runInBackground(new Runnable() { // from class: io.bidmachine.media3.exoplayer.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60987a.i(context);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.g5
        public boolean isSelectedOutputSuitableForPlayback() {
            io.bidmachine.media3.common.util.e eVar = this.f60393c;
            if (eVar == null) {
                return true;
            }
            return ((Boolean) eVar.get()).booleanValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c implements g5 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final RouteDiscoveryPreference f60395e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MediaRouter2 f60396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MediaRouter2$RouteCallback f60397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private MediaRouter2$ControllerCallback f60398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private io.bidmachine.media3.common.util.e f60399d;

        class a extends MediaRouter2$RouteCallback {
            a() {
            }
        }

        class b extends MediaRouter2$ControllerCallback {
            b() {
            }

            public void onControllerUpdated(MediaRouter2.RoutingController routingController) {
                c.this.f60399d.setStateInBackground(Boolean.valueOf(c.h(c.this.f60396a)));
            }
        }

        static {
            com.google.android.gms.internal.ads.r.a();
            f60395e = com.google.android.gms.internal.ads.q.a(ImmutableList.of(), false).build();
        }

        private c() {
        }

        private static boolean g(MediaRoute2Info mediaRoute2Info, int i10, boolean z10) {
            int suitabilityStatus = mediaRoute2Info.getSuitabilityStatus();
            return suitabilityStatus == 1 ? (i10 == 1 || i10 == 2) && z10 : suitabilityStatus == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean h(MediaRouter2 mediaRouter2) {
            int transferReason = v.a(Assertions.checkNotNull(mediaRouter2)).getSystemController().getRoutingSessionInfo().getTransferReason();
            boolean zWasTransferInitiatedBySelf = mediaRouter2.getSystemController().wasTransferInitiatedBySelf();
            Iterator it = mediaRouter2.getSystemController().getSelectedRoutes().iterator();
            while (it.hasNext()) {
                if (g(z.a(it.next()), transferReason, zWasTransferInitiatedBySelf)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i() {
            v.a(Assertions.checkNotNull(this.f60396a)).unregisterControllerCallback(b0.a(Assertions.checkNotNull(this.f60398c)));
            this.f60398c = null;
            this.f60396a.unregisterRouteCallback(d0.a(Assertions.checkNotNull(this.f60397b)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void j(g5.a aVar, Boolean bool, Boolean bool2) {
            aVar.onSelectedOutputSuitabilityChanged(bool2.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(Context context) {
            Assertions.checkNotNull(this.f60399d);
            this.f60396a = MediaRouter2.getInstance(context);
            this.f60397b = new a();
            final io.bidmachine.media3.common.util.e eVar = this.f60399d;
            Objects.requireNonNull(eVar);
            Executor executor = new Executor() { // from class: io.bidmachine.media3.exoplayer.n0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    eVar.runInBackground(runnable);
                }
            };
            this.f60396a.registerRouteCallback(executor, this.f60397b, f60395e);
            b bVar = new b();
            this.f60398c = bVar;
            this.f60396a.registerControllerCallback(executor, bVar);
            this.f60399d.setStateInBackground(Boolean.valueOf(h(this.f60396a)));
        }

        @Override // io.bidmachine.media3.exoplayer.g5
        public void disable() {
            ((io.bidmachine.media3.common.util.e) Assertions.checkStateNotNull(this.f60399d)).runInBackground(new Runnable() { // from class: io.bidmachine.media3.exoplayer.k0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59922a.i();
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.g5
        @SuppressLint({"ThreadSafe"})
        public void enable(final g5.a aVar, final Context context, Looper looper, Looper looper2, io.bidmachine.media3.common.util.f fVar) {
            io.bidmachine.media3.common.util.e eVar = new io.bidmachine.media3.common.util.e(Boolean.TRUE, looper2, looper, fVar, new e.a() { // from class: io.bidmachine.media3.exoplayer.l0
                @Override // io.bidmachine.media3.common.util.e.a
                public final void onStateChanged(Object obj, Object obj2) {
                    r.c.j(aVar, (Boolean) obj, (Boolean) obj2);
                }
            });
            this.f60399d = eVar;
            eVar.runInBackground(new Runnable() { // from class: io.bidmachine.media3.exoplayer.m0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59973a.k(context);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.g5
        public boolean isSelectedOutputSuitableForPlayback() {
            io.bidmachine.media3.common.util.e eVar = this.f60399d;
            if (eVar == null) {
                return true;
            }
            return ((Boolean) eVar.get()).booleanValue();
        }
    }

    public r() {
        int i10 = Util.f58026a;
        if (i10 >= 35) {
            this.f60390a = new c();
        } else if (i10 >= 23) {
            this.f60390a = new b();
        } else {
            this.f60390a = null;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.g5
    public void disable() {
        g5 g5Var = this.f60390a;
        if (g5Var != null) {
            g5Var.disable();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.g5
    public void enable(g5.a aVar, Context context, Looper looper, Looper looper2, io.bidmachine.media3.common.util.f fVar) {
        g5 g5Var = this.f60390a;
        if (g5Var != null) {
            g5Var.enable(aVar, context, looper, looper2, fVar);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.g5
    public boolean isSelectedOutputSuitableForPlayback() {
        g5 g5Var = this.f60390a;
        return g5Var == null || g5Var.isSelectedOutputSuitableForPlayback();
    }
}
