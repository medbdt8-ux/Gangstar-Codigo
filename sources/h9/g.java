package h9;

import android.webkit.WebView;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.mraid.MraidOrientationProperties;
import io.bidmachine.iab.mraid.b;
import io.bidmachine.iab.mraid.k;
import io.bidmachine.iab.mraid.l;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements b.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.adform.html.a f55048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f9.c f55049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.event.b f55050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HtmlMeasurer f55051d;

    public g(io.bidmachine.rendering.internal.adform.html.a htmlAdForm, f9.c adFormListener, io.bidmachine.rendering.internal.event.b eventCallback, HtmlMeasurer htmlMeasurer) {
        Intrinsics.checkNotNullParameter(htmlAdForm, "htmlAdForm");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        this.f55048a = htmlAdForm;
        this.f55049b = adFormListener;
        this.f55050c = eventCallback;
        this.f55051d = htmlMeasurer;
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public boolean ignoreExpandUrl(io.bidmachine.iab.mraid.b mraidAdView) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        return true;
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onCalendarEventIntention(io.bidmachine.iab.mraid.b mraidAdView, String url) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(url, "url");
        onOpenUrlIntention(mraidAdView, url);
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onChangeOrientationIntention(io.bidmachine.iab.mraid.b mraidAdView, MraidOrientationProperties mraidOrientationProperties) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(mraidOrientationProperties, "mraidOrientationProperties");
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onCloseIntention(io.bidmachine.iab.mraid.b mraidAdView) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        this.f55050c.onClose();
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public boolean onExpandIntention(io.bidmachine.iab.mraid.b mraidAdView, WebView webView, MraidOrientationProperties mraidOrientationProperties, boolean z10) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(webView, "webView");
        return true;
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onExpanded(io.bidmachine.iab.mraid.b mraidAdView) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        this.f55050c.e();
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onMraidAdViewExpired(io.bidmachine.iab.mraid.b mraidAdView, IabError iabError) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(iabError, "iabError");
        f9.c cVar = this.f55049b;
        io.bidmachine.rendering.internal.adform.html.a aVar = this.f55048a;
        String message = iabError.getMessage();
        Intrinsics.checkNotNullExpressionValue(message, "iabError.message");
        cVar.b(aVar, new Error(message));
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onMraidAdViewLoadFailed(io.bidmachine.iab.mraid.b mraidAdView, IabError iabError) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(iabError, "iabError");
        io.bidmachine.rendering.internal.adform.html.a aVar = this.f55048a;
        String message = iabError.getMessage();
        Intrinsics.checkNotNullExpressionValue(message, "iabError.message");
        aVar.a(new Error(message));
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onMraidAdViewPageLoaded(io.bidmachine.iab.mraid.b mraidAdView, String url, WebView webView, boolean z10) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(webView, "webView");
        HtmlMeasurer htmlMeasurer = this.f55051d;
        if (htmlMeasurer != null) {
            htmlMeasurer.onViewReady(webView);
        }
        this.f55049b.b(this.f55048a);
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onMraidAdViewShowFailed(io.bidmachine.iab.mraid.b mraidAdView, IabError iabError) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(iabError, "iabError");
        io.bidmachine.rendering.internal.adform.html.a aVar = this.f55048a;
        String message = iabError.getMessage();
        Intrinsics.checkNotNullExpressionValue(message, "iabError.message");
        aVar.b(new Error(message));
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onMraidAdViewShown(io.bidmachine.iab.mraid.b mraidAdView) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onMraidLoadedIntention(io.bidmachine.iab.mraid.b mraidAdView) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onOpenPrivacySheet(io.bidmachine.iab.mraid.b mraidAdView, PrivacySheetParams privacySheetParams) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(privacySheetParams, "privacySheetParams");
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onOpenUrlIntention(io.bidmachine.iab.mraid.b mraidAdView, String url) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(url, "url");
        HtmlMeasurer htmlMeasurer = this.f55051d;
        if (htmlMeasurer != null) {
            htmlMeasurer.onClicked();
        }
        this.f55050c.a(url);
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onPlayVideoIntention(io.bidmachine.iab.mraid.b mraidAdView, String url) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public boolean onResizeIntention(io.bidmachine.iab.mraid.b mraidAdView, WebView webView, k mraidResizeProperties, l mraidScreenMetrics) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(mraidResizeProperties, "mraidResizeProperties");
        Intrinsics.checkNotNullParameter(mraidScreenMetrics, "mraidScreenMetrics");
        return false;
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onStorePictureIntention(io.bidmachine.iab.mraid.b mraidAdView, String url) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        Intrinsics.checkNotNullParameter(url, "url");
        onOpenUrlIntention(mraidAdView, url);
    }

    @Override // io.bidmachine.iab.mraid.b.d
    public void onSyncCustomCloseIntention(io.bidmachine.iab.mraid.b mraidAdView, boolean z10) {
        Intrinsics.checkNotNullParameter(mraidAdView, "mraidAdView");
        this.f55050c.onUseCustomClose(z10);
    }
}
