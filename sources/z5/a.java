package z5;

import android.os.Bundle;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f83541b = "query_info_type";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f83542c = "requester_type_5";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f83543d = "UnityScar";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f83544a;

    public a(String str) {
        this.f83544a = f83543d + str;
    }

    public Bundle getExtras() {
        Bundle bundle = new Bundle();
        bundle.putString(f83541b, f83542c);
        return bundle;
    }

    public String getVersionName() {
        return this.f83544a;
    }
}
