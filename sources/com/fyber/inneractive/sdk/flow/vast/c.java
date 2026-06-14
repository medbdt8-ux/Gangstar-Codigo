package com.fyber.inneractive.sdk.flow.vast;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.model.vast.a0;
import com.fyber.inneractive.sdk.model.vast.k;
import com.fyber.inneractive.sdk.model.vast.l;
import com.fyber.inneractive.sdk.model.vast.r;
import com.fyber.inneractive.sdk.model.vast.w;
import com.fyber.inneractive.sdk.model.vast.x;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h0;
import com.fyber.inneractive.sdk.util.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15931b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15932c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15933d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15934e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15935f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f15936g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f15937h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f15938i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f15939j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f15940k = new ArrayList();

    public c(boolean z10) {
        this.f15930a = true;
        this.f15930a = z10;
    }

    public final void a(com.fyber.inneractive.sdk.model.vast.b bVar, com.fyber.inneractive.sdk.model.vast.h hVar, int i10) throws b {
        String str;
        List list;
        Integer num;
        Integer num2;
        String str2;
        ArrayList<String> arrayList = hVar.f16141h;
        if (arrayList.size() > 0) {
            for (String str3 : arrayList) {
                if (!h0.e(str3)) {
                    throw new b("Found non-secure click tracking url for companion. url: " + str3, 0);
                }
            }
            if (i10 > 0) {
                this.f15938i.add(hVar);
            }
        }
        String str4 = hVar.f16140g;
        if (!h0.e(str4)) {
            throw new b("Found non-secure click through url: " + str4, 0);
        }
        if (!hVar.a()) {
            if (this.f15939j.contains(hVar)) {
                return;
            }
            this.f15939j.add(hVar);
            return;
        }
        Integer num3 = hVar.f16134a;
        Integer num4 = hVar.f16135b;
        if (num3 == null || num4 == null || num3.intValue() < 100 || num4.intValue() < 100) {
            throw new b("Incompatible size: " + num3 + "," + num4, 16);
        }
        ArrayList<w> arrayList2 = hVar.f16143j;
        for (w wVar : arrayList2) {
            if (!h0.e(wVar.f16178b)) {
                throw new b("Found non-secure tracking event: " + wVar, 0);
            }
        }
        String str5 = hVar.f16136c;
        l lVar = hVar.f16137d;
        if (lVar != null) {
            k kVarA = k.a(lVar.f16145a);
            if (kVarA == null) {
                throw new b("Found invalid creative type: " + lVar.f16145a, 32);
            }
            str = str5;
            list = arrayList2;
            num = num4;
            num2 = num3;
            str2 = str4;
            a(bVar, com.fyber.inneractive.sdk.model.vast.i.Static, i10, num3.intValue(), num4.intValue(), str5, str4, arrayList, list, lVar.f16146b, kVarA);
        } else {
            str = str5;
            list = arrayList2;
            num = num4;
            num2 = num3;
            str2 = str4;
        }
        String str6 = hVar.f16138e;
        if (!TextUtils.isEmpty(str6)) {
            if (!h0.e(str6)) {
                throw new b("Found non-secure iframe url: " + str6, 0);
            }
            a(bVar, com.fyber.inneractive.sdk.model.vast.i.Iframe, i10, num2.intValue(), num.intValue(), str, str2, arrayList, list, str6, null);
        }
        String str7 = hVar.f16139f;
        if (!TextUtils.isEmpty(str7)) {
            a(bVar, com.fyber.inneractive.sdk.model.vast.i.Html, i10, num2.intValue(), num.intValue(), str, str2, arrayList, list, str7, null);
        }
        bVar.f16100g.size();
    }

    public final com.fyber.inneractive.sdk.model.vast.b a(com.fyber.inneractive.sdk.model.vast.f fVar, List list, String str) {
        int iE = o.e();
        int iD = o.d();
        IAlog.a("%sprocess started", "VastProcessor: ");
        if (fVar != null && fVar.f16125c != null) {
            com.fyber.inneractive.sdk.model.vast.b bVar = new com.fyber.inneractive.sdk.model.vast.b(new g(this.f15933d, iE, iD), new d(iE, iD));
            bVar.f16094a = str;
            ArrayList arrayList = fVar.f16125c.f16128c;
            if (arrayList != null) {
                List list2 = list;
                if (!arrayList.isEmpty()) {
                    if (list == null) {
                        list2 = list;
                        if (fVar.f16124b != null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(fVar);
                            list2 = arrayList2;
                        }
                    }
                    if (list2 != null) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            a0 a0Var = ((com.fyber.inneractive.sdk.model.vast.f) it.next()).f16124b;
                            if (a0Var != null) {
                                a(bVar, a0Var);
                            }
                        }
                    }
                    a(bVar, fVar.f16125c);
                    if (bVar.f16097d.size() == 0) {
                        if (this.f15936g.isEmpty()) {
                            throw new h("ErrorNoMediaFiles", "No media files exist after merge");
                        }
                        throw new h("ErrorNoCompatibleMediaFile", "No compatible media files after filtering");
                    }
                    ArrayList<com.fyber.inneractive.sdk.model.vast.c> arrayList3 = new ArrayList(bVar.f16100g);
                    Collections.sort(arrayList3, bVar.f16101h);
                    if (!arrayList3.isEmpty()) {
                        for (com.fyber.inneractive.sdk.model.vast.h hVar : this.f15939j) {
                            if (!hVar.a()) {
                                for (com.fyber.inneractive.sdk.model.vast.c cVar : arrayList3) {
                                    ArrayList arrayList4 = hVar.f16141h;
                                    if (arrayList4 != null) {
                                        Iterator it2 = arrayList4.iterator();
                                        while (it2.hasNext()) {
                                            cVar.a(x.EVENT_CLICK, (String) it2.next());
                                        }
                                    }
                                    String str2 = hVar.f16140g;
                                    if (TextUtils.isEmpty(cVar.f16116g)) {
                                        cVar.f16116g = str2;
                                    }
                                    ArrayList<w> arrayList5 = hVar.f16143j;
                                    if (arrayList5 != null) {
                                        for (w wVar : arrayList5) {
                                            x xVarA = x.a(wVar.f16177a);
                                            String str3 = wVar.f16178b;
                                            if (xVarA != null && str3 != null) {
                                                cVar.a(xVarA, str3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    int i10 = 0;
                    if (IAlog.f18772a == 2) {
                        IAlog.e("%sLogging merged model media files: ", "VastProcessor: ");
                        Iterator it3 = new ArrayList(bVar.f16097d).iterator();
                        int i11 = 0;
                        while (it3.hasNext()) {
                            IAlog.e("%s(%d) %s", "VastProcessor: ", Integer.valueOf(i11), (r) it3.next());
                            i11++;
                        }
                    }
                    if (IAlog.f18772a == 2) {
                        IAlog.e("%sLogging merged model companion ads: ", "VastProcessor: ");
                        ArrayList arrayList6 = new ArrayList(bVar.f16100g);
                        Collections.sort(arrayList6, bVar.f16101h);
                        if (arrayList6.size() > 0) {
                            Iterator it4 = arrayList6.iterator();
                            while (it4.hasNext()) {
                                IAlog.e("%s(%d) %s", "VastProcessor: ", Integer.valueOf(i10), ((com.fyber.inneractive.sdk.model.vast.c) it4.next()).a());
                                i10++;
                            }
                        } else {
                            IAlog.e("%sNo companion ads found!", "VastProcessor: ");
                        }
                    }
                    return bVar;
                }
            }
            throw new h("ErrorNoMediaFiles", "Empty inline with no creatives");
        }
        IAlog.a("%sno inline found", "VastProcessor: ");
        throw new h("ErrorNoMediaFiles", "Empty inline ad found");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.fyber.inneractive.sdk.model.vast.b r17, com.fyber.inneractive.sdk.model.vast.g r18) {
        /*
            Method dump skipped, instruction units count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.flow.vast.c.a(com.fyber.inneractive.sdk.model.vast.b, com.fyber.inneractive.sdk.model.vast.g):void");
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        */
    public final void a(com.fyber.inneractive.sdk.model.vast.b r10, com.fyber.inneractive.sdk.model.vast.i r11, int r12, int r13, int r14, java.lang.String r15, java.lang.String r16, java.util.List r17, java.util.List r18, java.lang.String r19, com.fyber.inneractive.sdk.model.vast.k r20) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.flow.vast.c.a(com.fyber.inneractive.sdk.model.vast.b, com.fyber.inneractive.sdk.model.vast.i, int, int, int, java.lang.String, java.lang.String, java.util.List, java.util.List, java.lang.String, com.fyber.inneractive.sdk.model.vast.k):void");
    }
}
