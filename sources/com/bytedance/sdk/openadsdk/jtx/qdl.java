package com.bytedance.sdk.openadsdk.jtx;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.aaj;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class qdl implements Comparable<qdl> {
    private int lnr;
    private int mzz;
    private long rdp;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private final String f13213ud;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private int f13214wd;
    private final ArrayList<Long> qdl = new ArrayList<>();
    private final ArrayList<Long> mml = new ArrayList<>();
    private final ArrayList<Long> mo = new ArrayList<>();
    private final ArrayList<Long> jpc = new ArrayList<>();
    private final HashMap<String, ud> tvp = new HashMap<>();
    private int to = 0;
    private int rq = 0;
    private final HashMap<String, ud> fs = new HashMap<>();
    private int exu = 0;
    private final ArrayList<String> bjy = new ArrayList<>();

    public qdl(String str) {
        this.f13213ud = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0107 A[PHI: r10 r14
      0x0107: PHI (r10v3 int) = (r10v2 int), (r10v5 int), (r10v5 int) binds: [B:34:0x00e6, B:39:0x00fa, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r14v2 long) = (r14v1 long), (r14v4 long), (r14v4 long) binds: [B:34:0x00e6, B:39:0x00fa, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void ud(@androidx.annotation.NonNull org.json.JSONObject r25, org.json.JSONObject r26) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.jtx.qdl.ud(org.json.JSONObject, org.json.JSONObject):void");
    }

    public void qdl(@NonNull String str, @Nullable String str2) {
        ud udVar;
        ud udVar2;
        ud udVar3;
        ud udVar4;
        ud udVar5;
        ud udVar6;
        str.hashCode();
        switch (str) {
            case "landingContinue":
                if (!TextUtils.isEmpty(str2) && (udVar = this.fs.get(str2)) != null) {
                    udVar.mml(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingPause":
                if (!TextUtils.isEmpty(str2) && (udVar2 = this.fs.get(str2)) != null) {
                    udVar2.lnr(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingStart":
                if (!TextUtils.isEmpty(str2) && this.fs.get(str2) == null) {
                    ud udVar7 = new ud();
                    this.fs.put(str2, udVar7);
                    udVar7.qdl(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_over":
            case "feed_break":
            case "videoForceBreak":
            case "play_error":
                if (!TextUtils.isEmpty(str2) && (udVar3 = this.tvp.get(str2)) != null && udVar3.qdl() != ud.mzz) {
                    udVar3.ud(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.mo.qdl.qdl().bjy()) {
                        this.to = (int) (((long) this.to) + udVar3.qdl(this.rdp, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case "feed_play":
                this.mo.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.mo.qdl.qdl().jpc()) {
                    this.f13214wd++;
                }
                if (!TextUtils.isEmpty(str2) && this.tvp.get(str2) == null) {
                    ud udVar8 = new ud();
                    this.tvp.put(str2, udVar8);
                    udVar8.qdl(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "show":
                this.qdl.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.mo.qdl.qdl().mo()) {
                    this.lnr++;
                    break;
                }
                break;
            case "click":
                if (!this.bjy.contains(str2)) {
                    if (this.bjy.size() > 50) {
                        this.bjy.subList(0, 25).clear();
                    }
                    this.bjy.add(str2);
                    this.mml.add(Long.valueOf(SystemClock.elapsedRealtime()));
                    if (com.bytedance.sdk.openadsdk.mo.qdl.qdl().wd()) {
                        this.mzz++;
                    }
                    break;
                }
                break;
            case "feed_continue":
                if (!TextUtils.isEmpty(str2) && (udVar4 = this.tvp.get(str2)) != null) {
                    udVar4.mml(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_pause":
                if (!TextUtils.isEmpty(str2) && (udVar5 = this.tvp.get(str2)) != null) {
                    udVar5.lnr(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingFinish":
                if (!TextUtils.isEmpty(str2) && (udVar6 = this.fs.get(str2)) != null && udVar6.qdl() != ud.mzz) {
                    udVar6.ud(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.mo.qdl.qdl().rdp()) {
                        this.exu = (int) (((long) this.exu) + udVar6.qdl(this.rdp, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case "videoPercent30":
                if (com.bytedance.sdk.openadsdk.mo.qdl.qdl().yt()) {
                    this.rq++;
                    break;
                }
                break;
            case "dislike":
                this.jpc.add(Long.valueOf(SystemClock.elapsedRealtime()));
                break;
        }
    }

    public JSONObject qdl(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            qdl(jSONObject2, jSONObject);
            ud(jSONObject2, jSONObject);
        } catch (Throwable th) {
            aaj.lnr(th.getMessage(), new Object[0]);
        }
        return jSONObject2;
    }

    public String ud() {
        return this.f13213ud;
    }

    private void qdl(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j10, JSONObject jSONObject2) throws JSONException {
        int size = arrayList.size() - 1;
        int i10 = 0;
        for (int i11 : iArr) {
            long j11 = j10 - (((long) i11) * 60000);
            while (size >= 0 && arrayList.get(size).longValue() >= j11) {
                i10++;
                size--;
            }
            if (i10 != 0) {
                jSONObject.put(str + i11, i10);
                int iOptInt = jSONObject2.optInt(str + i11) + i10;
                if (iOptInt != 0) {
                    jSONObject2.put(str + i11, iOptInt);
                }
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void qdl(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i10;
        int i11;
        int i12;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        qdl("show_c_", jSONObject, this.qdl, com.bytedance.sdk.openadsdk.mo.qdl.qdl().tvp(), jElapsedRealtime, jSONObject2);
        qdl("click_c_", jSONObject, this.mml, com.bytedance.sdk.openadsdk.mo.qdl.qdl().to(), jElapsedRealtime, jSONObject2);
        qdl("v_play_c_", jSONObject, this.mo, com.bytedance.sdk.openadsdk.mo.qdl.qdl().rq(), jElapsedRealtime, jSONObject2);
        qdl("dislike_c_", jSONObject, this.jpc, com.bytedance.sdk.openadsdk.mo.qdl.qdl().jtx(), jElapsedRealtime, jSONObject2);
        if (com.bytedance.sdk.openadsdk.mo.qdl.qdl().mo() && (i12 = this.lnr) != 0) {
            jSONObject.put("show_c_s", i12);
            int iOptInt = jSONObject2.optInt("show_c_s") + this.lnr;
            if (iOptInt != 0) {
                jSONObject2.put("show_c_s", iOptInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.mo.qdl.qdl().wd() && (i11 = this.mzz) != 0) {
            jSONObject.put("click_c_s", i11);
            int iOptInt2 = jSONObject2.optInt("click_c_s") + this.mzz;
            if (iOptInt2 != 0) {
                jSONObject2.put("click_c_s", iOptInt2);
            }
        }
        if (!com.bytedance.sdk.openadsdk.mo.qdl.qdl().jpc() || (i10 = this.f13214wd) == 0) {
            return;
        }
        jSONObject.put("v_play_c_s", i10);
        int iOptInt3 = jSONObject2.optInt("v_play_c_s") + this.f13214wd;
        if (iOptInt3 != 0) {
            jSONObject2.put("v_play_c_s", iOptInt3);
        }
    }

    public void qdl() {
        this.rdp = SystemClock.elapsedRealtime();
        this.rq = 0;
        this.mzz = 0;
        this.lnr = 0;
        this.exu = 0;
        this.to = 0;
        this.f13214wd = 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: qdl, reason: merged with bridge method [inline-methods] */
    public int compareTo(qdl qdlVar) {
        return qdlVar.lnr - this.lnr;
    }
}
