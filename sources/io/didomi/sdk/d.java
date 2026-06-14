package io.didomi.sdk;

import android.content.SharedPreferences;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.didomi.sdk.consent.model.ConsentStatus;
import io.didomi.sdk.models.AdditionalConsent;
import io.didomi.sdk.models.GoogleConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f65513e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final wl f65514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final dc f65515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f65516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final GoogleConfig f65517d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public d(@NotNull n0 configurationRepository, @NotNull wl vendorRepository, @NotNull dc purposeStatusRepository, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(purposeStatusRepository, "purposeStatusRepository");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f65514a = vendorRepository;
        this.f65515b = purposeStatusRepository;
        this.f65516c = sharedPreferences;
        this.f65517d = configurationRepository.b().a().n().c();
    }

    @Nullable
    public final String a() {
        return this.f65516c.getString("IABTCF_AddtlConsent", null);
    }

    public final void b() {
        GoogleConfig googleConfig;
        AdditionalConsent additionalConsent;
        if (!xl.a(this.f65514a) || (googleConfig = this.f65517d) == null || (additionalConsent = googleConfig.getAdditionalConsent()) == null) {
            return;
        }
        String positive = this.f65515b.b(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE) == ConsentStatus.ENABLE ? additionalConsent.getPositive() : additionalConsent.getNegative();
        if (positive == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = this.f65516c.edit();
            editorEdit.putString("IABTCF_AddtlConsent", positive);
            editorEdit.apply();
        } catch (Exception e10) {
            Log.e("Unable to store Google additional consent information to device", e10);
        }
    }
}
