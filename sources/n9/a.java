package n9;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.View;
import io.bidmachine.rendering.model.Error;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class a extends l9.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Context f80028m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final MediaPlayer f80029n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final n9.b f80030o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f80031p = 1.0f;

    /* JADX INFO: renamed from: n9.a$a, reason: collision with other inner class name */
    protected class C1092a implements n9.c {
        protected C1092a() {
        }

        @Override // n9.c
        public void a() {
            if (a.this.D()) {
                a.this.I(new Error("Surface Destroyed"));
            }
        }
    }

    protected class b implements MediaPlayer.OnCompletionListener {
        protected b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            a.this.m();
        }
    }

    protected class c implements MediaPlayer.OnErrorListener {
        protected c() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            a.this.x(new Error("MediaPlayer - onError (what - " + i10 + ", extra - " + i11 + ")"));
            return true;
        }
    }

    protected class d implements MediaPlayer.OnPreparedListener {
        protected d() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            mediaPlayer.seekTo(1);
            a.this.c0();
        }
    }

    protected class e implements MediaPlayer.OnSeekCompleteListener {
        protected e() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            a aVar = a.this;
            aVar.J(aVar.p());
        }
    }

    public a(Context context) {
        this.f80028m = context.getApplicationContext();
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f80029n = mediaPlayer;
        mediaPlayer.setLooping(false);
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
        mediaPlayer.setOnPreparedListener(new d());
        mediaPlayer.setOnErrorListener(new c());
        mediaPlayer.setOnSeekCompleteListener(new e());
        mediaPlayer.setOnCompletionListener(new b());
        n9.b bVar = new n9.b(context);
        this.f80030o = bVar;
        bVar.setListener(new C1092a());
        bVar.setMediaPlayer(mediaPlayer);
    }

    @Override // l9.a
    protected long C() {
        return this.f80029n.getCurrentPosition();
    }

    @Override // l9.a
    protected void H(Uri uri) throws IOException {
        this.f80029n.reset();
        this.f80029n.setDataSource(this.f80028m, uri);
    }

    @Override // l9.a
    protected long L() {
        return this.f80029n.getDuration();
    }

    @Override // l9.a
    protected void M(float f10) {
        this.f80031p = f10;
        super.M(f10);
        F(f10);
    }

    @Override // l9.a
    protected boolean S() {
        return this.f80029n.isPlaying();
    }

    @Override // l9.a
    protected boolean T() {
        return false;
    }

    @Override // l9.a
    protected void U() {
        this.f80029n.pause();
    }

    @Override // l9.a
    protected void V() {
        this.f80029n.start();
    }

    @Override // l9.a
    protected void W() {
        this.f80029n.prepareAsync();
    }

    @Override // l9.a
    protected void X() {
        this.f80029n.stop();
    }

    @Override // l9.a, l9.b
    public void a() {
        super.a();
        this.f80030o.a();
        this.f80029n.reset();
        this.f80029n.release();
    }

    @Override // l9.a
    protected void b() {
        super.b();
        b0();
    }

    @Override // l9.a
    public float d() {
        return this.f80031p;
    }

    @Override // l9.a
    protected void i0() {
        super.i0();
        a0();
    }

    @Override // l9.a, l9.b
    public View n() {
        return this.f80030o;
    }

    @Override // l9.a
    protected void v(float f10) {
        this.f80029n.setVolume(f10, f10);
    }

    @Override // l9.a
    protected void w(long j10) {
        this.f80029n.seekTo((int) j10);
    }
}
