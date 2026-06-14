package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.applovin.impl.b0;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class s5 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f8940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f8942i;

    public interface b {
        void a(b0.b bVar, String str);

        void a(String str, String str2);
    }

    public s5(com.applovin.impl.sdk.k kVar, String str, b bVar) {
        super("TaskFetchAppAdsContent", kVar);
        this.f8941h = str;
        this.f8940g = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList(Arrays.asList(Uri.parse(this.f8941h).getAuthority().split("\\.")));
        if (arrayList.size() > 0) {
            String str = (String) arrayList.get(0);
            if ("www".equals(str) || "m".equals(str)) {
                arrayList.remove(0);
            }
        }
        String strJoin = TextUtils.join(".", arrayList);
        Uri uriBuild = new Uri.Builder().scheme("https").authority(strJoin).appendPath("app-ads.txt").build();
        com.applovin.impl.sdk.network.a aVarA = com.applovin.impl.sdk.network.a.a(this.f7608a).c("GET").b(uriBuild.toString()).a(new Uri.Builder().scheme(ProxyConfig.MATCH_HTTP).authority(strJoin).appendPath("app-ads.txt").build().toString()).a((Object) "").a(false).a();
        this.f8942i = uriBuild.toString();
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Looking up app-ads.txt at " + this.f8942i);
        }
        this.f7608a.q0().a(new a(aVarA, this.f7608a));
    }

    class a extends l6 {
        a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, String str2, int i10) {
            if (TextUtils.isEmpty(str2)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.b(this.f7609b, "No app-ads.txt found");
                }
                s5.this.f8940g.a(b0.b.APPADSTXT_NOT_FOUND, s5.this.f8942i);
            } else {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.a(this.f7609b, "Found app-ads.txt");
                }
                s5.this.f8940g.a(str2, s5.this.f8942i);
            }
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, int i10, String str2, String str3) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Unable to fetch app-ads.txt due to: " + str2 + ", and received error code: " + i10);
            }
            s5.this.f8940g.a(b0.b.APPADSTXT_NOT_FOUND, s5.this.f8942i);
        }
    }
}
