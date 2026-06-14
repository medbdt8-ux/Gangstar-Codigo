package io.bidmachine.rendering.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.CalendarContract;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.AnalyticsEvents;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.IntentUtils;
import io.bidmachine.util.Utils;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64244b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f64245a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public r() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.f64245a = executorServiceNewSingleThreadExecutor;
    }

    private final Intent b(Intent intent) {
        Intent flags = Intent.createChooser(intent, "").setFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(flags, "createChooser(intent, \"\"…t.FLAG_ACTIVITY_NEW_TASK)");
        return flags;
    }

    private final Intent c(io.bidmachine.iab.mraid.e eVar) {
        Intent intentPutExtra = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra("title", eVar.getDescription()).putExtra("beginTime", eVar.getStart().getTime());
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(Intent.ACTION_INS…CalendarEvent.start.time)");
        Date end = eVar.getEnd();
        if (end != null) {
            intentPutExtra.putExtra(SDKConstants.PARAM_END_TIME, end.getTime());
        }
        String summary = eVar.getSummary();
        if (summary != null) {
            intentPutExtra.putExtra("description", summary);
        }
        String location = eVar.getLocation();
        if (location != null) {
            intentPutExtra.putExtra("eventLocation", location);
        }
        String status = eVar.getStatus();
        int i10 = 0;
        if (status != null) {
            intentPutExtra.putExtra("eventStatus", Intrinsics.areEqual(status, "confirmed") ? 1 : Intrinsics.areEqual(status, AnalyticsEvents.PARAMETER_SHARE_OUTCOME_CANCELLED) ? 2 : 0);
        }
        String transparency = eVar.getTransparency();
        if (transparency != null) {
            if (Intrinsics.areEqual(transparency, "transparent")) {
                i10 = 1;
            } else if (!Intrinsics.areEqual(transparency, "opaque")) {
                i10 = 2;
            }
            intentPutExtra.putExtra("availability", i10);
        }
        String recurrence = eVar.getRecurrence();
        if (recurrence != null) {
            intentPutExtra.putExtra("rrule", recurrence);
        }
        return intentPutExtra;
    }

    private final void d(Context context, Intent intent, io.bidmachine.util.f fVar) {
        try {
            context.startActivity(intent);
            UiUtils.onUiThreadWithArgSafely(Boolean.TRUE, fVar);
        } catch (Exception e10) {
            n.b(e10);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(r this$0, Context applicationContext, Uri uri, io.bidmachine.util.f fVar) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(uri, "$uri");
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        this$0.h(applicationContext, uri, fVar);
    }

    private final void f(Context context, final Uri uri, final io.bidmachine.util.f fVar) {
        final Context applicationContext = context.getApplicationContext();
        this.f64245a.execute(new Runnable() { // from class: io.bidmachine.rendering.internal.q
            @Override // java.lang.Runnable
            public final void run() {
                r.e(this.f64240a, applicationContext, uri, fVar);
            }
        });
    }

    private final void g(Context context, io.bidmachine.iab.mraid.e eVar, io.bidmachine.util.f fVar) {
        d(context, b(c(eVar)), fVar);
    }

    private final void h(Context context, Uri uri, io.bidmachine.util.f fVar) {
        IntentUtils.findEndpointAndOpenUrl(context, uri.toString(), fVar);
    }

    public final void a(Context context, Uri uri, io.bidmachine.util.f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (uri == null) {
            n.a("IntentLauncher", "launch - Uri is null", new Object[0]);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, fVar);
        } else if (Utils.isHttpUri(uri)) {
            f(context, uri, fVar);
        } else if (uri.getScheme() != null) {
            UiUtils.onUiThreadWithArgSafely(Boolean.valueOf(IntentUtils.openUrl(context, uri.toString())), fVar);
        } else {
            n.a("IntentLauncher", "launch - Invalid uri: %s", uri);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, fVar);
        }
    }

    public final void a(Context context, io.bidmachine.iab.mraid.e mraidCalendarEvent, io.bidmachine.util.f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mraidCalendarEvent, "mraidCalendarEvent");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        g(applicationContext, mraidCalendarEvent, fVar);
    }
}
