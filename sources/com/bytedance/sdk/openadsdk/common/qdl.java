package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.jyq;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import com.bytedance.sdk.openadsdk.core.model.vu;
import java.io.File;
import java.io.FileFilter;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {
    private static final HashMap<String, qdl> qdl = new HashMap<>();

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private static final HashMap<String, C0216qdl> f12607ud = new HashMap<>();

    @SuppressLint({"StaticFieldLeak"})
    private final Context lnr;
    private final C0216qdl mml;
    private final Map<ljh, Long> mo = Collections.synchronizedMap(new HashMap());
    private final String mzz;

    private qdl(Context context, String str) {
        this.lnr = context;
        C0216qdl c0216qdl = f12607ud.get(str);
        this.mml = c0216qdl == null ? new C0216qdl(str) : c0216qdl;
        this.mzz = str;
    }

    public void lnr(String str) {
        this.mml.mo(str);
    }

    public boolean mml(String str) {
        return this.mml.wd(str);
    }

    public String ud(String str) {
        try {
            String strUd = this.mml.ud(str);
            if (TextUtils.isEmpty(strUd)) {
                return null;
            }
            return strUd;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.qdl$qdl, reason: collision with other inner class name */
    public static class C0216qdl {
        protected final String qdl;

        /* JADX INFO: renamed from: wd, reason: collision with root package name */
        private final HashSet<String> f12609wd = new HashSet<>();

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        String f12608ud = "material_data";
        String lnr = "has_played";
        String mml = "create_time";
        String mzz = "in_use_process";
        String mo = "req_id";

        public C0216qdl(String str) {
            this.qdl = TextUtils.isEmpty(str) ? "" : str;
        }

        public void jpc(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.mml.mml.qdl(qdl(str));
                this.f12609wd.remove(str);
            } catch (Throwable unused) {
            }
        }

        public String lnr(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.mml.mml.ud(qdl(str), this.mo, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public long mml(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.mml.mml.qdl(qdl(str), this.mml, 0L);
            } catch (Throwable unused) {
                return 0L;
            }
        }

        public void mo(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.mml.mml.qdl(qdl(str), this.mzz, jyq.ud(com.bytedance.sdk.openadsdk.core.yt.qdl()));
                this.f12609wd.add(str);
            } catch (Throwable unused) {
            }
        }

        public boolean mzz(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.mml.mml.qdl(qdl(str), this.lnr, true);
            } catch (Throwable unused) {
                return true;
            }
        }

        protected String qdl(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.qdl + "_cache_" + str;
        }

        public String ud(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.mml.mml.ud(qdl(str), this.f12608ud, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public boolean wd(String str) {
            try {
                String strQdl = qdl(str);
                String strUd = com.bytedance.sdk.openadsdk.multipro.mml.mml.ud(strQdl, this.mzz, "");
                if (TextUtils.isEmpty(strUd)) {
                    return false;
                }
                if (strUd.equals(jyq.ud(com.bytedance.sdk.openadsdk.core.yt.qdl())) && !this.f12609wd.contains(str)) {
                    com.bytedance.sdk.openadsdk.multipro.mml.mml.qdl(strQdl, this.mzz, "");
                    return false;
                }
            } catch (Throwable unused) {
            }
            return true;
        }

        public void qdl(AdSlot adSlot, String str, String str2) {
            try {
                String codeId = adSlot.getCodeId();
                String strQdl = qdl(codeId);
                com.bytedance.sdk.openadsdk.multipro.mml.mml.qdl(strQdl, this.lnr, Boolean.FALSE);
                com.bytedance.sdk.openadsdk.multipro.mml.mml.qdl(strQdl, this.mml, Long.valueOf(System.currentTimeMillis()));
                com.bytedance.sdk.openadsdk.multipro.mml.mml.qdl(strQdl, this.f12608ud, str);
                com.bytedance.sdk.openadsdk.multipro.mml.mml.qdl(strQdl, this.mzz, "");
                com.bytedance.sdk.openadsdk.multipro.mml.mml.qdl(strQdl, this.mo, str2);
                this.f12609wd.remove(codeId);
            } catch (Throwable unused) {
            }
        }
    }

    public static qdl qdl(String str) {
        qdl qdlVar;
        HashMap<String, qdl> map = qdl;
        qdl qdlVar2 = map.get(str);
        if (qdlVar2 != null) {
            return qdlVar2;
        }
        synchronized (qdl.class) {
            try {
                qdlVar = map.get(str);
                if (qdlVar == null) {
                    qdlVar = new qdl(com.bytedance.sdk.openadsdk.core.yt.qdl(), str);
                    map.put(str, qdlVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qdlVar;
    }

    private String ud() {
        return CacheDirFactory.getICacheDir(0).qdl();
    }

    public static void qdl(String str, C0216qdl c0216qdl) {
        f12607ud.put(str, c0216qdl);
    }

    public void qdl(String str, ljh ljhVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strLnr = this.mml.lnr(str);
        String strCev = ljhVar != null ? ljhVar.cev() : "";
        if (TextUtils.isEmpty(strLnr) || TextUtils.isEmpty(strCev) || strLnr.equals(strCev)) {
            this.mml.jpc(str);
        }
    }

    public void qdl() {
        String str;
        File[] fileArrListFiles;
        try {
            boolean zWd = com.bytedance.sdk.openadsdk.core.tvp.wd(this.mzz);
            if (zWd) {
                str = "files";
            } else {
                str = "shared_prefs";
            }
            File file = new File(this.lnr.getDataDir(), str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.common.qdl.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains(qdl.this.mzz);
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    if (zWd) {
                        try {
                            com.bytedance.sdk.component.utils.wd.lnr(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        this.lnr.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File file3 = new File(ud());
            if (file3.exists() && file3.isDirectory()) {
                com.bytedance.sdk.component.utils.wd.lnr(file3);
            }
        } catch (Throwable unused3) {
        }
    }

    public void qdl(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.qdl qdlVar) {
        ljh ljhVarMo;
        if ((qdlVar != null && qdlVar.mo() != null && qdlVar.mo().ilu()) || qdlVar == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (ljhVarMo = qdlVar.mo()) == null || ljhVarMo.ly() == 2) {
            return;
        }
        try {
            this.mml.qdl(adSlot, qdlVar.rdp(), qdlVar.ud());
        } catch (Throwable unused) {
        }
    }

    public boolean qdl(com.bytedance.sdk.openadsdk.core.model.qdl qdlVar, boolean z10) {
        if (qdlVar == null || !qdlVar.mzz()) {
            return false;
        }
        if (z10) {
            Iterator<ljh> it = qdlVar.mml().iterator();
            while (it.hasNext()) {
                if (!qdl(it.next())) {
                    it.remove();
                }
            }
        }
        return qdlVar.mzz();
    }

    public String qdl(String str, long j10) {
        long jMml = this.mml.mml(str);
        boolean zMzz = this.mml.mzz(str);
        if (System.currentTimeMillis() - jMml >= j10 || zMzz) {
            return null;
        }
        return ud(str);
    }

    private boolean qdl(ljh ljhVar) {
        if (ljhVar != null) {
            return vu.lnr(ljhVar) || ljhVar.tdy() != null;
        }
        return false;
    }
}
