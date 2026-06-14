package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.view.ViewGroup;
import com.gameloft.android.ANMP.GloftGGHM.FrameworkApplication;

/* JADX INFO: loaded from: classes5.dex */
public class AudioListenerPlugin implements u1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f19405a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AudioManager f19406b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o f19407c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f19408d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioAttributes f19409e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AudioFocusRequest f19410f = null;

    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        this.f19405a = activity;
        this.f19406b = (AudioManager) FrameworkApplication.getContext().getSystemService("audio");
        this.f19407c = new o();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            this.f19409e = new AudioAttributes.Builder().setUsage(14).setContentType(2).build();
            this.f19410f = androidx.media3.exoplayer.g.a(1).setAudioAttributes(this.f19409e).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this.f19407c).build();
        }
        if (i10 >= 29) {
            this.f19406b.setAllowedCapturePolicy(3);
        }
    }

    @Override // u1.a
    public void onPostNativePause() {
        if (this.f19408d) {
            this.f19408d = false;
            if (Build.VERSION.SDK_INT >= 26) {
                this.f19406b.abandonAudioFocusRequest(this.f19410f);
            } else {
                this.f19406b.abandonAudioFocus(this.f19407c);
            }
        }
    }

    @Override // u1.a
    public void onPostNativeResume() {
    }

    @Override // u1.a
    public void onPreNativePause() {
    }

    @Override // u1.a
    public void onPreNativeResume() {
        if (this.f19406b.isMusicActive()) {
            JNIBridge.NativeUserMusicIsPlaying(true);
            return;
        }
        this.f19408d = true;
        JNIBridge.NativeUserMusicIsPlaying(false);
        if (Build.VERSION.SDK_INT >= 26) {
            this.f19406b.requestAudioFocus(this.f19410f);
        } else {
            this.f19406b.requestAudioFocus(this.f19407c, 3, 1);
        }
    }
}
