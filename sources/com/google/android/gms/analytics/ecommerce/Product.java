package com.google.android.gms.analytics.ecommerce;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.analytics.zzd;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@VisibleForTesting
public class Product {
    Map<String, String> zza = new HashMap();

    @RecentlyNonNull
    public Product setBrand(@RecentlyNonNull String str) {
        zzb("br", str);
        return this;
    }

    @RecentlyNonNull
    public Product setCategory(@RecentlyNonNull String str) {
        zzb(DownloadCommon.DOWNLOAD_REPORT_CANCEL, str);
        return this;
    }

    @RecentlyNonNull
    public Product setCouponCode(@RecentlyNonNull String str) {
        zzb("cc", str);
        return this;
    }

    @RecentlyNonNull
    public Product setCustomDimension(int i10, @RecentlyNonNull String str) {
        zzb(zzd.zzc(i10), str);
        return this;
    }

    @RecentlyNonNull
    public Product setCustomMetric(int i10, int i11) {
        zzb(zzd.zzf(i10), Integer.toString(i11));
        return this;
    }

    @RecentlyNonNull
    public Product setId(@RecentlyNonNull String str) {
        zzb("id", str);
        return this;
    }

    @RecentlyNonNull
    public Product setName(@RecentlyNonNull String str) {
        zzb("nm", str);
        return this;
    }

    @RecentlyNonNull
    public Product setPosition(int i10) {
        zzb("ps", Integer.toString(i10));
        return this;
    }

    @RecentlyNonNull
    public Product setPrice(double d10) {
        zzb("pr", Double.toString(d10));
        return this;
    }

    @RecentlyNonNull
    public Product setQuantity(int i10) {
        zzb(DownloadCommon.DOWNLOAD_REPORT_QUERY_TIMEOUT, Integer.toString(i10));
        return this;
    }

    @RecentlyNonNull
    public Product setVariant(@RecentlyNonNull String str) {
        zzb("va", str);
        return this;
    }

    @RecentlyNonNull
    public String toString() {
        return zzj.zzb(this.zza);
    }

    @RecentlyNonNull
    public final Map<String, String> zza(@RecentlyNonNull String str) {
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : this.zza.entrySet()) {
            String strValueOf = String.valueOf(str);
            String strValueOf2 = String.valueOf(entry.getKey());
            map.put(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf), entry.getValue());
        }
        return map;
    }

    final void zzb(String str, String str2) {
        Preconditions.checkNotNull(str, "Name should be non-null");
        this.zza.put(str, str2);
    }
}
