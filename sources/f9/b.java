package f9;

import android.content.Context;
import io.bidmachine.rendering.measurer.CompositeHtmlMeasurer;
import io.bidmachine.rendering.measurer.CompositeVideoMeasurer;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdElementType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import v9.v;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.rendering.a f54796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f54797b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f54798a;

        static {
            int[] iArr = new int[AdElementType.values().length];
            try {
                iArr[AdElementType.Mraid.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdElementType.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdElementType.Image.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdElementType.Label.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdElementType.Progress.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AdElementType.Countdown.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f54798a = iArr;
        }
    }

    public b(Context context, io.bidmachine.rendering.a repository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.f54796a = repository;
        this.f54797b = context.getApplicationContext();
    }

    public final f9.a a(Object assetsHolder, AdElementParams adElementParams, c adFormListener, io.bidmachine.rendering.internal.event.b eventCallback, io.bidmachine.rendering.internal.detector.brokencreative.a aVar) {
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(adElementParams, "adElementParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        switch (a.f54798a[adElementParams.getAdElementType().ordinal()]) {
            case 1:
                Context applicationContext = this.f54797b;
                Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                return new io.bidmachine.rendering.internal.adform.html.a(applicationContext, assetsHolder, this.f54796a, adElementParams, adFormListener, eventCallback, aVar, a(adElementParams.getMeasurerFactory(), adElementParams.getMeasurerParamsList()));
            case 2:
                Context applicationContext2 = this.f54797b;
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
                return new io.bidmachine.rendering.internal.adform.video.a(applicationContext2, assetsHolder, this.f54796a, adElementParams, adFormListener, eventCallback, aVar, b(adElementParams.getMeasurerFactory(), adElementParams.getMeasurerParamsList()));
            case 3:
                Context applicationContext3 = this.f54797b;
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "applicationContext");
                return new io.bidmachine.rendering.internal.adform.image.a(applicationContext3, assetsHolder, this.f54796a, adElementParams, adFormListener, eventCallback, aVar);
            case 4:
                Context applicationContext4 = this.f54797b;
                Intrinsics.checkNotNullExpressionValue(applicationContext4, "applicationContext");
                return new i9.a(applicationContext4, assetsHolder, this.f54796a, adElementParams, adFormListener, eventCallback, aVar);
            case 5:
                Context applicationContext5 = this.f54797b;
                Intrinsics.checkNotNullExpressionValue(applicationContext5, "applicationContext");
                return new j9.a(applicationContext5, assetsHolder, this.f54796a, adElementParams, adFormListener, eventCallback, aVar);
            case 6:
                Context applicationContext6 = this.f54797b;
                Intrinsics.checkNotNullExpressionValue(applicationContext6, "applicationContext");
                return new g9.a(applicationContext6, assetsHolder, this.f54796a, adElementParams, adFormListener, eventCallback, aVar);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final VideoMeasurer b(u9.b bVar, List list) {
        VideoMeasurer videoMeasurerCreateVideoMeasurer;
        if (bVar == null || list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v vVar = (v) it.next();
            try {
                videoMeasurerCreateVideoMeasurer = bVar.createVideoMeasurer(this.f54797b, vVar.getName(), vVar.getParameters());
            } catch (Throwable unused) {
                videoMeasurerCreateVideoMeasurer = null;
            }
            if (videoMeasurerCreateVideoMeasurer != null) {
                arrayList.add(videoMeasurerCreateVideoMeasurer);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new CompositeVideoMeasurer(arrayList);
    }

    public final HtmlMeasurer a(u9.b bVar, List list) {
        HtmlMeasurer htmlMeasurerCreateHtmlMeasurer;
        if (bVar == null || list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v vVar = (v) it.next();
            try {
                htmlMeasurerCreateHtmlMeasurer = bVar.createHtmlMeasurer(this.f54797b, vVar.getName(), vVar.getParameters());
            } catch (Throwable unused) {
                htmlMeasurerCreateHtmlMeasurer = null;
            }
            if (htmlMeasurerCreateHtmlMeasurer != null) {
                arrayList.add(htmlMeasurerCreateHtmlMeasurer);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new CompositeHtmlMeasurer(arrayList);
    }
}
