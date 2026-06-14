package com.google.android.gms.internal.gtm;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class zzgb implements zzgd {
    final /* synthetic */ zzge zza;

    zzgb(zzge zzgeVar) {
        this.zza = zzgeVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzgd
    public final AdvertisingIdClient.Info zza() {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(this.zza.zzj);
        } catch (GooglePlayServicesNotAvailableException e10) {
            this.zza.zze = false;
            zzhl.zzf("GooglePlayServicesNotAvailableException getting Advertising Id Info", e10);
            return null;
        } catch (GooglePlayServicesRepairableException e11) {
            zzhl.zzf("GooglePlayServicesRepairableException getting Advertising Id Info", e11);
            return null;
        } catch (IOException e12) {
            zzhl.zzf("IOException getting Ad Id Info", e12);
            return null;
        } catch (IllegalStateException e13) {
            zzhl.zzf("IllegalStateException getting Advertising Id Info", e13);
            return null;
        } catch (Exception e14) {
            zzhl.zzf("Unknown exception. Could not get the Advertising Id Info.", e14);
            return null;
        }
    }
}
