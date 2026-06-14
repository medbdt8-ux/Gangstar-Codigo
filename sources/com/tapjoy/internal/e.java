package com.tapjoy.internal;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static g f53285a;

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.app.Activity r5) {
        /*
            com.tapjoy.internal.g r0 = com.tapjoy.internal.e.f53285a
            if (r0 == 0) goto L6b
            if (r5 == 0) goto L4d
            int r1 = r5.getTaskId()
            r2 = -1
            if (r1 != r2) goto Le
            goto L4d
        Le:
            android.content.Intent r5 = r5.getIntent()
            if (r5 == 0) goto L4d
            java.util.Set r2 = r5.getCategories()
            if (r2 == 0) goto L4d
            java.lang.String r3 = "android.intent.category.LAUNCHER"
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L4d
            java.lang.String r2 = r5.getAction()
            java.lang.String r3 = "android.intent.action.MAIN"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L4d
            android.content.ComponentName r5 = r5.getComponent()
            if (r5 != 0) goto L35
            goto L4d
        L35:
            java.lang.String r5 = r5.getClassName()
            java.util.HashMap r2 = r0.f53305b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            java.lang.Object r5 = r2.put(r5, r3)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L63
            int r5 = r5.intValue()
            if (r5 != r1) goto L63
        L4d:
            boolean r5 = r0.f53307d
            if (r5 != 0) goto L68
            com.tapjoy.internal.f2 r5 = r0.f53306c
            r5.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.NullPointerException -> L63
            long r3 = r5.f53303b     // Catch: java.lang.NullPointerException -> L63
            long r1 = r1 - r3
            long r3 = r5.f53302a     // Catch: java.lang.NullPointerException -> L63
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L68
        L63:
            com.tapjoy.internal.f r5 = r0.f53308e
            r5.c()
        L68:
            r5 = 1
            r0.f53307d = r5
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.e.a(android.app.Activity):void");
    }
}
