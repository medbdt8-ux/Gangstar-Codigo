package com.vungle.ads.internal.load;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdPayloadError;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.AssetRequestError;
import com.vungle.ads.AssetWriteError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.InvalidEventIdError;
import com.vungle.ads.InvalidTemplateURLError;
import com.vungle.ads.NativeAssetError;
import com.vungle.ads.OmSdkJsError;
import com.vungle.ads.PlacementMismatchError;
import com.vungle.ads.PrivacyIconFallbackError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.network.TpatSender;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.network.d;
import com.vungle.ads.internal.presenter.WebViewManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.ResendTpatJob;
import com.vungle.ads.internal.util.FileUtility;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.internal.util.m;
import com.vungle.ads.v;
import com.vungle.ads.w;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseAdLoader {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    private static final String DOWNLOADED_FILE_NOT_FOUND = "Downloaded file not found!";

    @NotNull
    private static final String TAG = "BaseAdLoader";

    @NotNull
    private final List<AdAsset> adAssets;

    @Nullable
    private com.vungle.ads.internal.load.a adLoaderCallback;

    @NotNull
    private w adOptionalDownloadDurationMetric;

    @NotNull
    private w adPreloadToReadyDurationMetric;

    @NotNull
    private final AdRequest adRequest;

    @NotNull
    private w adRequiredDownloadDurationMetric;

    @Nullable
    private AdPayload advertisement;

    @NotNull
    private w assetDownloadDurationMetric;

    @NotNull
    private final Context context;

    @NotNull
    private final AtomicLong downloadCount;

    @NotNull
    private final Set<String> downloadRequiredAssets;

    @NotNull
    private final Downloader downloader;

    @NotNull
    private AtomicBoolean fullyDownloaded;
    private long loadStart;

    @Nullable
    private com.vungle.ads.internal.util.g logEntry;

    @NotNull
    private v mainVideoSizeMetric;

    @NotNull
    private AtomicBoolean notifyFailed;

    @NotNull
    private AtomicBoolean notifySuccess;

    @NotNull
    private final com.vungle.ads.internal.omsdk.b omInjector;

    @NotNull
    private final com.vungle.ads.internal.util.h pathProvider;

    @NotNull
    private AtomicBoolean requiredAssetDownloaded;

    @NotNull
    private final com.vungle.ads.internal.executor.a sdkExecutors;

    @NotNull
    private v templateHtmlSizeMetric;

    @NotNull
    private final VungleApiClient vungleApiClient;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements AssetDownloadListener {
        private boolean partialDownloadRecorded;

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onError$lambda-1, reason: not valid java name */
        public static final void m7882onError$lambda1(DownloadRequest downloadRequest, BaseAdLoader this$0, b this$1, AssetDownloadListener.a aVar) {
            Intrinsics.checkNotNullParameter(downloadRequest, "$downloadRequest");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            AdAsset asset = downloadRequest.getAsset();
            if (asset.isPrivacyIcon()) {
                File fileInjectPrivacyIcon = com.vungle.ads.internal.downloader.b.INSTANCE.injectPrivacyIcon(this$0.getPathProvider().getVmDir());
                if (fileInjectPrivacyIcon != null && fileInjectPrivacyIcon.exists()) {
                    this$1.onSuccess(fileInjectPrivacyIcon, downloadRequest);
                    return;
                }
                new PrivacyIconFallbackError("Failed to inject default privacy icon").setLogEntry$vungle_ads_release(this$0.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
            }
            this$0.fullyDownloaded.set(false);
            if (asset.isRequired()) {
                this$0.requiredAssetDownloaded.set(false);
            }
            new AssetRequestError("Failed to download assets " + asset.getServerPath() + ". error: " + aVar + " proxyEnabled=" + com.vungle.ads.internal.platform.c.INSTANCE.isProxyEnabled(this$0.getContext())).setLogEntry$vungle_ads_release(this$0.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
            if (asset.isRequired()) {
                this$0.downloadRequiredAssets.remove(downloadRequest.getAsset().getServerPath());
                if (this$0.downloadRequiredAssets.isEmpty()) {
                    this$0.onAdLoadFailed(new AssetRequestError("Error: Failed to download required assets."));
                    this$0.cancel();
                    return;
                }
            }
            if (this$0.downloadCount.decrementAndGet() <= 0) {
                this$0.onAdLoadFailed(new AssetRequestError("Error: Failed to download assets."));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onProgress$lambda-0, reason: not valid java name */
        public static final void m7883onProgress$lambda0(BaseAdLoader this$0, AdAsset adAsset) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(adAsset, "$adAsset");
            this$0.downloadRequiredAssets.remove(adAsset.getServerPath());
            if (this$0.downloadRequiredAssets.isEmpty()) {
                if (this$0.requiredAssetDownloaded.get()) {
                    this$0.onRequiredDownloadCompleted();
                } else {
                    this$0.onAdLoadFailed(new AssetRequestError("Failed to download required assets."));
                    this$0.cancel();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onSuccess$lambda-2, reason: not valid java name */
        public static final void m7884onSuccess$lambda2(File file, b this$0, DownloadRequest downloadRequest, BaseAdLoader this$1) {
            Intrinsics.checkNotNullParameter(file, "$file");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(downloadRequest, "$downloadRequest");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (!file.exists()) {
                this$0.onError(new AssetDownloadListener.a(-1, new IOException(BaseAdLoader.DOWNLOADED_FILE_NOT_FOUND), AssetDownloadListener.a.b.Companion.getFILE_NOT_FOUND_ERROR()), downloadRequest);
                return;
            }
            AdAsset asset = downloadRequest.getAsset();
            asset.setFileSize(file.length());
            asset.setStatus(AdAsset.Status.DOWNLOAD_SUCCESS);
            if (asset.isHtmlTemplate()) {
                downloadRequest.stopTemplateRecord();
                this$1.templateHtmlSizeMetric.setValue(Long.valueOf(file.length()));
                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(this$1.templateHtmlSizeMetric, this$1.getLogEntry$vungle_ads_release(), asset.getServerPath());
            } else if (asset.isMainVideo()) {
                this$1.mainVideoSizeMetric.setValue(Long.valueOf(file.length()));
                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(this$1.mainVideoSizeMetric, this$1.getLogEntry$vungle_ads_release(), asset.getServerPath());
            }
            AdPayload advertisement$vungle_ads_release = this$1.getAdvertisement$vungle_ads_release();
            if (advertisement$vungle_ads_release != null) {
                advertisement$vungle_ads_release.updateAdAssetPath(asset.getAdIdentifier(), file);
            }
            if (asset.isHtmlTemplate() && !this$1.processVmTemplate(asset, this$1.getAdvertisement$vungle_ads_release())) {
                this$1.fullyDownloaded.set(false);
                if (asset.isRequired()) {
                    this$1.requiredAssetDownloaded.set(false);
                }
            }
            if (asset.isRequired()) {
                this$1.downloadRequiredAssets.remove(asset.getServerPath());
                if (this$1.downloadRequiredAssets.isEmpty()) {
                    if (!this$1.requiredAssetDownloaded.get()) {
                        this$1.onAdLoadFailed(new AssetRequestError("Failed to download required assets."));
                        this$1.cancel();
                        return;
                    }
                    this$1.onRequiredDownloadCompleted();
                }
            }
            if (this$1.downloadCount.decrementAndGet() <= 0) {
                if (this$1.fullyDownloaded.get()) {
                    this$1.onDownloadCompleted(this$1.getAdRequest());
                } else {
                    this$1.onAdLoadFailed(new AssetRequestError("Failed to download assets."));
                }
            }
        }

        @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
        public void onError(@Nullable final AssetDownloadListener.a aVar, @NotNull final DownloadRequest downloadRequest) {
            Intrinsics.checkNotNullParameter(downloadRequest, "downloadRequest");
            Logger.Companion.e(BaseAdLoader.TAG, "onError called: " + aVar);
            VungleThreadPoolExecutor backgroundExecutor = BaseAdLoader.this.getSdkExecutors().getBackgroundExecutor();
            final BaseAdLoader baseAdLoader = BaseAdLoader.this;
            backgroundExecutor.execute(new Runnable() { // from class: com.vungle.ads.internal.load.e
                @Override // java.lang.Runnable
                public final void run() {
                    BaseAdLoader.b.m7882onError$lambda1(downloadRequest, baseAdLoader, this, aVar);
                }
            });
        }

        @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
        public void onProgress(@NotNull AssetDownloadListener.Progress progress, @NotNull DownloadRequest downloadRequest) {
            Intrinsics.checkNotNullParameter(progress, "progress");
            Intrinsics.checkNotNullParameter(downloadRequest, "downloadRequest");
            final AdAsset asset = downloadRequest.getAsset();
            Logger.a aVar = Logger.Companion;
            aVar.d(BaseAdLoader.TAG, "Download progress: " + progress + " url: " + asset.getServerPath());
            if (!asset.isRequired() || asset.getPercentage() == null || asset.getPercentage().intValue() <= 0 || progress.getProgressPercent() < asset.getPercentage().intValue() || this.partialDownloadRecorded) {
                return;
            }
            this.partialDownloadRecorded = true;
            downloadRequest.stopPartialDownloadRecord();
            aVar.w(BaseAdLoader.TAG, "Download progress: hit chunk percentage=" + asset.getPercentage() + " for url: " + asset.getServerPath());
            VungleThreadPoolExecutor backgroundExecutor = BaseAdLoader.this.getSdkExecutors().getBackgroundExecutor();
            final BaseAdLoader baseAdLoader = BaseAdLoader.this;
            backgroundExecutor.execute(new Runnable() { // from class: com.vungle.ads.internal.load.c
                @Override // java.lang.Runnable
                public final void run() {
                    BaseAdLoader.b.m7883onProgress$lambda0(baseAdLoader, asset);
                }
            });
        }

        @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
        public void onStart(@NotNull DownloadRequest downloadRequest) {
            Intrinsics.checkNotNullParameter(downloadRequest, "downloadRequest");
            Logger.Companion.w(BaseAdLoader.TAG, "onStart called: " + downloadRequest.getAsset().getServerPath());
            AdAsset asset = downloadRequest.getAsset();
            if (asset.isRequired()) {
                Integer percentage = asset.getPercentage();
                if ((percentage != null ? percentage.intValue() : 0) > 0) {
                    downloadRequest.startPartialDownloadRecord();
                }
            }
        }

        @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
        public void onSuccess(@NotNull final File file, @NotNull final DownloadRequest downloadRequest) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(downloadRequest, "downloadRequest");
            VungleThreadPoolExecutor backgroundExecutor = BaseAdLoader.this.getSdkExecutors().getBackgroundExecutor();
            final BaseAdLoader baseAdLoader = BaseAdLoader.this;
            backgroundExecutor.execute(new Runnable() { // from class: com.vungle.ads.internal.load.d
                @Override // java.lang.Runnable
                public final void run() {
                    BaseAdLoader.b.m7884onSuccess$lambda2(file, this, downloadRequest, baseAdLoader);
                }
            });
        }
    }

    public static final class c implements com.vungle.ads.internal.presenter.l {
        final /* synthetic */ AdPayload $it;

        c(AdPayload adPayload) {
            this.$it = adPayload;
        }

        @Override // com.vungle.ads.internal.presenter.l
        public void onAdFailedToPlay() {
            BaseAdLoader.this.adPreloadToReadyDurationMetric.markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, BaseAdLoader.this.adPreloadToReadyDurationMetric, BaseAdLoader.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            Logger.Companion.e(BaseAdLoader.TAG, "fail to load ad");
            BaseAdLoader.this.onAdLoadReady();
            com.vungle.ads.internal.load.a aVar = BaseAdLoader.this.adLoaderCallback;
            if (aVar != null) {
                aVar.onSuccess(this.$it);
            }
        }

        @Override // com.vungle.ads.internal.presenter.l
        public void onAdReadyToPlay() {
            BaseAdLoader.this.adPreloadToReadyDurationMetric.markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, BaseAdLoader.this.adPreloadToReadyDurationMetric, BaseAdLoader.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            BaseAdLoader.this.onAdLoadReady();
            com.vungle.ads.internal.load.a aVar = BaseAdLoader.this.adLoaderCallback;
            if (aVar != null) {
                aVar.onSuccess(this.$it);
            }
        }
    }

    public BaseAdLoader(@NotNull Context context, @NotNull VungleApiClient vungleApiClient, @NotNull com.vungle.ads.internal.executor.a sdkExecutors, @NotNull com.vungle.ads.internal.omsdk.b omInjector, @NotNull Downloader downloader, @NotNull com.vungle.ads.internal.util.h pathProvider, @NotNull AdRequest adRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vungleApiClient, "vungleApiClient");
        Intrinsics.checkNotNullParameter(sdkExecutors, "sdkExecutors");
        Intrinsics.checkNotNullParameter(omInjector, "omInjector");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        Intrinsics.checkNotNullParameter(pathProvider, "pathProvider");
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        this.context = context;
        this.vungleApiClient = vungleApiClient;
        this.sdkExecutors = sdkExecutors;
        this.omInjector = omInjector;
        this.downloader = downloader;
        this.pathProvider = pathProvider;
        this.adRequest = adRequest;
        this.downloadCount = new AtomicLong(0L);
        this.downloadRequiredAssets = new LinkedHashSet();
        this.notifySuccess = new AtomicBoolean(false);
        this.notifyFailed = new AtomicBoolean(false);
        this.adAssets = new ArrayList();
        this.fullyDownloaded = new AtomicBoolean(true);
        this.requiredAssetDownloaded = new AtomicBoolean(true);
        this.mainVideoSizeMetric = new v(Sdk.SDKMetric.SDKMetricType.ASSET_FILE_SIZE);
        this.templateHtmlSizeMetric = new v(Sdk.SDKMetric.SDKMetricType.TEMPLATE_HTML_SIZE);
        this.assetDownloadDurationMetric = new w(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_DURATION_MS);
        this.adRequiredDownloadDurationMetric = new w(Sdk.SDKMetric.SDKMetricType.AD_REQUIRED_DOWNLOAD_DURATION_MS);
        this.adOptionalDownloadDurationMetric = new w(Sdk.SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS);
        this.adPreloadToReadyDurationMetric = new w(Sdk.SDKMetric.SDKMetricType.AD_PRELOAD_TO_READY_DURATION_MS);
    }

    private final void downloadAssets() {
        this.assetDownloadDurationMetric.markStart();
        this.adRequiredDownloadDurationMetric.markStart();
        this.adOptionalDownloadDurationMetric.markStart();
        this.downloadCount.set(this.adAssets.size());
        for (AdAsset adAsset : this.adAssets) {
            DownloadRequest downloadRequest = new DownloadRequest(getAssetPriority(adAsset), adAsset, this.logEntry);
            if (adAsset.isHtmlTemplate()) {
                downloadRequest.startTemplateRecord();
            }
            if (adAsset.isRequired()) {
                this.downloadRequiredAssets.add(adAsset.getServerPath());
            }
            this.downloader.download(downloadRequest, getAssetDownloadListener());
        }
    }

    private final boolean fileIsValid(File file, AdAsset adAsset) {
        return file.exists() && file.length() == adAsset.getFileSize();
    }

    private final AssetDownloadListener getAssetDownloadListener() {
        return new b();
    }

    private final DownloadRequest.Priority getAssetPriority(AdAsset adAsset) {
        return adAsset.isRequired() ? DownloadRequest.Priority.CRITICAL : DownloadRequest.Priority.HIGHEST;
    }

    private final File getDestinationDir(AdPayload adPayload) {
        return this.pathProvider.getDownloadsDirForAd(adPayload.eventId());
    }

    private final VungleError getErrorInfo(AdPayload adPayload) {
        AdPayload.AdUnit adUnit = adPayload.adUnit();
        Integer errorCode = adUnit != null ? adUnit.getErrorCode() : null;
        AdPayload.AdUnit adUnit2 = adPayload.adUnit();
        Integer sleep = adUnit2 != null ? adUnit2.getSleep() : null;
        AdPayload.AdUnit adUnit3 = adPayload.adUnit();
        String str = "Response error: " + sleep + ", Request failed with error: " + errorCode + ", " + (adUnit3 != null ? adUnit3.getInfo() : null);
        if ((errorCode == null || errorCode.intValue() != 10001) && ((errorCode == null || errorCode.intValue() != 10002) && ((errorCode == null || errorCode.intValue() != 20001) && ((errorCode == null || errorCode.intValue() != 30001) && (errorCode == null || errorCode.intValue() != 30002))))) {
            return new AdPayloadError(Sdk.SDKError.Reason.PLACEMENT_SLEEP, str);
        }
        Sdk.SDKError.Reason reasonForNumber = Sdk.SDKError.Reason.forNumber(errorCode.intValue());
        Intrinsics.checkNotNullExpressionValue(reasonForNumber, "forNumber(errorCode)");
        return new AdPayloadError(reasonForNumber, str);
    }

    private final VungleError getTemplateError(AdPayload adPayload) {
        AdPayload.AdUnit adUnit = adPayload.adUnit();
        AdPayload.TemplateSettings templateSettings = adUnit != null ? adUnit.getTemplateSettings() : null;
        if (templateSettings == null) {
            return new AssetRequestError("Missing template settings");
        }
        Map<String, AdPayload.CacheableReplacement> cacheableReplacements = templateSettings.getCacheableReplacements();
        if (!adPayload.isNativeTemplateType()) {
            AdPayload.AdUnit adUnit2 = adPayload.adUnit();
            String vmURL = adUnit2 != null ? adUnit2.getVmURL() : null;
            if (vmURL == null || vmURL.length() == 0) {
                return new InvalidTemplateURLError("Failed to prepare null vmURL for downloading.");
            }
            if (!m.INSTANCE.isUrlValid(vmURL)) {
                return new AssetRequestError("Failed to load vm url: " + vmURL);
            }
        } else if (cacheableReplacements != null) {
            AdPayload.CacheableReplacement cacheableReplacement = cacheableReplacements.get(com.vungle.ads.internal.f.TOKEN_MAIN_IMAGE);
            if ((cacheableReplacement != null ? cacheableReplacement.getUrl() : null) == null) {
                return new NativeAssetError("Unable to load null main image.");
            }
            AdPayload.CacheableReplacement cacheableReplacement2 = cacheableReplacements.get("VUNGLE_PRIVACY_ICON_URL");
            if ((cacheableReplacement2 != null ? cacheableReplacement2.getUrl() : null) == null) {
                return new NativeAssetError("Unable to load null privacy image.");
            }
        }
        if (cacheableReplacements != null) {
            Iterator<Map.Entry<String, AdPayload.CacheableReplacement>> it = cacheableReplacements.entrySet().iterator();
            while (it.hasNext()) {
                String url = it.next().getValue().getUrl();
                if (url == null || url.length() == 0) {
                    return new InvalidAssetUrlError("Invalid asset URL " + url);
                }
                if (!m.INSTANCE.isUrlValid(url)) {
                    return new AssetRequestError("Invalid asset URL " + url);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: handleAdMetaData$lambda-4, reason: not valid java name */
    private static final TpatSender m7879handleAdMetaData$lambda4(kotlin.f fVar) {
        return (TpatSender) fVar.getValue();
    }

    public static /* synthetic */ void handleAdMetaData$vungle_ads_release$default(BaseAdLoader baseAdLoader, AdPayload adPayload, v vVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAdMetaData");
        }
        if ((i10 & 2) != 0) {
            vVar = null;
        }
        baseAdLoader.handleAdMetaData$vungle_ads_release(adPayload, vVar);
    }

    private final void injectOMSDKIfNeeded() {
        AdPayload adPayload = this.advertisement;
        if (adPayload == null || !adPayload.omEnabled()) {
            return;
        }
        try {
            this.omInjector.init();
            this.omInjector.injectJsFiles$vungle_ads_release(this.pathProvider.getVmDir());
        } catch (Exception e10) {
            Logger.Companion.e(TAG, "Failed to inject OMSDK: " + e10.getMessage());
            new OmSdkJsError(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED, "Failed to inject OMSDK: " + e10.getMessage()).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadAd$lambda-0, reason: not valid java name */
    public static final void m7880loadAd$lambda0(BaseAdLoader this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestAd();
    }

    private final void onAdReady() {
        AdPayload adPayload = this.advertisement;
        if (adPayload == null || this.notifyFailed.get() || !this.notifySuccess.compareAndSet(false, true)) {
            return;
        }
        if (adPayload.usePreloading()) {
            this.adPreloadToReadyDurationMetric.markStart();
            String strValueOf = String.valueOf(adPayload.getIndexFilePath());
            Logger.Companion.w(TAG, "start preloading");
            WebViewManager.INSTANCE.preloadWebView$vungle_ads_release(this.context, adPayload, this.adRequest.getPlacement(), strValueOf, adPayload.getWebViewSettings(), new c(adPayload), Long.valueOf(System.currentTimeMillis() - this.loadStart));
        } else {
            onAdLoadReady();
            com.vungle.ads.internal.load.a aVar = this.adLoaderCallback;
            if (aVar != null) {
                aVar.onSuccess(adPayload);
            }
        }
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        final Context context = this.context;
        m7881onAdReady$lambda2$lambda1(kotlin.g.lazy(LazyThreadSafetyMode.f77504a, new oc.a() { // from class: com.vungle.ads.internal.load.BaseAdLoader$onAdReady$lambda-2$$inlined$inject$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.task.c, java.lang.Object] */
            @Override // oc.a
            @NotNull
            public final com.vungle.ads.internal.task.c invoke() {
                return ServiceLocator.Companion.getInstance(context).getService(com.vungle.ads.internal.task.c.class);
            }
        })).execute(ResendTpatJob.Companion.makeJobInfo());
    }

    /* JADX INFO: renamed from: onAdReady$lambda-2$lambda-1, reason: not valid java name */
    private static final com.vungle.ads.internal.task.c m7881onAdReady$lambda2$lambda1(kotlin.f fVar) {
        return (com.vungle.ads.internal.task.c) fVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void onDownloadCompleted(AdRequest adRequest) {
        Logger.Companion.d(TAG, "All download completed " + adRequest);
        AdPayload adPayload = this.advertisement;
        if (adPayload != null) {
            adPayload.setAssetFullyDownloaded();
        }
        onAdReady();
        this.assetDownloadDurationMetric.markEnd();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, this.assetDownloadDurationMetric, this.logEntry, (String) null, 4, (Object) null);
        this.adOptionalDownloadDurationMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, this.adOptionalDownloadDurationMetric, this.logEntry, (String) null, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRequiredDownloadCompleted() {
        this.adRequiredDownloadDurationMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.adRequiredDownloadDurationMetric, this.logEntry, (String) null, 4, (Object) null);
        onAdReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean processVmTemplate(AdAsset adAsset, AdPayload adPayload) {
        if (adPayload == null || adAsset.getStatus() != AdAsset.Status.DOWNLOAD_SUCCESS || adAsset.getLocalPath().length() == 0 || !fileIsValid(new File(adAsset.getLocalPath()), adAsset)) {
            return false;
        }
        File destinationDir = getDestinationDir(adPayload);
        if (destinationDir == null || !destinationDir.isDirectory()) {
            Logger.Companion.e(TAG, "Unable to access Destination Directory");
            return false;
        }
        FileUtility.printDirectoryTree(destinationDir);
        return true;
    }

    private final VungleError validateAdMetadata(AdPayload adPayload) {
        AdPayload.AdUnit adUnit = adPayload.adUnit();
        if (adUnit != null && adUnit.getSleep() != null) {
            return getErrorInfo(adPayload);
        }
        String referenceId = this.adRequest.getPlacement().getReferenceId();
        AdPayload adPayload2 = this.advertisement;
        if (!Intrinsics.areEqual(referenceId, adPayload2 != null ? adPayload2.placementId() : null)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Waterfall request and responses placement don't match ");
            AdPayload adPayload3 = this.advertisement;
            sb2.append(adPayload3 != null ? adPayload3.placementId() : null);
            sb2.append('.');
            return new PlacementMismatchError(sb2.toString());
        }
        VungleError templateError = getTemplateError(adPayload);
        if (templateError != null) {
            return templateError;
        }
        if (!adPayload.hasExpired()) {
            String strEventId = adPayload.eventId();
            if (strEventId == null || strEventId.length() == 0) {
                return new InvalidEventIdError("Event id is invalid.");
            }
            return null;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("The ad markup has expired for playback. Ad expiry: ");
        AdPayload.AdUnit adUnit2 = adPayload.adUnit();
        sb3.append(adUnit2 != null ? adUnit2.getExpiry() : null);
        sb3.append(", device: ");
        sb3.append(System.currentTimeMillis());
        return new AdExpiredError(sb3.toString());
    }

    public final void cancel() {
        this.downloader.cancelAll();
    }

    @NotNull
    public final AdRequest getAdRequest() {
        return this.adRequest;
    }

    @Nullable
    public final AdPayload getAdvertisement$vungle_ads_release() {
        return this.advertisement;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final com.vungle.ads.internal.util.g getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    @NotNull
    public final com.vungle.ads.internal.util.h getPathProvider() {
        return this.pathProvider;
    }

    @NotNull
    public final com.vungle.ads.internal.executor.a getSdkExecutors() {
        return this.sdkExecutors;
    }

    @NotNull
    public final VungleApiClient getVungleApiClient() {
        return this.vungleApiClient;
    }

    public final void handleAdMetaData$vungle_ads_release(@NotNull AdPayload advertisement, @Nullable v vVar) {
        List<String> loadAdUrls;
        Intrinsics.checkNotNullParameter(advertisement, "advertisement");
        this.advertisement = advertisement;
        if (advertisement != null) {
            advertisement.recordExpiryWindowStart();
        }
        advertisement.setLogEntry$vungle_ads_release(this.logEntry);
        com.vungle.ads.internal.util.g gVar = this.logEntry;
        if (gVar != null) {
            gVar.setEventId$vungle_ads_release(advertisement.eventId());
        }
        com.vungle.ads.internal.util.g gVar2 = this.logEntry;
        if (gVar2 != null) {
            gVar2.setCreativeId$vungle_ads_release(advertisement.getCreativeId());
        }
        com.vungle.ads.internal.util.g gVar3 = this.logEntry;
        if (gVar3 != null) {
            gVar3.setAdSource$vungle_ads_release(advertisement.getAdSource());
        }
        com.vungle.ads.internal.util.g gVar4 = this.logEntry;
        if (gVar4 != null) {
            gVar4.setMediationName$vungle_ads_release(advertisement.getMediationName());
        }
        com.vungle.ads.internal.util.g gVar5 = this.logEntry;
        if (gVar5 != null) {
            gVar5.setVmVersion$vungle_ads_release(advertisement.getViewMasterVersion());
        }
        com.vungle.ads.internal.util.g gVar6 = this.logEntry;
        if (gVar6 != null) {
            gVar6.setPartialDownloadEnabled$vungle_ads_release(Boolean.valueOf(advertisement.isPartialDownloadEnabled()));
        }
        com.vungle.ads.internal.util.g gVar7 = this.logEntry;
        if (gVar7 != null) {
            gVar7.setAdoEnabled$vungle_ads_release(Boolean.valueOf(advertisement.adLoadOptimizationEnabled()));
        }
        ConfigPayload configPayloadConfig = advertisement.config();
        if (configPayloadConfig != null) {
            ConfigManager.INSTANCE.initWithConfig$vungle_ads_release(this.context, configPayloadConfig, false, vVar);
        }
        VungleError vungleErrorValidateAdMetadata = validateAdMetadata(advertisement);
        if (vungleErrorValidateAdMetadata != null) {
            onAdLoadFailed(vungleErrorValidateAdMetadata.setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        File destinationDir = getDestinationDir(advertisement);
        if (destinationDir == null || !destinationDir.isDirectory() || !destinationDir.exists()) {
            onAdLoadFailed(new AssetWriteError("Invalid directory. " + destinationDir).setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        injectOMSDKIfNeeded();
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        final Context context = this.context;
        kotlin.f fVarLazy = kotlin.g.lazy(LazyThreadSafetyMode.f77504a, new oc.a() { // from class: com.vungle.ads.internal.load.BaseAdLoader$handleAdMetaData$$inlined$inject$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.TpatSender, java.lang.Object] */
            @Override // oc.a
            @NotNull
            public final TpatSender invoke() {
                return ServiceLocator.Companion.getInstance(context).getService(TpatSender.class);
            }
        });
        AdPayload.AdUnit adUnit = advertisement.adUnit();
        if (adUnit != null && (loadAdUrls = adUnit.getLoadAdUrls()) != null) {
            Iterator<T> it = loadAdUrls.iterator();
            while (it.hasNext()) {
                TpatSender.sendTpat$default(m7879handleAdMetaData$lambda4(fVarLazy), new d.a((String) it.next()).tpatKey(com.vungle.ads.internal.b.LOAD_AD).withLogEntry(this.logEntry).build(), false, 2, null);
            }
        }
        if (!this.adAssets.isEmpty()) {
            this.adAssets.clear();
        }
        this.adAssets.addAll(advertisement.getDownloadableAssets(destinationDir));
        if (this.adAssets.isEmpty()) {
            onAdReady();
        } else {
            downloadAssets();
        }
    }

    public final void loadAd(@NotNull com.vungle.ads.internal.load.a adLoaderCallback) {
        Intrinsics.checkNotNullParameter(adLoaderCallback, "adLoaderCallback");
        this.adLoaderCallback = adLoaderCallback;
        this.loadStart = System.currentTimeMillis();
        this.sdkExecutors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.ads.internal.load.b
            @Override // java.lang.Runnable
            public final void run() {
                BaseAdLoader.m7880loadAd$lambda0(this.f54113a);
            }
        });
    }

    public final void onAdLoadFailed(@NotNull VungleError error) {
        com.vungle.ads.internal.load.a aVar;
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.notifySuccess.get() || !this.notifyFailed.compareAndSet(false, true) || (aVar = this.adLoaderCallback) == null) {
            return;
        }
        aVar.onFailure(error);
    }

    public abstract void onAdLoadReady();

    protected abstract void requestAd();

    public final void setAdvertisement$vungle_ads_release(@Nullable AdPayload adPayload) {
        this.advertisement = adPayload;
    }

    public final void setLogEntry$vungle_ads_release(@Nullable com.vungle.ads.internal.util.g gVar) {
        this.logEntry = gVar;
    }
}
