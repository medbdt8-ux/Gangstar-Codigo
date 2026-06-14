package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.gtm.zzhj;
import com.google.android.gms.internal.gtm.zzji;

/* JADX INFO: loaded from: classes6.dex */
@DynamiteApi
public class TagManagerServiceProviderImpl extends zzcu {
    private static volatile zzji zza;

    @Override // com.google.android.gms.tagmanager.zzcv
    public zzhj getService(IObjectWrapper iObjectWrapper, zzcp zzcpVar, zzcg zzcgVar) throws RemoteException {
        zzji zzjiVar = zza;
        if (zzjiVar == null) {
            synchronized (TagManagerServiceProviderImpl.class) {
                try {
                    zzjiVar = zza;
                    if (zzjiVar == null) {
                        zzjiVar = new zzji((Context) ObjectWrapper.unwrap(iObjectWrapper), zzcpVar, zzcgVar);
                        zza = zzjiVar;
                    }
                } finally {
                }
            }
        }
        return zzjiVar;
    }
}
