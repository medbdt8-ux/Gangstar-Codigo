package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.kpadplayer.sdk.consent.ConsentUtil;
import io.didomi.sdk.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface h8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f65957a = a.f65958a;

    public static final class b {
        public static void a(@NotNull h8 h8Var, @NotNull SharedPreferences sharedPreferences) {
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        }

        @SuppressLint({"UseKtx"})
        public static void a(@NotNull h8 h8Var, @NotNull n0 configurationRepository, @NotNull SharedPreferences sharedPreferences) {
            Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            int iA = o.a(configurationRepository.b());
            int i10 = sharedPreferences.getInt("IABTCF_CmpSdkID", -1);
            boolean z10 = i10 == -1 || !(i10 == iA || i10 == 7 || i10 == sharedPreferences.getInt("Didomi_Custom_CMPID", -1));
            boolean z11 = sharedPreferences.getInt("IABTCF_CmpSdkVersion", -1) != 1;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (z10 || z11) {
                if (z10) {
                    a aVar = h8.f65957a;
                    Intrinsics.checkNotNull(editorEdit);
                    aVar.a(editorEdit, iA);
                }
                if (z11) {
                    editorEdit.putInt("IABTCF_CmpSdkVersion", 1);
                }
            }
            editorEdit.putBoolean("IABTCF_EnableAdvertiserConsentMode", configurationRepository.b().c().b().a().d());
            editorEdit.apply();
            h8Var.b(sharedPreferences);
        }

        public static void a(@NotNull h8 h8Var, @NotNull SharedPreferences sharedPreferences, boolean z10) {
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt(ConsentUtil.IABTCF_gdprApplies, 0);
            editorEdit.apply();
        }
    }

    @Nullable
    String a(@NotNull SharedPreferences sharedPreferences);

    void a(@NotNull SharedPreferences sharedPreferences, @NotNull r0 r0Var);

    void a(@NotNull SharedPreferences sharedPreferences, boolean z10);

    @SuppressLint({"UseKtx"})
    void a(@NotNull n0 n0Var, @NotNull SharedPreferences sharedPreferences);

    void b(@NotNull SharedPreferences sharedPreferences);

    int getVersion();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f65958a = new a();

        private a() {
        }

        @SuppressLint({"UseKtx"})
        public final void a(@NotNull n appConfiguration, @NotNull SharedPreferences sharedPreferences, @NotNull d8 vendorList) {
            Intrinsics.checkNotNullParameter(appConfiguration, "appConfiguration");
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            Intrinsics.checkNotNullParameter(vendorList, "vendorList");
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Intrinsics.checkNotNull(editorEdit);
            a(editorEdit, o.a(appConfiguration));
            n.a.b.C0906a c0906aD = appConfiguration.a().n().d();
            if (c0906aD.b() && c0906aD.c()) {
                editorEdit.putInt("IABTCF_PolicyVersion", vendorList.getTcfPolicyVersion());
            }
            editorEdit.apply();
        }

        public final void a(@NotNull SharedPreferences.Editor sharedPreferencesEditor, int i10) {
            Intrinsics.checkNotNullParameter(sharedPreferencesEditor, "sharedPreferencesEditor");
            sharedPreferencesEditor.putInt("IABTCF_CmpSdkID", i10);
            if (i10 != 7) {
                sharedPreferencesEditor.putInt("Didomi_Custom_CMPID", i10);
            }
        }
    }
}
