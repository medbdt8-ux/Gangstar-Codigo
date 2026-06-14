package io.bidmachine.media3.exoplayer.audio;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.audio.AudioManagerCompat;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class AudioCapabilitiesReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f58715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f58716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f58717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f58718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f58719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f58720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AudioCapabilities f58721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.audio.a f58722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AudioAttributes f58723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f58724j;

    @RequiresApi(23)
    private static final class Api23 {
        public static void registerAudioDeviceCallback(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            AudioManagerCompat.getAudioManager(context).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        public static void unregisterAudioDeviceCallback(Context context, AudioDeviceCallback audioDeviceCallback) {
            AudioManagerCompat.getAudioManager(context).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    private final class b extends AudioDeviceCallback {
        private b() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.f(AudioCapabilities.f(audioCapabilitiesReceiver.f58715a, AudioCapabilitiesReceiver.this.f58723i, AudioCapabilitiesReceiver.this.f58722h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (Util.contains(audioDeviceInfoArr, AudioCapabilitiesReceiver.this.f58722h)) {
                AudioCapabilitiesReceiver.this.f58722h = null;
            }
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.f(AudioCapabilities.f(audioCapabilitiesReceiver.f58715a, AudioCapabilitiesReceiver.this.f58723i, AudioCapabilitiesReceiver.this.f58722h));
        }
    }

    private final class c extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f58726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f58727b;

        public c(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f58726a = contentResolver;
            this.f58727b = uri;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.f(AudioCapabilities.f(audioCapabilitiesReceiver.f58715a, AudioCapabilitiesReceiver.this.f58723i, AudioCapabilitiesReceiver.this.f58722h));
        }

        public void register() {
            this.f58726a.registerContentObserver(this.f58727b, false, this);
        }

        public void unregister() {
            this.f58726a.unregisterContentObserver(this);
        }
    }

    private final class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.f(AudioCapabilities.e(context, intent, audioCapabilitiesReceiver.f58723i, AudioCapabilitiesReceiver.this.f58722h));
        }
    }

    public interface e {
        void onAudioCapabilitiesChanged(AudioCapabilities audioCapabilities);
    }

    @Deprecated
    public AudioCapabilitiesReceiver(Context context, e eVar) {
        this(context, eVar, AudioAttributes.f57202g, (AudioDeviceInfo) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(AudioCapabilities audioCapabilities) {
        if (!this.f58724j || audioCapabilities.equals(this.f58721g)) {
            return;
        }
        this.f58721g = audioCapabilities;
        this.f58716b.onAudioCapabilitiesChanged(audioCapabilities);
    }

    public AudioCapabilities register() {
        b bVar;
        if (this.f58724j) {
            return (AudioCapabilities) Assertions.checkNotNull(this.f58721g);
        }
        this.f58724j = true;
        c cVar = this.f58720f;
        if (cVar != null) {
            cVar.register();
        }
        if (Util.f58026a >= 23 && (bVar = this.f58718d) != null) {
            Api23.registerAudioDeviceCallback(this.f58715a, bVar, this.f58717c);
        }
        AudioCapabilities audioCapabilitiesE = AudioCapabilities.e(this.f58715a, this.f58715a.registerReceiver(this.f58719e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f58717c), this.f58723i, this.f58722h);
        this.f58721g = audioCapabilitiesE;
        return audioCapabilitiesE;
    }

    public void setAudioAttributes(AudioAttributes audioAttributes) {
        this.f58723i = audioAttributes;
        f(AudioCapabilities.f(this.f58715a, audioAttributes, this.f58722h));
    }

    @RequiresApi(23)
    public void setRoutedDevice(@Nullable AudioDeviceInfo audioDeviceInfo) {
        io.bidmachine.media3.exoplayer.audio.a aVar = this.f58722h;
        if (Objects.equals(audioDeviceInfo, aVar == null ? null : aVar.f58823a)) {
            return;
        }
        io.bidmachine.media3.exoplayer.audio.a aVar2 = audioDeviceInfo != null ? new io.bidmachine.media3.exoplayer.audio.a(audioDeviceInfo) : null;
        this.f58722h = aVar2;
        f(AudioCapabilities.f(this.f58715a, this.f58723i, aVar2));
    }

    public void unregister() {
        b bVar;
        if (this.f58724j) {
            this.f58721g = null;
            if (Util.f58026a >= 23 && (bVar = this.f58718d) != null) {
                Api23.unregisterAudioDeviceCallback(this.f58715a, bVar);
            }
            this.f58715a.unregisterReceiver(this.f58719e);
            c cVar = this.f58720f;
            if (cVar != null) {
                cVar.unregister();
            }
            this.f58724j = false;
        }
    }

    public AudioCapabilitiesReceiver(Context context, e eVar, AudioAttributes audioAttributes, @Nullable AudioDeviceInfo audioDeviceInfo) {
        this(context, eVar, audioAttributes, (Util.f58026a < 23 || audioDeviceInfo == null) ? null : new io.bidmachine.media3.exoplayer.audio.a(audioDeviceInfo));
    }

    /* JADX WARN: Multi-variable type inference failed */
    AudioCapabilitiesReceiver(Context context, e eVar, AudioAttributes audioAttributes, io.bidmachine.media3.exoplayer.audio.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f58715a = applicationContext;
        this.f58716b = (e) Assertions.checkNotNull(eVar);
        this.f58723i = audioAttributes;
        this.f58722h = aVar;
        Handler handlerCreateHandlerForCurrentOrMainLooper = Util.createHandlerForCurrentOrMainLooper();
        this.f58717c = handlerCreateHandlerForCurrentOrMainLooper;
        Object[] objArr = 0;
        this.f58718d = Util.f58026a >= 23 ? new b() : null;
        this.f58719e = new d();
        Uri uriH = AudioCapabilities.h();
        this.f58720f = uriH != null ? new c(handlerCreateHandlerForCurrentOrMainLooper, applicationContext.getContentResolver(), uriH) : null;
    }
}
