package com.ironsource;

import android.util.Pair;
import com.ironsource.D7;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class K5 implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f35211e = "Content-Type";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f35212f = "application/json";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private D7 f35213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f35214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f35215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<C3820z5> f35216d;

    public K5(D7 d72, String str, String str2, ArrayList<C3820z5> arrayList) {
        this.f35213a = d72;
        this.f35214b = str;
        this.f35215c = str2;
        this.f35216d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        D7.a aVarA;
        D7.a aVar = new D7.a(this.f35216d);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("Content-Type", "application/json"));
            C3811yd c3811ydB = C3449d8.b(this.f35215c, this.f35214b, arrayList);
            aVarA = aVar.a(c3811ydB.a()).a(c3811ydB.f39904a);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error("EventsSender failed to send events - " + e10.getLocalizedMessage());
            aVarA = aVar.a(e10 instanceof Cc).a(e10);
        }
        D7 d72 = this.f35213a;
        if (d72 != null) {
            d72.a(aVarA);
        }
    }
}
