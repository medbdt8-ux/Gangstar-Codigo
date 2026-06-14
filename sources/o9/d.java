package o9;

import android.content.Context;
import android.net.Uri;
import io.bidmachine.iab.mraid.j;
import io.bidmachine.iab.utils.CommonLog;
import io.bidmachine.rendering.internal.w;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f80112c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f80113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f80114b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public d(j mraidNativeFeatureUrlParser, w pictureDownloader) {
        Intrinsics.checkNotNullParameter(mraidNativeFeatureUrlParser, "mraidNativeFeatureUrlParser");
        Intrinsics.checkNotNullParameter(pictureDownloader, "pictureDownloader");
        this.f80113a = mraidNativeFeatureUrlParser;
        this.f80114b = pictureDownloader;
    }

    @Override // o9.b
    public /* bridge */ /* synthetic */ void a(Context context, String str, f fVar) {
        super.a(context, str, fVar);
    }

    @Override // o9.b
    public boolean a(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual("storePicture", uri.getScheme());
    }

    @Override // o9.b
    public void a(Context context, Uri uri, f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri storePictureUri = this.f80113a.parseStorePictureUri(uri);
        if (storePictureUri == null) {
            CommonLog.e("MraidStorePictureDeeplinkProcessor", "processUrl (storePictureUri is null)", new Object[0]);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, fVar);
        } else {
            w wVar = this.f80114b;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            wVar.a(applicationContext, storePictureUri, fVar);
        }
    }
}
