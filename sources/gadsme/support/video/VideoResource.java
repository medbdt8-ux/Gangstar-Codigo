package gadsme.support.video;

import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import gadsme.support.resource.RenderBitmapResource;
import gadsme.support.resource.Resource;
import gadsme.support.video.VideoPlayer;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class VideoResource extends Resource implements RenderBitmapResource {
    private static double COMPLETE_THRESHOLD = 0.05d;
    private static double PROGRESS_INTERVAL = 0.25d;
    private Activity mActivity;
    private AtomicBoolean mAutoplay;
    private volatile Bitmap mBitmap;
    private AtomicBoolean mBitmapBusy;
    private AtomicBoolean mBitmapReady;
    private int mCurrentLoadRequestId;
    private boolean mCurrentlyInBackground;
    private boolean mDestroyed;
    private boolean mDidAssignSurface;
    private AtomicBoolean mDidFetchLastBitmapPixels;
    private AtomicBoolean mDidRequestBitmapRender;
    private Handler mHandler;
    private int mHeight;
    private int mId;
    private boolean mIsLooping;
    private double mLastPosition;
    private boolean mLastProgressComplete;
    private double mLastProgressDuration;
    private boolean mLastProgressPlaying;
    private double mLastProgressPosition;
    private float mLeftVolume;
    private Application.ActivityLifecycleCallbacks mLifecycleCallbacks;
    private Listener mListener;
    private int mNextLoadRequestId;
    private Listener mOriginalListener;
    private ViewGroup mParent;
    private float mRightVolume;
    private boolean mShouldPlayWhenResumingFromBackground;
    private SurfaceTexture mSurfaceTexture;
    private int mTargetBitmapFormat;
    private TextureView mTextureView;
    private boolean mVideoHasCompleted;
    private boolean mVideoLoading;
    private VideoPlayer mVideoPlayer;
    private Surface mVideoPlayerSurface;
    private boolean mVideoPrepared;
    private boolean mVideoResourceHidden;
    private String mVideoSource;
    private int mWidth;
    private static HashMap<Integer, Float> sPendingVolume = new HashMap<>();
    private static HashMap<Integer, Float> sPendingPan = new HashMap<>();

    /* JADX INFO: renamed from: gadsme.support.video.VideoResource$1, reason: invalid class name */
    public class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        public AnonymousClass1() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(final Activity activity) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                VideoResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.video.VideoResource.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1.this.onActivityPaused(activity);
                    }
                });
                return;
            }
            if (activity == VideoResource.this.mActivity) {
                boolean z10 = true;
                VideoResource.this.mCurrentlyInBackground = true;
                boolean z11 = VideoResource.this.mVideoPlayer != null && VideoResource.this.mVideoPlayer.isPlaying();
                VideoResource videoResource = VideoResource.this;
                if (!videoResource.mShouldPlayWhenResumingFromBackground && !z11) {
                    z10 = false;
                }
                videoResource.mShouldPlayWhenResumingFromBackground = z10;
                if (z11) {
                    VideoResource.this.pause();
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(final Activity activity) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                VideoResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.video.VideoResource.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1.this.onActivityResumed(activity);
                    }
                });
            } else if (activity == VideoResource.this.mActivity && VideoResource.this.mShouldPlayWhenResumingFromBackground) {
                VideoResource.this.mCurrentlyInBackground = false;
                VideoResource.this.mShouldPlayWhenResumingFromBackground = false;
                VideoResource.this.play();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    public interface Listener {
        void onBitmapReady(Bitmap.Config config, int i10, int i11);

        void onError(String str, int i10);

        void onProgress(boolean z10, boolean z11, double d10, double d11);

        void onReset();
    }

    public VideoResource(int i10, Activity activity, int i11, int i12) {
        this(i10, activity, i11, i12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkProgress() {
        if (this.mVideoPrepared) {
            if ((this.mVideoPlayer.isPlaying() || !this.mVideoHasCompleted) && this.mListener != null) {
                double currentPosition = ((double) this.mVideoPlayer.getCurrentPosition()) / 1000.0d;
                double duration = ((double) this.mVideoPlayer.getDuration()) / 1000.0d;
                boolean z10 = this.mVideoHasCompleted;
                if (!z10) {
                    if (currentPosition >= duration - COMPLETE_THRESHOLD) {
                        this.mVideoHasCompleted = true;
                    } else if (this.mIsLooping) {
                        double d10 = this.mLastPosition;
                        if (d10 >= duration - 1.0d && currentPosition < d10) {
                            this.mVideoHasCompleted = true;
                        }
                    }
                }
                this.mListener.onProgress(this.mVideoPlayer.isPlaying(), this.mVideoHasCompleted, currentPosition, duration);
                this.mLastPosition = currentPosition;
                if (!this.mVideoHasCompleted || z10 || this.mIsLooping) {
                    return;
                }
                this.mHandler.postDelayed(new Runnable() { // from class: gadsme.support.video.VideoResource.5
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoResource.this.reset();
                    }
                }, 100L);
            }
        }
    }

    private void initProgressTracker() {
        this.mHandler.postDelayed(new Runnable() { // from class: gadsme.support.video.VideoResource.4
            @Override // java.lang.Runnable
            public void run() {
                if (VideoResource.this.mDestroyed) {
                    return;
                }
                VideoResource.this.checkProgress();
                VideoResource.this.mHandler.postDelayed(this, Math.round(VideoResource.PROGRESS_INTERVAL * 1000.0d));
            }
        }, Math.round(PROGRESS_INTERVAL * 1000.0d));
    }

    private void initTextureView(Activity activity) {
        TextureView textureView = new TextureView(activity);
        this.mTextureView = textureView;
        textureView.setOpaque(true);
        this.mTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: gadsme.support.video.VideoResource.3
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
                VideoResource.this.mSurfaceTexture = surfaceTexture;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                if (!VideoResource.this.mDestroyed) {
                    VideoResource.this.destroy();
                }
                if (VideoResource.this.mVideoPlayerSurface != null) {
                    VideoResource.this.mVideoPlayerSurface.release();
                    VideoResource.this.mVideoPlayerSurface = null;
                }
                if (VideoResource.this.mVideoPlayer != null) {
                    VideoResource.this.mVideoPlayer.release();
                    VideoResource.this.mVideoPlayer = null;
                }
                VideoResource.this.destroyBitmap();
                VideoResource.this.mTextureView = null;
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                if ((!VideoResource.this.mBitmapReady.get() || VideoResource.this.mDidFetchLastBitmapPixels.get()) && VideoResource.this.mDidRequestBitmapRender.getAndSet(false) && VideoResource.this.mBitmap != null) {
                    if (VideoResource.this.mBitmapBusy.getAndSet(true)) {
                        VideoResource.this.mDidRequestBitmapRender.set(true);
                        return;
                    }
                    VideoResource.this.mTextureView.getBitmap(VideoResource.this.mBitmap);
                    VideoResource.this.mDidFetchLastBitmapPixels.set(false);
                    if (!VideoResource.this.mBitmapReady.getAndSet(true) && VideoResource.this.mListener != null) {
                        VideoResource.this.mListener.onBitmapReady(VideoResource.this.mBitmap.getConfig(), VideoResource.this.mBitmap.getWidth(), VideoResource.this.mBitmap.getHeight());
                    }
                    VideoResource.this.mBitmapBusy.set(false);
                }
            }
        });
        Rect rect = new Rect(0, 0, this.mWidth, this.mHeight);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height());
        layoutParams.setMargins(rect.left, rect.top, 0, 0);
        this.mTextureView.setLayoutParams(layoutParams);
        this.mTextureView.measure(View.MeasureSpec.makeMeasureSpec(this.mWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mHeight, 1073741824));
        if (this.mVideoResourceHidden) {
            Matrix matrix = new Matrix();
            matrix.setScale(1.0E-6f, 1.0f);
            matrix.setTranslate(-1.0E9f, -1.0E9f);
            this.mTextureView.setTransform(matrix);
        }
        this.mParent.addView(this.mTextureView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadVideoInternal(final String str, final boolean z10, final boolean z11, final Listener listener, final int i10) {
        if (this.mSurfaceTexture == null) {
            this.mHandler.postDelayed(new Runnable() { // from class: gadsme.support.video.VideoResource.8
                @Override // java.lang.Runnable
                public void run() {
                    int i11 = VideoResource.this.mCurrentLoadRequestId;
                    int i12 = i10;
                    if (i11 == i12) {
                        VideoResource.this.loadVideoInternal(str, z10, z11, listener, i12);
                    }
                }
            }, 32L);
            return;
        }
        Listener listener2 = this.mListener;
        if (listener2 != null) {
            listener2.onReset();
        }
        this.mOriginalListener = listener;
        this.mListener = wrapListener(listener);
        this.mAutoplay.set(z11);
        if (this.mVideoSource != null) {
            reset();
        }
        this.mVideoSource = str;
        this.mVideoLoading = true;
        this.mIsLooping = z10;
        try {
            this.mVideoPlayer.setDataSource(str);
            this.mVideoPlayer.setVolume(this.mLeftVolume, this.mRightVolume);
            if (!this.mDidAssignSurface) {
                if (this.mVideoPlayerSurface == null) {
                    this.mVideoPlayerSurface = new Surface(this.mSurfaceTexture);
                }
                this.mVideoPlayer.setSurface(this.mVideoPlayerSurface);
                this.mDidAssignSurface = true;
            }
            this.mVideoPlayer.setLooping(z10);
            this.mVideoPlayer.prepareAsync(new VideoPlayer.PrepareListener() { // from class: gadsme.support.video.VideoResource.9
                @Override // gadsme.support.video.VideoPlayer.PrepareListener
                public void onError(String str2, int i11) {
                    if (VideoResource.this.mOriginalListener == listener && VideoResource.this.mCurrentLoadRequestId == i10) {
                        listener.onError(str2, i11);
                    }
                }

                @Override // gadsme.support.video.VideoPlayer.PrepareListener
                public void onPrepared() {
                    if (VideoResource.this.mCurrentLoadRequestId != i10) {
                        return;
                    }
                    VideoResource.this.mVideoLoading = false;
                    VideoResource.this.mVideoPrepared = true;
                    if (VideoResource.this.mAutoplay.get()) {
                        VideoResource.this.play();
                        return;
                    }
                    Listener listener3 = VideoResource.this.mOriginalListener;
                    Listener listener4 = listener;
                    if (listener3 == listener4) {
                        listener4.onProgress(false, false, ((double) VideoResource.this.mVideoPlayer.getCurrentPosition()) / 1000.0d, ((double) VideoResource.this.mVideoPlayer.getDuration()) / 1000.0d);
                    }
                }
            });
            this.mVideoPlayer.setOnErrorListener(new VideoPlayer.ErrorListener() { // from class: gadsme.support.video.VideoResource.10
                @Override // gadsme.support.video.VideoPlayer.ErrorListener
                public void onError(String str2, int i11) {
                    if (VideoResource.this.mOriginalListener == listener && VideoResource.this.mCurrentLoadRequestId == i10) {
                        listener.onError(str2, i11);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
            listener.onError("Error when initializing video player with source: " + str + " / " + th, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reset() {
        if (this.mVideoSource != null) {
            this.mVideoSource = null;
            this.mVideoLoading = false;
            this.mVideoPrepared = false;
            this.mVideoHasCompleted = false;
            this.mDidAssignSurface = false;
            this.mLastPosition = -1.0d;
            VideoPlayer videoPlayer = this.mVideoPlayer;
            if (videoPlayer != null) {
                if (videoPlayer.isPlaying()) {
                    this.mVideoPlayer.stop();
                }
                this.mVideoPlayer.reset();
                Surface surface = this.mVideoPlayerSurface;
                if (surface != null) {
                    this.mVideoPlayer.setSurface(surface);
                }
            }
            this.mLastProgressPlaying = false;
            this.mLastProgressComplete = false;
            this.mLastProgressPosition = 0.0d;
            this.mLastProgressDuration = 0.0d;
        }
    }

    public static void setPendingAudioVolumeAndPan(int i10, float f10, float f11) {
        sPendingVolume.put(Integer.valueOf(i10), Float.valueOf(f10));
        sPendingPan.put(Integer.valueOf(i10), Float.valueOf(f11));
    }

    public void destroy() {
        if (this.mDestroyed) {
            return;
        }
        this.mDestroyed = true;
        Activity activity = this.mActivity;
        if (activity != null && this.mLifecycleCallbacks != null) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this.mLifecycleCallbacks);
            this.mLifecycleCallbacks = null;
        }
        Resource.removeInstance(this.mResourceId);
        this.mVideoSource = null;
        this.mVideoLoading = false;
        this.mVideoPrepared = false;
        this.mVideoHasCompleted = false;
        this.mDidAssignSurface = false;
        this.mListener = null;
        this.mOriginalListener = null;
        VideoPlayer videoPlayer = this.mVideoPlayer;
        if (videoPlayer != null) {
            if (videoPlayer.isPlaying()) {
                this.mVideoPlayer.stop();
            }
            this.mHandler.postDelayed(new Runnable() { // from class: gadsme.support.video.VideoResource.7
                @Override // java.lang.Runnable
                public void run() {
                    if (VideoResource.this.mVideoPlayerSurface != null) {
                        VideoResource.this.mVideoPlayerSurface.release();
                        VideoResource.this.mVideoPlayerSurface = null;
                    }
                    if (VideoResource.this.mVideoPlayer != null) {
                        VideoResource.this.mVideoPlayer.release();
                        VideoResource.this.mVideoPlayer = null;
                    }
                    VideoResource.this.mTextureView = null;
                }
            }, 1000L);
        }
        TextureView textureView = this.mTextureView;
        if (textureView == null || textureView.getParent() == null || !(this.mTextureView.getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) this.mTextureView.getParent()).removeView(this.mTextureView);
    }

    public void destroyBitmap() {
        if (this.mBitmap == null) {
            return;
        }
        if (this.mBitmapBusy.get()) {
            this.mHandler.postDelayed(new Runnable() { // from class: gadsme.support.video.VideoResource.2
                @Override // java.lang.Runnable
                public void run() {
                    VideoResource.this.destroyBitmap();
                }
            }, 100L);
            return;
        }
        this.mBitmapReady.set(false);
        this.mDidRequestBitmapRender.set(false);
        this.mDidFetchLastBitmapPixels.set(false);
        this.mBitmap.recycle();
        this.mBitmap = null;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getId() {
        return this.mId;
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public int getTargetBitmapFormat() {
        return this.mTargetBitmapFormat;
    }

    public TextureView getTextureView() {
        return this.mTextureView;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public Bitmap initBitmap(Bitmap.Config config, int i10) {
        this.mTargetBitmapFormat = i10;
        if (this.mBitmap != null) {
            return this.mBitmap;
        }
        this.mBitmap = Bitmap.createBitmap(this.mWidth, this.mHeight, config);
        return this.mBitmap;
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }

    public void loadVideo(String str, boolean z10, boolean z11, Listener listener) {
        int i10 = this.mNextLoadRequestId;
        this.mNextLoadRequestId = i10 + 1;
        this.mCurrentLoadRequestId = i10;
        loadVideoInternal(str, z10, z11, listener, i10);
    }

    public void pause() {
        if (this.mVideoLoading) {
            this.mAutoplay.set(false);
        }
        VideoPlayer videoPlayer = this.mVideoPlayer;
        if (videoPlayer == null || !videoPlayer.isPlaying()) {
            return;
        }
        this.mVideoPlayer.pause();
    }

    public void play() {
        VideoPlayer videoPlayer = this.mVideoPlayer;
        if (videoPlayer == null || !this.mVideoPrepared || videoPlayer.isPlaying()) {
            if (this.mVideoLoading) {
                this.mAutoplay.set(true);
                return;
            }
            return;
        }
        if (this.mCurrentlyInBackground) {
            this.mShouldPlayWhenResumingFromBackground = true;
            return;
        }
        try {
            this.mVideoPlayer.play();
            Listener listener = this.mListener;
            if (listener != null) {
                listener.onProgress(true, false, ((double) this.mVideoPlayer.getCurrentPosition()) / 1000.0d, ((double) this.mVideoPlayer.getDuration()) / 1000.0d);
                final Listener listener2 = this.mListener;
                this.mVideoPlayer.setOnCompletionListener(new VideoPlayer.CompletionListener() { // from class: gadsme.support.video.VideoResource.6
                    @Override // gadsme.support.video.VideoPlayer.CompletionListener
                    public void onCompletion() {
                        if (VideoResource.this.mOriginalListener != listener2) {
                            return;
                        }
                        boolean z10 = VideoResource.this.mVideoHasCompleted;
                        VideoResource.this.mVideoHasCompleted = true;
                        if (VideoResource.this.mIsLooping) {
                            listener2.onProgress(true, VideoResource.this.mVideoHasCompleted, ((double) VideoResource.this.mVideoPlayer.getDuration()) / 1000.0d, ((double) VideoResource.this.mVideoPlayer.getDuration()) / 1000.0d);
                            return;
                        }
                        listener2.onProgress(true, VideoResource.this.mVideoHasCompleted, ((double) VideoResource.this.mVideoPlayer.getCurrentPosition()) / 1000.0d, ((double) VideoResource.this.mVideoPlayer.getDuration()) / 1000.0d);
                        if (z10) {
                            return;
                        }
                        VideoResource.this.reset();
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
            Listener listener3 = this.mListener;
            if (listener3 != null) {
                listener3.onError("Error when starting video playback with source: " + this.mVideoSource + " / " + th, 2);
            }
        }
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public void requestBitmapRender() {
        if (this.mBitmap != null) {
            this.mDidRequestBitmapRender.set(true);
        }
    }

    public void setAudioVolumeAndPan(float f10, float f11) {
        float f12;
        if (f11 < 0.0f) {
            f12 = (f11 + 1.0f) * f10;
        } else if (f11 > 0.0f) {
            float f13 = (1.0f - f11) * f10;
            f12 = f10;
            f10 = f13;
        } else {
            f12 = f10;
        }
        this.mLeftVolume = f10;
        this.mRightVolume = f12;
        VideoPlayer videoPlayer = this.mVideoPlayer;
        if (videoPlayer != null) {
            videoPlayer.setVolume(f10, f12);
        }
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public Bitmap tryLockBitmap() {
        if (this.mDidFetchLastBitmapPixels.get() || this.mBitmapBusy.getAndSet(true)) {
            return null;
        }
        return this.mBitmap;
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public void unlockBitmap(boolean z10) {
        if (z10) {
            this.mDidFetchLastBitmapPixels.set(true);
            this.mDidRequestBitmapRender.set(true);
        }
        this.mBitmapBusy.set(false);
    }

    public Listener wrapListener(final Listener listener) {
        return new Listener() { // from class: gadsme.support.video.VideoResource.11
            @Override // gadsme.support.video.VideoResource.Listener
            public void onBitmapReady(final Bitmap.Config config, final int i10, final int i11) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    listener.onBitmapReady(config, i10, i11);
                } else {
                    VideoResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.video.VideoResource.11.2
                        @Override // java.lang.Runnable
                        public void run() {
                            listener.onBitmapReady(config, i10, i11);
                        }
                    });
                }
            }

            @Override // gadsme.support.video.VideoResource.Listener
            public void onError(final String str, final int i10) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    listener.onError(str, i10);
                } else {
                    VideoResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.video.VideoResource.11.3
                        @Override // java.lang.Runnable
                        public void run() {
                            listener.onError(str, i10);
                        }
                    });
                }
            }

            @Override // gadsme.support.video.VideoResource.Listener
            public void onProgress(final boolean z10, final boolean z11, final double d10, final double d11) {
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    VideoResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.video.VideoResource.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            listener.onProgress(z10, z11, d10, d11);
                        }
                    });
                    return;
                }
                if (VideoResource.this.mLastProgressPlaying == z10 && VideoResource.this.mLastProgressComplete == z11 && VideoResource.this.mLastProgressPosition == d10 && VideoResource.this.mLastProgressDuration == d11) {
                    return;
                }
                VideoResource.this.mLastProgressPlaying = z10;
                VideoResource.this.mLastProgressComplete = z11;
                VideoResource.this.mLastProgressPosition = d10;
                VideoResource.this.mLastProgressDuration = d11;
                listener.onProgress(z10, z11, d10, d11);
            }

            @Override // gadsme.support.video.VideoResource.Listener
            public void onReset() {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    listener.onReset();
                } else {
                    VideoResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.video.VideoResource.11.4
                        @Override // java.lang.Runnable
                        public void run() {
                            listener.onReset();
                        }
                    });
                }
            }
        };
    }

    @RequiresApi(api = 14)
    public VideoResource(int i10, Activity activity, int i11, int i12, ViewGroup viewGroup) {
        super(i10);
        this.mNextLoadRequestId = 1;
        this.mShouldPlayWhenResumingFromBackground = false;
        this.mCurrentlyInBackground = false;
        this.mVideoResourceHidden = viewGroup == null;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mParent = viewGroup == null ? (ViewGroup) activity.getWindow().getDecorView().getRootView() : viewGroup;
        this.mVideoPlayer = VideoPlayerFactory.create(activity);
        this.mVideoPlayerSurface = null;
        this.mSurfaceTexture = null;
        this.mDidAssignSurface = false;
        this.mVideoSource = null;
        this.mAutoplay = new AtomicBoolean(false);
        this.mVideoLoading = false;
        this.mVideoPrepared = false;
        this.mVideoHasCompleted = false;
        this.mCurrentLoadRequestId = -1;
        this.mLastPosition = -1.0d;
        this.mOriginalListener = null;
        this.mListener = null;
        this.mWidth = i11;
        this.mHeight = i12;
        this.mActivity = activity;
        this.mBitmap = null;
        this.mDidRequestBitmapRender = new AtomicBoolean(false);
        this.mDidFetchLastBitmapPixels = new AtomicBoolean(false);
        this.mBitmapReady = new AtomicBoolean(false);
        this.mBitmapBusy = new AtomicBoolean(false);
        this.mTargetBitmapFormat = 0;
        this.mIsLooping = false;
        this.mLastProgressPlaying = false;
        this.mLastProgressComplete = false;
        this.mLastProgressPosition = 0.0d;
        this.mLastProgressDuration = 0.0d;
        setAudioVolumeAndPan(sPendingVolume.get(Integer.valueOf(i10)) == null ? 0.0f : sPendingVolume.get(Integer.valueOf(i10)).floatValue(), sPendingPan.get(Integer.valueOf(i10)) != null ? sPendingPan.get(Integer.valueOf(i10)).floatValue() : 0.0f);
        sPendingVolume.remove(Integer.valueOf(i10));
        sPendingPan.remove(Integer.valueOf(i10));
        initTextureView(activity);
        initProgressTracker();
        this.mLifecycleCallbacks = new AnonymousClass1();
        activity.getApplication().registerActivityLifecycleCallbacks(this.mLifecycleCallbacks);
    }
}
