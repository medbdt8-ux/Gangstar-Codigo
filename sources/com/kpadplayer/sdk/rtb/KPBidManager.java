package com.kpadplayer.sdk.rtb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.kpadplayer.general.database.ServerConfigStorage;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.AdType;
import com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper;
import com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface;
import com.kpadplayer.sdk.server.APIManager;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class KPBidManager {
    private final String TAG;

    @NotNull
    private final AdType adType;

    @NotNull
    private BidState bidState;

    @NotNull
    private BidManagerListener callback;
    private int contextId;

    @Nullable
    private Timer timeOutTimer;

    @NotNull
    private HtmlViewWrapper webViewWrapper;

    public interface BidManagerListener {
        void clearBidSession();

        void onBidResponse(@NotNull KPBidResponse kPBidResponse);

        void onError(@NotNull KPError kPError);
    }

    public enum BidState {
        NOT_INITIALIZED,
        INITIALIZING,
        INITIALIZED,
        REQUESTING_BID,
        BID_LOADED,
        WON,
        LOST,
        CLOSED;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BidState.values().length];
                iArr[BidState.NOT_INITIALIZED.ordinal()] = 1;
                iArr[BidState.INITIALIZING.ordinal()] = 2;
                iArr[BidState.INITIALIZED.ordinal()] = 3;
                iArr[BidState.REQUESTING_BID.ordinal()] = 4;
                iArr[BidState.BID_LOADED.ordinal()] = 5;
                iArr[BidState.WON.ordinal()] = 6;
                iArr[BidState.LOST.ordinal()] = 7;
                iArr[BidState.CLOSED.ordinal()] = 8;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @NotNull
        public final String errorMessage() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return "is not initialized";
                case 2:
                    return "is initializing";
                case 3:
                    return "is initialized";
                case 4:
                    return "is requesting bid";
                case 5:
                    return "bid loaded";
                case 6:
                    return "is won";
                case 7:
                    return "is lost";
                case 8:
                    return "is closed";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BidState.values().length];
            iArr[BidState.INITIALIZING.ordinal()] = 1;
            iArr[BidState.INITIALIZED.ordinal()] = 2;
            iArr[BidState.REQUESTING_BID.ordinal()] = 3;
            iArr[BidState.BID_LOADED.ordinal()] = 4;
            iArr[BidState.WON.ordinal()] = 5;
            iArr[BidState.LOST.ordinal()] = 6;
            iArr[BidState.CLOSED.ordinal()] = 7;
            iArr[BidState.NOT_INITIALIZED.ordinal()] = 8;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public KPBidManager(@NotNull AdType adType, @NotNull Context context, @NotNull APIManager apiManager, @NotNull BidManagerListener callback) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.adType = adType;
        this.callback = callback;
        this.TAG = KPBidManager.class.getSimpleName();
        this.bidState = BidState.NOT_INITIALIZED;
        this.webViewWrapper = new HtmlViewWrapper(context, apiManager, false);
        this.contextId = context.hashCode();
        this.webViewWrapper.setHtmlWebViewListener(new IOnHtmlWebViewInterface() { // from class: com.kpadplayer.sdk.rtb.KPBidManager.1
            @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
            public void onBidRequestError(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                KPBidManager.this.onError(error);
            }

            @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
            public void onBidResponse(@NotNull String bidResponseStr) {
                Intrinsics.checkNotNullParameter(bidResponseStr, "bidResponseStr");
                KPBidResponse kPBidResponseDecode = KPBidResponse.Companion.decode(bidResponseStr);
                if (kPBidResponseDecode != null) {
                    KPBidManager.this.bidState = BidState.BID_LOADED;
                    KPBidManager.this.callback.onBidResponse(kPBidResponseDecode);
                } else {
                    KPBidManager.this.bidState = BidState.CLOSED;
                    KPBidManager.this.onError(new KPError(KPError.LOAD_ERROR, "Failed to decode bid response"));
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
            public void onErrorReceived(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                KPBidManager.this.onError(new KPError(KPError.LOAD_ERROR, message));
            }

            @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
            public void onFinishBidSession() {
                KPBidManager.this.clearWebSession();
                if (KPBidManager.this.bidState == BidState.LOST) {
                    KPBidManager.this.bidState = BidState.CLOSED;
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
            public void onViewReady() {
                KPLogger.d(KPBidManager.this.TAG, "initialized");
                KPBidManager.this.bidState = BidState.INITIALIZED;
                KPBidManager.this.onWebViewInitialized();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearWebSession() {
        Timer timer = this.timeOutTimer;
        if (timer != null) {
            timer.cancel();
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.kpadplayer.sdk.rtb.b
            @Override // java.lang.Runnable
            public final void run() {
                KPBidManager.m7742clearWebSession$lambda0(this.f40073a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: clearWebSession$lambda-0, reason: not valid java name */
    public static final void m7742clearWebSession$lambda0(KPBidManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.webViewWrapper.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWebViewInitialized() {
        KPLogger.d(this.TAG, "request bid");
        stopTimeOut();
        if (this.bidState != BidState.INITIALIZED) {
            onError(new KPError(10415, this.bidState.errorMessage()));
        } else {
            this.bidState = BidState.REQUESTING_BID;
            this.webViewWrapper.requestBid(this.adType);
        }
    }

    private final void stopTimeOut() {
        Timer timer = this.timeOutTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.timeOutTimer = null;
    }

    private final void transitionBidState(BidState bidState, final BidState bidState2, long j10) {
        stopTimeOut();
        Timer timer = new Timer();
        this.timeOutTimer = timer;
        timer.schedule(new TimerTask() { // from class: com.kpadplayer.sdk.rtb.KPBidManager.transitionBidState.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (KPBidManager.this.bidState != bidState2) {
                    KPBidManager.this.onError(new KPError(KPError.LOAD_ERROR, "TimeOut"));
                }
            }
        }, j10 * ((long) 1000));
    }

    static /* synthetic */ void transitionBidState$default(KPBidManager kPBidManager, BidState bidState, BidState bidState2, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = 10;
        }
        kPBidManager.transitionBidState(bidState, bidState2, j10);
    }

    public final void close() {
        this.bidState = BidState.CLOSED;
        this.callback.clearBidSession();
    }

    public final void confirmLoss(double d10, int i10) {
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.bidState.ordinal()];
        if (i11 == 4) {
            this.bidState = BidState.LOST;
            this.webViewWrapper.confirmLoss(d10, i10);
            this.callback.clearBidSession();
            KPLogger.d(this.TAG, "Confirm loss");
            return;
        }
        if (i11 != 5) {
            KPLogger.d(this.TAG, this.bidState.errorMessage());
        } else {
            KPLogger.e(this.TAG, "Confirm loss on a won Bid");
            close();
        }
    }

    public final void confirmWin(double d10) {
        KPLogger.d(this.TAG, "confirmWin " + d10 + " bidState " + this.bidState);
        BidState bidState = this.bidState;
        if (bidState != BidState.BID_LOADED) {
            KPLogger.d(this.TAG, bidState.errorMessage());
            return;
        }
        this.bidState = BidState.WON;
        this.webViewWrapper.confirmWin(d10);
        KPLogger.d(this.TAG, "Confirm win");
    }

    public final void deinit() {
        KPLogger.d(this.TAG, "deinit");
        clearWebSession();
    }

    @NotNull
    public final AdType getAdType$kpadplayer_sdk_androidNativeRelease() {
        return this.adType;
    }

    public final int getContextId$kpadplayer_sdk_androidNativeRelease() {
        return this.contextId;
    }

    public final boolean isClosed() {
        return this.bidState == BidState.CLOSED;
    }

    public final boolean isInitialized() {
        return this.bidState != BidState.NOT_INITIALIZED;
    }

    public final boolean isLoaded() {
        return this.bidState == BidState.BID_LOADED;
    }

    public final boolean isLost() {
        return this.bidState == BidState.LOST;
    }

    public final boolean isWon() {
        return this.bidState == BidState.WON;
    }

    public final void load() {
        KPLogger.d(this.TAG, "Start biding for " + this.adType);
        switch (WhenMappings.$EnumSwitchMapping$0[this.bidState.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                KPLogger.d(this.TAG, this.bidState.errorMessage());
                this.callback.onError(new KPError(100, this.bidState.errorMessage()));
                break;
            case 8:
                if (!this.webViewWrapper.webViewInitialized) {
                    this.callback.onError(new KPError(KPError.Type.loadFailedWebViewInit));
                    close();
                } else {
                    BidState bidState = BidState.INITIALIZING;
                    this.bidState = bidState;
                    transitionBidState$default(this, bidState, BidState.INITIALIZED, 0L, 4, null);
                    this.webViewWrapper.loadHtml(ServerConfigStorage.getInstance().loadAppProperties().getRtbBidderHtmlLink());
                }
                break;
        }
    }

    public final void onError(@NotNull KPError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.callback.onError(error);
        clearWebSession();
        close();
    }

    public final void setContextId$kpadplayer_sdk_androidNativeRelease(int i10) {
        this.contextId = i10;
    }
}
