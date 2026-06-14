package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.media3.common.C;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
public class zzaqj implements zzapn {
    protected final zzaql zza;
    private final zzaqi zzb;

    public zzaqj(zzaqi zzaqiVar) {
        zzaql zzaqlVar = new zzaql(4096);
        this.zzb = zzaqiVar;
        this.zza = zzaqlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzapn
    public zzapq zza(zzapu zzapuVar) throws Throwable {
        byte[] bArr;
        zzaqd zzappVar;
        String str;
        int iZzo;
        Map mapEmptyMap;
        zzaqs zzaqsVarZza;
        int iZza;
        List listZzb;
        byte[] bArr2;
        zzaql zzaqlVar;
        zzaqw zzaqwVar;
        byte[] bArrZza;
        byte[] byteArray;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            zzaqs zzaqsVar = null;
            try {
                zzapd zzapdVarZzk = zzapuVar.zzk();
                if (zzapdVarZzk == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map = new HashMap();
                    String str2 = zzapdVarZzk.zzb;
                    if (str2 != null) {
                        map.put("If-None-Match", str2);
                    }
                    long j10 = zzapdVarZzk.zzd;
                    if (j10 > 0) {
                        map.put("If-Modified-Since", zzaqr.zzc(j10));
                    }
                    mapEmptyMap = map;
                }
                zzaqsVarZza = this.zzb.zza(zzapuVar, mapEmptyMap);
            } catch (IOException e10) {
                e = e10;
                bArr = null;
            }
            try {
                iZza = zzaqsVarZza.zza();
                listZzb = zzaqsVarZza.zzb();
                if (iZza == 304) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    zzapd zzapdVarZzk2 = zzapuVar.zzk();
                    if (zzapdVarZzk2 == null) {
                        return new zzapq(304, (byte[]) null, true, jElapsedRealtime2, listZzb);
                    }
                    TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                    if (!listZzb.isEmpty()) {
                        Iterator it = listZzb.iterator();
                        while (it.hasNext()) {
                            treeSet.add(((zzapm) it.next()).zza());
                        }
                    }
                    ArrayList arrayList = new ArrayList(listZzb);
                    List list = zzapdVarZzk2.zzh;
                    if (list != null) {
                        if (!list.isEmpty()) {
                            for (zzapm zzapmVar : zzapdVarZzk2.zzh) {
                                if (!treeSet.contains(zzapmVar.zza())) {
                                    arrayList.add(zzapmVar);
                                }
                            }
                        }
                    } else if (!zzapdVarZzk2.zzg.isEmpty()) {
                        for (Map.Entry entry : zzapdVarZzk2.zzg.entrySet()) {
                            if (!treeSet.contains(entry.getKey())) {
                                arrayList.add(new zzapm((String) entry.getKey(), (String) entry.getValue()));
                            }
                        }
                    }
                    return new zzapq(304, zzapdVarZzk2.zza, true, jElapsedRealtime2, (List) arrayList);
                }
                InputStream inputStreamZzd = zzaqsVarZza.zzd();
                if (inputStreamZzd == null) {
                    bArr2 = new byte[0];
                    break;
                }
                int iZzc = zzaqsVarZza.zzc();
                zzaqlVar = this.zza;
                zzaqwVar = new zzaqw(zzaqlVar, iZzc);
                try {
                    bArrZza = zzaqlVar.zza(1024);
                    while (true) {
                        try {
                            int i10 = inputStreamZzd.read(bArrZza);
                            if (i10 == -1) {
                                break;
                            }
                            zzaqwVar.write(bArrZza, 0, i10);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                inputStreamZzd.close();
                                break;
                            } catch (IOException unused) {
                                zzaqg.zza("Error occurred when closing InputStream", new Object[0]);
                            }
                            zzaqlVar.zzb(bArrZza);
                            zzaqwVar.close();
                            throw th;
                        }
                    }
                    byteArray = zzaqwVar.toByteArray();
                    try {
                        inputStreamZzd.close();
                        break;
                    } catch (IOException unused2) {
                        zzaqg.zza("Error occurred when closing InputStream", new Object[0]);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bArrZza = null;
                }
            } catch (IOException e11) {
                e = e11;
                bArr = null;
                zzaqsVar = zzaqsVarZza;
                if (e instanceof SocketTimeoutException) {
                    zzappVar = new zzaqc();
                    str = "socket";
                } else {
                    if (e instanceof MalformedURLException) {
                        throw new RuntimeException("Bad URL ".concat(String.valueOf(zzapuVar.zzh())), e);
                    }
                    if (zzaqsVar == null) {
                        throw new zzapr(e);
                    }
                    int iZza2 = zzaqsVar.zza();
                    zzaqg.zzc("Unexpected response code %d for %s", Integer.valueOf(iZza2), zzapuVar.zzh());
                    if (bArr != null) {
                        zzapq zzapqVar = new zzapq(iZza2, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzaqsVar.zzb());
                        if (iZza2 != 401 && iZza2 != 403) {
                            if (iZza2 < 400 || iZza2 > 499) {
                                throw new zzaqb(zzapqVar);
                            }
                            throw new zzaph(zzapqVar);
                        }
                        zzappVar = new zzapc(zzapqVar);
                        str = "auth";
                    } else {
                        zzappVar = new zzapp();
                        str = "network";
                    }
                }
                zzapi zzapiVarZzy = zzapuVar.zzy();
                iZzo = zzapuVar.zzo();
                try {
                    zzapiVarZzy.zzc(zzappVar);
                    zzapuVar.zzc(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iZzo)));
                } catch (zzaqd e12) {
                    zzapuVar.zzc(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(iZzo)));
                    throw e12;
                }
            }
            zzapuVar.zzc(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iZzo)));
        }
        zzaqlVar.zzb(bArrZza);
        zzaqwVar.close();
        bArr2 = byteArray;
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (zzaqg.zzb || jElapsedRealtime3 > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            zzaqg.zzb("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", zzapuVar, Long.valueOf(jElapsedRealtime3), bArr2 != null ? Integer.valueOf(bArr2.length) : "null", Integer.valueOf(iZza), Integer.valueOf(zzapuVar.zzy().zzb()));
        }
        if (iZza < 200 || iZza > 299) {
            throw new IOException();
        }
        return new zzapq(iZza, bArr2, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listZzb);
    }
}
