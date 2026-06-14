package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.impl.d0;
import com.applovin.impl.e0;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v3;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l5 extends i5 implements v3.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final com.applovin.impl.sdk.ad.b f7783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AppLovinAdLoadListener f7784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final String f7785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.applovin.impl.sdk.m f7786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Collection f7787k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7788l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected ExecutorService f7789m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected ExecutorService f7790n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected List f7791o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d0 f7792p;

    class a implements e0.a {
        a() {
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            l5.this.f7783g.a(uri);
            com.applovin.impl.sdk.o oVar = l5.this.f7610c;
            if (com.applovin.impl.sdk.o.a()) {
                l5 l5Var = l5.this;
                l5Var.f7610c.a(l5Var.f7609b, "Ad updated with muteImageUri = " + uri);
            }
        }
    }

    class b implements e0.a {
        b() {
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            l5.this.f7783g.b(uri);
            com.applovin.impl.sdk.o oVar = l5.this.f7610c;
            if (com.applovin.impl.sdk.o.a()) {
                l5 l5Var = l5.this;
                l5Var.f7610c.a(l5Var.f7609b, "Ad updated with unmuteImageUri = " + uri);
            }
        }
    }

    class c implements e0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e0.a f7795a;

        c(e0.a aVar) {
            this.f7795a = aVar;
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            if (uri == null) {
                com.applovin.impl.sdk.o oVar = l5.this.f7610c;
                if (com.applovin.impl.sdk.o.a()) {
                    l5 l5Var = l5.this;
                    l5Var.f7610c.b(l5Var.f7609b, "Failed to cache video");
                }
                l5.this.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
                Bundle bundle = new Bundle();
                bundle.putLong("ad_id", l5.this.f7783g.getAdIdNumber());
                l5.this.f7608a.t().a(bundle, "video_caching_failed");
                return;
            }
            com.applovin.impl.sdk.o oVar2 = l5.this.f7610c;
            if (com.applovin.impl.sdk.o.a()) {
                l5 l5Var2 = l5.this;
                l5Var2.f7610c.a(l5Var2.f7609b, "Finish caching video for ad #" + l5.this.f7783g.getAdIdNumber() + ". Updating ad with cachedVideoURL = " + uri);
            }
            this.f7795a.a(uri);
        }
    }

    class d implements d0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f7797a;

        d(e eVar) {
            this.f7797a = eVar;
        }

        @Override // com.applovin.impl.d0.c
        public void a(String str, boolean z10) {
            if (z10) {
                l5.this.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                return;
            }
            e eVar = this.f7797a;
            if (eVar != null) {
                eVar.a(str);
            }
        }
    }

    public interface e {
        void a(String str);
    }

    l5(String str, com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(str, kVar);
        this.f7785i = UUID.randomUUID().toString();
        if (bVar == null) {
            throw new IllegalArgumentException("No ad specified.");
        }
        this.f7783g = bVar;
        this.f7784h = appLovinAdLoadListener;
        this.f7786j = kVar.G();
        this.f7787k = h();
        if (((Boolean) kVar.a(x4.I0)).booleanValue()) {
            if (kVar.q0().e()) {
                this.f7789m = kVar.q0().a();
                this.f7790n = kVar.q0().d();
                return;
            }
            String mediationServeId = StringUtils.isValidString(bVar.getMediationServeId()) ? bVar.getMediationServeId() : UUID.randomUUID().toString();
            this.f7789m = kVar.q0().a("com.applovin.sdk.caching." + mediationServeId, ((Integer) kVar.a(x4.K0)).intValue());
            this.f7790n = kVar.q0().a("com.applovin.sdk.caching.html." + mediationServeId, ((Integer) kVar.a(x4.L0)).intValue());
        }
    }

    private Collection h() {
        HashSet hashSet = new HashSet();
        for (char c10 : ((String) this.f7608a.a(x4.D0)).toCharArray()) {
            hashSet.add(Character.valueOf(c10));
        }
        hashSet.add('\"');
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.f7784h;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(this.f7783g);
            this.f7784h = null;
        }
    }

    @Override // com.applovin.impl.v3.a
    public void a(y2 y2Var) {
        if (y2Var.Q().equalsIgnoreCase(this.f7783g.getMediationServeId())) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Updating flag for timeout...");
            }
            g();
        }
        this.f7608a.Z().b(this);
    }

    protected e0 b(String str, e0.a aVar) {
        return a(str, this.f7783g.S(), true, aVar);
    }

    Uri c(String str) {
        return b(str, this.f7783g.S(), true);
    }

    void f() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Rendered new ad:" + this.f7783g);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.ec
            @Override // java.lang.Runnable
            public final void run() {
                this.f7343a.i();
            }
        });
    }

    protected void g() {
        this.f7788l = true;
        List list = this.f7791o;
        if (list != null && !list.isEmpty()) {
            Iterator it = this.f7791o.iterator();
            while (it.hasNext()) {
                ((c0) it.next()).a(true);
            }
        }
        if (this.f7608a.q0().e()) {
            d0 d0Var = this.f7792p;
            if (d0Var != null) {
                d0Var.c();
                return;
            }
            return;
        }
        ExecutorService executorService = this.f7789m;
        if (executorService != null) {
            executorService.shutdown();
            this.f7789m = null;
        }
        ExecutorService executorService2 = this.f7790n;
        if (executorService2 != null) {
            executorService2.shutdown();
            this.f7790n = null;
        }
    }

    void j() {
        if (o0.d()) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Caching mute images...");
        }
        Uri uriA = a(this.f7783g.G(), CampaignEx.JSON_NATIVE_VIDEO_MUTE);
        if (uriA != null) {
            this.f7783g.a(uriA);
        }
        Uri uriA2 = a(this.f7783g.Y(), CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
        if (uriA2 != null) {
            this.f7783g.b(uriA2);
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Ad updated with muteImageFilename = " + this.f7783g.G() + ", unmuteImageFilename = " + this.f7783g.Y());
        }
    }

    protected void k() {
        this.f7608a.Z().b(this);
        if (!this.f7608a.q0().e()) {
            ExecutorService executorService = this.f7789m;
            if (executorService != null) {
                executorService.shutdown();
                this.f7789m = null;
            }
            ExecutorService executorService2 = this.f7790n;
            if (executorService2 != null) {
                executorService2.shutdown();
                this.f7790n = null;
            }
        }
        MaxAdFormat maxAdFormatD = this.f7783g.getAdZone().d();
        if (((Boolean) this.f7608a.a(x4.X0)).booleanValue() && maxAdFormatD != null && maxAdFormatD.isFullscreenAd()) {
            this.f7608a.h().b(this.f7783g);
        }
        this.f7608a.d0().a(this.f7785i);
    }

    protected boolean l() {
        return this.f7788l;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f7783g.b1()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Subscribing to timeout events...");
            }
            this.f7608a.Z().a(this);
        }
    }

    Uri b(String str, List list, boolean z10) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Caching video " + str + "...");
        }
        int iA = this.f7608a.G().a(str, this.f7783g);
        Map mapA = f2.a((AppLovinAdImpl) this.f7783g);
        String strA = this.f7786j.a(a(), str, this.f7783g.getCachePrefix(), list, z10, iA, this.f7785i, mapA);
        if (!StringUtils.isValidString(strA)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Failed to cache video: " + str);
            }
            a(str, "cacheVideo", mapA);
            a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
            return null;
        }
        File fileA = this.f7786j.a(strA, a());
        if (fileA == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Unable to retrieve File from cached video filename = " + strA);
            }
            a(strA, "retrieveVideoFile", mapA);
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileA);
        if (uriFromFile == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Unable to create URI from cached video file = " + fileA);
            }
            a(strA, "extractUriFromVideoFile", mapA);
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Finish caching video for ad #" + this.f7783g.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + strA);
        }
        return uriFromFile;
    }

    protected String c(String str, List list, boolean z10) {
        try {
            InputStream inputStreamA = this.f7786j.a(str, list, z10, f2.a((AppLovinAdImpl) this.f7783g));
            if (inputStreamA == null) {
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
                return null;
            }
            try {
                String strA = this.f7786j.a(inputStreamA);
                inputStreamA.close();
                return strA;
            } finally {
            }
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Unknown failure to read input stream.", th);
            }
            this.f7610c.a(this.f7609b, th);
            this.f7608a.D().a(this.f7609b, "readInputStreamAsString", th);
            return null;
        }
    }

    protected List e() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Caching mute images...");
        }
        ArrayList arrayList = new ArrayList();
        if (this.f7783g.G() != null) {
            arrayList.add(a(this.f7783g.G().toString(), new a()));
        }
        if (this.f7783g.Y() != null) {
            arrayList.add(a(this.f7783g.Y().toString(), new b()));
        }
        return arrayList;
    }

    protected List a(List list) {
        this.f7791o = list;
        return this.f7608a.q0().a(list, this.f7789m);
    }

    protected e0 a(String str, e0.a aVar) {
        return new e0(str, this.f7783g, this.f7785i, this.f7608a, aVar);
    }

    protected e0 a(String str, List list, boolean z10, e0.a aVar) {
        if (TextUtils.isEmpty(str)) {
            if (!com.applovin.impl.sdk.o.a()) {
                return null;
            }
            this.f7610c.a(this.f7609b, "No video to cache, skipping...");
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Caching video " + str + "...");
        }
        return new e0(str, this.f7783g, list, z10, this.f7785i, this.f7608a, new c(aVar));
    }

    protected d0 a(String str, List list, e eVar) {
        d0 d0Var = new d0(str, this.f7783g, list, this.f7790n, this.f7785i, this.f7608a, new d(eVar));
        this.f7792p = d0Var;
        return d0Var;
    }

    protected Uri a(Uri uri, String str) {
        if (uri == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "No " + str + " image to cache");
            }
            return null;
        }
        String string = uri.toString();
        if (TextUtils.isEmpty(string)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Failed to cache " + str + " image");
            }
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Caching " + str + " image...");
        }
        return b(string);
    }

    protected Uri b(String str) {
        return a(str, this.f7783g.S(), true);
    }

    Uri a(String str, List list, boolean z10) {
        try {
            int iA = this.f7608a.G().a(str, this.f7783g);
            Map mapA = f2.a((AppLovinAdImpl) this.f7783g);
            String strA = this.f7786j.a(a(), str, this.f7783g.getCachePrefix(), list, z10, iA, this.f7785i, mapA);
            if (StringUtils.isValidString(strA)) {
                File fileA = this.f7786j.a(strA, a());
                if (fileA != null) {
                    Uri uriFromFile = Uri.fromFile(fileA);
                    if (uriFromFile != null) {
                        return uriFromFile;
                    }
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.b(this.f7609b, "Unable to extract Uri from image file");
                    }
                    a(strA, "extractUriFromImageFile", mapA);
                    return null;
                }
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.b(this.f7609b, "Unable to retrieve File from cached image filename = " + strA);
                }
                a(strA, "retrieveImageFile", mapA);
                return null;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Failed to cache image: " + str);
            }
            a(str, "cacheImageResource", mapA);
            return null;
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Failed to cache image at url = " + str, th);
            }
            Map mapA2 = f2.a((AppLovinAdImpl) this.f7783g);
            CollectionUtils.putStringIfValid("url", str, mapA2);
            this.f7608a.D().a(this.f7609b, "cacheImageResource", th, mapA2);
            return null;
        }
    }

    void a(com.applovin.impl.sdk.ad.b bVar) {
        String strA0 = bVar.a0();
        if (bVar.J0() && StringUtils.isValidString(strA0)) {
            String strA = a(strA0, bVar.S(), bVar);
            bVar.c(strA);
            this.f7610c.f(this.f7609b, "Ad updated with video button HTML assets cached = " + strA);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0038, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.String a(java.lang.String r12, java.util.List r13, com.applovin.impl.sdk.ad.b r14) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.l5.a(java.lang.String, java.util.List, com.applovin.impl.sdk.ad.b):java.lang.String");
    }

    private Uri a(String str, String str2) {
        File fileA = this.f7786j.a(n7.a(Uri.parse(str2), this.f7783g.getCachePrefix(), this.f7608a), com.applovin.impl.sdk.k.o());
        if (fileA == null) {
            return null;
        }
        if (!((Boolean) this.f7608a.a(x4.Q6)).booleanValue() && this.f7786j.a(fileA)) {
            return Uri.parse(AdPayload.FILE_SCHEME + fileA.getAbsolutePath());
        }
        String str3 = str + str2;
        if (!this.f7786j.a(fileA, str3, Arrays.asList(str), this.f7608a.G().a(str3, this.f7783g), this.f7785i, f2.a((AppLovinAdImpl) this.f7783g))) {
            return null;
        }
        return Uri.parse(AdPayload.FILE_SCHEME + fileA.getAbsolutePath());
    }

    void a(int i10) {
        if (this.f7784h != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Calling back ad load failed with error code: " + i10);
            }
            this.f7784h.failedToReceiveAd(i10);
            this.f7784h = null;
        }
        g();
    }

    protected void a(String str, String str2, Map map) {
        HashMap map2 = new HashMap(map);
        CollectionUtils.putStringIfValid("url", str, map2);
        this.f7608a.D().a(d2.M0, str2, map2);
    }
}
