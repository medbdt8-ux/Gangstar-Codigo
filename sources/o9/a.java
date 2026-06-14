package o9;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import io.bidmachine.iab.utils.CommonLog;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.util.Utils;
import io.bidmachine.util.f;
import io.bidmachine.util.g;
import io.bidmachine.util.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements o9.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1096a f80102b = new C1096a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f80103a = new g();

    /* JADX INFO: renamed from: o9.a$a, reason: collision with other inner class name */
    public static final class C1096a {
        public /* synthetic */ C1096a(l lVar) {
            this();
        }

        private C1096a() {
        }
    }

    private static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f80104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f80105b;

        public b(Uri baseUri, f fVar) {
            Intrinsics.checkNotNullParameter(baseUri, "baseUri");
            this.f80104a = baseUri;
            this.f80105b = fVar;
        }

        public void a(boolean z10) {
            if (z10) {
                UrlHandler.track$bidmachine_android_sdk_bi_3_5_0(this.f80104a.getQueryParameter("fallbackTrackingUrl"));
            }
            UiUtils.onUiThreadWithArgSafely(Boolean.valueOf(z10), this.f80105b);
        }

        @Override // io.bidmachine.util.f
        public /* bridge */ /* synthetic */ void execute(Object obj) {
            a(((Boolean) obj).booleanValue());
        }

        @Override // io.bidmachine.util.f
        public /* bridge */ /* synthetic */ boolean executeSafely(@Nullable Object obj) {
            return super.executeSafely(obj);
        }
    }

    private static final class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f80106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f80107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f80108c;

        public c(Context context, Uri baseUri, f fVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(baseUri, "baseUri");
            this.f80106a = baseUri;
            this.f80107b = fVar;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            this.f80108c = applicationContext;
        }

        public void a(boolean z10) {
            if (z10) {
                UrlHandler.track$bidmachine_android_sdk_bi_3_5_0(this.f80106a.getQueryParameter("primaryTrackingUrl"));
                UiUtils.onUiThreadWithArgSafely(Boolean.TRUE, this.f80107b);
                return;
            }
            String queryParameter = this.f80106a.getQueryParameter("fallbackUrl");
            if (queryParameter == null || queryParameter.length() == 0) {
                UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, this.f80107b);
                return;
            }
            Uri validUri = Utils.getValidUri(queryParameter);
            if (validUri == null) {
                UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, this.f80107b);
            } else {
                UrlHandler.openBrowser(this.f80108c, validUri, new b(this.f80106a, this.f80107b));
            }
        }

        @Override // io.bidmachine.util.f
        public /* bridge */ /* synthetic */ void execute(Object obj) {
            a(((Boolean) obj).booleanValue());
        }

        @Override // io.bidmachine.util.f
        public /* bridge */ /* synthetic */ boolean executeSafely(@Nullable Object obj) {
            return super.executeSafely(obj);
        }
    }

    @Override // o9.b
    public /* bridge */ /* synthetic */ void a(Context context, String str, f fVar) {
        super.a(context, str, fVar);
    }

    @Override // o9.b
    public boolean a(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual("bmlink", uri.getScheme());
    }

    @Override // o9.b
    public void a(Context context, Uri uri, f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("primaryUrl");
        if (TextUtils.isEmpty(queryParameter)) {
            CommonLog.e("BMDeeplinkProcessor", "processUrl (primaryUrl is null or empty)", new Object[0]);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, fVar);
            return;
        }
        Uri validUri = Utils.getValidUri(queryParameter);
        if (validUri == null) {
            CommonLog.e("BMDeeplinkProcessor", "processUrl (primaryUri is null)", new Object[0]);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, fVar);
        } else {
            if (Intrinsics.areEqual(uri.getHost(), "inlineinstalls")) {
                g gVar = this.f80103a;
                Context topActivity = o.f64994a.getTopActivity();
                if (topActivity == null) {
                    topActivity = context;
                }
                UiUtils.onUiThreadWithArgSafely(Boolean.valueOf(gVar.open(topActivity, validUri)), new c(context, uri, fVar));
                return;
            }
            UrlHandler.openBrowser(context, validUri, new c(context, uri, fVar));
        }
    }
}
