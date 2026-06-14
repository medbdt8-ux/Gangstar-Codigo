package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioManager f21748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f21749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f21750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioAttributes f21751d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21753f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioFocusRequest f21755h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f21756i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f21754g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21752e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f21757a;

        public a(Handler handler) {
            this.f21757a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i10) {
            d.this.g(i10);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i10) {
            this.f21757a.post(new Runnable() { // from class: com.google.android.exoplayer2.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21683a.b(i10);
                }
            });
        }
    }

    public interface b {
        void executePlayerCommand(int i10);

        void setVolumeMultiplier(float f10);
    }

    public d(Context context, Handler handler, b bVar) {
        this.f21748a = (AudioManager) Assertions.checkNotNull((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f21750c = bVar;
        this.f21749b = new a(handler);
    }

    private void a() {
        this.f21748a.abandonAudioFocus(this.f21749b);
    }

    private void b() {
        if (this.f21752e == 0) {
            return;
        }
        if (Util.f25287a >= 26) {
            c();
        } else {
            a();
        }
        k(0);
    }

    private void c() {
        AudioFocusRequest audioFocusRequest = this.f21755h;
        if (audioFocusRequest != null) {
            this.f21748a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private static int e(AudioAttributes audioAttributes) {
        if (audioAttributes == null) {
            return 0;
        }
        switch (audioAttributes.f21429c) {
            case 0:
                Log.w("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                if (audioAttributes.f21427a == 1) {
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
                Log.w("AudioFocusManager", "Unidentified audio usage: " + audioAttributes.f21429c);
                return 0;
            case 16:
                return Util.f25287a >= 19 ? 4 : 2;
        }
    }

    private void f(int i10) {
        b bVar = this.f21750c;
        if (bVar != null) {
            bVar.executePlayerCommand(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !m()) {
                k(3);
                return;
            } else {
                f(0);
                k(2);
                return;
            }
        }
        if (i10 == -1) {
            f(-1);
            b();
        } else if (i10 == 1) {
            k(1);
            f(1);
        } else {
            Log.w("AudioFocusManager", "Unknown focus change type: " + i10);
        }
    }

    private int h() {
        if (this.f21752e == 1) {
            return 1;
        }
        if ((Util.f25287a >= 26 ? j() : i()) == 1) {
            k(1);
            return 1;
        }
        k(0);
        return -1;
    }

    private int i() {
        return this.f21748a.requestAudioFocus(this.f21749b, Util.getStreamTypeForAudioUsage(((AudioAttributes) Assertions.checkNotNull(this.f21751d)).f21429c), this.f21753f);
    }

    private int j() {
        AudioFocusRequest.Builder builderA;
        AudioFocusRequest audioFocusRequest = this.f21755h;
        if (audioFocusRequest == null || this.f21756i) {
            if (audioFocusRequest == null) {
                androidx.media3.exoplayer.i.a();
                builderA = androidx.media3.exoplayer.g.a(this.f21753f);
            } else {
                androidx.media3.exoplayer.i.a();
                builderA = androidx.media3.exoplayer.h.a(this.f21755h);
            }
            this.f21755h = builderA.setAudioAttributes(((AudioAttributes) Assertions.checkNotNull(this.f21751d)).getAudioAttributesV21().f21433a).setWillPauseWhenDucked(m()).setOnAudioFocusChangeListener(this.f21749b).build();
            this.f21756i = false;
        }
        return this.f21748a.requestAudioFocus(this.f21755h);
    }

    private void k(int i10) {
        if (this.f21752e == i10) {
            return;
        }
        this.f21752e = i10;
        float f10 = i10 == 3 ? 0.2f : 1.0f;
        if (this.f21754g == f10) {
            return;
        }
        this.f21754g = f10;
        b bVar = this.f21750c;
        if (bVar != null) {
            bVar.setVolumeMultiplier(f10);
        }
    }

    private boolean l(int i10) {
        return i10 == 1 || this.f21753f != 1;
    }

    private boolean m() {
        AudioAttributes audioAttributes = this.f21751d;
        return audioAttributes != null && audioAttributes.f21427a == 1;
    }

    public float getVolumeMultiplier() {
        return this.f21754g;
    }

    public void release() {
        this.f21750c = null;
        b();
    }

    public void setAudioAttributes(@Nullable AudioAttributes audioAttributes) {
        if (Util.areEqual(this.f21751d, audioAttributes)) {
            return;
        }
        this.f21751d = audioAttributes;
        int iE = e(audioAttributes);
        this.f21753f = iE;
        boolean z10 = true;
        if (iE != 1 && iE != 0) {
            z10 = false;
        }
        Assertions.checkArgument(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int updateAudioFocus(boolean z10, int i10) {
        if (l(i10)) {
            b();
            return z10 ? 1 : -1;
        }
        if (z10) {
            return h();
        }
        return -1;
    }
}
