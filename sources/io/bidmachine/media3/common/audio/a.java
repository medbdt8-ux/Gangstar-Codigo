package io.bidmachine.media3.common.audio;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager.OnAudioFocusChangeListener f57848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f57849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AudioAttributes f57850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f57851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f57852f;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f57853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AudioManager.OnAudioFocusChangeListener f57854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f57855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private AudioAttributes f57856d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f57857e;

        private static boolean a(int i10) {
            return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4;
        }

        public a build() {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f57854b;
            if (onAudioFocusChangeListener != null) {
                return new a(this.f57853a, onAudioFocusChangeListener, (Handler) Assertions.checkNotNull(this.f57855c), this.f57856d, this.f57857e);
            }
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
        }

        public b setAudioAttributes(AudioAttributes audioAttributes) {
            Assertions.checkNotNull(audioAttributes);
            this.f57856d = audioAttributes;
            return this;
        }

        public b setFocusGain(int i10) {
            Assertions.checkArgument(a(i10));
            this.f57853a = i10;
            return this;
        }

        public b setOnAudioFocusChangeListener(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
            return setOnAudioFocusChangeListener(onAudioFocusChangeListener, new Handler(Looper.getMainLooper()));
        }

        public b setWillPauseWhenDucked(boolean z10) {
            this.f57857e = z10;
            return this;
        }

        public b(int i10) {
            this.f57856d = AudioAttributes.f57202g;
            this.f57853a = i10;
        }

        public b setOnAudioFocusChangeListener(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            Assertions.checkNotNull(onAudioFocusChangeListener);
            Assertions.checkNotNull(handler);
            this.f57854b = onAudioFocusChangeListener;
            this.f57855c = handler;
            return this;
        }

        private b(a aVar) {
            this.f57853a = aVar.getFocusGain();
            this.f57854b = aVar.getOnAudioFocusChangeListener();
            this.f57855c = aVar.getFocusChangeHandler();
            this.f57856d = aVar.getAudioAttributes();
            this.f57857e = aVar.willPauseWhenDucked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f57858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioManager.OnAudioFocusChangeListener f57859b;

        c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            this.f57859b = onAudioFocusChangeListener;
            this.f57858a = Util.createHandler(handler.getLooper(), null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i10) {
            this.f57859b.onAudioFocusChange(i10);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i10) {
            Util.postOrRun(this.f57858a, new Runnable() { // from class: io.bidmachine.media3.common.audio.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57860a.b(i10);
                }
            });
        }
    }

    a(int i10, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, AudioAttributes audioAttributes, boolean z10) {
        this.f57847a = i10;
        this.f57849c = handler;
        this.f57850d = audioAttributes;
        this.f57851e = z10;
        int i11 = Util.f58026a;
        if (i11 < 26) {
            this.f57848b = new c(onAudioFocusChangeListener, handler);
        } else {
            this.f57848b = onAudioFocusChangeListener;
        }
        if (i11 >= 26) {
            this.f57852f = androidx.media3.exoplayer.g.a(i10).setAudioAttributes(audioAttributes.getAudioAttributesV21().f57214a).setWillPauseWhenDucked(z10).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
        } else {
            this.f57852f = null;
        }
    }

    AudioFocusRequest a() {
        return androidx.media.b.a(Assertions.checkNotNull(this.f57852f));
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f57847a == aVar.f57847a && this.f57851e == aVar.f57851e && Objects.equals(this.f57848b, aVar.f57848b) && Objects.equals(this.f57849c, aVar.f57849c) && Objects.equals(this.f57850d, aVar.f57850d);
    }

    public AudioAttributes getAudioAttributes() {
        return this.f57850d;
    }

    public Handler getFocusChangeHandler() {
        return this.f57849c;
    }

    public int getFocusGain() {
        return this.f57847a;
    }

    public AudioManager.OnAudioFocusChangeListener getOnAudioFocusChangeListener() {
        return this.f57848b;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f57847a), this.f57848b, this.f57849c, this.f57850d, Boolean.valueOf(this.f57851e));
    }

    public boolean willPauseWhenDucked() {
        return this.f57851e;
    }
}
