package o9;

import android.content.Context;
import android.net.Uri;
import io.bidmachine.iab.mraid.e;
import io.bidmachine.iab.mraid.j;
import io.bidmachine.iab.utils.CommonLog;
import io.bidmachine.rendering.internal.r;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f80109c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f80110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f80111b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public c(j mraidNativeFeatureUrlParser, r intentLauncher) {
        Intrinsics.checkNotNullParameter(mraidNativeFeatureUrlParser, "mraidNativeFeatureUrlParser");
        Intrinsics.checkNotNullParameter(intentLauncher, "intentLauncher");
        this.f80110a = mraidNativeFeatureUrlParser;
        this.f80111b = intentLauncher;
    }

    @Override // o9.b
    public /* bridge */ /* synthetic */ void a(Context context, String str, f fVar) {
        super.a(context, str, fVar);
    }

    @Override // o9.b
    public boolean a(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual("calendar", uri.getScheme());
    }

    @Override // o9.b
    public void a(Context context, Uri uri, f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        e calendarEvent = this.f80110a.parseCalendarEvent(uri);
        if (calendarEvent == null) {
            CommonLog.e("MraidCalendarDeeplinkProcessor", "processUrl (mraidCalendarEvent is null)", new Object[0]);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, fVar);
        } else {
            this.f80111b.a(context, calendarEvent, fVar);
        }
    }
}
