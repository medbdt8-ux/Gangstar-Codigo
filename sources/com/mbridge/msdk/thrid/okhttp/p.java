package com.mbridge.msdk.thrid.okhttp;

import androidx.browser.trusted.sharing.ShareTarget;
import com.applovin.shadow.okhttp3.HttpUrl;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u f45461c = u.a(ShareTarget.ENCODING_TYPE_URL_ENCODED);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f45462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f45463b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f45464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<String> f45465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Charset f45466c;

        public a() {
            this(null);
        }

        public a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.f45464a.add(s.a(str, HttpUrl.FORM_ENCODE_SET, false, false, true, true, this.f45466c));
            this.f45465b.add(s.a(str2, HttpUrl.FORM_ENCODE_SET, false, false, true, true, this.f45466c));
            return this;
        }

        public a(Charset charset) {
            this.f45464a = new ArrayList();
            this.f45465b = new ArrayList();
            this.f45466c = charset;
        }

        public p a() {
            return new p(this.f45464a, this.f45465b);
        }
    }

    p(List<String> list, List<String> list2) {
        this.f45462a = com.mbridge.msdk.thrid.okhttp.internal.c.a(list);
        this.f45463b = com.mbridge.msdk.thrid.okhttp.internal.c.a(list2);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.z
    public long a() {
        return a((com.mbridge.msdk.thrid.okio.d) null, true);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.z
    public u b() {
        return f45461c;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.z
    public void a(com.mbridge.msdk.thrid.okio.d dVar) throws IOException {
        a(dVar, false);
    }

    private long a(com.mbridge.msdk.thrid.okio.d dVar, boolean z10) {
        com.mbridge.msdk.thrid.okio.c cVarA;
        if (z10) {
            cVarA = new com.mbridge.msdk.thrid.okio.c();
        } else {
            cVarA = dVar.a();
        }
        int size = this.f45462a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                cVarA.writeByte(38);
            }
            cVarA.a(this.f45462a.get(i10));
            cVarA.writeByte(61);
            cVarA.a(this.f45463b.get(i10));
        }
        if (!z10) {
            return 0L;
        }
        long size2 = cVarA.size();
        cVarA.k();
        return size2;
    }
}
