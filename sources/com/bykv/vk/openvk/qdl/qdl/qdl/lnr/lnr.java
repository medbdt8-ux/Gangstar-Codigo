package com.bykv.vk.openvk.qdl.qdl.qdl.lnr;

import android.os.Build;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class lnr implements Serializable {
    private int aaj;
    private int bjy;
    private boolean exc;
    private String exu;
    private boolean jl;
    private String jpc;
    private String jtx;
    private int jyq;
    public int lnr;
    private b mo;
    private int rdp;
    private boolean tvp;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    public String f11535ud;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private b f11536wd;
    private int xmv;
    private long yt;
    private int to = 204800;
    private int rq = 0;
    private int fs = 0;
    protected float qdl = -1.0f;
    public final HashMap<String, Object> mml = new HashMap<>();
    private int oth = 10000;
    private int ljh = 10000;
    private int bch = 10000;
    private int uw = 0;
    public int mzz = 1;
    private JSONObject bqt = new JSONObject();

    public lnr(String str, b bVar, b bVar2, int i10, int i11) {
        this.aaj = 0;
        this.jyq = 0;
        this.jpc = str;
        this.mo = bVar;
        this.f11536wd = bVar2;
        this.aaj = i10;
        this.jyq = i11;
    }

    public int aaj() {
        return this.ljh;
    }

    public b bch() {
        return this.f11536wd;
    }

    public float bjy() {
        float f10 = this.qdl;
        if (f10 != -1.0f) {
            return f10;
        }
        if (rdp()) {
            return this.f11536wd.jpc();
        }
        b bVar = this.mo;
        if (bVar != null) {
            return bVar.jpc();
        }
        return -1.0f;
    }

    public int exc() {
        return this.oth;
    }

    public boolean exu() {
        if (rdp()) {
            return this.f11536wd.jyq();
        }
        b bVar = this.mo;
        if (bVar != null) {
            return bVar.jyq();
        }
        return true;
    }

    public long fs() {
        if (rdp()) {
            return this.f11536wd.mzz();
        }
        b bVar = this.mo;
        if (bVar != null) {
            return bVar.mzz();
        }
        return 0L;
    }

    public int jl() {
        return this.aaj;
    }

    public int jpc() {
        return this.rdp;
    }

    public String jtx() {
        if (rdp()) {
            return this.f11536wd.rq();
        }
        b bVar = this.mo;
        if (bVar != null) {
            return bVar.rq();
        }
        return null;
    }

    public int jyq() {
        return this.bch;
    }

    public b ljh() {
        return this.mo;
    }

    public JSONObject lnr() {
        return this.bqt;
    }

    public int mml() {
        return this.bqt.optInt("pitaya_cache_size", 0);
    }

    public int mo() {
        if (rdp()) {
            return this.f11536wd.bjy();
        }
        b bVar = this.mo;
        if (bVar != null) {
            return bVar.bjy();
        }
        return 0;
    }

    public String mzz() {
        return this.jpc;
    }

    public int oth() {
        return this.uw;
    }

    public void qdl(int i10) {
        this.xmv = i10;
    }

    public boolean rdp() {
        b bVar;
        if (this.jyq == 1 && (bVar = this.f11536wd) != null && !TextUtils.isEmpty(bVar.rq())) {
            if (com.bykv.vk.openvk.qdl.qdl.qdl.lnr.mo() == 2) {
                if (Build.VERSION.SDK_INT >= 26) {
                    return true;
                }
            } else if (this.aaj == 1) {
                return true;
            }
        }
        return false;
    }

    public boolean rq() {
        return this.jl;
    }

    public long to() {
        return this.yt;
    }

    public int tvp() {
        return this.bjy;
    }

    public boolean ud() {
        return this.xmv == 2;
    }

    public boolean uw() {
        return this.tvp;
    }

    public boolean wd() {
        return this.exc;
    }

    public String yt() {
        if (rdp()) {
            return this.f11536wd.rdp();
        }
        b bVar = this.mo;
        if (bVar != null) {
            return bVar.rdp();
        }
        return null;
    }

    public void jpc(int i10) {
        this.uw = i10;
    }

    public void lnr(int i10) {
        this.bjy = i10;
    }

    public void mml(String str) {
        this.f11535ud = str;
    }

    public synchronized Object mzz(String str) {
        return this.mml.get(str);
    }

    public boolean qdl() {
        int i10 = this.xmv;
        return i10 == 1 || i10 == 2;
    }

    public void ud(String str) {
        this.exu = str;
    }

    public void wd(int i10) {
        this.bch = i10;
    }

    public void lnr(String str) {
        this.jtx = str;
    }

    public void mml(int i10) {
        this.lnr = i10;
    }

    public void mzz(int i10) {
        this.oth = i10;
    }

    public void qdl(String str) {
        this.jpc = str;
    }

    public void ud(int i10) {
        this.rdp = i10;
    }

    public void qdl(long j10) {
        this.yt = j10;
    }

    public void ud(boolean z10) {
        this.tvp = z10;
    }

    public void mo(int i10) {
        this.ljh = i10;
    }

    public void qdl(boolean z10) {
        this.jl = z10;
    }

    public synchronized void qdl(String str, Object obj) {
        this.mml.put(str, obj);
    }
}
