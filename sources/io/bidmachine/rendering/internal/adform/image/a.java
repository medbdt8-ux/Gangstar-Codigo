package io.bidmachine.rendering.internal.adform.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import f9.c;
import io.bidmachine.rendering.a;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MediaSource;
import kotlin.jvm.internal.Intrinsics;
import v9.b0;
import v9.c0;
import v9.e;
import v9.e0;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends f9.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ImageView f63578t;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.image.a$a, reason: collision with other inner class name */
    private final class C0864a implements a.InterfaceC0862a {
        public C0864a() {
        }

        @Override // io.bidmachine.rendering.a.InterfaceC0862a, io.bidmachine.util.l
        public void onError(Error error) {
            Intrinsics.checkNotNullParameter(error, "error");
        }

        @Override // io.bidmachine.rendering.a.InterfaceC0862a, io.bidmachine.util.l
        public void onSuccess(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            a.this.f63578t.setImageBitmap(bitmap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Object assetsHolder, io.bidmachine.rendering.a repository, AdElementParams adElementParams, c adFormListener, b eventCallback, io.bidmachine.rendering.internal.detector.brokencreative.a aVar) {
        super(context, assetsHolder, repository, adElementParams, adFormListener, eventCallback, aVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(adElementParams, "adElementParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        this.f63578t = new ImageView(context);
    }

    private final void E(MediaSource mediaSource) {
        if (mediaSource != null) {
            w().getImage(mediaSource, v(), new C0864a());
        }
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public /* bridge */ /* synthetic */ void a(ViewGroup viewGroup) {
        super.a(viewGroup);
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void c() {
        MediaSource.Companion companion = MediaSource.f64633b;
        E(companion.fromDefaultSettings(h().getPlaceholder()));
        s().b(this);
        b0 resource = h().getResource();
        c0 source = resource != null ? resource.getSource() : null;
        if (source == null) {
            E(companion.from(h().getSource()));
            return;
        }
        if (source instanceof e) {
            E(companion.fromBase64(((e) source).getBase64()));
            return;
        }
        if (source instanceof e0) {
            E(companion.fromUrls(((e0) source).getUrls()));
            return;
        }
        d("Invalid resource type (" + source.getClass().getSimpleName() + "), it should be Base64ResourceSource or UrlResourceSource");
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public /* bridge */ /* synthetic */ void o() {
        super.o();
    }

    @Override // f9.a
    public View x() {
        return this.f63578t;
    }
}
