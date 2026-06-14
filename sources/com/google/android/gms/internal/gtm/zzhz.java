package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.RoomMasterTable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.ironsource.C3411b4;
import com.ironsource.Dc;
import com.ironsource.N6;
import com.kpadplayer.general.utils.ConstantDef;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJDeviceNetworkKt;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
public final class zzhz {
    private final Context zza;
    private final String zzb;
    private final zzqg zzc;
    private final com.google.android.gms.tagmanager.zzcp zzd;
    private final com.google.android.gms.tagmanager.zzcg zze;
    private final zzib zzf;
    private final zzre zzg;
    private final zzre zzh;
    private final Set<String> zzi;
    private int zzj;
    private zznt zzk;
    private zzgx zzl;
    private final zzhy zzm;

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    public zzhz(Context context, String str, zzqg zzqgVar, zzqp zzqpVar, com.google.android.gms.tagmanager.zzcp zzcpVar, com.google.android.gms.tagmanager.zzcg zzcgVar) {
        zzib zzibVar = new zzib();
        this.zzf = zzibVar;
        zzre zzreVar = new zzre(new HashMap(50));
        this.zzg = zzreVar;
        zzre zzreVar2 = new zzre(new HashMap(10));
        this.zzh = zzreVar2;
        this.zzi = new HashSet();
        zzht zzhtVar = new zzht(this);
        this.zzm = zzhtVar;
        Preconditions.checkNotNull(zzqgVar, "Internal Error: Container resource cannot be null");
        Preconditions.checkNotNull(zzqpVar, "Internal Error: Runtime resource cannot be null");
        Preconditions.checkNotEmpty(str, "Internal Error: ContainerId cannot be empty");
        Preconditions.checkNotNull(zzcpVar);
        Preconditions.checkNotNull(zzcgVar);
        this.zza = context;
        this.zzb = str;
        this.zzc = zzqgVar;
        this.zzd = zzcpVar;
        this.zze = zzcgVar;
        zzibVar.zzc("1", new zzqz(new zzks()));
        zzibVar.zzc("12", new zzqz(new zzkt()));
        zzibVar.zzc("18", new zzqz(new zzku()));
        zzibVar.zzc("19", new zzqz(new zzkv()));
        zzibVar.zzc("20", new zzqz(new zzkw()));
        zzibVar.zzc("21", new zzqz(new zzkx()));
        zzibVar.zzc("23", new zzqz(new zzky()));
        zzibVar.zzc("24", new zzqz(new zzkz()));
        zzibVar.zzc("27", new zzqz(new zzla()));
        zzibVar.zzc("28", new zzqz(new zzlb()));
        zzibVar.zzc("29", new zzqz(new zzlc()));
        zzibVar.zzc("30", new zzqz(new zzld()));
        zzibVar.zzc("32", new zzqz(new zzle()));
        zzibVar.zzc("33", new zzqz(new zzle()));
        zzibVar.zzc("34", new zzqz(new zzlf()));
        zzibVar.zzc("35", new zzqz(new zzlf()));
        zzibVar.zzc("39", new zzqz(new zzlg()));
        zzibVar.zzc("40", new zzqz(new zzlh()));
        zzibVar.zzc("0", new zzqz(new zzme()));
        zzibVar.zzc("10", new zzqz(new zzmf()));
        zzibVar.zzc("25", new zzqz(new zzmg()));
        zzibVar.zzc("26", new zzqz(new zzmh()));
        zzibVar.zzc("37", new zzqz(new zzmi()));
        zzibVar.zzc("2", new zzqz(new zzli()));
        zzibVar.zzc(ExifInterface.GPS_MEASUREMENT_3D, new zzqz(new zzlj()));
        zzibVar.zzc(ConstantDef.SDK_CONTENT_VERSION, new zzqz(new zzlk()));
        zzibVar.zzc(CampaignEx.CLICKMODE_ON, new zzqz(new zzll()));
        zzibVar.zzc("6", new zzqz(new zzlm()));
        zzibVar.zzc(Dc.f34619e, new zzqz(new zzln()));
        zzibVar.zzc("8", new zzqz(new zzlo()));
        zzibVar.zzc("9", new zzqz(new zzll()));
        zzibVar.zzc("13", new zzqz(new zzlp()));
        zzibVar.zzc("47", new zzqz(new zzlq()));
        zzibVar.zzc("15", new zzqz(new zzlr()));
        zzibVar.zzc("48", new zzqz(new zzls(this)));
        zzlt zzltVar = new zzlt();
        zzibVar.zzc("16", new zzqz(zzltVar));
        zzibVar.zzc("17", new zzqz(zzltVar));
        zzibVar.zzc("22", new zzqz(new zzlv()));
        zzibVar.zzc("45", new zzqz(new zzlw()));
        zzibVar.zzc("46", new zzqz(new zzlx()));
        zzibVar.zzc("36", new zzqz(new zzly()));
        zzibVar.zzc("43", new zzqz(new zzlz()));
        zzibVar.zzc("38", new zzqz(new zzma()));
        zzibVar.zzc("44", new zzqz(new zzmb()));
        zzibVar.zzc("41", new zzqz(new zzmc()));
        zzibVar.zzc(RoomMasterTable.DEFAULT_ID, new zzqz(new zzmd()));
        zzl(zza.CONTAINS, new zzoq());
        zzl(zza.ENDS_WITH, new zzor());
        zzl(zza.EQUALS, new zzos());
        zzl(zza.GREATER_EQUALS, new zzot());
        zzl(zza.GREATER_THAN, new zzou());
        zzl(zza.LESS_EQUALS, new zzov());
        zzl(zza.LESS_THAN, new zzow());
        zzl(zza.REGEX, new zzoy());
        zzl(zza.STARTS_WITH, new zzoz());
        zzreVar.zzf("advertiserId", new zzqz(new zznj(context)));
        zzreVar.zzf("advertiserTrackingEnabled", new zzqz(new zznk(context)));
        zzreVar.zzf("adwordsClickReferrer", new zzqz(new zznl(context, zzhtVar)));
        zzreVar.zzf("applicationId", new zzqz(new zznm(context)));
        zzreVar.zzf("applicationName", new zzqz(new zznn(context)));
        zzreVar.zzf("applicationVersion", new zzqz(new zzno(context)));
        zzreVar.zzf("applicationVersionName", new zzqz(new zznp(context)));
        zzreVar.zzf("arbitraryPixieMacro", new zzqz(new zzng(1, zzibVar)));
        zzreVar.zzf(N6.Q0, new zzqz(new zznq(context)));
        zzreVar.zzf("constant", new zzqz(new zzly()));
        zzreVar.zzf("containerId", new zzqz(new zznr(new zzrh(str))));
        zzreVar.zzf("containerVersion", new zzqz(new zznr(new zzrh(zzqgVar.zzb()))));
        zzreVar.zzf("customMacro", new zzqz(new zznf(new zzhx(this, null))));
        zzreVar.zzf("deviceBrand", new zzqz(new zznu()));
        zzreVar.zzf("deviceId", new zzqz(new zznv(context)));
        zzreVar.zzf("deviceModel", new zzqz(new zznw()));
        zzreVar.zzf("deviceName", new zzqz(new zznx()));
        zzreVar.zzf("encode", new zzqz(new zzny()));
        zzreVar.zzf("encrypt", new zzqz(new zznz()));
        zzreVar.zzf(NotificationCompat.CATEGORY_EVENT, new zzqz(new zzns()));
        zzreVar.zzf("eventParameters", new zzqz(new zzoa(zzhtVar)));
        zzreVar.zzf("version", new zzqz(new zzob()));
        zzreVar.zzf("hashcode", new zzqz(new zzoc()));
        zzreVar.zzf("installReferrer", new zzqz(new zzod(context)));
        zzreVar.zzf("join", new zzqz(new zzoe()));
        zzreVar.zzf("language", new zzqz(new zzof()));
        zzreVar.zzf("locale", new zzqz(new zzog()));
        zzreVar.zzf("adWordsUniqueId", new zzqz(new zzoi(context)));
        zzreVar.zzf("osVersion", new zzqz(new zzoj()));
        zzreVar.zzf(N6.H, new zzqz(new zzok()));
        zzreVar.zzf("random", new zzqz(new zzol()));
        zzreVar.zzf("regexGroup", new zzqz(new zzom()));
        zzreVar.zzf("resolution", new zzqz(new zzoo(context)));
        zzreVar.zzf("runtimeVersion", new zzqz(new zzon()));
        zzreVar.zzf("sdkVersion", new zzqz(new zzop()));
        this.zzk = new zznt();
        zzreVar.zzf("currentTime", new zzqz(this.zzk));
        zzreVar.zzf("userProperty", new zzqz(new zzoh(context, zzhtVar)));
        zzreVar.zzf("arbitraryPixel", new zzqz(new zzpc(zzgv.zza(context))));
        zzreVar.zzf("customTag", new zzqz(new zznf(new zzhv(this, 0 == true ? 1 : 0))));
        zzreVar.zzf("universalAnalytics", new zzqz(new zzpd(context, zzhtVar)));
        zzreVar.zzf("queueRequest", new zzqz(new zzpa(zzgv.zza(context))));
        zzreVar.zzf("sendMeasurement", new zzqz(new zzpb(zzcpVar, zzhtVar)));
        zzreVar.zzf("arbitraryPixieTag", new zzqz(new zzng(0, zzibVar)));
        zzreVar.zzf("suppressPassthrough", new zzqz(new zzni(context, zzhtVar)));
        zzreVar2.zzf("decodeURI", new zzqz(new zzmz()));
        zzreVar2.zzf("decodeURIComponent", new zzqz(new zzna()));
        zzreVar2.zzf("encodeURI", new zzqz(new zznb()));
        zzreVar2.zzf("encodeURIComponent", new zzqz(new zznc()));
        zzreVar2.zzf("log", new zzqz(new zznh()));
        zzreVar2.zzf("isArray", new zzqz(new zznd()));
        for (zzjs zzjsVar : zzqpVar.zza()) {
            zzjsVar.zzc(this.zzf);
            this.zzf.zzc(zzjsVar.zzb(), new zzqz(zzjsVar));
        }
        zzre zzreVar3 = new zzre(new HashMap(1));
        zzreVar3.zzf(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE, this.zzg);
        zzreVar3.zzf("common", this.zzh);
        this.zzf.zzc("gtmUtils", zzreVar3);
        zzre zzreVar4 = new zzre(new HashMap(this.zzg.zzi()));
        zzreVar4.zzj();
        zzre zzreVar5 = new zzre(new HashMap(this.zzh.zzi()));
        zzreVar5.zzj();
        if (this.zzf.zzf(C3411b4.i.Z) && (this.zzf.zzb(C3411b4.i.Z) instanceof zzqz)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(zzreVar3);
            zzri.zzd(this.zzf, new zzrf(C3411b4.i.Z, arrayList));
        }
        this.zzg.zzf(TtmlNode.RUBY_BASE, zzreVar4);
        this.zzh.zzf(TtmlNode.RUBY_BASE, zzreVar5);
        zzreVar3.zzj();
        this.zzg.zzj();
        this.zzh.zzj();
    }

    private final zzqw zzg(Map<String, zzqw<?>> map) {
        zzrf zzrfVarZza;
        zzqw<?> zzqwVar = map.get(zzb.FUNCTION.toString());
        if (!(zzqwVar instanceof zzrh)) {
            zzgt.zza("No function id in properties", this.zza);
            return zzra.zze;
        }
        String strZzk = ((zzrh) zzqwVar).zzk();
        if (this.zzf.zzf(strZzk)) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, zzqw<?>> entry : map.entrySet()) {
                if (entry.getKey().startsWith("vtp_")) {
                    map2.put(entry.getKey().substring(4), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new zzre(map2));
            zzrfVarZza = new zzrf(strZzk, arrayList);
        } else {
            String strZzc = zzjr.zzc(strZzk);
            if (strZzc == null || !this.zzg.zzh(strZzc)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(strZzk).length() + 30);
                sb2.append("functionId '");
                sb2.append(strZzk);
                sb2.append("' is not supported");
                zzgt.zza(sb2.toString(), this.zza);
                return zzra.zze;
            }
            try {
                zzrfVarZza = zzjr.zza(strZzk, map, this.zzf);
            } catch (RuntimeException e10) {
                String message = e10.getMessage();
                StringBuilder sb3 = new StringBuilder(String.valueOf(strZzk).length() + 30 + String.valueOf(message).length());
                sb3.append("Incorrect keys for function ");
                sb3.append(strZzk);
                sb3.append(". ");
                sb3.append(message);
                zzhl.zza(sb3.toString());
                zzrfVarZza = null;
            }
        }
        if (zzrfVarZza == null) {
            zzgt.zza("Internal error: failed to convert function to a valid statement", this.zza);
            return zzra.zze;
        }
        String strValueOf = String.valueOf(zzrfVarZza.zzi());
        zzhl.zzd(strValueOf.length() != 0 ? "Executing: ".concat(strValueOf) : new String("Executing: "));
        zzqw zzqwVarZzd = zzri.zzd(this.zzf, zzrfVarZza);
        if (!(zzqwVarZzd instanceof zzra)) {
            return zzqwVarZzd;
        }
        zzra zzraVar = (zzra) zzqwVarZzd;
        return zzraVar.zzj() ? zzraVar.zzi() : zzqwVarZzd;
    }

    private final zzqw<?> zzh(zzqs zzqsVar) {
        switch (zzqsVar.zza()) {
            case 1:
                try {
                    return new zzqy(Double.valueOf(Double.parseDouble((String) zzqsVar.zzb())));
                } catch (NumberFormatException unused) {
                    return new zzrh((String) zzqsVar.zzb());
                }
            case 2:
                List list = (List) zzqsVar.zzb();
                ArrayList arrayList = new ArrayList(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(zzh((zzqs) it.next()));
                }
                return new zzrd(arrayList);
            case 3:
                Map map = (Map) zzqsVar.zzb();
                HashMap map2 = new HashMap(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    zzqw<?> zzqwVarZzh = zzh((zzqs) entry.getKey());
                    map2.put(zzju.zzd(zzqwVarZzh), zzh((zzqs) entry.getValue()));
                }
                return new zzre(map2);
            case 4:
                zzqw<?> zzqwVarZzi = zzi((String) zzqsVar.zzb());
                if (!(zzqwVarZzi instanceof zzrh) || zzqsVar.zzc().isEmpty()) {
                    return zzqwVarZzi;
                }
                String strZzk = ((zzrh) zzqwVarZzi).zzk();
                Iterator<Integer> it2 = zzqsVar.zzc().iterator();
                while (it2.hasNext()) {
                    int iIntValue = it2.next().intValue();
                    if (iIntValue != 12) {
                        StringBuilder sb2 = new StringBuilder(39);
                        sb2.append("Unsupported Value Escaping: ");
                        sb2.append(iIntValue);
                        zzhl.zza(sb2.toString());
                    } else {
                        try {
                            strZzk = URLEncoder.encode(strZzk, "UTF-8").replaceAll("\\+", "%20");
                        } catch (UnsupportedEncodingException e10) {
                            zzhl.zzb("Escape URI: unsupported encoding", e10);
                        }
                    }
                }
                return new zzrh(strZzk);
            case 5:
                return new zzrh((String) zzqsVar.zzb());
            case 6:
                return new zzqy(Double.valueOf(((Integer) zzqsVar.zzb()).doubleValue()));
            case 7:
                StringBuilder sb3 = new StringBuilder();
                Iterator it3 = ((List) zzqsVar.zzb()).iterator();
                while (it3.hasNext()) {
                    sb3.append(zzju.zzd(zzh((zzqs) it3.next())));
                }
                return new zzrh(sb3.toString());
            case 8:
                return new zzqx((Boolean) zzqsVar.zzb());
            default:
                int iZza = zzqsVar.zza();
                StringBuilder sb4 = new StringBuilder(52);
                sb4.append("Attempting to expand unknown Value type ");
                sb4.append(iZza);
                sb4.append(".");
                throw new IllegalStateException(sb4.toString());
        }
    }

    private final zzqw<?> zzi(String str) {
        this.zzj++;
        String strZzj = zzj();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strZzj).length() + 31 + String.valueOf(str).length());
        sb2.append(strZzj);
        sb2.append("Beginning to evaluate variable ");
        sb2.append(str);
        zzhl.zzd(sb2.toString());
        if (this.zzi.contains(str)) {
            this.zzj--;
            String string = this.zzi.toString();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 77 + String.valueOf(string).length());
            sb3.append("Macro cycle detected.  Current macro reference: ");
            sb3.append(str);
            sb3.append(". Previous macro references: ");
            sb3.append(string);
            throw new IllegalStateException(sb3.toString());
        }
        this.zzi.add(str);
        zzqj zzqjVarZza = this.zzc.zza(str);
        if (zzqjVarZza == null) {
            this.zzj--;
            this.zzi.remove(str);
            String strZzj2 = zzj();
            StringBuilder sb4 = new StringBuilder(String.valueOf(strZzj2).length() + 36 + String.valueOf(str).length());
            sb4.append(strZzj2);
            sb4.append("Attempting to resolve unknown macro ");
            sb4.append(str);
            throw new IllegalStateException(sb4.toString());
        }
        zzqw<?> zzqwVarZzg = zzg(zzk(zzqjVarZza.zza()));
        String strZzj3 = zzj();
        StringBuilder sb5 = new StringBuilder(String.valueOf(strZzj3).length() + 25 + String.valueOf(str).length());
        sb5.append(strZzj3);
        sb5.append("Done evaluating variable ");
        sb5.append(str);
        zzhl.zzd(sb5.toString());
        this.zzj--;
        this.zzi.remove(str);
        return zzqwVarZzg;
    }

    private final String zzj() {
        if (this.zzj <= 1) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toString(this.zzj));
        for (int i10 = 2; i10 < this.zzj; i10++) {
            sb2.append(' ');
        }
        sb2.append(": ");
        return sb2.toString();
    }

    private final Map<String, zzqw<?>> zzk(Map<String, zzqs> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, zzqs> entry : map.entrySet()) {
            map2.put(entry.getKey(), zzh(entry.getValue()));
        }
        return map2;
    }

    private final void zzl(zza zzaVar, zzjt zzjtVar) {
        this.zzg.zzf(zzjr.zzb(zzaVar), new zzqz(zzjtVar));
    }

    public final zzqw<?> zzc(String str) {
        if (!this.zzi.contains(str)) {
            this.zzj = 0;
            return zzi(str);
        }
        String string = this.zzi.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 77 + String.valueOf(string).length());
        sb2.append("Macro cycle detected.  Current macro reference: ");
        sb2.append(str);
        sb2.append(". Previous macro references: ");
        sb2.append(string);
        throw new IllegalStateException(sb2.toString());
    }

    @VisibleForTesting
    final zzqw<?> zzd(zzqj zzqjVar) {
        this.zzi.clear();
        try {
            zzqw<?> zzqwVarZzg = zzg(zzk(zzqjVar.zza()));
            if (zzqwVarZzg instanceof zzqx) {
                return zzqwVarZzg;
            }
            zzgt.zza("Predicate must return a boolean value", this.zza);
            return new zzqx(Boolean.FALSE);
        } catch (IllegalStateException unused) {
            zzhl.zza("Error evaluating predicate.");
            return zzra.zzd;
        }
    }

    public final void zze() {
        zzgv.zza(this.zza);
        zzik.zzf().zzi();
    }

    public final void zzf(zzgx zzgxVar) {
        zzqw<?> zzqxVar;
        this.zzf.zzc("gtm.globals.eventName", new zzrh(zzgxVar.zzb()));
        this.zzk.zza(zzgxVar);
        this.zzl = zzgxVar;
        HashSet<zzqj> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        for (zzqm zzqmVar : this.zzc.zzc()) {
            if (zzqmVar.zza().isEmpty() && zzqmVar.zzd().isEmpty()) {
                String strValueOf = String.valueOf(zzqmVar);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 64);
                sb2.append("Trigger is not being evaluated since it has no associated tags: ");
                sb2.append(strValueOf);
                zzhl.zzd(sb2.toString());
            } else {
                String strValueOf2 = String.valueOf(zzqmVar);
                StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
                sb3.append("Evaluating trigger ");
                sb3.append(strValueOf2);
                zzhl.zzd(sb3.toString());
                Iterator<zzqj> it = zzqmVar.zzb().iterator();
                while (true) {
                    if (it.hasNext()) {
                        zzqj next = it.next();
                        zzqw<?> zzqwVarZzd = (zzqw) map.get(next);
                        if (zzqwVarZzd == null) {
                            zzqwVarZzd = zzd(next);
                            map.put(next, zzqwVarZzd);
                        }
                        zzqxVar = zzra.zzd;
                        if (zzqwVarZzd != zzqxVar) {
                            if (((zzqx) zzqwVarZzd).zzi().booleanValue()) {
                                zzqxVar = new zzqx(Boolean.FALSE);
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        Iterator<zzqj> it2 = zzqmVar.zzc().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                zzqxVar = new zzqx(Boolean.TRUE);
                                break;
                            }
                            zzqj next2 = it2.next();
                            zzqw<?> zzqwVarZzd2 = (zzqw) map.get(next2);
                            if (zzqwVarZzd2 == null) {
                                zzqwVarZzd2 = zzd(next2);
                                map.put(next2, zzqwVarZzd2);
                            }
                            zzqxVar = zzra.zzd;
                            if (zzqwVarZzd2 != zzqxVar) {
                                if (!((zzqx) zzqwVarZzd2).zzi().booleanValue()) {
                                    zzqxVar = new zzqx(Boolean.FALSE);
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                }
                if (zzqxVar == zzra.zzd) {
                    String strValueOf3 = String.valueOf(zzqmVar);
                    StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 41);
                    sb4.append("Error encounted while evaluating trigger ");
                    sb4.append(strValueOf3);
                    zzgt.zzc(sb4.toString(), this.zza);
                    if (!zzqmVar.zzd().isEmpty()) {
                        String strValueOf4 = String.valueOf(zzqmVar.zzd());
                        StringBuilder sb5 = new StringBuilder(strValueOf4.length() + 15);
                        sb5.append("Blocking tags: ");
                        sb5.append(strValueOf4);
                        zzhl.zzd(sb5.toString());
                        hashSet2.addAll(zzqmVar.zzd());
                    }
                } else if (((zzqx) zzqxVar).zzi().booleanValue()) {
                    String strValueOf5 = String.valueOf(zzqmVar);
                    StringBuilder sb6 = new StringBuilder(strValueOf5.length() + 19);
                    sb6.append("Trigger is firing: ");
                    sb6.append(strValueOf5);
                    zzhl.zzd(sb6.toString());
                    if (!zzqmVar.zza().isEmpty()) {
                        String strValueOf6 = String.valueOf(zzqmVar.zza());
                        StringBuilder sb7 = new StringBuilder(strValueOf6.length() + 34);
                        sb7.append("Adding tags to firing candidates: ");
                        sb7.append(strValueOf6);
                        zzhl.zzd(sb7.toString());
                        hashSet.addAll(zzqmVar.zza());
                    }
                    if (!zzqmVar.zzd().isEmpty()) {
                        String strValueOf7 = String.valueOf(zzqmVar.zzd());
                        StringBuilder sb8 = new StringBuilder(strValueOf7.length() + 24);
                        sb8.append("Blocking disabled tags: ");
                        sb8.append(strValueOf7);
                        zzhl.zzd(sb8.toString());
                        hashSet2.addAll(zzqmVar.zzd());
                    }
                }
            }
        }
        hashSet.removeAll(hashSet2);
        boolean z10 = false;
        for (zzqj zzqjVar : hashSet) {
            this.zzi.clear();
            String strValueOf8 = String.valueOf(zzqjVar);
            StringBuilder sb9 = new StringBuilder(strValueOf8.length() + 21);
            sb9.append("Executing firing tag ");
            sb9.append(strValueOf8);
            zzhl.zzd(sb9.toString());
            try {
                zzg(zzk(zzqjVar.zza()));
                zzqs zzqsVar = zzqjVar.zza().get(zzb.DISPATCH_ON_FIRE.toString());
                if (zzqsVar != null && zzqsVar.zza() == 8 && ((Boolean) zzqsVar.zzb()).booleanValue()) {
                    z10 = true;
                    String strValueOf9 = String.valueOf(zzqjVar);
                    StringBuilder sb10 = new StringBuilder(strValueOf9.length() + 36);
                    sb10.append("Tag configured to dispatch on fire: ");
                    sb10.append(strValueOf9);
                    zzhl.zzd(sb10.toString());
                }
            } catch (IllegalStateException e10) {
                String strValueOf10 = String.valueOf(zzqjVar);
                StringBuilder sb11 = new StringBuilder(strValueOf10.length() + 19);
                sb11.append("Error firing tag ");
                sb11.append(strValueOf10);
                sb11.append(": ");
                zzgt.zzb(sb11.toString(), e10, this.zza);
            }
        }
        this.zzf.zzd("gtm.globals.eventName");
        if (zzgxVar.zzf()) {
            String strZzb = zzgxVar.zzb();
            StringBuilder sb12 = new StringBuilder(String.valueOf(strZzb).length() + 35);
            sb12.append("Log passthrough event ");
            sb12.append(strZzb);
            sb12.append(" to Firebase.");
            zzhl.zzd(sb12.toString());
            try {
                this.zzd.zzc(zzgxVar.zzc(), zzgxVar.zzb(), zzgxVar.zza(), zzgxVar.currentTimeMillis());
            } catch (RemoteException e11) {
                zzgt.zzb("Error calling measurement proxy: ", e11, this.zza);
            }
        } else {
            String strZzb2 = zzgxVar.zzb();
            StringBuilder sb13 = new StringBuilder(String.valueOf(strZzb2).length() + 63);
            sb13.append("Non-passthrough event ");
            sb13.append(strZzb2);
            sb13.append(" doesn't get logged to Firebase directly.");
            zzhl.zzd(sb13.toString());
        }
        if (z10) {
            zzhl.zzd("Dispatch called for dispatchOnFire tags.");
            zze();
        }
    }
}
