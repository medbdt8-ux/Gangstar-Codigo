package io.bidmachine.measurer;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.iab.omid.library.appodeal.Omid;
import com.iab.omid.library.appodeal.adsession.Partner;
import io.bidmachine.BuildConfig;
import io.bidmachine.ExtraParamsManager;
import io.bidmachine.ProtoExtConstants;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.sdk.SDK;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class OMSDKSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f57156a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f57157b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Partner f57158c;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f57159a;

        a(Context context) {
            this.f57159a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (Omid.isActive()) {
                    return;
                }
                Omid.activate(this.f57159a);
                Omid.updateLastActivity();
                Partner unused = OMSDKSettings.f57158c = Partner.createPartner("Appodeal", BuildConfig.OMSDK_VERSION_NAME);
                OMSDKSettings.f57157b.set(true);
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    public static void fill(@NonNull SDK.Builder builder) {
        builder.setOmidpn("Appodeal");
        builder.setOmidpv(BuildConfig.OMSDK_VERSION_NAME);
    }

    public static void fillExtension(@NonNull Struct.Builder builder) {
        builder.putFields(ProtoExtConstants.Source.OMID_PN, Value.newBuilder().setStringValue("Appodeal").build());
        builder.putFields(ProtoExtConstants.Source.OMID_PV, Value.newBuilder().setStringValue(BuildConfig.OMSDK_VERSION_NAME).build());
    }

    @Nullable
    public static Partner getPartner() {
        return f57158c;
    }

    public static void initialize(@NonNull Context context) {
        if (f57156a.compareAndSet(false, true)) {
            Context applicationContext = context.getApplicationContext();
            if (ExtraParamsManager.get().getInternalDataRetriever(applicationContext).getBoolean("omsdk_disabled", false)) {
                return;
            }
            Utils.onUiThread(new a(applicationContext));
        }
    }

    public static boolean isInitialized() {
        return f57157b.get();
    }
}
