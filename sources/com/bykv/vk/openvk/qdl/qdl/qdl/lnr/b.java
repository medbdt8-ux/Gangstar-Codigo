package com.bykv.vk.openvk.qdl.qdl.qdl.lnr;

import android.text.TextUtils;
import com.bykv.vk.openvk.qdl.qdl.qdl.wd.ud;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f11517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f11518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f11520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f11521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f11522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f11523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f11524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private double f11525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f11528n = -1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11529o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11530p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11531q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11532r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11533s = 307200;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11534t = 1;

    public int aaj() {
        return this.f11530p;
    }

    public int bjy() {
        if (this.f11533s < 0) {
            this.f11533s = 307200;
        }
        long j10 = this.f11533s;
        long j11 = this.f11517c;
        if (j10 > j11) {
            this.f11533s = (int) j11;
        }
        return this.f11533s;
    }

    public int exc() {
        return this.f11529o;
    }

    public String exu() {
        return this.f11523i;
    }

    public String fs() {
        return this.f11522h;
    }

    public JSONObject jl() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", ud());
            jSONObject.put("cover_url", to());
            jSONObject.put("cover_width", lnr());
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, fs());
            jSONObject.put("file_hash", rdp());
            jSONObject.put("resolution", tvp());
            jSONObject.put(TJAdUnitConstants.String.SIZE, mzz());
            jSONObject.put("video_duration", mo());
            jSONObject.put("video_url", rq());
            jSONObject.put("playable_download_url", exu());
            jSONObject.put("if_playable_loading_show", exc());
            jSONObject.put("remove_loading_page_type", aaj());
            jSONObject.put("fallback_endcard_judge", qdl());
            jSONObject.put("video_preload_size", bjy());
            jSONObject.put("reward_video_cached_type", jtx());
            jSONObject.put("execute_cached_type", yt());
            jSONObject.put("endcard_render", mml());
            jSONObject.put("replay_time", oth());
            jSONObject.put("play_speed_ratio", jpc());
            if (wd() > 0.0d) {
                jSONObject.put("start", wd());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public float jpc() {
        return this.f11528n;
    }

    public int jtx() {
        return this.f11531q;
    }

    public boolean jyq() {
        return this.f11531q == 0;
    }

    public int lnr() {
        return this.f11516b;
    }

    public int mml() {
        return this.f11527m;
    }

    public double mo() {
        return this.f11518d;
    }

    public long mzz() {
        return this.f11517c;
    }

    public int oth() {
        return this.f11534t;
    }

    public int qdl() {
        return this.f11526l;
    }

    public String rdp() {
        if (TextUtils.isEmpty(this.f11524j)) {
            this.f11524j = ud.qdl(this.f11521g);
        }
        return this.f11524j;
    }

    public String rq() {
        return this.f11521g;
    }

    public String to() {
        return this.f11520f;
    }

    public String tvp() {
        return this.f11519e;
    }

    public int ud() {
        return this.f11515a;
    }

    public double wd() {
        return this.f11525k;
    }

    public int yt() {
        return this.f11532r;
    }

    public void jpc(int i10) {
        this.f11529o = i10;
    }

    public void lnr(int i10) {
        this.f11516b = i10;
    }

    public void mml(int i10) {
        this.f11527m = i10;
    }

    public void mo(String str) {
        this.f11524j = str;
    }

    public void mzz(String str) {
        this.f11523i = str;
    }

    public void qdl(int i10) {
        this.f11526l = i10;
    }

    public void to(int i10) {
        this.f11534t = Math.min(4, Math.max(1, i10));
    }

    public void tvp(int i10) {
        this.f11530p = i10;
    }

    public void ud(int i10) {
        this.f11515a = i10;
    }

    public void wd(int i10) {
        this.f11532r = i10;
    }

    public void lnr(String str) {
        this.f11521g = str;
    }

    public void mml(String str) {
        this.f11522h = str;
    }

    public void mo(int i10) {
        this.f11531q = i10;
    }

    public void mzz(int i10) {
        this.f11533s = i10;
    }

    public void qdl(long j10) {
        this.f11517c = j10;
    }

    public void ud(String str) {
        this.f11520f = str;
    }

    public void qdl(double d10) {
        this.f11518d = d10;
    }

    public void qdl(String str) {
        this.f11519e = str;
    }
}
