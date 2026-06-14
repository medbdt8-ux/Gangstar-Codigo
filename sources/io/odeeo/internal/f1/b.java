package io.odeeo.internal.f1;

import android.app.Activity;
import androidx.work.WorkRequest;
import io.odeeo.internal.c0.a0;
import io.odeeo.internal.d.i0;
import io.odeeo.internal.d.k0;
import io.odeeo.internal.d.l0;
import io.odeeo.internal.d.o;
import io.odeeo.internal.d.z;
import io.odeeo.internal.f.d;
import io.odeeo.internal.r0.p;
import io.odeeo.sdk.AdUnit;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends io.odeeo.internal.f1.a implements c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f71949g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final o f71950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c1.f f71951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final WeakReference<Activity> f71952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final kotlin.f f71953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f71954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f71955f;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(l lVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.f1.b$b, reason: collision with other inner class name */
    public static final class C0959b extends Lambda implements oc.a {
        public C0959b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        public final String invoke() {
            return b.this.f71951b.getAdInfo().getUrl$odeeoSdk_release();
        }
    }

    public b(@NotNull o player, @NotNull io.odeeo.internal.c1.f viewModel, @NotNull WeakReference<Activity> mActivity) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.f71950a = player;
        this.f71951b = viewModel;
        this.f71952c = mActivity;
        this.f71953d = kotlin.g.lazy(new C0959b());
    }

    public final String a() {
        return (String) this.f71953d.getValue();
    }

    @Override // io.odeeo.internal.f1.c
    public void attachPlayerEventListener() {
        if (this.f71955f) {
            return;
        }
        this.f71950a.addListener((l0.e) this);
        this.f71955f = true;
    }

    public final void b() {
        this.f71951b.get_playerState().postValue(this.f71954e ? new g(f.BufferingStarted, null, 2, null) : new g(f.BufferingFinished, null, 2, null));
    }

    @Override // io.odeeo.internal.f1.c
    public void detachPlayerEventListener() {
        if (this.f71955f) {
            this.f71950a.removeListener((l0.e) this);
            this.f71955f = false;
        }
    }

    @Override // io.odeeo.internal.f1.c
    public long getCurrentPosition() {
        return this.f71950a.getCurrentPosition();
    }

    @Override // io.odeeo.internal.f1.c
    public long getDuration() {
        long duration = this.f71950a.getDuration();
        Long lValueOf = Long.valueOf(duration);
        if (duration <= 0) {
            lValueOf = null;
        }
        return lValueOf == null ? WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS : lValueOf.longValue();
    }

    @Override // io.odeeo.internal.f1.c
    public int getPlayerState() {
        return this.f71950a.getPlaybackState();
    }

    @Override // io.odeeo.internal.f1.c
    public float getVolume() {
        return this.f71950a.getVolume();
    }

    @Override // io.odeeo.internal.f1.c
    public boolean isMuted() {
        return this.f71950a.isDeviceMuted();
    }

    @Override // io.odeeo.internal.f1.c
    public boolean isPlaying() {
        return this.f71950a.isPlaying();
    }

    @Override // io.odeeo.internal.f1.a, io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlaybackStateChanged(int i10) {
        if (i10 == 2) {
            b();
        } else if (i10 == 3) {
            this.f71951b.get_playerState().postValue(new g(f.Ready, null, 2, null));
        } else {
            if (i10 != 4) {
                return;
            }
            this.f71951b.get_playerState().postValue(new g(f.Ended, null, 2, null));
        }
    }

    @Override // io.odeeo.internal.f1.a, io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlayerError(@NotNull i0 error) {
        Intrinsics.checkNotNullParameter(error, "error");
        io.odeeo.internal.w1.b.f76269a.w(error, Intrinsics.stringPlus("Player.onPlayerError() exception:", error.getMessage()));
        this.f71951b.get_playerState().postValue(new g(f.FinishFailure, new e(AdUnit.ERROR_MEDIA_PLAYER_ERROR, error)));
    }

    @Override // io.odeeo.internal.f1.c
    public void pause(boolean z10) {
        if (z10) {
            detachPlayerEventListener();
        }
        this.f71950a.pause();
    }

    @Override // io.odeeo.internal.f1.c
    public void play(boolean z10) {
        this.f71950a.play();
        if (z10) {
            return;
        }
        attachPlayerEventListener();
    }

    @Override // io.odeeo.internal.f1.c
    public void prepare(float f10) {
        try {
            io.odeeo.internal.f.d dVarBuild = new d.b().setUsage(14).setContentType(1).build();
            Intrinsics.checkNotNullExpressionValue(dVarBuild, "Builder()\n              …                 .build()");
            this.f71950a.setAudioAttributes(dVarBuild, false);
            this.f71950a.setPlaybackParameters(new k0(f10));
            attachPlayerEventListener();
            io.odeeo.internal.i.f mp3ExtractorFlags = new io.odeeo.internal.i.f().setMp3ExtractorFlags(8);
            Intrinsics.checkNotNullExpressionValue(mp3ExtractorFlags, "DefaultExtractorsFactory…LAG_DISABLE_ID3_METADATA)");
            Activity activity = this.f71952c.get();
            if (activity == null) {
                io.odeeo.internal.w1.b.f76269a.w("Context is null, cannot prepare player.");
                return;
            }
            a0 a0VarCreateMediaSource = new a0.b(new p.a(activity.getApplicationContext()), mp3ExtractorFlags).createMediaSource(z.fromUri(a()));
            Intrinsics.checkNotNullExpressionValue(a0VarCreateMediaSource, "Factory(dataSource, extr…iaItem.fromUri(mediaUrl))");
            this.f71950a.setMediaSource(a0VarCreateMediaSource);
            this.f71950a.prepare();
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.w(e10, Intrinsics.stringPlus("Player.setDataSource() exception:", e10.getMessage()));
            this.f71951b.get_playerState().postValue(new g(f.FinishFailure, new e(AdUnit.ERROR_MEDIA_PLAYER_ERROR, e10)));
        }
    }

    @Override // io.odeeo.internal.f1.c
    public void refreshPlayerState() {
        onPlaybackStateChanged(this.f71950a.getPlaybackState());
    }

    @Override // io.odeeo.internal.f1.c
    public void release() {
        detachPlayerEventListener();
        this.f71950a.release();
    }

    @Override // io.odeeo.internal.f1.c
    public void setVolume(float f10) {
        this.f71950a.setVolume(f10);
    }

    @Override // io.odeeo.internal.f1.c
    public void stop() {
        this.f71950a.stop();
    }
}
