package com.ironsource;

import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.datasource.cache.ContentMetadata;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3417ba {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f36773m = "age";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f36774n = "gen";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f36775o = "lvl";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f36776p = "pay";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f36777q = "iapt";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f36778r = "ucd";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f36779s = "segName";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f36780a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f36786g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f36781b = 999999;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f36782c = 999999.99d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f36783d = "custom";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36784e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f36785f = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f36787h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AtomicBoolean f36788i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private double f36789j = -1.0d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f36790k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<Pair<String, String>> f36791l = new ArrayList<>();

    @Deprecated
    public int a() {
        return this.f36785f;
    }

    @Deprecated
    public String b() {
        return this.f36786g;
    }

    public double c() {
        return this.f36789j;
    }

    public AtomicBoolean d() {
        return this.f36788i;
    }

    public int e() {
        return this.f36787h;
    }

    public ArrayList<Pair<String, String>> f() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        if (this.f36785f != -1) {
            arrayList.add(new Pair<>("age", this.f36785f + ""));
        }
        if (!TextUtils.isEmpty(this.f36786g)) {
            arrayList.add(new Pair<>(f36774n, this.f36786g));
        }
        if (this.f36787h != -1) {
            arrayList.add(new Pair<>("lvl", this.f36787h + ""));
        }
        if (this.f36788i != null) {
            arrayList.add(new Pair<>("pay", this.f36788i + ""));
        }
        if (this.f36789j != -1.0d) {
            arrayList.add(new Pair<>("iapt", this.f36789j + ""));
        }
        if (this.f36790k != 0) {
            arrayList.add(new Pair<>("ucd", this.f36790k + ""));
        }
        if (!TextUtils.isEmpty(this.f36780a)) {
            arrayList.add(new Pair<>("segName", this.f36780a));
        }
        arrayList.addAll(this.f36791l);
        return arrayList;
    }

    public String g() {
        return this.f36780a;
    }

    public long h() {
        return this.f36790k;
    }

    public JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        for (Pair<String, String> pair : f()) {
            try {
                jSONObject.put((String) pair.first, pair.second);
            } catch (JSONException e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error("exception " + e10.getMessage());
            }
        }
        return jSONObject;
    }

    private boolean b(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    public void a(int i10) {
        if (i10 > 0 && i10 < this.f36781b) {
            this.f36787h = i10;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setLevel( " + i10 + " ) level must be between 1-" + this.f36781b, 2);
    }

    public void a(boolean z10) {
        if (this.f36788i == null) {
            this.f36788i = new AtomicBoolean();
        }
        this.f36788i.set(z10);
    }

    public void a(double d10) {
        if (d10 > 0.0d && d10 < this.f36782c) {
            this.f36789j = Math.floor(d10 * 100.0d) / 100.0d;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setIAPTotal( " + d10 + " ) iapt must be between 0-" + this.f36782c, 2);
    }

    public void a(long j10) {
        if (j10 > 0) {
            this.f36790k = j10;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setUserCreationDate( " + j10 + " ) is an invalid timestamp", 2);
    }

    public void a(String str) {
        if (b(str) && a(str, 1, 32)) {
            this.f36780a = str;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setSegmentName( " + str + " ) segment name must be alphanumeric and 1-32 in length", 2);
    }

    public void a(String str, String str2) {
        try {
            if (b(str) && b(str2) && a(str, 1, 32) && a(str2, 1, 32)) {
                String str3 = ContentMetadata.KEY_CUSTOM_PREFIX + str;
                if (this.f36791l.size() >= 5) {
                    this.f36791l.remove(0);
                }
                this.f36791l.add(new Pair<>(str3, str2));
                return;
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setCustom( " + str + " , " + str2 + " ) key and value must be alphanumeric and 1-32 in length", 2);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private boolean a(String str, int i10, int i11) {
        return str != null && str.length() >= i10 && str.length() <= i11;
    }
}
