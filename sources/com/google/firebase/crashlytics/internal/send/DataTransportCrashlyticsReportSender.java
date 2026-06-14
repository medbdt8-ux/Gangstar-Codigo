package com.google.firebase.crashlytics.internal.send;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.common.OnDemandCounter;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public class DataTransportCrashlyticsReportSender {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CrashlyticsReportJsonTransform f29480c = new CrashlyticsReportJsonTransform();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f29481d = c("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f29482e = c("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final y1.a f29483f = new y1.a() { // from class: com.google.firebase.crashlytics.internal.send.a
        @Override // y1.a
        public final Object apply(Object obj) {
            return DataTransportCrashlyticsReportSender.b((CrashlyticsReport) obj);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReportQueue f29484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y1.a f29485b;

    DataTransportCrashlyticsReportSender(ReportQueue reportQueue, y1.a aVar) {
        this.f29484a = reportQueue;
        this.f29485b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] b(CrashlyticsReport crashlyticsReport) {
        return f29480c.reportToJson(crashlyticsReport).getBytes(Charset.forName("UTF-8"));
    }

    private static String c(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str.length() + str2.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            sb2.append(str.charAt(i10));
            if (str2.length() > i10) {
                sb2.append(str2.charAt(i10));
            }
        }
        return sb2.toString();
    }

    public static DataTransportCrashlyticsReportSender create(Context context, SettingsProvider settingsProvider, OnDemandCounter onDemandCounter) {
        TransportRuntime.initialize(context);
        y1.c cVarNewFactory = TransportRuntime.getInstance().newFactory(new CCTDestination(f29481d, f29482e));
        Encoding encodingOf = Encoding.of("json");
        y1.a aVar = f29483f;
        return new DataTransportCrashlyticsReportSender(new ReportQueue(cVarNewFactory.getTransport("FIREBASE_CRASHLYTICS_REPORT", CrashlyticsReport.class, encodingOf, aVar), settingsProvider.getSettingsSync(), onDemandCounter), aVar);
    }

    @NonNull
    public Task<CrashlyticsReportWithSessionId> enqueueReport(@NonNull CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, boolean z10) {
        return this.f29484a.i(crashlyticsReportWithSessionId, z10).getTask();
    }
}
