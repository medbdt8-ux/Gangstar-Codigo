package com.fyber.inneractive.sdk.flow.storepromo.loader.network.callbacks;

import com.fyber.inneractive.sdk.flow.storepromo.loader.g;
import com.fyber.inneractive.sdk.network.f0;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f15880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.flow.storepromo.model.b f15881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15883d;

    public b(com.fyber.inneractive.sdk.flow.storepromo.model.b bVar, String str, g gVar) {
        this.f15881b = bVar;
        this.f15882c = str;
        this.f15880a = gVar;
        this.f15883d = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    @Override // com.fyber.inneractive.sdk.network.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.Object r7, java.lang.Exception r8, boolean r9) {
        /*
            r6 = this;
            java.lang.String r7 = (java.lang.String) r7
            r9 = 0
            r0 = 1
            if (r7 == 0) goto L39
            if (r8 != 0) goto L39
            com.fyber.inneractive.sdk.flow.storepromo.loader.g r8 = r6.f15880a
            com.fyber.inneractive.sdk.flow.storepromo.model.b r1 = r6.f15881b
            int r2 = r6.f15883d
            r8.getClass()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3}
            java.lang.String r4 = "StorePromoResourcesLoader: onAssetDownloaded: type: %s, sortIndex: %s"
            com.fyber.inneractive.sdk.util.IAlog.a(r4, r3)
            com.fyber.inneractive.sdk.flow.storepromo.model.c r3 = r8.f15851d
            com.fyber.inneractive.sdk.flow.storepromo.model.a r4 = new com.fyber.inneractive.sdk.flow.storepromo.model.a
            r4.<init>(r7, r1, r2)
            java.util.ArrayList r7 = r3.f15890a
            r7.add(r4)
            com.fyber.inneractive.sdk.flow.storepromo.model.b r7 = com.fyber.inneractive.sdk.flow.storepromo.model.b.SCREENSHOT
            if (r1 != r7) goto L33
            int r7 = r3.f15898i
            int r7 = r7 + r0
            r3.f15898i = r7
        L33:
            r7 = 0
            r8.a(r7, r9, r7, r7)
            goto La7
        L39:
            boolean r7 = r8 instanceof com.fyber.inneractive.sdk.flow.storepromo.loader.network.exception.a
            if (r7 == 0) goto L40
            com.fyber.inneractive.sdk.flow.storepromo.events.a r7 = com.fyber.inneractive.sdk.flow.storepromo.events.a.FILE_SIZE_EXCEEDS_LIMIT
            goto L42
        L40:
            com.fyber.inneractive.sdk.flow.storepromo.events.a r7 = com.fyber.inneractive.sdk.flow.storepromo.events.a.DOWNLOAD_RESOURCE_ERROR
        L42:
            com.fyber.inneractive.sdk.flow.storepromo.model.b r1 = r6.f15881b
            if (r8 == 0) goto L56
            java.lang.String r2 = r8.getMessage()
            if (r2 == 0) goto L51
            java.lang.String r8 = r8.getMessage()
            goto L58
        L51:
            java.lang.String r8 = r8.toString()
            goto L58
        L56:
            java.lang.String r8 = ""
        L58:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable download store promo asset type: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = ", error: "
            r2.append(r1)
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            com.fyber.inneractive.sdk.flow.storepromo.loader.g r1 = r6.f15880a
            java.lang.String r2 = r6.f15882c
            com.fyber.inneractive.sdk.flow.storepromo.model.b r3 = r6.f15881b
            int[] r4 = com.fyber.inneractive.sdk.flow.storepromo.loader.network.callbacks.a.f15879a
            int r3 = r3.ordinal()
            r3 = r4[r3]
            r4 = 2
            if (r3 == r0) goto L93
            if (r3 == r4) goto L90
            r5 = 3
            if (r3 == r5) goto L8d
            r5 = 4
            if (r3 == r5) goto L8a
            com.fyber.inneractive.sdk.flow.storepromo.loader.network.b r3 = com.fyber.inneractive.sdk.flow.storepromo.loader.network.b.UNKNOWN_FAILURE
            goto L95
        L8a:
            com.fyber.inneractive.sdk.flow.storepromo.loader.network.b r3 = com.fyber.inneractive.sdk.flow.storepromo.loader.network.b.RATING_ICON_FAILURE
            goto L95
        L8d:
            com.fyber.inneractive.sdk.flow.storepromo.loader.network.b r3 = com.fyber.inneractive.sdk.flow.storepromo.loader.network.b.VIDEO_FAILURE
            goto L95
        L90:
            com.fyber.inneractive.sdk.flow.storepromo.loader.network.b r3 = com.fyber.inneractive.sdk.flow.storepromo.loader.network.b.SCREENSHOT_FAILURE
            goto L95
        L93:
            com.fyber.inneractive.sdk.flow.storepromo.loader.network.b r3 = com.fyber.inneractive.sdk.flow.storepromo.loader.network.b.APP_ICON_FAILURE
        L95:
            com.fyber.inneractive.sdk.flow.storepromo.loader.network.b r5 = com.fyber.inneractive.sdk.flow.storepromo.loader.network.b.SCREENSHOT_FAILURE
            if (r3 != r5) goto La3
            int r3 = r1.f15853f
            int r5 = r1.f15854g
            int r5 = r5 + r0
            r1.f15854g = r5
            int r3 = r3 - r5
            if (r3 >= r4) goto La4
        La3:
            r9 = r0
        La4:
            r1.a(r7, r9, r8, r2)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.flow.storepromo.loader.network.callbacks.b.a(java.lang.Object, java.lang.Exception, boolean):void");
    }

    public b(com.fyber.inneractive.sdk.flow.storepromo.model.b bVar, String str, g gVar, int i10) {
        this.f15881b = bVar;
        this.f15882c = str;
        this.f15880a = gVar;
        this.f15883d = i10;
    }
}
