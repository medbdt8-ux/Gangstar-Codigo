package gadsme.sdk;

import android.content.Context;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import gadsme.bind.Support;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public class Gadsme {
    static ConcurrentHashMap<Integer, Object> sNativeCallbacks = new ConcurrentHashMap<>();
    static AtomicInteger sNextNativeCallbackId = new AtomicInteger(1);

    public static class AdContentEvent {
        public static final int Clicked = 4;
        public static final int Failed = -1;
        public static final int Loaded = 1;
        public static final int NoAd = 5;
        public static final int Viewable = 3;
        public static final int Visible = 2;
    }

    public static class AdContentEventEvent {
        public final int adContentIndex;
        public final int adFormat;
        public final int event;

        private AdContentEventEvent(int i10, int i11, int i12) {
            this.adContentIndex = i10;
            this.event = i11;
            this.adFormat = i12;
        }
    }

    public static class AdContentPlacementsEvent {
        public final int adContentIndex;
        public final int adFormat;
        public final int[] placementIndexes;

        private AdContentPlacementsEvent(int i10, int[] iArr, int i11) {
            this.adContentIndex = i10;
            this.placementIndexes = iArr;
            this.adFormat = i11;
        }
    }

    public static class AdFormat {
        public static final int Audio300x250 = 10;
        public static final int Audio728x90 = 11;
        public static final int Banner160x600 = 5;
        public static final int Banner300x250 = 3;
        public static final int Banner300x600 = 6;
        public static final int Banner320x320 = 9;
        public static final int Banner320x50 = 8;
        public static final int Banner728x90 = 4;
        public static final int Banner970x250 = 7;
        public static final int RewardedVideo = 101;
        public static final int Video16x9 = 2;
        public static final int Video4x3 = 1;
    }

    public static class AudioAdProgressEvent {
        public final int companionResourceId;
        public final double progress;
        public final int resourceId;
        public final boolean skippable;

        private AudioAdProgressEvent(int i10, int i11, double d10, boolean z10) {
            this.resourceId = i10;
            this.companionResourceId = i11;
            this.progress = d10;
            this.skippable = z10;
        }
    }

    public static class AudioAdStatus {
        public static final int AnotherAudioAdActive = -6;
        public static final int FinishedComplete = 4;
        public static final int FinishedIncomplete = -9;
        public static final int InvalidData = -3;
        public static final int Loading = 1;
        public static final int MissingAudioPlacement = -7;
        public static final int NetworkError = -2;
        public static final int NoAd = -8;
        public static final int None = 0;
        public static final int Playing = 3;
        public static final int PlayingWithVolumeTooLowOrMuted = -5;
        public static final int ReadyToPlay = 2;
        public static final int Stopped = -11;
        public static final int UnknownError = -1;
        public static final int VolumeTooLowOrMuted = -4;
        public static final int VolumeUnresolved = -10;
    }

    public static class AudioAdStatusEvent {
        public final int requestId;
        public final int status;

        private AudioAdStatusEvent(int i10, int i11) {
            this.requestId = i10;
            this.status = i11;
        }
    }

    public static class AudioVolumeControl {
        public static final int None = 0;
        public static final int PositionDependant = 1;
    }

    public static class BitmapReadyEvent {
        public final int format;
        public final int fps;
        public final int height;
        public final int kind;
        public final int resourceId;
        public final int width;

        private BitmapReadyEvent(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.resourceId = i10;
            this.kind = i11;
            this.format = i12;
            this.width = i13;
            this.height = i14;
            this.fps = i15;
        }
    }

    public static class CreateAdContentEvent {
        public final int adContentIndex;

        private CreateAdContentEvent(int i10) {
            this.adContentIndex = i10;
        }
    }

    public static class FallbackTextureMode {
        public static final int AfterNoAd = 1;
        public static final int None = 0;
        public static final int RightAway = 2;
    }

    public static class GadsmeThread extends Thread {
        private static native void nativeThreadLoop();

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            nativeThreadLoop();
        }
    }

    public static class Gender {
        public static final int Female = 2;
        public static final int Male = 1;
        public static final int Undefined = 0;
    }

    public static class ImpressionEvent {
        public final int adContentIndex;
        public final int adFormat;
        public final String countryCode;
        public final String currency;
        public final String gameId;
        public final int lineItemType;
        public final double netRevenue;
        public final String platform;
        public final String remoteId;

        private ImpressionEvent(int i10, String str, String str2, String str3, String str4, double d10, int i11, String str5, int i12) {
            this.adContentIndex = i10;
            this.remoteId = str;
            this.gameId = str2;
            this.countryCode = str3;
            this.currency = str4;
            this.netRevenue = d10;
            this.lineItemType = i11;
            this.platform = str5;
            this.adFormat = i12;
        }
    }

    public static class LineItemType {
        public static final int Backfill = 2;
        public static final int Direct = 3;
        public static final int Network = 4;
        public static final int Sandbox = 1;
        public static final int Unknown = 0;
    }

    public static class LogLevel {
        public static final int Debug = 5;
        public static final int Error = 1;
        public static final int Info = 4;
        public static final int None = 0;
        public static final int Success = 3;
        public static final int Verbose = 6;
        public static final int Warning = 2;
    }

    public static class MediaType {
        public static final int Audio = 5;
        public static final int Html = 3;
        public static final int Image = 1;
        public static final int Unknown = 0;
        public static final int VastAudio = 7;
        public static final int VastVideo = 6;
        public static final int Video = 2;
    }

    public interface OnAdContentEventHandler {
        void onAdContentEvent(AdContentEventEvent adContentEventEvent);
    }

    public interface OnAdContentPlacementsHandler {
        void onAdContentPlacements(AdContentPlacementsEvent adContentPlacementsEvent);
    }

    public interface OnAudioAdProgressHandler {
        void onAudioAdProgress(AudioAdProgressEvent audioAdProgressEvent);
    }

    public interface OnAudioAdStatusHandler {
        void onAudioAdStatus(AudioAdStatusEvent audioAdStatusEvent);
    }

    public interface OnBitmapReadyHandler {
        void onBitmapReady(BitmapReadyEvent bitmapReadyEvent);
    }

    public interface OnCreateAdContentHandler {
        void onCreateAdContent(CreateAdContentEvent createAdContentEvent);
    }

    public interface OnImpressionHandler {
        void onImpression(ImpressionEvent impressionEvent);
    }

    public interface OnPauseHandler {
        void onPause(PauseEvent pauseEvent);
    }

    public interface OnReadyHandler {
        void onReady(ReadyEvent readyEvent);
    }

    public interface OnRemoveAdContentHandler {
        void onRemoveAdContent(RemoveAdContentEvent removeAdContentEvent);
    }

    public interface OnRemovePlacementHandler {
        void onRemovePlacement(RemovePlacementEvent removePlacementEvent);
    }

    public interface OnResourceInitHandler {
        void onResourceInit(ResourceInitEvent resourceInitEvent);
    }

    public interface OnResourceReleaseHandler {
        void onResourceRelease(ResourceReleaseEvent resourceReleaseEvent);
    }

    public interface OnSetPlacementHandler {
        void onSetPlacement(SetPlacementEvent setPlacementEvent);
    }

    public interface OnUpdatePlacementDisplayHandler {
        void onUpdatePlacementDisplay(UpdatePlacementDisplayEvent updatePlacementDisplayEvent);
    }

    public static class OptionalBool {
        public static final int No = 0;
        public static final int Undefined = -1;
        public static final int Yes = 1;
    }

    public static class PauseEvent {
        public final boolean pause;

        private PauseEvent(boolean z10) {
            this.pause = z10;
        }
    }

    public static class PlacementLoadingMode {
        public static final int Pool = 1;
        public static final int Standalone = 2;
    }

    public static class ReadyEvent {
        public final String countryCode;
        public final int gdprApplies;
        public final String ip;

        private ReadyEvent(String str, int i10, String str2) {
            this.countryCode = str;
            this.gdprApplies = i10;
            this.ip = str2;
        }
    }

    public static class RemoveAdContentEvent {
        public final int adContentIndex;

        private RemoveAdContentEvent(int i10) {
            this.adContentIndex = i10;
        }
    }

    public static class RemovePlacementEvent {
        public final int placementIndex;

        private RemovePlacementEvent(int i10) {
            this.placementIndex = i10;
        }
    }

    public static class ResourceInitEvent {
        public final int kind;
        public final int resourceId;

        private ResourceInitEvent(int i10, int i11) {
            this.resourceId = i10;
            this.kind = i11;
        }
    }

    public static class ResourceKind {
        public static final int Audio = 4;
        public static final int Image = 1;
        public static final int RewardedVideo = 5;
        public static final int Video = 3;
        public static final int Webview = 2;
    }

    public static class ResourceReleaseEvent {
        public final int kind;
        public final int resourceId;

        private ResourceReleaseEvent(int i10, int i11) {
            this.resourceId = i10;
            this.kind = i11;
        }
    }

    public static class SceneAxis {
        public static final int X = 1;
        public static final int Y = 2;
        public static final int Z = 3;
    }

    public static class SetPlacementEvent {
        public final int adFormat;
        public final int channelNumber;
        public final boolean clickable;
        public final int fallbackTextureMode;
        public final int loadingMode;
        public final int placementIndex;
        public final String remoteId;

        private SetPlacementEvent(int i10, int i11, int i12, boolean z10, int i13, String str, int i14) {
            this.placementIndex = i10;
            this.adFormat = i11;
            this.channelNumber = i12;
            this.clickable = z10;
            this.loadingMode = i13;
            this.remoteId = str;
            this.fallbackTextureMode = i14;
        }
    }

    public static class TextureFormat {
        public static final int Abgr8888 = 5;
        public static final int Argb8888 = 4;
        public static final int Bgra8888 = 3;
        public static final int Rgb565 = 1;
        public static final int Rgba8888 = 2;
        public static final int Unknown = 0;
    }

    public static class UpdatePlacementDisplayEvent {
        public final int placementIndex;
        public final int resourceId;
        public final boolean showFallbackTexture;

        private UpdatePlacementDisplayEvent(int i10, boolean z10, int i11) {
            this.placementIndex = i10;
            this.showFallbackTexture = z10;
            this.resourceId = i11;
        }
    }

    public static native int adFormatHeight(int i10);

    public static native boolean adFormatIsAudio(int i10);

    public static native boolean adFormatIsBanner(int i10);

    public static native boolean adFormatIsValid(int i10);

    public static native boolean adFormatIsVideo(int i10);

    public static native int adFormatWidth(int i10);

    public static void bind(Context context) {
        System.loadLibrary("gadsme");
        Support.setUseNativeRunnableStack(true);
        Support.setContext(context);
        Support.init();
    }

    public static native void createThread();

    public static void dispose() {
        int i10 = sNextNativeCallbackId.get() - 1;
        nativeDispose();
        handlePostDispose(i10);
    }

    public static native void emitPlacementInteract(int i10, double d10, double d11);

    public static native boolean fetchBitmapBuffer(int i10, ByteBuffer byteBuffer);

    private static void handleAdContentEvent(int i10, int i11, int i12, int i13) {
        ((OnAdContentEventHandler) unwrapFromNativeCallback(i10)).onAdContentEvent(new AdContentEventEvent(i11, i12, i13));
    }

    private static void handleAdContentPlacements(int i10, int i11, int[] iArr, int i12) {
        ((OnAdContentPlacementsHandler) unwrapFromNativeCallback(i10)).onAdContentPlacements(new AdContentPlacementsEvent(i11, iArr, i12));
    }

    private static void handleAudioAdProgress(int i10, int i11, int i12, double d10, boolean z10) {
        ((OnAudioAdProgressHandler) unwrapFromNativeCallback(i10)).onAudioAdProgress(new AudioAdProgressEvent(i11, i12, d10, z10));
    }

    private static void handleAudioAdStatus(int i10, int i11, int i12) {
        ((OnAudioAdStatusHandler) unwrapFromNativeCallback(i10)).onAudioAdStatus(new AudioAdStatusEvent(i11, i12));
    }

    private static void handleBitmapReady(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        ((OnBitmapReadyHandler) unwrapFromNativeCallback(i10)).onBitmapReady(new BitmapReadyEvent(i11, i12, i13, i14, i15, i16));
    }

    private static void handleCreateAdContent(int i10, int i11) {
        ((OnCreateAdContentHandler) unwrapFromNativeCallback(i10)).onCreateAdContent(new CreateAdContentEvent(i11));
    }

    private static void handleImpression(int i10, int i11, String str, String str2, String str3, String str4, double d10, int i12, String str5, int i13) {
        ((OnImpressionHandler) unwrapFromNativeCallback(i10)).onImpression(new ImpressionEvent(i11, str, str2, str3, str4, d10, i12, str5, i13));
    }

    private static void handlePause(int i10, boolean z10) {
        ((OnPauseHandler) unwrapFromNativeCallback(i10)).onPause(new PauseEvent(z10));
    }

    private static void handlePostDispose(int i10) {
        ConcurrentHashMap<Integer, Object> concurrentHashMap = sNativeCallbacks;
        if (concurrentHashMap == null) {
            return;
        }
        Iterator<Map.Entry<Integer, Object>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().intValue() <= i10) {
                it.remove();
            }
        }
    }

    private static void handleReady(int i10, String str, int i11, String str2) {
        ((OnReadyHandler) unwrapFromNativeCallback(i10)).onReady(new ReadyEvent(str, i11, str2));
    }

    private static void handleRemoveAdContent(int i10, int i11) {
        ((OnRemoveAdContentHandler) unwrapFromNativeCallback(i10)).onRemoveAdContent(new RemoveAdContentEvent(i11));
    }

    private static void handleRemovePlacement(int i10, int i11) {
        ((OnRemovePlacementHandler) unwrapFromNativeCallback(i10)).onRemovePlacement(new RemovePlacementEvent(i11));
    }

    private static void handleResourceInit(int i10, int i11, int i12) {
        ((OnResourceInitHandler) unwrapFromNativeCallback(i10)).onResourceInit(new ResourceInitEvent(i11, i12));
    }

    private static void handleResourceRelease(int i10, int i11, int i12) {
        ((OnResourceReleaseHandler) unwrapFromNativeCallback(i10)).onResourceRelease(new ResourceReleaseEvent(i11, i12));
    }

    private static void handleSetPlacement(int i10, int i11, int i12, int i13, boolean z10, int i14, String str, int i15) {
        ((OnSetPlacementHandler) unwrapFromNativeCallback(i10)).onSetPlacement(new SetPlacementEvent(i11, i12, i13, z10, i14, str, i15));
    }

    private static void handleUpdatePlacementDisplay(int i10, int i11, boolean z10, int i12) {
        ((OnUpdatePlacementDisplayHandler) unwrapFromNativeCallback(i10)).onUpdatePlacementDisplay(new UpdatePlacementDisplayEvent(i11, z10, i12));
    }

    public static native int init();

    public static native void logCurrentVisibility();

    private static native void nativeDispose();

    private static native int nativeOnAdContentEvent(int i10);

    private static native int nativeOnAdContentPlacements(int i10);

    private static native int nativeOnAudioAdProgress(int i10);

    private static native int nativeOnAudioAdStatus(int i10);

    private static native int nativeOnBitmapReady(int i10);

    private static native int nativeOnCreateAdContent(int i10);

    private static native int nativeOnImpression(int i10);

    private static native int nativeOnPause(int i10);

    private static native int nativeOnReady(int i10);

    private static native int nativeOnRemoveAdContent(int i10);

    private static native int nativeOnRemovePlacement(int i10);

    private static native int nativeOnResourceInit(int i10);

    private static native int nativeOnResourceRelease(int i10);

    private static native int nativeOnSetPlacement(int i10);

    private static native int nativeOnUpdatePlacementDisplay(int i10);

    public static native int nextRequestId();

    public static native int nextResourceId();

    public static int onAdContentEvent(OnAdContentEventHandler onAdContentEventHandler) {
        return nativeOnAdContentEvent(wrapToNativeCallback(onAdContentEventHandler));
    }

    public static int onAdContentPlacements(OnAdContentPlacementsHandler onAdContentPlacementsHandler) {
        return nativeOnAdContentPlacements(wrapToNativeCallback(onAdContentPlacementsHandler));
    }

    public static int onAudioAdProgress(OnAudioAdProgressHandler onAudioAdProgressHandler) {
        return nativeOnAudioAdProgress(wrapToNativeCallback(onAudioAdProgressHandler));
    }

    public static int onAudioAdStatus(OnAudioAdStatusHandler onAudioAdStatusHandler) {
        return nativeOnAudioAdStatus(wrapToNativeCallback(onAudioAdStatusHandler));
    }

    public static int onBitmapReady(OnBitmapReadyHandler onBitmapReadyHandler) {
        return nativeOnBitmapReady(wrapToNativeCallback(onBitmapReadyHandler));
    }

    public static int onCreateAdContent(OnCreateAdContentHandler onCreateAdContentHandler) {
        return nativeOnCreateAdContent(wrapToNativeCallback(onCreateAdContentHandler));
    }

    public static int onImpression(OnImpressionHandler onImpressionHandler) {
        return nativeOnImpression(wrapToNativeCallback(onImpressionHandler));
    }

    public static int onPause(OnPauseHandler onPauseHandler) {
        return nativeOnPause(wrapToNativeCallback(onPauseHandler));
    }

    public static int onReady(OnReadyHandler onReadyHandler) {
        return nativeOnReady(wrapToNativeCallback(onReadyHandler));
    }

    public static int onRemoveAdContent(OnRemoveAdContentHandler onRemoveAdContentHandler) {
        return nativeOnRemoveAdContent(wrapToNativeCallback(onRemoveAdContentHandler));
    }

    public static int onRemovePlacement(OnRemovePlacementHandler onRemovePlacementHandler) {
        return nativeOnRemovePlacement(wrapToNativeCallback(onRemovePlacementHandler));
    }

    public static int onResourceInit(OnResourceInitHandler onResourceInitHandler) {
        return nativeOnResourceInit(wrapToNativeCallback(onResourceInitHandler));
    }

    public static int onResourceRelease(OnResourceReleaseHandler onResourceReleaseHandler) {
        return nativeOnResourceRelease(wrapToNativeCallback(onResourceReleaseHandler));
    }

    public static int onSetPlacement(OnSetPlacementHandler onSetPlacementHandler) {
        return nativeOnSetPlacement(wrapToNativeCallback(onSetPlacementHandler));
    }

    public static int onUpdatePlacementDisplay(OnUpdatePlacementDisplayHandler onUpdatePlacementDisplayHandler) {
        return nativeOnUpdatePlacementDisplay(wrapToNativeCallback(onUpdatePlacementDisplayHandler));
    }

    public static native void refreshStaticAds();

    public static native void removePlacement(int i10);

    public static native void requestAudioAd(int i10, boolean z10, boolean z11, boolean z12);

    public static native String sdkCommit();

    public static native String sdkVersion();

    public static native void setAdsLoadingEnabled(boolean z10);

    public static native void setAllowConsentDialog(boolean z10);

    public static native void setAudioMute(int i10, boolean z10);

    public static native void setBundleId(String str);

    public static native void setCameraPosition(double d10, double d11, double d12, double d13, double d14, double d15);

    public static native void setCoordinateSystem(int i10, int i11, int i12, boolean z10, boolean z11, boolean z12);

    public static native void setCoppa(boolean z10);

    public static native void setEngineName(String str);

    public static native void setEngineVersion(String str);

    public static native void setForceSandbox(boolean z10);

    public static native void setGameId(String str);

    public static native void setGdprApplies(int i10);

    public static native void setGdprConsent(int i10);

    public static native void setGdprConsentString(String str);

    public static native void setLogFormat(boolean z10, boolean z11, String str);

    public static native void setLogLevel(int i10);

    public static native void setMaxActiveAdContents(int i10);

    public static native void setMaxConcurrentAdRequests(int i10);

    public static native void setPlacement(int i10, int i11, int i12, boolean z10, int i13, String str, int i14);

    public static native void setPlacementAudioVolumeControl(int i10, int i11);

    public static native void setPlacementPosition(int i10, double d10, double d11, double d12);

    public static native void setPlacementVisibility(int i10, double d10, double d11, double d12);

    public static native void setPositionDependantAudioVolumeDistance(double d10, double d11);

    public static native void setSupportedMediaType(int i10, boolean z10);

    public static native void setTextureFormat(int i10);

    public static native void setUserAge(int i10);

    public static native void setUserGender(int i10);

    public static native void setUserId(String str);

    public static native void setVideoMasterVolume(double d10);

    public static native void setVideoVolume(int i10, double d10);

    public static native void stopAudioAd();

    public static String stringFromAdContentEvent(int i10) {
        if (i10 == 1) {
            return "Loaded";
        }
        if (i10 == -1) {
            return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED;
        }
        if (i10 == 2) {
            return "Visible";
        }
        if (i10 == 3) {
            return "Viewable";
        }
        if (i10 == 4) {
            return "Clicked";
        }
        if (i10 == 5) {
            return "NoAd";
        }
        return null;
    }

    public static String stringFromAdFormat(int i10) {
        if (i10 == 1) {
            return "Video4x3";
        }
        if (i10 == 2) {
            return "Video16x9";
        }
        if (i10 == 3) {
            return "Banner300x250";
        }
        if (i10 == 4) {
            return "Banner728x90";
        }
        if (i10 == 5) {
            return "Banner160x600";
        }
        if (i10 == 6) {
            return "Banner300x600";
        }
        if (i10 == 7) {
            return "Banner970x250";
        }
        if (i10 == 8) {
            return "Banner320x50";
        }
        if (i10 == 9) {
            return "Banner320x320";
        }
        if (i10 == 10) {
            return "Audio300x250";
        }
        if (i10 == 11) {
            return "Audio728x90";
        }
        if (i10 == 101) {
            return "RewardedVideo";
        }
        return null;
    }

    public static String stringFromAudioAdStatus(int i10) {
        if (i10 == 0) {
            return "None";
        }
        if (i10 == 1) {
            return "Loading";
        }
        if (i10 == 2) {
            return "ReadyToPlay";
        }
        if (i10 == 3) {
            return "Playing";
        }
        if (i10 == 4) {
            return "FinishedComplete";
        }
        if (i10 == -1) {
            return NativeProtocol.ERROR_UNKNOWN_ERROR;
        }
        if (i10 == -2) {
            return NativeProtocol.ERROR_NETWORK_ERROR;
        }
        if (i10 == -3) {
            return "InvalidData";
        }
        if (i10 == -4) {
            return "VolumeTooLowOrMuted";
        }
        if (i10 == -5) {
            return "PlayingWithVolumeTooLowOrMuted";
        }
        if (i10 == -6) {
            return "AnotherAudioAdActive";
        }
        if (i10 == -7) {
            return "MissingAudioPlacement";
        }
        if (i10 == -8) {
            return "NoAd";
        }
        if (i10 == -9) {
            return "FinishedIncomplete";
        }
        if (i10 == -10) {
            return "VolumeUnresolved";
        }
        if (i10 == -11) {
            return "Stopped";
        }
        return null;
    }

    public static String stringFromAudioVolumeControl(int i10) {
        if (i10 == 0) {
            return "None";
        }
        if (i10 == 1) {
            return "PositionDependant";
        }
        return null;
    }

    public static String stringFromFallbackTextureMode(int i10) {
        if (i10 == 0) {
            return "None";
        }
        if (i10 == 1) {
            return "AfterNoAd";
        }
        if (i10 == 2) {
            return "RightAway";
        }
        return null;
    }

    public static String stringFromGender(int i10) {
        if (i10 == 0) {
            return "Undefined";
        }
        if (i10 == 1) {
            return "Male";
        }
        if (i10 == 2) {
            return "Female";
        }
        return null;
    }

    public static String stringFromLineItemType(int i10) {
        if (i10 == 0) {
            return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        }
        if (i10 == 1) {
            return "Sandbox";
        }
        if (i10 == 2) {
            return "Backfill";
        }
        if (i10 == 3) {
            return "Direct";
        }
        if (i10 == 4) {
            return AndroidInitializeBoldSDK.MSG_NETWORK;
        }
        return null;
    }

    public static String stringFromLogLevel(int i10) {
        if (i10 == 0) {
            return "None";
        }
        if (i10 == 1) {
            return "Error";
        }
        if (i10 == 2) {
            return "Warning";
        }
        if (i10 == 3) {
            return "Success";
        }
        if (i10 == 4) {
            return "Info";
        }
        if (i10 == 5) {
            return "Debug";
        }
        if (i10 == 6) {
            return "Verbose";
        }
        return null;
    }

    public static String stringFromMediaType(int i10) {
        if (i10 == 0) {
            return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        }
        if (i10 == 1) {
            return "Image";
        }
        if (i10 == 2) {
            return "Video";
        }
        if (i10 == 3) {
            return "Html";
        }
        if (i10 == 5) {
            return "Audio";
        }
        if (i10 == 6) {
            return "VastVideo";
        }
        if (i10 == 7) {
            return "VastAudio";
        }
        return null;
    }

    public static String stringFromOptionalBool(int i10) {
        if (i10 == -1) {
            return "Undefined";
        }
        if (i10 == 1) {
            return "Yes";
        }
        if (i10 == 0) {
            return "No";
        }
        return null;
    }

    public static String stringFromPlacementLoadingMode(int i10) {
        if (i10 == 1) {
            return "Pool";
        }
        if (i10 == 2) {
            return "Standalone";
        }
        return null;
    }

    public static String stringFromResourceKind(int i10) {
        if (i10 == 1) {
            return "Image";
        }
        if (i10 == 2) {
            return "Webview";
        }
        if (i10 == 3) {
            return "Video";
        }
        if (i10 == 4) {
            return "Audio";
        }
        if (i10 == 5) {
            return "RewardedVideo";
        }
        return null;
    }

    public static String stringFromSceneAxis(int i10) {
        if (i10 == 1) {
            return "X";
        }
        if (i10 == 2) {
            return "Y";
        }
        if (i10 == 3) {
            return "Z";
        }
        return null;
    }

    public static String stringFromTextureFormat(int i10) {
        if (i10 == 0) {
            return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        }
        if (i10 == 1) {
            return "Rgb565";
        }
        if (i10 == 2) {
            return "Rgba8888";
        }
        if (i10 == 3) {
            return "Bgra8888";
        }
        if (i10 == 4) {
            return "Argb8888";
        }
        if (i10 == 5) {
            return "Abgr8888";
        }
        return null;
    }

    public static Object unwrapFromNativeCallback(int i10) {
        return sNativeCallbacks.get(Integer.valueOf(i10));
    }

    public static native void update(double d10);

    public static int wrapToNativeCallback(Object obj) {
        int andIncrement = sNextNativeCallbackId.getAndIncrement();
        sNativeCallbacks.put(Integer.valueOf(andIncrement), obj);
        return andIncrement;
    }
}
