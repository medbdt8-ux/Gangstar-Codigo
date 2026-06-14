package io.bidmachine.media3.exoplayer;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.common.base.Suppliers;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.audio.AudioManagerCompat;
import io.bidmachine.media3.common.audio.a;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.base.k f59388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f59389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f59390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioAttributes f59391d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f59393f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private io.bidmachine.media3.common.audio.a f59395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f59396i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f59394g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f59392e = 0;

    public interface a {
        void executePlayerCommand(int i10);

        void setVolumeMultiplier(float f10);
    }

    public g(final Context context, Looper looper, a aVar) {
        this.f59388a = Suppliers.memoize(new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.f
            @Override // com.google.common.base.k
            public final Object get() {
                return AudioManagerCompat.getAudioManager(context);
            }
        });
        this.f59390c = aVar;
        this.f59389b = new Handler(looper);
    }

    private void c() {
        int i10 = this.f59392e;
        if (i10 == 1 || i10 == 0 || this.f59395h == null) {
            return;
        }
        AudioManagerCompat.abandonAudioFocusRequest((AudioManager) this.f59388a.get(), this.f59395h);
    }

    private static int d(AudioAttributes audioAttributes) {
        if (audioAttributes == null) {
            return 0;
        }
        switch (audioAttributes.f57210c) {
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
                if (audioAttributes.f57208a == 1) {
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
                Log.w("AudioFocusManager", "Unidentified audio usage: " + audioAttributes.f57210c);
                return 0;
            case 16:
                return 4;
        }
    }

    private void e(int i10) {
        a aVar = this.f59390c;
        if (aVar != null) {
            aVar.executePlayerCommand(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !l()) {
                j(4);
                return;
            } else {
                e(0);
                j(3);
                return;
            }
        }
        if (i10 == -1) {
            e(-1);
            c();
            j(1);
        } else if (i10 == 1) {
            j(2);
            e(1);
        } else {
            Log.w("AudioFocusManager", "Unknown focus change type: " + i10);
        }
    }

    private int h() {
        if (this.f59392e == 2) {
            return 1;
        }
        if (i() == 1) {
            j(2);
            return 1;
        }
        j(1);
        return -1;
    }

    private int i() {
        io.bidmachine.media3.common.audio.a aVar = this.f59395h;
        if (aVar == null || this.f59396i) {
            this.f59395h = (aVar == null ? new a.b(this.f59393f) : aVar.buildUpon()).setAudioAttributes((AudioAttributes) Assertions.checkNotNull(this.f59391d)).setWillPauseWhenDucked(l()).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: io.bidmachine.media3.exoplayer.e
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i10) {
                    this.f59339a.f(i10);
                }
            }, this.f59389b).build();
            this.f59396i = false;
        }
        return AudioManagerCompat.requestAudioFocus((AudioManager) this.f59388a.get(), this.f59395h);
    }

    private void j(int i10) {
        if (this.f59392e == i10) {
            return;
        }
        this.f59392e = i10;
        float f10 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f59394g == f10) {
            return;
        }
        this.f59394g = f10;
        a aVar = this.f59390c;
        if (aVar != null) {
            aVar.setVolumeMultiplier(f10);
        }
    }

    private boolean k(int i10) {
        return i10 != 1 && this.f59393f == 1;
    }

    private boolean l() {
        AudioAttributes audioAttributes = this.f59391d;
        return audioAttributes != null && audioAttributes.f57208a == 1;
    }

    public float getVolumeMultiplier() {
        return this.f59394g;
    }

    public void release() {
        this.f59390c = null;
        c();
        j(0);
    }

    public void setAudioAttributes(@Nullable AudioAttributes audioAttributes) {
        if (Objects.equals(this.f59391d, audioAttributes)) {
            return;
        }
        this.f59391d = audioAttributes;
        int iD = d(audioAttributes);
        this.f59393f = iD;
        boolean z10 = true;
        if (iD != 1 && iD != 0) {
            z10 = false;
        }
        Assertions.checkArgument(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int updateAudioFocus(boolean z10, int i10) {
        if (!k(i10)) {
            c();
            j(0);
            return 1;
        }
        if (z10) {
            return h();
        }
        int i11 = this.f59392e;
        if (i11 != 1) {
            return i11 != 3 ? 1 : 0;
        }
        return -1;
    }
}
