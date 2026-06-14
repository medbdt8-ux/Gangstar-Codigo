package com.hyprmx.android.sdk.overlay;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 implements o0 {
    @Override // com.hyprmx.android.sdk.overlay.o0
    public final void a(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        Intent intent2 = new Intent("android.intent.action.CHOOSER");
        intent2.putExtra("android.intent.extra.INTENT", intent);
        intent2.putExtra("android.intent.extra.TITLE", "Image Chooser");
        activity.startActivityForResult(intent2, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.hyprmx.android.sdk.overlay.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.content.Context r4, int r5, int r6, android.content.Intent r7, com.hyprmx.android.sdk.core.q0 r8, jc.c r9) {
        /*
            r3 = this;
            boolean r4 = r9 instanceof com.hyprmx.android.sdk.overlay.p0
            if (r4 == 0) goto L13
            r4 = r9
            com.hyprmx.android.sdk.overlay.p0 r4 = (com.hyprmx.android.sdk.overlay.p0) r4
            int r0 = r4.f32102c
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.f32102c = r0
            goto L18
        L13:
            com.hyprmx.android.sdk.overlay.p0 r4 = new com.hyprmx.android.sdk.overlay.p0
            r4.<init>(r3, r9)
        L18:
            java.lang.Object r9 = r4.f32100a
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r4 = r4.f32102c
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L36
            if (r4 != r0) goto L2e
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L2b
            r4 = r1
            r8 = r4
            goto L69
        L2b:
            r4 = move-exception
            r8 = r1
            goto L71
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r5 == r0) goto L3e
            kotlin.m r4 = kotlin.m.f77947a
            return r4
        L3e:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "processActivityResult REQUEST_IMAGE_CAPTURE returned with result code "
            r4.<init>(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            com.hyprmx.android.sdk.utility.HyprMXLog.d(r4)
            r4 = -1
            if (r6 == r4) goto L58
            r8.imageCaptured(r1)
            kotlin.m r4 = kotlin.m.f77947a
            return r4
        L58:
            if (r7 == 0) goto L68
            java.lang.String r4 = r7.getDataString()     // Catch: java.lang.Exception -> L66
            if (r4 != 0) goto L61
            goto L68
        L61:
            java.lang.String r4 = r7.getDataString()     // Catch: java.lang.Exception -> L66
            goto L6d
        L66:
            r4 = move-exception
            goto L71
        L68:
            r4 = r3
        L69:
            r4.getClass()     // Catch: java.lang.Exception -> L66
            r4 = r1
        L6d:
            r8.imageCaptured(r4)     // Catch: java.lang.Exception -> L66
            goto L79
        L71:
            java.lang.String r5 = "Problem processing activity result."
            com.hyprmx.android.sdk.utility.HyprMXLog.e(r5, r4)
            r8.imageCaptured(r1)
        L79:
            kotlin.m r4 = kotlin.m.f77947a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.overlay.q0.a(android.content.Context, int, int, android.content.Intent, com.hyprmx.android.sdk.core.q0, jc.c):java.lang.Object");
    }
}
