package io.bidmachine.analytics.internal.l;

import android.content.Context;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import io.bidmachine.analytics.internal.g.e;
import io.bidmachine.analytics.internal.i.a;
import io.bidmachine.analytics.internal.j.a;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.l;
import kotlin.m;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends io.bidmachine.analytics.internal.j.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0802a f56020j = new C0802a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f56021h = "isimp";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f56022i;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.l.a$a, reason: collision with other inner class name */
    public static final class C0802a {
        public /* synthetic */ C0802a(l lVar) {
            this();
        }

        private C0802a() {
        }
    }

    public static final class b implements ImpressionDataListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.bidmachine.analytics.internal.h.b f56023a;

        public b(io.bidmachine.analytics.internal.h.b bVar) {
            this.f56023a = bVar;
        }

        public void onImpressionSuccess(ImpressionData impressionData) {
            if (impressionData == null) {
                return;
            }
            try {
                Result.a aVar = Result.f77513a;
                JSONObject allData = impressionData.getAllData();
                if (allData == null || allData.length() <= 0) {
                    this.f56023a.a(new e("isimp", e.a.MONITOR_NO_CONTENT, null, 4, null));
                    return;
                }
                try {
                    this.f56023a.a(io.bidmachine.analytics.internal.a.e.a(allData));
                } catch (Throwable th) {
                    this.f56023a.a(new e("isimp", e.a.MONITOR_BAD_CONTENT, io.bidmachine.analytics.internal.a.e.a(th)));
                }
                Result.m8231constructorimpl(m.f77947a);
            } catch (Throwable th2) {
                Result.a aVar2 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public String a() {
        return this.f56021h;
    }

    @Override // io.bidmachine.analytics.internal.j.a
    public a.EnumC0800a c(Map map) {
        String string;
        String upperCase;
        Object obj = map.get("adFormat");
        if (obj == null || (string = obj.toString()) == null || (upperCase = string.toUpperCase(Locale.US)) == null) {
            return null;
        }
        int iHashCode = upperCase.hashCode();
        if (iHashCode == -1466654086) {
            if (upperCase.equals("NATIVEAD")) {
                return a.EnumC0800a.NATIVE;
            }
            return null;
        }
        if (iHashCode == -1372958932) {
            if (upperCase.equals("INTERSTITIAL")) {
                return a.EnumC0800a.INTERSTITIAL;
            }
            return null;
        }
        if (iHashCode == 1666382058) {
            if (upperCase.equals("REWARDED_VIDEO")) {
                return a.EnumC0800a.REWARDED;
            }
            return null;
        }
        if (iHashCode == 1951953708 && upperCase.equals(com.ironsource.mediationsdk.l.f38098a)) {
            return a.EnumC0800a.BANNER;
        }
        return null;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void d(Context context) {
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void e(Context context) {
        b bVar = this.f56022i;
        if (bVar != null) {
            IronSource.removeImpressionDataListener(bVar);
        }
    }

    @Override // io.bidmachine.analytics.internal.j.a, io.bidmachine.analytics.internal.h.d
    public void f(Context context) {
        super.f(context);
        b bVar = this.f56022i;
        if (bVar != null) {
            IronSource.addImpressionDataListener(bVar);
        }
    }

    @Override // io.bidmachine.analytics.internal.h.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(a.C0799a c0799a) {
        super.b(c0799a);
        this.f56022i = new b(this);
    }

    @Override // io.bidmachine.analytics.internal.j.a
    public a.b b(Map map) {
        Object obj;
        String string;
        Float fA = io.bidmachine.analytics.internal.a.b.a(map.get("revenue"));
        if (fA == null || (obj = map.get("adNetwork")) == null || (string = obj.toString()) == null) {
            return null;
        }
        return new a.b(null, 0, fA, string, null, false, 51, null);
    }
}
