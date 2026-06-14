package io.odeeo.internal.d;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioManager f70913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f70914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public b f70915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.f.d f70916d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f70918f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioFocusRequest f70920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f70921i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f70919g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f70917e = 0;

    public class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f70922a;

        public a(Handler handler) {
            this.f70922a = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i10) {
            this.f70922a.post(new Runnable() { // from class: za.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83575a.a(i10);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i10) {
            c.this.b(i10);
        }
    }

    public interface b {
        void executePlayerCommand(int i10);

        void setVolumeMultiplier(float f10);
    }

    public c(Context context, Handler handler, b bVar) {
        this.f70913a = (AudioManager) io.odeeo.internal.s0.a.checkNotNull((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f70915c = bVar;
        this.f70914b = new a(handler);
    }

    public final void b() {
        if (this.f70917e == 0) {
            return;
        }
        if (io.odeeo.internal.s0.g0.f74881a >= 26) {
            c();
        } else {
            a();
        }
        c(0);
    }

    @RequiresApi(26)
    public final void c() {
        AudioFocusRequest audioFocusRequest = this.f70920h;
        if (audioFocusRequest != null) {
            this.f70913a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    public final boolean d(int i10) {
        return i10 == 1 || this.f70918f != 1;
    }

    public final int e() {
        return this.f70913a.requestAudioFocus(this.f70914b, io.odeeo.internal.s0.g0.getStreamTypeForAudioUsage(((io.odeeo.internal.f.d) io.odeeo.internal.s0.a.checkNotNull(this.f70916d)).f71669c), this.f70918f);
    }

    @RequiresApi(26)
    public final int f() {
        AudioFocusRequest.Builder builderA;
        AudioFocusRequest audioFocusRequest = this.f70920h;
        if (audioFocusRequest == null || this.f70921i) {
            if (audioFocusRequest == null) {
                androidx.media3.exoplayer.i.a();
                builderA = androidx.media3.exoplayer.g.a(this.f70918f);
            } else {
                androidx.media3.exoplayer.i.a();
                builderA = androidx.media3.exoplayer.h.a(this.f70920h);
            }
            this.f70920h = builderA.setAudioAttributes(((io.odeeo.internal.f.d) io.odeeo.internal.s0.a.checkNotNull(this.f70916d)).getAudioAttributesV21()).setWillPauseWhenDucked(g()).setOnAudioFocusChangeListener(this.f70914b).build();
            this.f70921i = false;
        }
        return this.f70913a.requestAudioFocus(this.f70920h);
    }

    public final boolean g() {
        io.odeeo.internal.f.d dVar = this.f70916d;
        return dVar != null && dVar.f71667a == 1;
    }

    public float getVolumeMultiplier() {
        return this.f70919g;
    }

    public void release() {
        this.f70915c = null;
        b();
    }

    public void setAudioAttributes(@Nullable io.odeeo.internal.f.d dVar) {
        if (io.odeeo.internal.s0.g0.areEqual(this.f70916d, dVar)) {
            return;
        }
        this.f70916d = dVar;
        int iA = a(dVar);
        this.f70918f = iA;
        boolean z10 = true;
        if (iA != 1 && iA != 0) {
            z10 = false;
        }
        io.odeeo.internal.s0.a.checkArgument(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int updateAudioFocus(boolean z10, int i10) {
        if (d(i10)) {
            b();
            return z10 ? 1 : -1;
        }
        if (z10) {
            return d();
        }
        return -1;
    }

    public final void a() {
        this.f70913a.abandonAudioFocus(this.f70914b);
    }

    public final int d() {
        if (this.f70917e == 1) {
            return 1;
        }
        if ((io.odeeo.internal.s0.g0.f74881a >= 26 ? f() : e()) == 1) {
            c(1);
            return 1;
        }
        c(0);
        return -1;
    }

    public static int a(@Nullable io.odeeo.internal.f.d dVar) {
        if (dVar == null) {
            return 0;
        }
        switch (dVar.f71669c) {
            case 0:
                io.odeeo.internal.s0.p.w("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (dVar.f71667a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                io.odeeo.internal.s0.p.w("AudioFocusManager", "Unidentified audio usage: " + dVar.f71669c);
                return 0;
            case 16:
                return io.odeeo.internal.s0.g0.f74881a >= 19 ? 4 : 2;
        }
    }

    public final void c(int i10) {
        if (this.f70917e == i10) {
            return;
        }
        this.f70917e = i10;
        float f10 = i10 == 3 ? 0.2f : 1.0f;
        if (this.f70919g == f10) {
            return;
        }
        this.f70919g = f10;
        b bVar = this.f70915c;
        if (bVar != null) {
            bVar.setVolumeMultiplier(f10);
        }
    }

    public final void b(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !g()) {
                c(3);
                return;
            } else {
                a(0);
                c(2);
                return;
            }
        }
        if (i10 == -1) {
            a(-1);
            b();
        } else {
            if (i10 != 1) {
                io.odeeo.internal.s0.p.w("AudioFocusManager", "Unknown focus change type: " + i10);
                return;
            }
            c(1);
            a(1);
        }
    }

    public final void a(int i10) {
        b bVar = this.f70915c;
        if (bVar != null) {
            bVar.executePlayerCommand(i10);
        }
    }
}
