package io.bidmachine;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.explorestack.protobuf.Timestamp;
import io.bidmachine.InstallInfoProvider;
import io.bidmachine.core.Logger;
import io.bidmachine.internal.InstallInfo;
import io.bidmachine.protobuf.sdk.App;
import io.bidmachine.utils.ProtoUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class InstallInfoProvider {

    @Nullable
    private InstallInfo installInfo;

    @NotNull
    private final AtomicBoolean isInitializeExecuted = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    final class Retriever {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f55422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InstallReferrerClient f55423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InstallInfoProvider f55424c;

        /* JADX INFO: Access modifiers changed from: private */
        final class a implements InstallReferrerStateListener {
            public a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void b(a this$0, int i10) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.onInstallReferrerSetupFinishedSync(i10);
            }

            @Override // com.android.installreferrer.api.InstallReferrerStateListener
            public void onInstallReferrerServiceDisconnected() {
            }

            @Override // com.android.installreferrer.api.InstallReferrerStateListener
            public void onInstallReferrerSetupFinished(final int i10) {
                new Thread(new j7.a() { // from class: io.bidmachine.g4
                    @Override // j7.a, ea.a
                    public final void onRun() {
                        InstallInfoProvider.Retriever.a.b(this.f56500a, i10);
                    }
                }).start();
            }

            public final void onInstallReferrerSetupFinishedSync(int i10) {
                if (i10 == 0) {
                    try {
                        Retriever retriever = Retriever.this;
                        InstallInfoProvider installInfoProvider = retriever.f55424c;
                        ReferrerDetails installReferrer = retriever.f55423b.getInstallReferrer();
                        Intrinsics.checkNotNullExpressionValue(installReferrer, "installReferrerClient.installReferrer");
                        InstallInfo installInfo = installInfoProvider.toInstallInfo(installReferrer);
                        if (!installInfo.isEmpty()) {
                            Retriever.this.f55424c.installInfo = installInfo;
                            k2.J(Retriever.this.f55422a, installInfo);
                        }
                    } catch (Throwable th) {
                        Logger.w(th);
                    }
                }
                Retriever.this.f55423b.endConnection();
            }
        }

        public Retriever(@NotNull InstallInfoProvider installInfoProvider, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f55424c = installInfoProvider;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            this.f55422a = applicationContext;
            InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(applicationContext).build();
            Intrinsics.checkNotNullExpressionValue(installReferrerClientBuild, "newBuilder(applicationCo…\n                .build()");
            this.f55423b = installReferrerClientBuild;
        }

        public final void retrieve() {
            try {
                this.f55423b.startConnection(new a());
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    private final InstallInfo createBySharedPreferences(Context context) {
        return new InstallInfo(k2.p(context), k2.q(context), k2.n(context), k2.l(context), k2.o(context), k2.m(context), k2.A(context));
    }

    private final Timestamp getInstallBeginServerTimestamp() {
        Long installBeginServerSec;
        InstallInfo installInfo = this.installInfo;
        if (installInfo == null || (installBeginServerSec = installInfo.getInstallBeginServerSec()) == null) {
            return null;
        }
        long jLongValue = installBeginServerSec.longValue();
        if (jLongValue > 0) {
            return ProtoUtils.secToTimestamp(jLongValue);
        }
        return null;
    }

    private final Timestamp getInstallBeginTimestamp() {
        Long installBeginSec;
        InstallInfo installInfo = this.installInfo;
        if (installInfo == null || (installBeginSec = installInfo.getInstallBeginSec()) == null) {
            return null;
        }
        long jLongValue = installBeginSec.longValue();
        if (jLongValue > 0) {
            return ProtoUtils.secToTimestamp(jLongValue);
        }
        return null;
    }

    private final Timestamp getInstallReferrerClickServerTimestamp() {
        Long installReferrerClickServerSec;
        InstallInfo installInfo = this.installInfo;
        if (installInfo == null || (installReferrerClickServerSec = installInfo.getInstallReferrerClickServerSec()) == null) {
            return null;
        }
        long jLongValue = installReferrerClickServerSec.longValue();
        if (jLongValue > 0) {
            return ProtoUtils.secToTimestamp(jLongValue);
        }
        return null;
    }

    private final Timestamp getInstallReferrerClickTimestamp() {
        Long installReferrerClickSec;
        InstallInfo installInfo = this.installInfo;
        if (installInfo == null || (installReferrerClickSec = installInfo.getInstallReferrerClickSec()) == null) {
            return null;
        }
        long jLongValue = installReferrerClickSec.longValue();
        if (jLongValue > 0) {
            return ProtoUtils.secToTimestamp(jLongValue);
        }
        return null;
    }

    private final String getInstallReferrerUrl() {
        String installReferrerUrl;
        InstallInfo installInfo = this.installInfo;
        if (installInfo == null || (installReferrerUrl = installInfo.getInstallReferrerUrl()) == null || installReferrerUrl.length() <= 0) {
            return null;
        }
        return installReferrerUrl;
    }

    private final String getInstallVersion() {
        String installVersion;
        InstallInfo installInfo = this.installInfo;
        if (installInfo == null || (installVersion = installInfo.getInstallVersion()) == null || installVersion.length() <= 0) {
            return null;
        }
        return installVersion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0(InstallInfoProvider this$0, Context context) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        new Retriever(this$0, context).retrieve();
    }

    private final Boolean isGooglePlayInstant() {
        InstallInfo installInfo = this.installInfo;
        if (installInfo != null) {
            return installInfo.isGooglePlayInstant();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InstallInfo toInstallInfo(ReferrerDetails referrerDetails) {
        return new InstallInfo(referrerDetails.getInstallReferrer(), referrerDetails.getInstallVersion(), Long.valueOf(referrerDetails.getReferrerClickTimestampSeconds()), Long.valueOf(referrerDetails.getInstallBeginTimestampSeconds()), Long.valueOf(referrerDetails.getReferrerClickTimestampServerSeconds()), Long.valueOf(referrerDetails.getInstallBeginTimestampServerSeconds()), Boolean.valueOf(referrerDetails.getGooglePlayInstantParam()));
    }

    public final /* synthetic */ void fill(App.Builder appBuilder) {
        Intrinsics.checkNotNullParameter(appBuilder, "appBuilder");
        String installReferrerUrl = getInstallReferrerUrl();
        if (installReferrerUrl != null) {
            appBuilder.setInstallReferrerUrl(installReferrerUrl);
        }
        String installVersion = getInstallVersion();
        if (installVersion != null) {
            appBuilder.setInstallVersion(installVersion);
        }
        Timestamp installReferrerClickTimestamp = getInstallReferrerClickTimestamp();
        if (installReferrerClickTimestamp != null) {
            appBuilder.setInstallReferrerClickTimestamp(installReferrerClickTimestamp);
        }
        Timestamp installBeginTimestamp = getInstallBeginTimestamp();
        if (installBeginTimestamp != null) {
            appBuilder.setInstallTime(installBeginTimestamp);
        }
        Timestamp installReferrerClickServerTimestamp = getInstallReferrerClickServerTimestamp();
        if (installReferrerClickServerTimestamp != null) {
            appBuilder.setInstallReferrerClickServerTimestamp(installReferrerClickServerTimestamp);
        }
        Timestamp installBeginServerTimestamp = getInstallBeginServerTimestamp();
        if (installBeginServerTimestamp != null) {
            appBuilder.setInstallBeginServerTimestamp(installBeginServerTimestamp);
        }
        Boolean boolIsGooglePlayInstant = isGooglePlayInstant();
        if (boolIsGooglePlayInstant != null) {
            appBuilder.setIsGooglePlayInstant(boolIsGooglePlayInstant.booleanValue());
        }
    }

    @WorkerThread
    public final void initialize(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.isInitializeExecuted.compareAndSet(false, true)) {
            InstallInfo installInfoCreateBySharedPreferences = createBySharedPreferences(context);
            this.installInfo = installInfoCreateBySharedPreferences;
            if (installInfoCreateBySharedPreferences == null || !installInfoCreateBySharedPreferences.isFilled()) {
                new Thread(new j7.a() { // from class: io.bidmachine.f4
                    @Override // j7.a, ea.a
                    public final void onRun() {
                        InstallInfoProvider.initialize$lambda$0(this.f56467a, context);
                    }
                }).start();
            }
        }
    }
}
