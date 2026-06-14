package io.bidmachine.nativead.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.utils.Assets;

/* JADX INFO: loaded from: classes9.dex */
public class VideoPlayerActivity extends Activity implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f63473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private VideoView f63474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f63475c;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoPlayerActivity.this.c();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                VideoPlayerActivity.this.getWindow().clearFlags(128);
            } catch (Exception e10) {
                Logger.w(e10);
            }
        }
    }

    interface c {
        void videoPlayerActivityClosed(int i10, boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.f63475c != null) {
            this.f63475c.videoPlayerActivityClosed(this.f63474b.isPlaying() ? this.f63474b.getCurrentPosition() : 0, false);
        }
        d();
    }

    private void d() {
        runOnUiThread(new b());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String e() {
        return String.format("VideoPlayerActivity started, position: %s", Integer.valueOf(this.f63473a));
    }

    public static Intent getIntent(@NonNull Context context, @NonNull String str, int i10) {
        Intent intent = new Intent(context, (Class<?>) VideoPlayerActivity.class);
        intent.putExtra("io.bidmachine.fileUri", str);
        intent.putExtra("io.bidmachine.seekTo", i10);
        return intent;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        c();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        c cVar = this.f63475c;
        if (cVar != null) {
            cVar.videoPlayerActivityClosed(0, true);
        }
        d();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(128);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("io.bidmachine.fileUri");
        this.f63473a = intent.getIntExtra("io.bidmachine.seekTo", 0);
        Logger.d(new ga.b() { // from class: io.bidmachine.nativead.view.q
            @Override // ga.b
            public final Object get() {
                return this.f63496a.e();
            }
        });
        if (stringExtra == null) {
            return;
        }
        this.f63475c = MediaView.E;
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f63474b = new VideoView(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.f63474b.setLayoutParams(layoutParams);
        this.f63474b.setOnCompletionListener(this);
        this.f63474b.setOnPreparedListener(this);
        this.f63474b.setVideoPath(stringExtra);
        relativeLayout.addView(this.f63474b);
        float screenDensity = Utils.getScreenDensity(this);
        int iRound = Math.round(24.0f * screenDensity);
        int iRound2 = Math.round(screenDensity * 8.0f);
        h7.a aVar = new h7.a(this);
        aVar.setColors(Assets.f56723a, Assets.f56725c);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iRound, iRound);
        layoutParams2.addRule(11, -1);
        layoutParams2.addRule(10, -1);
        layoutParams2.setMargins(iRound2, iRound2, iRound2, iRound2);
        aVar.setImage(Assets.getBitmapFromBase64("iVBORw0KGgoAAAANSUhEUgAAAJAAAACQCAYAAADnRuK4AAACY0lEQVR4Ae3aAWRbURTH4YNiKIqggKEYCiiKYQQABQAMARRBAVAADEEBUAAEAADBAMMwBADFADAURXYQoZdoOLie+338PQK4fnmJ5wUAAAAAAAAAAAAAAAAAAAAAAHACrnJ3uWVunpvFuM5zX3Pf99fz4KiL3HNu1+w195A7i3Gc5R5zb81ZvO0/b86CWe6ljafZZpBv4GXu9wdn8UtE761zuxP2sxrRBOLZnngWjznSbXs4g0Z0Sjztz9lFEPe5XT2iIeJp9y2IVW5Xj2iMeJotguYOVIlogHiazYO4ye3qEQ0VT/MfiPUAEZXjafYjDpjl/k41og7x/Ml9inf4MsWIOsSzzV0G40QkHhGJR0Ti6U9E4hGRePoTkXhEJJ7+RCQeEYmnPxGJR0TiqROReOpEJJ46EYmnTkTiqROReMpEJJ4CEYmnQETiKRGReEpEJJ4kIvH0JyLxiEg8/YlIPCIST38iEo+IxEP9ZbA+L6UhHhGJR0T9iUdE4hFRf+IRkXhE1It4RNQQz7bysFFE4rksPLEWkXj2RFQgHhGViUdEZeIRUZl4RFQmHhGViUdEZeIRkXjqRCQeEXUnHhGJR0T9iUdE4hFRf+IRkXhEJJ5uRCQeEYlHROM47x/PpCLa5M7igKf+8Uwuoodc4rp/PJOM6DU3i2DRP57JRjSPYNU/nslGtIxgOXA81YjuIpgPHk8loqtcYjNqPIWInuOAz7l/o8VTiOgldxENER2/Ez0N9vR1llsfOYt1bhZHMc8tc6vcIncd47rJ3edW++ttAAAAAAAAAAAAAAAAAAAAAAAAfOA/5Zwc/aYfb7AAAAAASUVORK5CYII="));
        aVar.setLayoutParams(layoutParams2);
        aVar.setOnClickListener(new a());
        relativeLayout.addView(aVar);
        setContentView(relativeLayout);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        d();
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        VideoView videoView = this.f63474b;
        if (videoView == null || !videoView.canSeekForward()) {
            return;
        }
        this.f63474b.seekTo(this.f63473a);
        this.f63474b.start();
    }
}
