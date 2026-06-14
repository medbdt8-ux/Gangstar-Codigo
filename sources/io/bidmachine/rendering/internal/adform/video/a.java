package io.bidmachine.rendering.internal.adform.video;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import io.bidmachine.rendering.a;
import io.bidmachine.rendering.internal.adform.video.a;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.internal.t;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MediaSource;
import io.bidmachine.rendering.utils.UiUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import l9.c;
import v9.b0;
import v9.c0;
import v9.e0;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends f9.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final VideoMeasurer f63580t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private l9.b f63581u;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.video.a$a, reason: collision with other inner class name */
    public final class C0865a implements c {
        public C0865a() {
        }

        @Override // l9.c
        public void a(l9.b player, Error error) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(error, "error");
            a.this.b(error);
        }

        @Override // l9.c
        public void b(l9.b player, Error error) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(error, "error");
            a.this.a(error);
        }

        @Override // l9.c
        public void c(l9.b player) {
            Intrinsics.checkNotNullParameter(player, "player");
            VideoMeasurer videoMeasurer = a.this.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaPaused();
            }
            a.this.p().g();
        }

        @Override // l9.c
        public void d(l9.b player) {
            Intrinsics.checkNotNullParameter(player, "player");
            VideoMeasurer videoMeasurer = a.this.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaSkipped();
            }
            a.this.p().d();
        }

        @Override // l9.c
        public void e(l9.b player) {
            Intrinsics.checkNotNullParameter(player, "player");
            VideoMeasurer videoMeasurer = a.this.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaThirdQuartile();
            }
            a.this.p().c();
        }

        @Override // l9.c
        public void f(l9.b player) {
            Intrinsics.checkNotNullParameter(player, "player");
            VideoMeasurer videoMeasurer = a.this.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onViewReady(player.n());
            }
            a.this.s().b(a.this);
        }

        @Override // l9.c
        public void g(l9.b player) {
            Intrinsics.checkNotNullParameter(player, "player");
            VideoMeasurer videoMeasurer = a.this.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaStarted(player.g(), player.getVolume());
            }
            a.this.p().l();
        }

        @Override // l9.c
        public void h(l9.b player) {
            Intrinsics.checkNotNullParameter(player, "player");
            VideoMeasurer videoMeasurer = a.this.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaMidpoint();
            }
            a.this.p().i();
        }

        @Override // l9.c
        public void i(l9.b player) {
            Intrinsics.checkNotNullParameter(player, "player");
            VideoMeasurer videoMeasurer = a.this.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaCompleted();
            }
            a.this.p().a();
        }

        @Override // l9.c
        public void a(l9.b player) {
            Intrinsics.checkNotNullParameter(player, "player");
            VideoMeasurer videoMeasurer = a.this.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaFirstQuartile();
            }
            a.this.p().k();
        }

        @Override // l9.c
        public void b(l9.b player) {
            Intrinsics.checkNotNullParameter(player, "player");
            a.this.B();
            VideoMeasurer videoMeasurer = a.this.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaResumed();
            }
            a.this.p().b();
        }

        @Override // l9.c
        public void a(l9.b player, long j10) {
            Intrinsics.checkNotNullParameter(player, "player");
            a.this.p().a(player.g(), j10);
        }

        @Override // l9.c
        public void a(l9.b player, float f10) {
            Intrinsics.checkNotNullParameter(player, "player");
            VideoMeasurer videoMeasurer = a.this.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaVolumeChanged(f10);
            }
        }

        @Override // l9.c
        public void a(l9.b player, boolean z10) {
            Intrinsics.checkNotNullParameter(player, "player");
            View viewJ = a.this.j();
            Integer numValueOf = viewJ != null ? Integer.valueOf(viewJ.getId()) : null;
            if (z10) {
                a.this.p().b(numValueOf);
            } else {
                a.this.p().a(numValueOf);
            }
        }
    }

    public final class b implements a.InterfaceC0862a {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(a this$0, Uri uri) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(uri, "$uri");
            try {
                l9.b bVar = this$0.f63581u;
                if (bVar != null) {
                    bVar.a(uri);
                    bVar.prepare();
                }
            } catch (Throwable th) {
                n.b(th);
                this$0.a(Error.f64553b.create(th));
            }
        }

        @Override // io.bidmachine.rendering.a.InterfaceC0862a, io.bidmachine.util.l
        public void onError(Error error) {
            Intrinsics.checkNotNullParameter(error, "error");
            a.this.a(error);
        }

        @Override // io.bidmachine.rendering.a.InterfaceC0862a, io.bidmachine.util.l
        public void onSuccess(final Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            final a aVar = a.this;
            UiUtils.onUiThread(new Runnable() { // from class: k9.k
                @Override // java.lang.Runnable
                public final void run() {
                    a.b.b(aVar, uri);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Object assetsHolder, io.bidmachine.rendering.a repository, AdElementParams adElementParams, f9.c adFormListener, io.bidmachine.rendering.internal.event.b eventCallback, io.bidmachine.rendering.internal.detector.brokencreative.a aVar, VideoMeasurer videoMeasurer) {
        super(context, assetsHolder, repository, adElementParams, adFormListener, eventCallback, aVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(adElementParams, "adElementParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        this.f63580t = videoMeasurer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(a this$0, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(viewGroup, "$viewGroup");
        l9.b bVar = this$0.f63581u;
        VideoMeasurer videoMeasurer = this$0.f63580t;
        if (videoMeasurer == null || bVar == null) {
            return;
        }
        videoMeasurer.onViewAddedToContainer(bVar.n(), viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(a this$0, Integer num) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l9.b bVar = this$0.f63581u;
        if (bVar != null) {
            bVar.b(num);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(a this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            l9.b bVarA = io.bidmachine.rendering.internal.adform.video.player.c.a(this$0.u(), str);
            bVarA.a(this$0.new C0865a());
            VideoMeasurer videoMeasurer = this$0.f63580t;
            if (videoMeasurer != null) {
                videoMeasurer.onViewCreated(bVarA.n());
            }
            this$0.f63581u = bVarA;
        } catch (Throwable th) {
            n.b(th);
            this$0.a(Error.f64553b.create(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(a this$0, Integer num) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l9.b bVar = this$0.f63581u;
        if (bVar != null) {
            bVar.a(num);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l9.b bVar = this$0.f63581u;
        if (bVar != null) {
            bVar.a();
        }
        this$0.f63581u = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l9.b bVar = this$0.f63581u;
        if (bVar != null) {
            bVar.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l9.b bVar = this$0.f63581u;
        if (bVar != null) {
            bVar.play();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l9.b bVar = this$0.f63581u;
        if (bVar != null) {
            bVar.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l9.b bVar = this$0.f63581u;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // f9.a
    public void B() {
        super.B();
        VideoMeasurer videoMeasurer = this.f63580t;
        if (videoMeasurer != null) {
            videoMeasurer.onShown();
        }
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void d() {
        UiUtils.onUiThread(new t() { // from class: k9.i
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.video.a.V(this.f77480a);
            }
        });
    }

    @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.d0
    public void e() {
        UiUtils.onUiThread(new t() { // from class: k9.b
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.video.a.X(this.f77470a);
            }
        });
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void f() {
        super.f();
        UiUtils.onUiThread(new t() { // from class: k9.g
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.video.a.U(this.f77477a);
            }
        });
    }

    @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.a0
    public void k() {
        UiUtils.onUiThread(new t() { // from class: k9.j
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.video.a.W(this.f77481a);
            }
        });
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public /* bridge */ /* synthetic */ void o() {
        super.o();
    }

    @Override // f9.a
    public View x() {
        l9.b bVar = this.f63581u;
        if (bVar != null) {
            return bVar.n();
        }
        return null;
    }

    @Override // f9.a
    public void y() {
        super.y();
        VideoMeasurer videoMeasurer = this.f63580t;
        if (videoMeasurer != null) {
            videoMeasurer.onClicked();
        }
    }

    @Override // f9.a
    protected void z() {
        m mVar;
        VideoMeasurer videoMeasurer = this.f63580t;
        if (videoMeasurer != null) {
            videoMeasurer.destroy(new t() { // from class: k9.f
                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    io.bidmachine.rendering.internal.adform.video.a.T(this.f77476a);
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
        UiUtils.onUiThread(new t() { // from class: k9.c
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.video.a.S(this.f77471a);
            }
        });
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void c() {
        b0 resource = h().getResource();
        List<String> listListOf = null;
        c0 source = resource != null ? resource.getSource() : null;
        if (source == null) {
            String source2 = h().getSource();
            if (source2 != null) {
                listListOf = kotlin.collections.b0.listOf(source2);
            }
        } else if (source instanceof e0) {
            listListOf = ((e0) source).getUrls();
        } else {
            d("Invalid resource type (" + source.getClass().getSimpleName() + "), it should be UrlResourceSource");
        }
        MediaSource mediaSourceFromUrls = MediaSource.f64633b.fromUrls(listListOf == null ? kotlin.collections.b0.emptyList() : listListOf);
        if (mediaSourceFromUrls != null) {
            final String customParam = mediaSourceFromUrls.getDeliveryType() == MediaSource.DeliveryType.STREAM ? "exo" : h().getCustomParam("player");
            UiUtils.onUiThread(new Runnable() { // from class: k9.a
                @Override // java.lang.Runnable
                public final void run() {
                    io.bidmachine.rendering.internal.adform.video.a.Q(this.f77468a, customParam);
                }
            });
            w().getVideo(mediaSourceFromUrls, v(), new b());
        } else {
            a(new Error("Invalid adm url (" + listListOf + ')'));
        }
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void a(final ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        UiUtils.onUiThread(new t() { // from class: k9.d
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.video.a.O(this.f77472a, viewGroup);
            }
        });
    }

    @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.v
    public void b(final Integer num) {
        UiUtils.onUiThread(new t() { // from class: k9.e
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.video.a.P(this.f77474a, num);
            }
        });
    }

    @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.v
    public void a(final Integer num) {
        UiUtils.onUiThread(new t() { // from class: k9.h
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                io.bidmachine.rendering.internal.adform.video.a.R(this.f77478a, num);
            }
        });
    }

    @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.m
    public void b() {
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Error error) {
        VideoMeasurer videoMeasurer = this.f63580t;
        if (videoMeasurer != null) {
            videoMeasurer.onError(error);
        }
        s().c(this, error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Error error) {
        VideoMeasurer videoMeasurer = this.f63580t;
        if (videoMeasurer != null) {
            videoMeasurer.onError(error);
        }
        s().a(this, error);
    }
}
