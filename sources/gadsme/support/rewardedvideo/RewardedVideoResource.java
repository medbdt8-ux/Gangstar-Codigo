package gadsme.support.rewardedvideo;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import gadsme.support.resource.Resource;
import gadsme.support.rewardedvideo.RewardedVideoCompanion;
import gadsme.support.video.VideoPlayer;
import gadsme.support.video.VideoPlayerFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class RewardedVideoResource extends Resource {
    private static final double COMPLETE_THRESHOLD = 0.05d;
    private static final double PROGRESS_INTERVAL = 0.25d;
    private static HashMap<Integer, Double> sPendingVolume = new HashMap<>();
    private Activity mActivity;
    private double mAudioVolume;
    private boolean mAutoplay;
    private ImageButton mCloseButton;
    private double mCloseButtonDelay;
    private int mCloseButtonPosition;
    private boolean mCloseButtonVisible;
    private Bitmap mCloseIconBitmap;
    private RewardedVideoCompanion mCompanion;
    private String mCompanionContent;
    private int mCompanionHeight;
    private boolean mCompanionIsHtml;
    private String mCompanionUrl;
    private int mCompanionWidth;
    private FrameLayout mContainerLayout;
    private TextView mCountdownLabel;
    private boolean mCurrentlyInBackground;
    private boolean mDestroyed;
    private Dialog mDialog;
    private boolean mDidAssignSurface;
    private Handler mHandler;
    private boolean mIsPresented;
    private int mLastContainerHeight;
    private int mLastContainerWidth;
    private Bitmap mLastFrameBitmap;
    private ImageView mLastFrameImageView;
    private double mLastPosition;
    private boolean mLastProgressComplete;
    private double mLastProgressDuration;
    private boolean mLastProgressPlaying;
    private double mLastProgressPosition;
    private Application.ActivityLifecycleCallbacks mLifecycleCallbacks;
    private Listener mListener;
    private int mLoadingAnimationFrame;
    private FrameLayout mMainLayoutHolder;
    private boolean mPlayRequested;
    private boolean mShouldPlayWhenResumingFromBackground;
    private SurfaceTexture mSurfaceTexture;
    private TextureView mTextureView;
    private FrameLayout mVideoContainer;
    private boolean mVideoHasCompleted;
    private VideoPlayer mVideoPlayer;
    private Surface mVideoPlayerSurface;
    private boolean mVideoPlaying;
    private boolean mVideoReadyToPlay;
    private String mVideoSource;
    private double mVideoTime;

    /* JADX INFO: renamed from: gadsme.support.rewardedvideo.RewardedVideoResource$2, reason: invalid class name */
    public class AnonymousClass2 implements VideoPlayer.PrepareListener {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$1(String str, int i10) {
            if (RewardedVideoResource.this.mListener != null) {
                RewardedVideoResource.this.mListener.onError(str, i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPrepared$0() {
            RewardedVideoResource.this.mVideoReadyToPlay = true;
            if (RewardedVideoResource.this.mListener != null) {
                RewardedVideoResource.this.mListener.onReady();
            }
            if (RewardedVideoResource.this.mPlayRequested) {
                RewardedVideoResource.this.play();
            } else {
                RewardedVideoResource rewardedVideoResource = RewardedVideoResource.this;
                rewardedVideoResource.emitProgress(false, false, 0.0d, ((double) rewardedVideoResource.mVideoPlayer.getDuration()) / 1000.0d);
            }
        }

        @Override // gadsme.support.video.VideoPlayer.PrepareListener
        public void onError(final String str, final int i10) {
            RewardedVideoResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.rewardedvideo.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54882a.lambda$onError$1(str, i10);
                }
            });
        }

        @Override // gadsme.support.video.VideoPlayer.PrepareListener
        public void onPrepared() {
            RewardedVideoResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.rewardedvideo.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54881a.lambda$onPrepared$0();
                }
            });
        }
    }

    public interface Listener {
        void onClose(boolean z10);

        void onCompanionClick(String str);

        void onError(String str, int i10);

        void onProgress(boolean z10, boolean z11, double d10, double d11);

        void onReady();

        void onWarning(String str);
    }

    public RewardedVideoResource(int i10, Activity activity) {
        super(i10);
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mActivity = activity;
        this.mVideoPlayer = VideoPlayerFactory.create(activity);
        this.mVideoPlayerSurface = null;
        this.mSurfaceTexture = null;
        this.mDidAssignSurface = false;
        this.mVideoSource = null;
        this.mAutoplay = false;
        this.mPlayRequested = false;
        this.mVideoReadyToPlay = false;
        this.mVideoPlaying = false;
        this.mVideoHasCompleted = false;
        this.mVideoTime = 0.0d;
        this.mLastPosition = -1.0d;
        this.mListener = null;
        this.mDestroyed = false;
        this.mIsPresented = false;
        Double d10 = sPendingVolume.get(Integer.valueOf(i10));
        this.mAudioVolume = d10 != null ? d10.doubleValue() : 1.0d;
        sPendingVolume.remove(Integer.valueOf(i10));
        this.mDialog = null;
        this.mContainerLayout = null;
        this.mMainLayoutHolder = null;
        this.mVideoContainer = null;
        this.mLastFrameImageView = null;
        this.mLastFrameBitmap = null;
        this.mCloseButton = null;
        this.mCountdownLabel = null;
        this.mCloseIconBitmap = null;
        this.mCloseButtonPosition = 2;
        this.mCloseButtonDelay = 0.0d;
        this.mCloseButtonVisible = false;
        this.mLastContainerWidth = 0;
        this.mLastContainerHeight = 0;
        this.mCompanion = null;
        this.mCompanionUrl = null;
        this.mCompanionContent = null;
        this.mCompanionWidth = 0;
        this.mCompanionHeight = 0;
        this.mCompanionIsHtml = false;
        this.mShouldPlayWhenResumingFromBackground = false;
        this.mCurrentlyInBackground = false;
        this.mLastProgressPlaying = false;
        this.mLastProgressComplete = false;
        this.mLastProgressPosition = 0.0d;
        this.mLastProgressDuration = 0.0d;
        this.mLoadingAnimationFrame = 0;
        setupLifecycleCallbacks();
        scheduleProgressTracker();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void captureLastFrame() {
        ImageView imageView;
        Bitmap bitmap;
        TextureView textureView = this.mTextureView;
        if (textureView != null && textureView.isAvailable() && (bitmap = this.mTextureView.getBitmap()) != null) {
            Bitmap bitmap2 = this.mLastFrameBitmap;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.mLastFrameBitmap = bitmap;
        }
        Bitmap bitmap3 = this.mLastFrameBitmap;
        if (bitmap3 == null || (imageView = this.mLastFrameImageView) == null) {
            return;
        }
        imageView.setImageBitmap(bitmap3);
        this.mLastFrameImageView.setVisibility(0);
        TextureView textureView2 = this.mTextureView;
        if (textureView2 != null) {
            textureView2.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkProgress() {
        updatePlaybackState();
        if (this.mVideoReadyToPlay && ((this.mVideoPlaying || !this.mVideoHasCompleted) && this.mListener != null)) {
            double currentPosition = ((double) this.mVideoPlayer.getCurrentPosition()) / 1000.0d;
            double duration = ((double) this.mVideoPlayer.getDuration()) / 1000.0d;
            this.mVideoTime = currentPosition;
            if (!this.mVideoHasCompleted && currentPosition >= duration - COMPLETE_THRESHOLD) {
                this.mVideoHasCompleted = true;
            }
            emitProgress(this.mVideoPlayer.isPlaying(), this.mVideoHasCompleted, currentPosition, duration);
        }
        TextView textView = this.mCountdownLabel;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        if (this.mVideoHasCompleted && !this.mCloseButtonVisible) {
            this.mCountdownLabel.setText(new String[]{"", "•", "••", "•••"}[this.mLoadingAnimationFrame % 4]);
            this.mLoadingAnimationFrame++;
            return;
        }
        double duration2 = ((double) this.mVideoPlayer.getDuration()) / 1000.0d;
        if (duration2 > 0.0d) {
            int iCeil = (int) Math.ceil(duration2 - this.mVideoTime);
            if (iCeil < 0) {
                iCeil = 0;
            }
            this.mCountdownLabel.setText(String.valueOf(iCeil));
        }
    }

    private void createCompanion() {
        String str;
        String str2 = this.mCompanionUrl;
        if (((str2 == null || str2.isEmpty()) && ((str = this.mCompanionContent) == null || str.isEmpty())) || this.mCompanionWidth <= 0 || this.mCompanionHeight <= 0) {
            return;
        }
        RewardedVideoCompanion rewardedVideoCompanion = new RewardedVideoCompanion(this.mActivity, this.mCompanionUrl, this.mCompanionContent, this.mCompanionWidth, this.mCompanionHeight, this.mCompanionIsHtml);
        this.mCompanion = rewardedVideoCompanion;
        rewardedVideoCompanion.setListener(new RewardedVideoCompanion.Listener() { // from class: gadsme.support.rewardedvideo.k
            @Override // gadsme.support.rewardedvideo.RewardedVideoCompanion.Listener
            public final void onCompanionClick(String str3) {
                this.f54876a.lambda$createCompanion$8(str3);
            }
        });
        this.mCompanion.loadCompanion();
    }

    private FrameLayout createVideoContainer() {
        FrameLayout frameLayout = new FrameLayout(this.mActivity);
        detachViewFromParent(this.mTextureView);
        detachViewFromParent(this.mLastFrameImageView);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(this.mTextureView, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        frameLayout.addView(this.mLastFrameImageView, layoutParams2);
        return frameLayout;
    }

    private void detachViewFromParent(View view) {
        if (view == null || view.getParent() == null) {
            return;
        }
        ((ViewGroup) view.getParent()).removeView(view);
    }

    private int dpToPx(int i10) {
        return Math.round(i10 * this.mActivity.getResources().getDisplayMetrics().density);
    }

    private void emitCurrentProgress() {
        emitProgress(this.mVideoPlaying, this.mVideoHasCompleted, ((double) this.mVideoPlayer.getCurrentPosition()) / 1000.0d, ((double) this.mVideoPlayer.getDuration()) / 1000.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void emitProgress(boolean z10, boolean z11, double d10, double d11) {
        if (this.mLastProgressPlaying == z10 && this.mLastProgressComplete == z11 && this.mLastProgressPosition == d10 && this.mLastProgressDuration == d11) {
            return;
        }
        this.mLastProgressPlaying = z10;
        this.mLastProgressComplete = z11;
        this.mLastProgressPosition = d10;
        this.mLastProgressDuration = d11;
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onProgress(z10, z11, d10, d11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLastFrameOverlay() {
        ImageView imageView = this.mLastFrameImageView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextureView textureView = this.mTextureView;
        if (textureView != null) {
            textureView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$close$10(boolean z10) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.dismiss();
            this.mDialog = null;
        }
        RewardedVideoCompanion rewardedVideoCompanion = this.mCompanion;
        if (rewardedVideoCompanion != null) {
            rewardedVideoCompanion.destroy();
            this.mCompanion = null;
        }
        this.mCloseButton = null;
        this.mCountdownLabel = null;
        this.mContainerLayout = null;
        this.mMainLayoutHolder = null;
        this.mVideoContainer = null;
        this.mTextureView = null;
        this.mLastFrameImageView = null;
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onClose(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createCompanion$8(String str) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onCompanionClick(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadVideo$0() {
        captureLastFrame();
        this.mVideoHasCompleted = true;
        this.mVideoPlaying = false;
        double duration = ((double) this.mVideoPlayer.getDuration()) / 1000.0d;
        emitProgress(false, true, duration, duration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadVideo$1() {
        this.mHandler.post(new Runnable() { // from class: gadsme.support.rewardedvideo.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f54873a.lambda$loadVideo$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadVideo$2(String str, int i10) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onError(str, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadVideo$3(final String str, final int i10) {
        this.mHandler.post(new Runnable() { // from class: gadsme.support.rewardedvideo.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f54870a.lambda$loadVideo$2(str, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupCloseButton$9(View view) {
        close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$4(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i12 - i10;
        int i19 = i13 - i11;
        if (i18 == this.mLastContainerWidth && i19 == this.mLastContainerHeight) {
            return;
        }
        this.mLastContainerWidth = i18;
        this.mLastContainerHeight = i19;
        if (i18 <= 0 || i19 <= 0) {
            return;
        }
        onLayoutNeedsUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5() {
        this.mLastContainerWidth = this.mContainerLayout.getWidth();
        this.mLastContainerHeight = this.mContainerLayout.getHeight();
        setupLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$6() {
        Dialog dialog = new Dialog(this.mActivity, R.style.Theme.Black.NoTitleBar.Fullscreen);
        this.mDialog = dialog;
        dialog.requestWindowFeature(1);
        this.mDialog.setCancelable(false);
        this.mDialog.setCanceledOnTouchOutside(false);
        FrameLayout frameLayout = new FrameLayout(this.mActivity);
        this.mContainerLayout = frameLayout;
        frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout frameLayout2 = new FrameLayout(this.mActivity);
        this.mMainLayoutHolder = frameLayout2;
        this.mContainerLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        this.mContainerLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: gadsme.support.rewardedvideo.n
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                this.f54879a.lambda$show$4(view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
        TextureView textureView = new TextureView(this.mActivity);
        this.mTextureView = textureView;
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: gadsme.support.rewardedvideo.RewardedVideoResource.4
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
                RewardedVideoResource.this.mSurfaceTexture = surfaceTexture;
                if (RewardedVideoResource.this.mVideoPlayerSurface != null) {
                    RewardedVideoResource.this.mVideoPlayerSurface.release();
                }
                RewardedVideoResource.this.mVideoPlayerSurface = new Surface(surfaceTexture);
                RewardedVideoResource.this.mVideoPlayer.setSurface(RewardedVideoResource.this.mVideoPlayerSurface);
                RewardedVideoResource.this.mDidAssignSurface = true;
                RewardedVideoResource.this.hideLastFrameOverlay();
                RewardedVideoResource.this.updatePlaybackState();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
                RewardedVideoResource.this.lambda$setupLayout$7();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        });
        ImageView imageView = new ImageView(this.mActivity);
        this.mLastFrameImageView = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.mLastFrameImageView.setVisibility(8);
        createCompanion();
        setupCloseButton();
        this.mDialog.setContentView(this.mContainerLayout);
        Window window = this.mDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.Animation.InputMethod);
            window.setLayout(-1, -1);
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes);
            }
        }
        this.mDialog.show();
        this.mContainerLayout.post(new Runnable() { // from class: gadsme.support.rewardedvideo.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f54880a.lambda$show$5();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCloseButton$11() {
        TextView textView = this.mCountdownLabel;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageButton imageButton = this.mCloseButton;
        if (imageButton == null || this.mCloseButtonVisible) {
            return;
        }
        this.mCloseButtonVisible = true;
        imageButton.setVisibility(0);
    }

    private void onLayoutNeedsUpdate() {
        captureLastFrame();
        detachViewFromParent(this.mTextureView);
        detachViewFromParent(this.mLastFrameImageView);
        RewardedVideoCompanion rewardedVideoCompanion = this.mCompanion;
        if (rewardedVideoCompanion != null) {
            detachViewFromParent(rewardedVideoCompanion);
        }
        setupLayout();
    }

    private void scheduleProgressTracker() {
        this.mHandler.postDelayed(new Runnable() { // from class: gadsme.support.rewardedvideo.RewardedVideoResource.3
            @Override // java.lang.Runnable
            public void run() {
                if (RewardedVideoResource.this.mDestroyed) {
                    return;
                }
                RewardedVideoResource.this.checkProgress();
                RewardedVideoResource.this.mHandler.postDelayed(this, Math.round(250.0d));
            }
        }, Math.round(250.0d));
    }

    private void setCloseButtonPosition(FrameLayout.LayoutParams layoutParams, int i10, int i11, int i12) {
        int i13 = this.mCloseButtonPosition;
        if (i13 == 1) {
            layoutParams.gravity = 8388659;
            layoutParams.setMargins(i10, i11 + i10, 0, 0);
            return;
        }
        if (i13 == 2) {
            layoutParams.gravity = 8388661;
            layoutParams.setMargins(0, i11 + i10, i10, 0);
        } else if (i13 == 3) {
            layoutParams.gravity = 8388693;
            layoutParams.setMargins(0, 0, i10, i12 + i10);
        } else if (i13 != 4) {
            layoutParams.gravity = 8388661;
            layoutParams.setMargins(0, i11 + i10, i10, 0);
        } else {
            layoutParams.gravity = 8388691;
            layoutParams.setMargins(i10, 0, 0, i12 + i10);
        }
    }

    public static void setPendingAudioVolume(int i10, double d10) {
        sPendingVolume.put(Integer.valueOf(i10), Double.valueOf(d10));
    }

    private void setupCloseButton() {
        int i10;
        int i11;
        WindowInsets rootWindowInsets;
        int iDpToPx = dpToPx(44);
        int iDpToPx2 = dpToPx(20);
        if (Build.VERSION.SDK_INT < 30 || (rootWindowInsets = this.mActivity.getWindow().getDecorView().getRootWindowInsets()) == null) {
            i10 = 0;
            i11 = 0;
        } else {
            i11 = rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).top;
            i10 = rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).bottom;
        }
        TextView textView = new TextView(this.mActivity);
        this.mCountdownLabel = textView;
        textView.setTextColor(-1);
        this.mCountdownLabel.setTextSize(16.0f);
        this.mCountdownLabel.setGravity(17);
        this.mCountdownLabel.setBackgroundColor(Color.argb(128, 0, 0, 0));
        this.mCountdownLabel.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDpToPx, iDpToPx);
        setCloseButtonPosition(layoutParams, iDpToPx2, i11, i10);
        this.mContainerLayout.addView(this.mCountdownLabel, layoutParams);
        if (this.mCloseIconBitmap != null) {
            ImageButton imageButton = new ImageButton(this.mActivity);
            this.mCloseButton = imageButton;
            imageButton.setImageBitmap(this.mCloseIconBitmap);
            this.mCloseButton.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.mCloseButton.setBackgroundColor(0);
            this.mCloseButton.setPadding(dpToPx(8), dpToPx(8), dpToPx(8), dpToPx(8));
            this.mCloseButton.setVisibility(8);
            this.mCloseButton.setOnClickListener(new View.OnClickListener() { // from class: gadsme.support.rewardedvideo.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f54867a.lambda$setupCloseButton$9(view);
                }
            });
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iDpToPx, iDpToPx);
            setCloseButtonPosition(layoutParams2, iDpToPx2, i11, i10);
            this.mContainerLayout.addView(this.mCloseButton, layoutParams2);
        }
    }

    private void setupHorizontalLayout() {
        LinearLayout linearLayout = new LinearLayout(this.mActivity);
        linearLayout.setOrientation(0);
        this.mVideoContainer = createVideoContainer();
        linearLayout.addView(this.mVideoContainer, new LinearLayout.LayoutParams(0, -1, 1.0f));
        RewardedVideoCompanion rewardedVideoCompanion = this.mCompanion;
        if (rewardedVideoCompanion != null) {
            detachViewFromParent(rewardedVideoCompanion);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 16;
            linearLayout.addView(this.mCompanion, layoutParams);
        }
        this.mMainLayoutHolder.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setupLayout() {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gadsme.support.rewardedvideo.RewardedVideoResource.setupLayout():void");
    }

    private void setupLifecycleCallbacks() {
        this.mLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: gadsme.support.rewardedvideo.RewardedVideoResource.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (activity == RewardedVideoResource.this.mActivity) {
                    RewardedVideoResource.this.mCurrentlyInBackground = true;
                    RewardedVideoResource.this.captureLastFrame();
                    RewardedVideoResource.this.updatePlaybackState();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (activity == RewardedVideoResource.this.mActivity) {
                    RewardedVideoResource.this.mCurrentlyInBackground = false;
                    if (RewardedVideoResource.this.mVideoPlayerSurface != null && RewardedVideoResource.this.mVideoPlayer != null && RewardedVideoResource.this.mDidAssignSurface) {
                        RewardedVideoResource.this.mVideoPlayer.setSurface(RewardedVideoResource.this.mVideoPlayerSurface);
                    }
                    if (!RewardedVideoResource.this.mVideoHasCompleted) {
                        RewardedVideoResource.this.hideLastFrameOverlay();
                    }
                    RewardedVideoResource.this.updatePlaybackState();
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
        };
        this.mActivity.getApplication().registerActivityLifecycleCallbacks(this.mLifecycleCallbacks);
    }

    private void setupVerticalLayout() {
        LinearLayout linearLayout = new LinearLayout(this.mActivity);
        linearLayout.setOrientation(1);
        this.mVideoContainer = createVideoContainer();
        linearLayout.addView(this.mVideoContainer, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        RewardedVideoCompanion rewardedVideoCompanion = this.mCompanion;
        if (rewardedVideoCompanion != null) {
            detachViewFromParent(rewardedVideoCompanion);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            linearLayout.addView(this.mCompanion, layoutParams);
        }
        this.mMainLayoutHolder.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlaybackState() {
        boolean z10 = this.mPlayRequested && !this.mCurrentlyInBackground;
        if (z10 && !this.mVideoPlaying && this.mVideoReadyToPlay && !this.mVideoHasCompleted && this.mIsPresented) {
            this.mVideoPlayer.play();
            this.mVideoPlaying = true;
            emitCurrentProgress();
        } else {
            if (z10 || !this.mVideoPlaying) {
                return;
            }
            this.mVideoPlayer.pause();
            this.mVideoPlaying = false;
            emitCurrentProgress();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateVideoLayoutParams, reason: merged with bridge method [inline-methods] */
    public void lambda$setupLayout$7() {
        FrameLayout frameLayout;
        if (this.mTextureView == null || (frameLayout = this.mVideoContainer) == null) {
            return;
        }
        int width = frameLayout.getWidth();
        int height = this.mVideoContainer.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        int videoWidth = this.mVideoPlayer.getVideoWidth();
        int videoHeight = this.mVideoPlayer.getVideoHeight();
        if (videoWidth <= 0 || videoHeight <= 0) {
            videoWidth = 16;
            videoHeight = 9;
        }
        float f10 = videoWidth / videoHeight;
        float f11 = width;
        float f12 = height;
        if (f10 > f11 / f12) {
            height = (int) (f11 / f10);
        } else {
            width = (int) (f12 * f10);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, height);
        layoutParams.gravity = 17;
        this.mTextureView.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(width, height);
        layoutParams2.gravity = 17;
        this.mLastFrameImageView.setLayoutParams(layoutParams2);
    }

    public void close() {
        if (this.mIsPresented) {
            this.mIsPresented = false;
            final boolean z10 = this.mVideoHasCompleted;
            if (this.mVideoPlaying) {
                this.mVideoPlayer.pause();
                this.mVideoPlaying = false;
            }
            this.mHandler.post(new Runnable() { // from class: gadsme.support.rewardedvideo.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54874a.lambda$close$10(z10);
                }
            });
        }
    }

    public void destroy() {
        if (this.mDestroyed) {
            return;
        }
        this.mDestroyed = true;
        if (this.mIsPresented) {
            close();
        }
        Activity activity = this.mActivity;
        if (activity != null && this.mLifecycleCallbacks != null) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this.mLifecycleCallbacks);
            this.mLifecycleCallbacks = null;
        }
        Resource.removeInstance(this.mResourceId);
        VideoPlayer videoPlayer = this.mVideoPlayer;
        if (videoPlayer != null) {
            if (this.mVideoPlaying) {
                videoPlayer.stop();
            }
            this.mVideoPlayer.release();
            this.mVideoPlayer = null;
        }
        Surface surface = this.mVideoPlayerSurface;
        if (surface != null) {
            surface.release();
            this.mVideoPlayerSurface = null;
        }
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.mSurfaceTexture = null;
        }
        Bitmap bitmap = this.mLastFrameBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.mLastFrameBitmap = null;
        }
        this.mListener = null;
    }

    public void loadVideo(String str, boolean z10, Bitmap bitmap, int i10, double d10, String str2, String str3, int i11, int i12, boolean z11, Listener listener) {
        this.mListener = listener;
        this.mVideoSource = str;
        this.mAutoplay = z10;
        this.mCloseIconBitmap = bitmap;
        this.mCloseButtonPosition = i10;
        this.mCloseButtonDelay = d10;
        this.mCloseButtonVisible = false;
        this.mCompanionUrl = str2;
        this.mCompanionContent = str3;
        this.mCompanionWidth = i11;
        this.mCompanionHeight = i12;
        this.mCompanionIsHtml = z11;
        this.mLastProgressPlaying = false;
        this.mLastProgressComplete = false;
        this.mLastProgressPosition = 0.0d;
        this.mLastProgressDuration = 0.0d;
        this.mPlayRequested = z10;
        this.mVideoReadyToPlay = false;
        this.mVideoPlaying = false;
        this.mVideoHasCompleted = false;
        this.mVideoTime = 0.0d;
        try {
            this.mVideoPlayer.setDataSource(str);
            VideoPlayer videoPlayer = this.mVideoPlayer;
            float f10 = (float) this.mAudioVolume;
            videoPlayer.setVolume(f10, f10);
            this.mVideoPlayer.setLooping(false);
            this.mVideoPlayer.prepareAsync(new AnonymousClass2());
            this.mVideoPlayer.setOnCompletionListener(new VideoPlayer.CompletionListener() { // from class: gadsme.support.rewardedvideo.d
                @Override // gadsme.support.video.VideoPlayer.CompletionListener
                public final void onCompletion() {
                    this.f54866a.lambda$loadVideo$1();
                }
            });
            this.mVideoPlayer.setOnErrorListener(new VideoPlayer.ErrorListener() { // from class: gadsme.support.rewardedvideo.g
                @Override // gadsme.support.video.VideoPlayer.ErrorListener
                public final void onError(String str4, int i13) {
                    this.f54869a.lambda$loadVideo$3(str4, i13);
                }
            });
        } catch (Exception e10) {
            e10.printStackTrace();
            Listener listener2 = this.mListener;
            if (listener2 != null) {
                listener2.onError("Error loading video: " + e10.getMessage(), 2);
            }
        }
    }

    public void pause() {
        this.mPlayRequested = false;
        updatePlaybackState();
    }

    public void play() {
        this.mPlayRequested = true;
        if (this.mIsPresented || !this.mVideoReadyToPlay) {
            updatePlaybackState();
        } else {
            show();
        }
    }

    public void setAudioVolume(double d10) {
        this.mAudioVolume = d10;
        VideoPlayer videoPlayer = this.mVideoPlayer;
        if (videoPlayer != null) {
            float f10 = (float) d10;
            videoPlayer.setVolume(f10, f10);
        }
    }

    public void show() {
        if (this.mIsPresented || !this.mVideoReadyToPlay) {
            return;
        }
        this.mIsPresented = true;
        this.mHandler.post(new Runnable() { // from class: gadsme.support.rewardedvideo.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f54877a.lambda$show$6();
            }
        });
    }

    public void showCloseButton() {
        this.mHandler.post(new Runnable() { // from class: gadsme.support.rewardedvideo.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f54878a.lambda$showCloseButton$11();
            }
        });
    }
}
