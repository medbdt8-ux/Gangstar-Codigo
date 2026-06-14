package com.ironsource;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class Z0 implements Parcelable {
    public static final Parcelable.Creator<Z0> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f36217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f36218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f36219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f36220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<String> f36222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<String> f36223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<String> f36224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<String> f36225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f36226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f36227k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<String, String> f36228l;

    class a implements Parcelable.Creator<Z0> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Z0 createFromParcel(Parcel parcel) {
            return new Z0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Z0[] newArray(int i10) {
            return new Z0[i10];
        }
    }

    private void i() {
        this.f36220d = false;
        this.f36221e = -1;
        this.f36222f = new ArrayList<>();
        this.f36223g = new ArrayList<>();
        this.f36224h = new ArrayList<>();
        this.f36225i = new ArrayList<>();
        this.f36227k = "";
        this.f36226j = "";
        this.f36228l = new HashMap();
    }

    public void a(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z10) {
            this.f36223g.remove(str);
        } else if (this.f36223g.indexOf(str) == -1) {
            this.f36223g.add(str);
        }
    }

    public boolean b(String str) {
        return !TextUtils.isEmpty(str) && this.f36223g.indexOf(str) > -1;
    }

    public boolean c(String str) {
        return !TextUtils.isEmpty(str) && this.f36225i.indexOf(str) > -1;
    }

    public String d() {
        return this.f36226j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Map<String, String> e() {
        return this.f36228l;
    }

    public String f() {
        return this.f36227k;
    }

    public void g(String str) {
        this.f36226j = str;
    }

    public void h(String str) {
        this.f36227k = str;
    }

    public boolean j() {
        return this.f36220d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        try {
            sb2.append("shouldRestore:");
            sb2.append(this.f36220d);
            sb2.append(", ");
            sb2.append("displayedProduct:");
            sb2.append(this.f36221e);
            sb2.append(", ");
            sb2.append("ISReportInit:");
            sb2.append(this.f36222f);
            sb2.append(", ");
            sb2.append("ISInitSuccess:");
            sb2.append(this.f36223g);
            sb2.append(", ");
            sb2.append("ISAppKey");
            sb2.append(this.f36226j);
            sb2.append(", ");
            sb2.append("ISUserId");
            sb2.append(this.f36227k);
            sb2.append(", ");
            sb2.append("ISExtraParams");
            sb2.append(this.f36228l);
            sb2.append(", ");
        } catch (Throwable th) {
            C3633o4.d().a(th);
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        try {
            parcel.writeByte(this.f36220d ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f36221e);
            parcel.writeString(this.f36217a);
            parcel.writeString(this.f36218b);
            parcel.writeString(this.f36219c);
            parcel.writeString(this.f36226j);
            parcel.writeString(this.f36227k);
            parcel.writeString(new JSONObject(this.f36228l).toString());
        } catch (Throwable th) {
            C3633o4.d().a(th);
        }
    }

    public Z0() {
        i();
    }

    public boolean d(String str) {
        return !TextUtils.isEmpty(str) && this.f36222f.indexOf(str) > -1;
    }

    public boolean e(String str) {
        return !TextUtils.isEmpty(str) && this.f36224h.indexOf(str) > -1;
    }

    public void f(String str) {
        this.f36219c = str;
    }

    public String g() {
        return this.f36217a;
    }

    public String h() {
        return this.f36218b;
    }

    public void j(String str) {
        this.f36218b = str;
    }

    public String b() {
        return this.f36219c;
    }

    public int c() {
        return this.f36221e;
    }

    private Z0(Parcel parcel) {
        i();
        try {
            this.f36220d = parcel.readByte() != 0;
            this.f36221e = parcel.readInt();
            this.f36217a = parcel.readString();
            this.f36218b = parcel.readString();
            this.f36219c = parcel.readString();
            this.f36226j = parcel.readString();
            this.f36227k = parcel.readString();
            this.f36228l = a(parcel.readString());
        } catch (Throwable th) {
            C3633o4.d().a(th);
            i();
        }
    }

    public void b(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z10) {
            if (this.f36225i.indexOf(str) == -1) {
                this.f36225i.add(str);
                return;
            }
            return;
        }
        this.f36225i.remove(str);
    }

    public void c(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z10) {
            if (this.f36222f.indexOf(str) == -1) {
                this.f36222f.add(str);
                return;
            }
            return;
        }
        this.f36222f.remove(str);
    }

    public void d(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z10) {
            if (this.f36224h.indexOf(str) == -1) {
                this.f36224h.add(str);
                return;
            }
            return;
        }
        this.f36224h.remove(str);
    }

    public void a(Map<String, String> map) {
        this.f36228l = map;
    }

    public void a(boolean z10) {
        this.f36220d = z10;
    }

    public void a(int i10) {
        this.f36221e = i10;
    }

    public void a() {
        this.f36221e = -1;
    }

    private Map<String, String> a(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
        return map;
    }

    public void i(String str) {
        this.f36217a = str;
    }
}
