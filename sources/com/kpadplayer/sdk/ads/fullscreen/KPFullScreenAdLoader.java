package com.kpadplayer.sdk.ads.fullscreen;

import android.app.Activity;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.KPAdCallback;
import com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NotImplementedError;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class KPFullScreenAdLoader {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private String TAG;

    @NotNull
    private ConcurrentHashMap<String, WeakReference<KPFullScreenAd>> adInstances = new ConcurrentHashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final String generateInstanceIdFromString(@NotNull String key) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(key, "key");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = key.getBytes(c.f78271b);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] hash = messageDigest.digest(bytes);
            Intrinsics.checkNotNullExpressionValue(hash, "hash");
            return n.joinToString$default(hash, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (oc.l) new oc.l() { // from class: com.kpadplayer.sdk.ads.fullscreen.KPFullScreenAdLoader$Companion$generateInstanceIdFromString$1
                @NotNull
                public final CharSequence invoke(byte b10) {
                    String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
                    return str;
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).byteValue());
                }
            }, 30, (Object) null);
        }

        private Companion() {
        }
    }

    public KPFullScreenAdLoader() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "javaClass.simpleName");
        this.TAG = simpleName;
    }

    private final void loadNewAdInstance(Activity activity, String str, String str2, KPAdCallback<KPFullScreenAd> kPAdCallback) {
        KPFullScreenAd newAdInstance = getNewAdInstance(activity, str, str2);
        setInternalListeners$default(this, newAdInstance, kPAdCallback, false, 4, null);
        this.adInstances.put(str, new WeakReference<>(newAdInstance));
        newAdInstance.load$kpadplayer_sdk_androidNativeRelease();
    }

    private final void removeAdInstance(String str) {
        KPFullScreenAd kPFullScreenAd;
        WeakReference<KPFullScreenAd> weakReferenceRemove = this.adInstances.remove(str);
        if (weakReferenceRemove == null || (kPFullScreenAd = weakReferenceRemove.get()) == null) {
            return;
        }
        kPFullScreenAd.destroy$kpadplayer_sdk_androidNativeRelease();
    }

    private final List<FullScreenAdManager.IOnInterstitialEventListener> setInternalListeners(final KPFullScreenAd kPFullScreenAd, final KPAdCallback<KPFullScreenAd> kPAdCallback, boolean z10) {
        List<FullScreenAdManager.IOnInterstitialEventListener> internalFullScreenEventListener$kpadplayer_sdk_androidNativeRelease = kPFullScreenAd.setInternalFullScreenEventListener$kpadplayer_sdk_androidNativeRelease(new FullScreenAdManager.IOnInterstitialEventListener() { // from class: com.kpadplayer.sdk.ads.fullscreen.KPFullScreenAdLoader$setInternalListeners$previousCallbacks$1
            @Override // com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager.IOnInterstitialEventListener
            public void onAdFailedToShow(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                kPAdCallback.onAdFailedToShow(kPFullScreenAd, error);
            }

            @Override // com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager.IOnInterstitialEventListener
            public void onAdImpression() {
                kPAdCallback.onAdImpression(kPFullScreenAd);
            }

            @Override // com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager.IOnInterstitialEventListener
            public void onAdLoaded() {
                kPAdCallback.onAdLoaded(kPFullScreenAd);
            }

            @Override // com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager.IOnInterstitialEventListener
            public void onAdShown() {
                kPAdCallback.onAdShown(kPFullScreenAd);
            }

            @Override // com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager.IOnInterstitialEventListener
            public void onClosed() {
                kPAdCallback.onAdClosed(kPFullScreenAd);
            }

            @Override // com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager.IOnInterstitialEventListener
            public void onErrorReceived(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                throw new NotImplementedError("An operation is not implemented: KP Not yet implemented");
            }

            @Override // com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager.IOnInterstitialEventListener
            public void onFailedToLoad(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                kPAdCallback.onAdFailedToLoad(error);
            }
        }, z10);
        if (kPFullScreenAd.isRewarded()) {
            kPFullScreenAd.setRewardedEventListener$kpadplayer_sdk_androidNativeRelease(new FullScreenAdManager.IOnInterstitialRewardedEventListener() { // from class: com.kpadplayer.sdk.ads.fullscreen.KPFullScreenAdLoader.setInternalListeners.1
                @Override // com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager.IOnInterstitialRewardedEventListener
                public void onRewardReceived() {
                    ((KPRewardedAdCallback) kPAdCallback).onRewardReceived(kPFullScreenAd);
                }
            });
        }
        return internalFullScreenEventListener$kpadplayer_sdk_androidNativeRelease;
    }

    static /* synthetic */ List setInternalListeners$default(KPFullScreenAdLoader kPFullScreenAdLoader, KPFullScreenAd kPFullScreenAd, KPAdCallback kPAdCallback, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setInternalListeners");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return kPFullScreenAdLoader.setInternalListeners(kPFullScreenAd, kPAdCallback, z10);
    }

    public final void clearActivitySession(int i10) {
        KPFullScreenAd kPFullScreenAd;
        Set<String> setKeySet = this.adInstances.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "adInstances.keys");
        Iterator<String> it = setKeySet.iterator();
        while (it.hasNext()) {
            WeakReference<KPFullScreenAd> weakReference = this.adInstances.get(it.next());
            if (weakReference != null && (kPFullScreenAd = weakReference.get()) != null && i10 == kPFullScreenAd.getContextId$kpadplayer_sdk_androidNativeRelease()) {
                removeAdInstance(kPFullScreenAd.getInstanceId());
            }
        }
    }

    @NotNull
    protected abstract KPFullScreenAd getNewAdInstance(@NotNull Activity activity, @NotNull String str, @NotNull String str2);

    @NotNull
    protected final String getTAG() {
        return this.TAG;
    }

    protected final synchronized void loadFullScreenAd(@NotNull Activity activity, @NotNull String instanceId, @NotNull String rtbResponse, @NotNull KPAdCallback<KPFullScreenAd> callback) {
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(rtbResponse, "rtbResponse");
            Intrinsics.checkNotNullParameter(callback, "callback");
            WeakReference<KPFullScreenAd> weakReference = this.adInstances.get(instanceId);
            KPFullScreenAd kPFullScreenAd = null;
            if ((weakReference != null ? weakReference.get() : null) != null) {
                kPFullScreenAd = weakReference.get();
            }
            if (kPFullScreenAd == null || kPFullScreenAd.isClosed$kpadplayer_sdk_androidNativeRelease()) {
                removeAdInstance(instanceId);
                loadNewAdInstance(activity, instanceId, rtbResponse, callback);
            } else if (kPFullScreenAd.isLoading$kpadplayer_sdk_androidNativeRelease()) {
                List<FullScreenAdManager.IOnInterstitialEventListener> internalListeners = setInternalListeners(kPFullScreenAd, callback, true);
                if (internalListeners != null) {
                    Iterator<T> it = internalListeners.iterator();
                    while (it.hasNext()) {
                        ((FullScreenAdManager.IOnInterstitialEventListener) it.next()).onFailedToLoad(new KPError(KPError.Type.newerLoadRequest));
                    }
                }
            } else if (kPFullScreenAd.isLoaded()) {
                setInternalListeners$default(this, kPFullScreenAd, callback, false, 4, null);
                callback.onAdLoaded(kPFullScreenAd);
            } else if (kPFullScreenAd.isShowing$kpadplayer_sdk_androidNativeRelease()) {
                this.adInstances.remove(instanceId);
                loadNewAdInstance(activity, instanceId, rtbResponse, callback);
            } else {
                callback.onAdFailedToLoad(new KPError(KPError.Type.instanceAlreadyLoading));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void resetSession() {
        this.adInstances = new ConcurrentHashMap<>();
    }

    protected final void setTAG(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.TAG = str;
    }
}
