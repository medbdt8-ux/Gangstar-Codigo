package q4;

import com.helpshift.proactive.InAppViewConstants$InAppNotificationType;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InAppViewConstants$InAppNotificationType f81819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f81821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f81822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final JSONObject f81823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f81824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f81825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f81826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f81827k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f81828l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f81829m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f81830n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f81831o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f81832p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f81833q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f81834r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f81835s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f81836t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f81837u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f81838v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f81839w;

    public z(String str, String str2, String str3, InAppViewConstants$InAppNotificationType inAppViewConstants$InAppNotificationType, String str4, int i10, boolean z10, JSONObject jSONObject, String str5, String str6, String str7, String str8, boolean z11, long j10, long j11, long j12, String str9, String str10, int i11, int i12, String str11, boolean z12) {
        this.f81839w = str;
        this.f81817a = str2;
        this.f81818b = str3;
        this.f81823g = jSONObject;
        this.f81819c = inAppViewConstants$InAppNotificationType;
        this.f81820d = str4;
        this.f81821e = i10;
        this.f81822f = z10;
        this.f81824h = str5;
        this.f81825i = str6;
        this.f81826j = str7;
        this.f81827k = str8;
        this.f81828l = z11;
        this.f81830n = j10;
        this.f81831o = j11;
        this.f81832p = j12;
        this.f81835s = i11;
        this.f81836t = i12;
        this.f81837u = str11;
        this.f81833q = str10;
        this.f81834r = str9;
        this.f81838v = z12;
    }

    public boolean isExpired() {
        return this.f81831o < System.currentTimeMillis();
    }

    public void setViewTime(long j10) {
        this.f81829m = j10;
    }
}
