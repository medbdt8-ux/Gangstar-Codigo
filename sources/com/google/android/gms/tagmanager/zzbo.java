package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzbo extends zzcf {
    zzbo() {
    }

    @Override // com.google.android.gms.tagmanager.zzcg
    public final String zzb(String str, Map map) {
        CustomVariableProvider customVariableProvider;
        if (zzbp.zzd.containsKey(str)) {
            customVariableProvider = (CustomVariableProvider) zzbp.zzd.get(str);
        } else {
            customVariableProvider = (CustomVariableProvider) zzbp.zzj(str, CustomVariableProvider.class);
            zzbp.zzd.put(str, customVariableProvider);
        }
        if (customVariableProvider != null) {
            return customVariableProvider.getValue(map);
        }
        return null;
    }

    @Override // com.google.android.gms.tagmanager.zzcg
    public final void zzc(String str, Map map) {
        CustomTagProvider customTagProvider;
        if (zzbp.zzc.containsKey(str)) {
            customTagProvider = (CustomTagProvider) zzbp.zzc.get(str);
        } else {
            customTagProvider = (CustomTagProvider) zzbp.zzj(str, CustomTagProvider.class);
            zzbp.zzc.put(str, customTagProvider);
        }
        if (customTagProvider != null) {
            customTagProvider.execute(map);
        }
    }
}
