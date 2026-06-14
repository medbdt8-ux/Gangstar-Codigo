package io.bidmachine.ads.networks.mraid;

import android.content.Context;
import androidx.annotation.NonNull;
import io.bidmachine.Executable;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.mraid.n;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.rendering.view.PrivacySheetDialog;
import io.bidmachine.utils.IabUtils;

/* JADX INFO: loaded from: classes9.dex */
class f implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final aa.f f55762a;

    f(aa.f fVar) {
        this.f55762a = fVar;
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onCalendarEvent(@NonNull io.bidmachine.iab.mraid.m mVar, @NonNull String str, @NonNull final e7.d dVar) {
        this.f55762a.onAdClicked();
        UrlHandler.openCalendar(mVar.getContext(), str, new io.bidmachine.util.m() { // from class: io.bidmachine.ads.networks.mraid.d
            @Override // io.bidmachine.util.m
            public final void onExecute(Object obj) {
                dVar.clickHandled();
            }
        });
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onClose(@NonNull io.bidmachine.iab.mraid.m mVar) {
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onExpand(@NonNull io.bidmachine.iab.mraid.m mVar) {
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onExpired(@NonNull io.bidmachine.iab.mraid.m mVar, @NonNull IabError iabError) {
        this.f55762a.onAdExpired();
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onLoadFailed(@NonNull io.bidmachine.iab.mraid.m mVar, @NonNull IabError iabError) {
        this.f55762a.onAdLoadFailed(IabUtils.mapError(iabError));
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onLoaded(@NonNull io.bidmachine.iab.mraid.m mVar) {
        this.f55762a.onAdLoaded(mVar);
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onOpenPrivacySheet(@NonNull io.bidmachine.iab.mraid.m mVar, @NonNull final PrivacySheetParams privacySheetParams) {
        Utils.ifNotNull(Utils.findDialogContext(mVar.peekContext(), mVar), new Executable() { // from class: io.bidmachine.ads.networks.mraid.e
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                PrivacySheetDialog.show((Context) obj, privacySheetParams);
            }
        });
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onOpenUrl(@NonNull io.bidmachine.iab.mraid.m mVar, @NonNull String str, @NonNull final e7.d dVar) {
        this.f55762a.onAdClicked();
        UrlHandler.openUrl(mVar.getContext(), str, new io.bidmachine.util.m() { // from class: io.bidmachine.ads.networks.mraid.b
            @Override // io.bidmachine.util.m
            public final void onExecute(Object obj) {
                dVar.clickHandled();
            }
        });
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onPlayVideo(@NonNull io.bidmachine.iab.mraid.m mVar, @NonNull String str) {
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onShowFailed(@NonNull io.bidmachine.iab.mraid.m mVar, @NonNull IabError iabError) {
        this.f55762a.onAdShowFailed(IabUtils.mapError(iabError));
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onShown(@NonNull io.bidmachine.iab.mraid.m mVar) {
        this.f55762a.onAdShown();
    }

    @Override // io.bidmachine.iab.mraid.n
    public void onStorePicture(@NonNull io.bidmachine.iab.mraid.m mVar, @NonNull String str, @NonNull final e7.d dVar) {
        this.f55762a.onAdClicked();
        UrlHandler.storePicture(mVar.getContext(), str, new io.bidmachine.util.m() { // from class: io.bidmachine.ads.networks.mraid.c
            @Override // io.bidmachine.util.m
            public final void onExecute(Object obj) {
                dVar.clickHandled();
            }
        });
    }
}
