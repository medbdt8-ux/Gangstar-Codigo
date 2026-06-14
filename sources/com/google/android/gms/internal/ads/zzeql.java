package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeql implements zzeya {
    private final zzeya zza;
    private final zzfgn zzb;
    private final Context zzc;
    private final zzcbj zzd;

    zzeql(zzeso zzesoVar, zzfgn zzfgnVar, Context context, zzcbj zzcbjVar) {
        this.zza = zzesoVar;
        this.zzb = zzfgnVar;
        this.zzc = context;
        this.zzd = zzcbjVar;
    }

    private final Insets zzd(float f10) {
        Window window;
        View decorView;
        WindowInsetsCompat rootWindowInsets;
        if (f10 == 0.0f) {
            return Insets.NONE;
        }
        Insets insets = Insets.NONE;
        if (Build.VERSION.SDK_INT >= 30) {
            WindowManager windowManager = (WindowManager) this.zzc.getSystemService("window");
            if (windowManager != null) {
                insets = Insets.toCompatInsets(windowManager.getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars() | WindowInsets.Type.captionBar()));
            }
        } else {
            Activity activityZzd = com.google.android.gms.ads.internal.zzt.zzg().zzd();
            if (activityZzd != null && (window = activityZzd.getWindow()) != null && (decorView = window.getDecorView()) != null && (rootWindowInsets = ViewCompat.getRootWindowInsets(decorView)) != null) {
                insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            }
        }
        return Insets.of((int) Math.ceil(insets.left / f10), (int) Math.ceil(insets.top / f10), (int) Math.ceil(insets.right / f10), (int) Math.ceil(insets.bottom / f10));
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        return zzgui.zzk(this.zza.zza(), new zzglu() { // from class: com.google.android.gms.internal.ads.zzeqk
            @Override // com.google.android.gms.internal.ads.zzglu
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzc((zzeyj) obj);
            }
        }, zzcbv.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 7;
    }

    final /* synthetic */ zzeqm zzc(zzeyj zzeyjVar) {
        String str;
        boolean z10;
        int i10;
        String strZzu;
        float f10;
        int i11;
        Insets insetsZzd;
        int i12;
        int i13;
        int i14;
        int i15;
        WindowManager windowManager;
        int iWidth;
        int iHeight;
        DisplayMetrics displayMetrics;
        zzfgn zzfgnVar = this.zzb;
        com.google.android.gms.ads.internal.client.zzr zzrVar = zzfgnVar.zzf;
        com.google.android.gms.ads.internal.client.zzr[] zzrVarArr = zzrVar.zzg;
        if (zzrVarArr != null) {
            boolean z11 = false;
            boolean z12 = false;
            str = null;
            z10 = false;
            for (com.google.android.gms.ads.internal.client.zzr zzrVar2 : zzrVarArr) {
                boolean z13 = zzrVar2.zzi;
                if (!z13 && !z11) {
                    str = zzrVar2.zza;
                    z11 = true;
                }
                if (z13) {
                    if (z12) {
                        z12 = true;
                    } else {
                        z12 = true;
                        z10 = true;
                    }
                }
                if (z11 && z12) {
                    break;
                }
            }
        } else {
            str = zzrVar.zza;
            z10 = zzrVar.zzi;
        }
        Context context = this.zzc;
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            i10 = 0;
            strZzu = null;
            f10 = 0.0f;
            i11 = 0;
        } else {
            zzcbj zzcbjVar = this.zzd;
            f10 = displayMetrics.density;
            i11 = displayMetrics.widthPixels;
            i10 = displayMetrics.heightPixels;
            strZzu = zzcbjVar.zzo().zzu();
        }
        Insets insetsZzd2 = (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzop)).booleanValue() || Build.VERSION.SDK_INT < 35) ? null : zzd(f10);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzoq)).booleanValue() || (i15 = Build.VERSION.SDK_INT) > 34 || i15 < 28 || (windowManager = (WindowManager) context.getSystemService("window")) == null) {
            insetsZzd = insetsZzd2;
            int i16 = i11;
            i12 = i10;
            i13 = i16;
        } else {
            if (i15 >= 30) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                iWidth = currentWindowMetrics.getBounds().width();
                iHeight = currentWindowMetrics.getBounds().height();
            } else {
                Point point = new Point();
                windowManager.getDefaultDisplay().getRealSize(point);
                iWidth = point.x;
                iHeight = point.y;
            }
            i12 = iHeight;
            i13 = iWidth;
            insetsZzd = zzd(f10);
        }
        StringBuilder sb2 = new StringBuilder();
        if (zzrVarArr != null) {
            boolean z14 = false;
            for (com.google.android.gms.ads.internal.client.zzr zzrVar3 : zzrVarArr) {
                if (zzrVar3.zzi) {
                    z14 = true;
                } else {
                    if (sb2.length() != 0) {
                        sb2.append("|");
                    }
                    int i17 = zzrVar3.zze;
                    if (i17 == -1) {
                        i17 = f10 != 0.0f ? (int) (zzrVar3.zzf / f10) : -1;
                    }
                    sb2.append(i17);
                    sb2.append("x");
                    int i18 = zzrVar3.zzb;
                    if (i18 == -2) {
                        i18 = f10 != 0.0f ? (int) (zzrVar3.zzc / f10) : -2;
                    }
                    sb2.append(i18);
                }
            }
            if (z14) {
                if (sb2.length() != 0) {
                    i14 = 0;
                    sb2.insert(0, "|");
                } else {
                    i14 = 0;
                }
                sb2.insert(i14, "320x50");
            }
        }
        return new zzeqm(zzrVar, str, z10, sb2.toString(), f10, i13, i12, strZzu, zzfgnVar.zzr, insetsZzd);
    }
}
