package com.moloco.sdk.internal.unity_bridge.internal;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityLoadCallback;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityShowCallback;
import com.moloco.sdk.internal.unity_bridge.internal.a;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.InterstitialAdShowListener;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sa.c f49526a = new sa.c(0, 1, null);

    /* JADX INFO: renamed from: com.moloco.sdk.internal.unity_bridge.internal.a$a, reason: collision with other inner class name */
    public static final class C0622a implements AdLoad.Listener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f49528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterstitialAd f49529c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Handler f49530d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ MolocoUnityLoadCallback f49531e;

        public C0622a(String str, InterstitialAd interstitialAd, Handler handler, MolocoUnityLoadCallback molocoUnityLoadCallback) {
            this.f49528b = str;
            this.f49529c = interstitialAd;
            this.f49530d = handler;
            this.f49531e = molocoUnityLoadCallback;
        }

        public static final void a(MolocoUnityLoadCallback molocoUnityLoadCallback, String str) {
            molocoUnityLoadCallback.onAdLoadSuccess(str);
        }

        @Override // com.moloco.sdk.publisher.AdLoad.Listener
        public void onAdLoadFailed(final MolocoAdError molocoAdError) {
            Intrinsics.checkNotNullParameter(molocoAdError, "molocoAdError");
            Handler handler = this.f49530d;
            final MolocoUnityLoadCallback molocoUnityLoadCallback = this.f49531e;
            final String str = this.f49528b;
            handler.post(new Runnable() { // from class: com.moloco.sdk.internal.unity_bridge.internal.f
                @Override // java.lang.Runnable
                public final void run() {
                    a.C0622a.a(molocoUnityLoadCallback, str, molocoAdError);
                }
            });
        }

        @Override // com.moloco.sdk.publisher.AdLoad.Listener
        public void onAdLoadSuccess(MolocoAd molocoAd) {
            Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
            a.this.f49526a.put(this.f49528b, this.f49529c);
            Handler handler = this.f49530d;
            final MolocoUnityLoadCallback molocoUnityLoadCallback = this.f49531e;
            final String str = this.f49528b;
            handler.post(new Runnable() { // from class: com.moloco.sdk.internal.unity_bridge.internal.g
                @Override // java.lang.Runnable
                public final void run() {
                    a.C0622a.a(molocoUnityLoadCallback, str);
                }
            });
        }

        public static final void a(MolocoUnityLoadCallback molocoUnityLoadCallback, String str, MolocoAdError molocoAdError) {
            molocoUnityLoadCallback.onAdLoadFailed(str, molocoAdError.toString());
        }
    }

    public static final class b implements InterstitialAdShowListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Handler f49532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MolocoUnityShowCallback f49533b;

        public b(Handler handler, MolocoUnityShowCallback molocoUnityShowCallback) {
            this.f49532a = handler;
            this.f49533b = molocoUnityShowCallback;
        }

        public static final void a(MolocoUnityShowCallback molocoUnityShowCallback, MolocoAdError molocoAdError) {
            molocoUnityShowCallback.onAdShowFailed(molocoAdError.getAdUnitId(), molocoAdError.toString());
        }

        public static final void b(MolocoUnityShowCallback molocoUnityShowCallback, MolocoAd molocoAd) {
            molocoUnityShowCallback.onAdHidden(molocoAd.getAdUnitId());
        }

        public static final void c(MolocoUnityShowCallback molocoUnityShowCallback, MolocoAd molocoAd) {
            molocoUnityShowCallback.onAdShowSuccess(molocoAd.getAdUnitId());
        }

        @Override // com.moloco.sdk.publisher.AdShowListener
        public void onAdClicked(final MolocoAd molocoAd) {
            Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
            Handler handler = this.f49532a;
            final MolocoUnityShowCallback molocoUnityShowCallback = this.f49533b;
            handler.post(new Runnable() { // from class: com.moloco.sdk.internal.unity_bridge.internal.j
                @Override // java.lang.Runnable
                public final void run() {
                    a.b.a(molocoUnityShowCallback, molocoAd);
                }
            });
        }

        @Override // com.moloco.sdk.publisher.AdShowListener
        public void onAdHidden(final MolocoAd molocoAd) {
            Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
            Handler handler = this.f49532a;
            final MolocoUnityShowCallback molocoUnityShowCallback = this.f49533b;
            handler.post(new Runnable() { // from class: com.moloco.sdk.internal.unity_bridge.internal.h
                @Override // java.lang.Runnable
                public final void run() {
                    a.b.b(molocoUnityShowCallback, molocoAd);
                }
            });
        }

        @Override // com.moloco.sdk.publisher.AdShowListener
        public void onAdShowFailed(final MolocoAdError molocoAdError) {
            Intrinsics.checkNotNullParameter(molocoAdError, "molocoAdError");
            Handler handler = this.f49532a;
            final MolocoUnityShowCallback molocoUnityShowCallback = this.f49533b;
            handler.post(new Runnable() { // from class: com.moloco.sdk.internal.unity_bridge.internal.i
                @Override // java.lang.Runnable
                public final void run() {
                    a.b.a(molocoUnityShowCallback, molocoAdError);
                }
            });
        }

        @Override // com.moloco.sdk.publisher.AdShowListener
        public void onAdShowSuccess(final MolocoAd molocoAd) {
            Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
            Handler handler = this.f49532a;
            final MolocoUnityShowCallback molocoUnityShowCallback = this.f49533b;
            handler.post(new Runnable() { // from class: com.moloco.sdk.internal.unity_bridge.internal.k
                @Override // java.lang.Runnable
                public final void run() {
                    a.b.c(molocoUnityShowCallback, molocoAd);
                }
            });
        }

        public static final void a(MolocoUnityShowCallback molocoUnityShowCallback, MolocoAd molocoAd) {
            molocoUnityShowCallback.onAdClicked(molocoAd.getAdUnitId());
        }
    }

    public final void a(@NotNull String mediation, @NotNull final String adUnitId, @NotNull final String bidResponse, @NotNull final MolocoUnityLoadCallback unityLoadCallback) {
        Intrinsics.checkNotNullParameter(mediation, "mediation");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
        Intrinsics.checkNotNullParameter(unityLoadCallback, "unityLoadCallback");
        final Handler handlerA = a();
        Moloco.createInterstitial$default(new MediationInfo(mediation), adUnitId, null, new p() { // from class: com.moloco.sdk.internal.unity_bridge.internal.d
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return a.a(handlerA, this, adUnitId, bidResponse, unityLoadCallback, (InterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
            }
        }, 4, null);
    }

    public static final m a(Handler handler, a aVar, final String str, String str2, final MolocoUnityLoadCallback molocoUnityLoadCallback, InterstitialAd interstitialAd, final MolocoAdError.AdCreateError adCreateError) {
        if (adCreateError != null) {
            handler.post(new Runnable() { // from class: com.moloco.sdk.internal.unity_bridge.internal.b
                @Override // java.lang.Runnable
                public final void run() {
                    a.a(molocoUnityLoadCallback, str, adCreateError);
                }
            });
            return m.f77947a;
        }
        Intrinsics.checkNotNull(interstitialAd, "null cannot be cast to non-null type com.moloco.sdk.publisher.InterstitialAd");
        aVar.a(interstitialAd, str, str2, handler, molocoUnityLoadCallback);
        return m.f77947a;
    }

    public static final void a(MolocoUnityLoadCallback molocoUnityLoadCallback, String str, MolocoAdError.AdCreateError adCreateError) {
        molocoUnityLoadCallback.onAdLoadFailed(str, adCreateError.toString());
    }

    public final void a(@NotNull final String adUnitId, @NotNull final MolocoUnityShowCallback callback) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Handler handlerA = a();
        InterstitialAd interstitialAd = (InterstitialAd) this.f49526a.get(adUnitId);
        if (interstitialAd != null && interstitialAd.isLoaded()) {
            interstitialAd.show(new b(handlerA, callback));
            return;
        }
        if (interstitialAd != null) {
            interstitialAd.destroy();
        }
        handlerA.post(new Runnable() { // from class: com.moloco.sdk.internal.unity_bridge.internal.e
            @Override // java.lang.Runnable
            public final void run() {
                a.a(callback, adUnitId);
            }
        });
    }

    public static final void a(MolocoUnityShowCallback molocoUnityShowCallback, String str) {
        molocoUnityShowCallback.onAdShowFailed(str, "Ad cannot be shown as it was not loaded");
    }

    public final void a(InterstitialAd interstitialAd, final String str, String str2, Handler handler, final MolocoUnityLoadCallback molocoUnityLoadCallback) {
        InterstitialAd interstitialAd2 = (InterstitialAd) this.f49526a.get(str);
        if (interstitialAd2 != null) {
            if (interstitialAd2.isLoaded()) {
                handler.post(new Runnable() { // from class: com.moloco.sdk.internal.unity_bridge.internal.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.a(molocoUnityLoadCallback, str);
                    }
                });
                return;
            }
            interstitialAd2.destroy();
        }
        interstitialAd.load(str2, new C0622a(str, interstitialAd, handler, molocoUnityLoadCallback));
    }

    public static final void a(MolocoUnityLoadCallback molocoUnityLoadCallback, String str) {
        molocoUnityLoadCallback.onAdLoadSuccess(str);
    }

    public final Handler a() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            return new Handler(looperMyLooper);
        }
        throw new IllegalStateException("Can't create handler inside thread " + Thread.currentThread() + " that has not called Looper.prepare()");
    }
}
