package com.google.android.gms.games.internal.v2.appshortcuts;

import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.os.RemoteException;
import androidx.annotation.RequiresApi;
import androidx.core.content.pm.f;
import androidx.core.content.pm.m0;
import androidx.core.content.pm.x0;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.internal.games_v2.zzfk;
import com.google.android.gms.internal.games_v2.zzfw;
import com.google.android.gms.internal.games_v2.zzfz;
import com.google.android.gms.internal.games_v2.zzge;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(25)
final class zze extends zzg {
    private final Context zza;

    public zze(Context context) {
        super(null);
        this.zza = context.getApplicationContext();
    }

    static /* synthetic */ zzh zza(zzfz zzfzVar, zzfz zzfzVar2, Task task) throws Exception {
        return task.isSuccessful() ? (zzh) task.getResult() : zze(zzfzVar, zzfzVar2);
    }

    public static /* synthetic */ void zzb(zze zzeVar) {
        Task taskForResult;
        final ShortcutManager shortcutManagerA = x0.a(zzeVar.zza.getSystemService(m0.a()));
        if (shortcutManagerA == null) {
            return;
        }
        final zzs zzsVarZza = zzu.zza(zzeVar.zza, PlayGamesAppShortcutsActivity.class);
        final zzfz zzfzVarZzg = zzg(shortcutManagerA.getDynamicShortcuts());
        final zzfz zzfzVarZzg2 = zzg(shortcutManagerA.getPinnedShortcuts());
        if (zzsVarZza == null || zzsVarZza.zza() <= 0) {
            taskForResult = Tasks.forResult(zze(zzfzVarZzg, zzfzVarZzg2));
        } else {
            final zzr zzrVar = new zzr(zzeVar.zza);
            taskForResult = zzrVar.doRead(TaskApiCall.builder().setMethodKey(6744).setFeatures(com.google.android.gms.games.zzd.zzg).setAutoResolveMissingFeatures(false).run(new RemoteCall() { // from class: com.google.android.gms.games.internal.v2.appshortcuts.zzl
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.RemoteCall
                public final void accept(Object obj, Object obj2) throws RemoteException {
                    ((zzw) ((zzv) obj).getService()).zzd(new zzo(zzrVar, (TaskCompletionSource) obj2), zzsVarZza, zzfzVarZzg, zzfzVarZzg2);
                }
            }).build()).continueWith(zzge.zza(), new Continuation() { // from class: com.google.android.gms.games.internal.v2.appshortcuts.zzb
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return zze.zza(zzfzVarZzg, zzfzVarZzg2, task);
                }
            });
        }
        taskForResult.addOnSuccessListener(zzge.zza(), new OnSuccessListener() { // from class: com.google.android.gms.games.internal.v2.appshortcuts.zzc
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                zzh zzhVar = (zzh) obj;
                List listZzd = zzhVar.zzd();
                ShortcutManager shortcutManager = shortcutManagerA;
                if (listZzd != null && !listZzd.isEmpty()) {
                    shortcutManager.removeDynamicShortcuts(listZzd);
                }
                List listZza = zzhVar.zza();
                if (listZza != null && !listZza.isEmpty()) {
                    shortcutManager.addDynamicShortcuts(listZza);
                }
                List listZzb = zzhVar.zzb();
                if (listZzb != null && !listZzb.isEmpty()) {
                    shortcutManager.disableShortcuts(listZzb);
                }
                List listZzc = zzhVar.zzc();
                if (listZzc == null || listZzc.isEmpty()) {
                    return;
                }
                shortcutManager.enableShortcuts(listZzc);
            }
        });
    }

    private static zzh zze(zzfz zzfzVar, zzfz zzfzVar2) {
        return new zzh(zzf(zzfzVar), zzfz.zzg(), zzf(zzfzVar2), zzfz.zzg());
    }

    private static zzfz zzf(zzfz zzfzVar) {
        zzfw zzfwVar = new zzfw();
        int size = zzfzVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strZza = ((zzj) zzfzVar.get(i10)).zza();
            if (strZza != null) {
                zzfwVar.zza(strZza);
            }
        }
        return zzfwVar.zzb();
    }

    private static zzfz zzg(List list) {
        zzfw zzfwVar = new zzfw();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortcutInfo shortcutInfoA = f.a(it.next());
            if (!shortcutInfoA.isImmutable() && shortcutInfoA.getId().startsWith("PLAY_GAMES_SERVICES_")) {
                zzfwVar.zza(new zzj(shortcutInfoA.getId(), shortcutInfoA.getExtras(), Boolean.valueOf(shortcutInfoA.isPinned()), Boolean.valueOf(shortcutInfoA.isEnabled())));
            }
        }
        return zzfwVar.zzb();
    }

    @Override // com.google.android.gms.games.internal.v2.appshortcuts.zzg
    public final void zzc() {
        zzfk.zza();
        new Thread(new Runnable() { // from class: com.google.android.gms.games.internal.v2.appshortcuts.zzd
            @Override // java.lang.Runnable
            public final void run() {
                zze.zzb(this.zza);
            }
        }, "initialize-shortcuts").start();
    }
}
