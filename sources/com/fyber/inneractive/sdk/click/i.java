package com.fyber.inneractive.sdk.click;

import android.net.Uri;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15205c = false;

    public i(boolean z10, String str) {
        this.f15203a = str;
        this.f15204b = z10;
    }

    @Override // com.fyber.inneractive.sdk.click.a
    public final boolean a(Uri uri, r rVar) {
        return !this.f15205c && ("fybernativebrowser".equalsIgnoreCase(uri.getScheme()) || "fybernativebrowser".equalsIgnoreCase(this.f15203a) || this.f15204b || uri.toString().contains("FYBER_OPEN_BROWSER"));
    }

    @Override // com.fyber.inneractive.sdk.click.a
    public final void cancel() {
        this.f15205c = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    @Override // com.fyber.inneractive.sdk.click.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.fyber.inneractive.sdk.click.b a(android.content.Context r8, android.net.Uri r9, java.util.List r10) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.click.i.a(android.content.Context, android.net.Uri, java.util.List):com.fyber.inneractive.sdk.click.b");
    }
}
