package io.bidmachine.ads.networks.mraid;

import android.content.Context;
import androidx.annotation.NonNull;
import io.bidmachine.Executable;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.mraid.MraidInterstitial;
import io.bidmachine.measurer.MraidOMSDKAdMeasurer;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.rendering.view.PrivacySheetDialog;
import io.bidmachine.utils.IabUtils;

/* JADX INFO: loaded from: classes9.dex */
class l implements io.bidmachine.iab.mraid.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f55776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final aa.i f55777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MraidOMSDKAdMeasurer f55778c;

    l(Context context, aa.i iVar, MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer) {
        this.f55776a = context;
        this.f55777b = iVar;
        this.f55778c = mraidOMSDKAdMeasurer;
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onCalendarEvent(@NonNull MraidInterstitial mraidInterstitial, @NonNull String str, @NonNull final e7.d dVar) {
        this.f55777b.onAdClicked();
        UrlHandler.openCalendar(this.f55776a, str, new io.bidmachine.util.m() { // from class: io.bidmachine.ads.networks.mraid.k
            @Override // io.bidmachine.util.m
            public final void onExecute(Object obj) {
                dVar.clickHandled();
            }
        });
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onClose(@NonNull MraidInterstitial mraidInterstitial) {
        if (mraidInterstitial.isShown()) {
            MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer = this.f55778c;
            if (mraidOMSDKAdMeasurer != null) {
                mraidOMSDKAdMeasurer.destroy();
            }
            this.f55777b.onAdFinished();
        }
        this.f55777b.onAdClosed();
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onExpired(@NonNull MraidInterstitial mraidInterstitial, @NonNull IabError iabError) {
        this.f55777b.onAdExpired();
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onLoadFailed(@NonNull MraidInterstitial mraidInterstitial, @NonNull IabError iabError) {
        this.f55777b.onAdLoadFailed(IabUtils.mapError(iabError));
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onLoaded(@NonNull MraidInterstitial mraidInterstitial) {
        this.f55777b.onAdLoaded();
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onOpenPrivacySheet(@NonNull MraidInterstitial mraidInterstitial, @NonNull final PrivacySheetParams privacySheetParams) {
        Context contextPeekContext = mraidInterstitial.peekContext();
        if (contextPeekContext == null) {
            contextPeekContext = this.f55776a;
        }
        Utils.ifNotNull(Utils.findDialogContext(contextPeekContext), new Executable() { // from class: io.bidmachine.ads.networks.mraid.j
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                PrivacySheetDialog.show((Context) obj, privacySheetParams);
            }
        });
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onOpenUrl(@NonNull MraidInterstitial mraidInterstitial, @NonNull String str, @NonNull final e7.d dVar) {
        this.f55777b.onAdClicked();
        UrlHandler.openUrl(this.f55776a, str, new io.bidmachine.util.m() { // from class: io.bidmachine.ads.networks.mraid.h
            @Override // io.bidmachine.util.m
            public final void onExecute(Object obj) {
                dVar.clickHandled();
            }
        });
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onPlayVideo(@NonNull MraidInterstitial mraidInterstitial, @NonNull String str) {
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onShowFailed(@NonNull MraidInterstitial mraidInterstitial, @NonNull IabError iabError) {
        this.f55777b.onAdShowFailed(IabUtils.mapError(iabError));
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onShown(@NonNull MraidInterstitial mraidInterstitial) {
        this.f55777b.onAdShown();
    }

    @Override // io.bidmachine.iab.mraid.f
    public void onStorePicture(@NonNull MraidInterstitial mraidInterstitial, @NonNull String str, @NonNull final e7.d dVar) {
        this.f55777b.onAdClicked();
        UrlHandler.storePicture(this.f55776a, str, new io.bidmachine.util.m() { // from class: io.bidmachine.ads.networks.mraid.i
            @Override // io.bidmachine.util.m
            public final void onExecute(Object obj) {
                dVar.clickHandled();
            }
        });
    }
}
