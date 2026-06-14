package io.bidmachine.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;
import io.bidmachine.media3.common.audio.AudioManagerCompat;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.e;
import io.bidmachine.media3.exoplayer.e5;

/* JADX INFO: loaded from: classes9.dex */
final class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f59349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f59350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.e f59351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioManager f59352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f59353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f59354f;

    public interface b {
        void onStreamTypeChanged(int i10);

        void onStreamVolumeChanged(int i10, boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f59355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f59357c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f59358d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f59359e;

        public c(int i10, int i11, boolean z10, int i12, int i13) {
            this.f59355a = i10;
            this.f59356b = i11;
            this.f59357c = z10;
            this.f59358d = i12;
            this.f59359e = i13;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d extends BroadcastReceiver {
        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            if (e5.this.f59353e == null) {
                return;
            }
            e5.this.f59351c.setStateInBackground(e5.this.r(((c) e5.this.f59351c.get()).f59355a));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            e5.this.f59351c.runInBackground(new Runnable() { // from class: io.bidmachine.media3.exoplayer.f5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59387a.b();
                }
            });
        }
    }

    public e5(Context context, b bVar, final int i10, Looper looper, Looper looper2, io.bidmachine.media3.common.util.f fVar) {
        this.f59349a = context.getApplicationContext();
        this.f59350b = bVar;
        io.bidmachine.media3.common.util.e eVar = new io.bidmachine.media3.common.util.e(new c(i10, 0, false, 0, 0), looper, looper2, fVar, new e.a() { // from class: io.bidmachine.media3.exoplayer.r4
            @Override // io.bidmachine.media3.common.util.e.a
            public final void onStateChanged(Object obj, Object obj2) {
                this.f60407a.F((e5.c) obj, (e5.c) obj2);
            }
        });
        this.f59351c = eVar;
        eVar.runInBackground(new Runnable() { // from class: io.bidmachine.media3.exoplayer.s4
            @Override // java.lang.Runnable
            public final void run() {
                this.f60413a.w(i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c A(boolean z10, c cVar) {
        return new c(cVar.f59355a, cVar.f59357c == z10 ? cVar.f59356b : z10 ? 0 : this.f59354f, z10, cVar.f59358d, cVar.f59359e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c B(int i10, c cVar) {
        return new c(i10, cVar.f59356b, cVar.f59357c, cVar.f59358d, cVar.f59359e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c C(int i10, c cVar) {
        return cVar.f59355a == i10 ? cVar : r(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c D(int i10, c cVar) {
        int i11 = cVar.f59355a;
        int i12 = cVar.f59358d;
        return new c(i11, (i10 < i12 || i10 > cVar.f59359e) ? cVar.f59356b : i10, i10 == 0, i12, cVar.f59359e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c E(int i10, int i11, c cVar) {
        if (i10 == cVar.f59356b || i10 < cVar.f59358d || i10 > cVar.f59359e) {
            return cVar;
        }
        ((AudioManager) Assertions.checkNotNull(this.f59352d)).setStreamVolume(cVar.f59355a, i10, i11);
        return r(cVar.f59355a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(c cVar, c cVar2) {
        boolean z10 = cVar.f59357c;
        if (!z10 && cVar2.f59357c) {
            this.f59354f = cVar.f59356b;
        }
        int i10 = cVar.f59356b;
        int i11 = cVar2.f59356b;
        if (i10 != i11 || z10 != cVar2.f59357c) {
            this.f59350b.onStreamVolumeChanged(i11, cVar2.f59357c);
        }
        int i12 = cVar.f59355a;
        int i13 = cVar2.f59355a;
        if (i12 == i13 && cVar.f59358d == cVar2.f59358d && cVar.f59359e == cVar2.f59359e) {
            return;
        }
        this.f59350b.onStreamTypeChanged(i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c r(int i10) {
        Assertions.checkNotNull(this.f59352d);
        return new c(i10, AudioManagerCompat.getStreamVolume(this.f59352d, i10), AudioManagerCompat.isStreamMute(this.f59352d, i10), AudioManagerCompat.getStreamMinVolume(this.f59352d, i10), AudioManagerCompat.getStreamMaxVolume(this.f59352d, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c s(c cVar) {
        int i10 = cVar.f59355a;
        int i11 = cVar.f59356b;
        int i12 = cVar.f59358d;
        return new c(i10, i11 > i12 ? i11 - 1 : i12, i11 <= 1, i12, cVar.f59359e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c t(int i10, c cVar) {
        if (cVar.f59356b <= cVar.f59358d) {
            return cVar;
        }
        ((AudioManager) Assertions.checkNotNull(this.f59352d)).adjustStreamVolume(cVar.f59355a, -1, i10);
        return r(cVar.f59355a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c u(c cVar) {
        int i10 = cVar.f59355a;
        int i11 = cVar.f59356b;
        int i12 = cVar.f59359e;
        return new c(i10, i11 < i12 ? i11 + 1 : i12, false, cVar.f59358d, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c v(int i10, c cVar) {
        if (cVar.f59356b >= cVar.f59359e) {
            return cVar;
        }
        ((AudioManager) Assertions.checkNotNull(this.f59352d)).adjustStreamVolume(cVar.f59355a, 1, i10);
        return r(cVar.f59355a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(int i10) {
        this.f59352d = (AudioManager) Assertions.checkStateNotNull((AudioManager) this.f59349a.getSystemService("audio"));
        d dVar = new d();
        try {
            this.f59349a.registerReceiver(dVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f59353e = dVar;
        } catch (RuntimeException e10) {
            Log.w("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
        this.f59351c.setStateInBackground(r(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c x(c cVar) {
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c y(c cVar) {
        d dVar = this.f59353e;
        if (dVar != null) {
            try {
                this.f59349a.unregisterReceiver(dVar);
            } catch (RuntimeException e10) {
                Log.w("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            this.f59353e = null;
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c z(boolean z10, int i10, c cVar) {
        if (cVar.f59357c == z10) {
            return cVar;
        }
        Assertions.checkNotNull(this.f59352d);
        if (Util.f58026a >= 23) {
            this.f59352d.adjustStreamVolume(cVar.f59355a, z10 ? -100 : 100, i10);
        } else {
            this.f59352d.setStreamMute(cVar.f59355a, z10);
        }
        return r(cVar.f59355a);
    }

    @SuppressLint({"WrongConstant"})
    public void decreaseVolume(final int i10) {
        this.f59351c.updateStateAsync(new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.q4
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return e5.s((e5.c) obj);
            }
        }, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.v4
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return this.f61098a.t(i10, (e5.c) obj);
            }
        });
    }

    public int getMaxVolume() {
        return ((c) this.f59351c.get()).f59359e;
    }

    public int getMinVolume() {
        return ((c) this.f59351c.get()).f59358d;
    }

    public int getVolume() {
        return ((c) this.f59351c.get()).f59356b;
    }

    @SuppressLint({"WrongConstant"})
    public void increaseVolume(final int i10) {
        this.f59351c.updateStateAsync(new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.t4
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return e5.u((e5.c) obj);
            }
        }, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.u4
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return this.f60997a.v(i10, (e5.c) obj);
            }
        });
    }

    public boolean isMuted() {
        return ((c) this.f59351c.get()).f59357c;
    }

    public void release() {
        this.f59351c.updateStateAsync(new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.y4
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return e5.x((e5.c) obj);
            }
        }, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.z4
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return this.f61461a.y((e5.c) obj);
            }
        });
    }

    @SuppressLint({"WrongConstant"})
    public void setMuted(final boolean z10, final int i10) {
        this.f59351c.updateStateAsync(new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.a5
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return this.f58601a.A(z10, (e5.c) obj);
            }
        }, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.b5
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return this.f58959a.z(z10, i10, (e5.c) obj);
            }
        });
    }

    public void setStreamType(final int i10) {
        this.f59351c.updateStateAsync(new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.c5
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return e5.B(i10, (e5.c) obj);
            }
        }, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.d5
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return this.f58989a.C(i10, (e5.c) obj);
            }
        });
    }

    @SuppressLint({"WrongConstant"})
    public void setVolume(final int i10, final int i11) {
        this.f59351c.updateStateAsync(new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.w4
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return e5.D(i10, (e5.c) obj);
            }
        }, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.x4
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return this.f61447a.E(i10, i11, (e5.c) obj);
            }
        });
    }
}
