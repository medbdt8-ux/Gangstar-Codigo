package io.bidmachine.rendering.internal.adform.html;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import f9.c;
import h9.g;
import io.bidmachine.iab.mraid.MraidPlacementType;
import io.bidmachine.rendering.a;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.internal.t;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MediaSource;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Utils;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.text.j;
import v9.b0;
import v9.c0;
import v9.e0;
import v9.r;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends f9.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f63574v = new b(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final HtmlMeasurer f63575t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private io.bidmachine.iab.mraid.b f63576u;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.html.a$a, reason: collision with other inner class name */
    private final class C0863a implements a.InterfaceC0862a {
        public C0863a() {
        }

        @Override // io.bidmachine.rendering.a.InterfaceC0862a, io.bidmachine.util.l
        public void onError(Error error) {
            Intrinsics.checkNotNullParameter(error, "error");
            a.this.a(error);
        }

        @Override // io.bidmachine.rendering.a.InterfaceC0862a, io.bidmachine.util.l
        public void onSuccess(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            a.this.P(result);
        }
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Object assetsHolder, io.bidmachine.rendering.a repository, AdElementParams adElementParams, c adFormListener, io.bidmachine.rendering.internal.event.b eventCallback, io.bidmachine.rendering.internal.detector.brokencreative.a aVar, HtmlMeasurer htmlMeasurer) {
        super(context, assetsHolder, repository, adElementParams, adFormListener, eventCallback, aVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(adElementParams, "adElementParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        this.f63575t = htmlMeasurer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        io.bidmachine.iab.mraid.b bVar = this$0.f63576u;
        if (bVar != null) {
            bVar.destroy();
        }
        this$0.f63576u = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(a this$0, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(viewGroup, "$viewGroup");
        io.bidmachine.iab.mraid.b bVar = this$0.f63576u;
        HtmlMeasurer htmlMeasurer = this$0.f63575t;
        if (htmlMeasurer == null || bVar == null) {
            return;
        }
        htmlMeasurer.onViewAddedToContainer(bVar.getWebView(), viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(a this$0, MraidPlacementType mraidPlacementType, String str, String preparedSource) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(preparedSource, "$preparedSource");
        try {
            Context contextU = this$0.u();
            List listF = this$0.F();
            c cVarS = this$0.s();
            io.bidmachine.rendering.internal.event.b eventCallback = this$0.p();
            Intrinsics.checkNotNullExpressionValue(eventCallback, "eventCallback");
            io.bidmachine.iab.mraid.b bVar = new io.bidmachine.iab.mraid.b(contextU, mraidPlacementType, str, null, listF, null, 1000L, new g(this$0, cVarS, eventCallback, this$0.f63575t));
            bVar.load(preparedSource);
            HtmlMeasurer htmlMeasurer = this$0.f63575t;
            if (htmlMeasurer != null) {
                htmlMeasurer.onViewCreated(bVar.getWebView());
            }
            this$0.f63576u = bVar;
        } catch (Throwable th) {
            n.b(th);
            this$0.a(Error.f64553b.create(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        io.bidmachine.iab.mraid.b bVar = this$0.f63576u;
        if (bVar != null) {
            bVar.closeExpanded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(final String str) {
        String strPrepareCreativeForMeasure;
        if (str == null || str.length() == 0) {
            a(new Error("Adm is null or empty"));
            return;
        }
        HtmlMeasurer htmlMeasurer = this.f63575t;
        if (htmlMeasurer != null && (strPrepareCreativeForMeasure = htmlMeasurer.prepareCreativeForMeasure(str)) != null) {
            str = strPrepareCreativeForMeasure;
        }
        Intrinsics.checkNotNullExpressionValue(str, "htmlMeasurer?.prepareCre…iveForMeasure(adm) ?: adm");
        final MraidPlacementType mraidPlacementTypeH = H();
        final String strG = G();
        UiUtils.onUiThread(new Runnable() { // from class: h9.d
            @Override // java.lang.Runnable
            public final void run() {
                io.bidmachine.rendering.internal.adform.html.a.M(this.f55041a, mraidPlacementTypeH, strG, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        io.bidmachine.iab.mraid.b bVar = this$0.f63576u;
        if (bVar != null) {
            bVar.show();
            this$0.B();
        }
    }

    private final void R(String str) {
        MediaSource mediaSourceFromUrl = MediaSource.f64633b.fromUrl(str);
        if (mediaSourceFromUrl != null) {
            w().getString(mediaSourceFromUrl, v(), new C0863a());
            return;
        }
        a(new Error("Invalid adm url (" + str + ')'));
    }

    @Override // f9.a
    public void B() {
        super.B();
        HtmlMeasurer htmlMeasurer = this.f63575t;
        if (htmlMeasurer != null) {
            htmlMeasurer.onShown();
        }
    }

    public final void b(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        HtmlMeasurer htmlMeasurer = this.f63575t;
        if (htmlMeasurer != null) {
            htmlMeasurer.onError(error);
        }
        s().a(this, error);
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void c() {
        b0 resource = h().getResource();
        c0 source = resource != null ? resource.getSource() : null;
        if (source == null) {
            P(h().getSource());
            return;
        }
        if (source instanceof r) {
            P(((r) source).getHtml());
            return;
        }
        if (source instanceof e0) {
            R((String) kotlin.collections.b0.firstOrNull((List) ((e0) source).getUrls()));
            return;
        }
        a(new Error("Invalid resource type (" + source.getClass().getSimpleName() + "), it should be HtmlResourceSource or UrlResourceSource"));
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void d() {
        UiUtils.onUiThread(new t() { // from class: h9.e
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.html.a.Q(this.f55045a);
            }
        });
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void m() {
        m mVar;
        io.bidmachine.iab.mraid.b bVar = this.f63576u;
        if (bVar != null) {
            bVar.handleRedirectView();
            mVar = m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            super.m();
        }
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void o() {
        UiUtils.onUiThread(new t() { // from class: h9.b
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.html.a.N(this.f55039a);
            }
        });
    }

    @Override // f9.a
    public View x() {
        return this.f63576u;
    }

    @Override // f9.a
    protected void z() {
        m mVar;
        HtmlMeasurer htmlMeasurer = this.f63575t;
        if (htmlMeasurer != null) {
            htmlMeasurer.destroy(new t() { // from class: h9.a
                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    io.bidmachine.rendering.internal.adform.html.a.O(this.f55038a);
                }
            });
            mVar = m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            E();
        }
    }

    public final void E() {
        UiUtils.onUiThread(new t() { // from class: h9.c
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.html.a.K(this.f55040a);
            }
        });
    }

    public final List F() {
        try {
            String customParam = h().getCustomParam("features");
            if (customParam != null && customParam.length() > 0) {
                List mutableList = kotlin.collections.b0.toMutableList((Collection) j.split$default((CharSequence) customParam, new String[]{","}, false, 0, 6, (Object) null));
                int size = mutableList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String str = (String) mutableList.get(i10);
                    int length = str.length() - 1;
                    int i11 = 0;
                    boolean z10 = false;
                    while (i11 <= length) {
                        boolean z11 = Intrinsics.compare((int) str.charAt(!z10 ? i11 : length), 32) <= 0;
                        if (z10) {
                            if (!z11) {
                                break;
                            }
                            length--;
                        } else if (z11) {
                            i11++;
                        } else {
                            z10 = true;
                        }
                    }
                    mutableList.set(i10, str.subSequence(i11, length + 1).toString());
                }
                return mutableList;
            }
        } catch (Exception unused) {
        }
        return kotlin.collections.b0.emptyList();
    }

    public final String G() {
        if (!h().getCustomParams().containsKey("base_url")) {
            return "https://localhost";
        }
        String customParam = h().getCustomParam("base_url");
        if (Utils.isUrlValid(customParam)) {
            return customParam;
        }
        return null;
    }

    public final MraidPlacementType H() {
        String customParam = h().getCustomParam("placement_type");
        if (Intrinsics.areEqual(customParam, com.vungle.ads.internal.b.TEMPLATE_TYPE_FULLSCREEN)) {
            return MraidPlacementType.INTERSTITIAL;
        }
        if (Intrinsics.areEqual(customParam, "view")) {
            return MraidPlacementType.INLINE;
        }
        return null;
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void a(final ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        UiUtils.onUiThread(new t() { // from class: h9.f
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.html.a.L(this.f55046a, viewGroup);
            }
        });
    }

    public final void a(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        HtmlMeasurer htmlMeasurer = this.f63575t;
        if (htmlMeasurer != null) {
            htmlMeasurer.onError(error);
        }
        s().c(this, error);
    }
}
