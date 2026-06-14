package okhttp3;

import androidx.webkit.ProxyConfig;
import com.facebook.internal.security.CertificateUtil;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import okhttp3.internal.HostnamesKt;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CertificatePinner {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f80183c = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CertificatePinner f80184d = new a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f80185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pd.c f80186b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f80187a = new ArrayList();

        @NotNull
        public final a add(@NotNull String pattern, @NotNull String... pins) {
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Intrinsics.checkNotNullParameter(pins, "pins");
            int length = pins.length;
            int i10 = 0;
            while (i10 < length) {
                String str = pins[i10];
                i10++;
                getPins().add(new c(pattern, str));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final CertificatePinner build() {
            return new CertificatePinner(b0.toSet(this.f80187a), null, 2, 0 == true ? 1 : 0);
        }

        @NotNull
        public final List<c> getPins() {
            return this.f80187a;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final String pin(@NotNull Certificate certificate) {
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return Intrinsics.stringPlus("sha256/", sha256Hash((X509Certificate) certificate).base64());
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }

        @NotNull
        public final ByteString sha1Hash(@NotNull X509Certificate x509Certificate) {
            Intrinsics.checkNotNullParameter(x509Certificate, "<this>");
            ByteString.Companion companion = ByteString.f81071c;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "publicKey.encoded");
            return ByteString.Companion.of$default(companion, encoded, 0, 0, 3, null).sha1();
        }

        @NotNull
        public final ByteString sha256Hash(@NotNull X509Certificate x509Certificate) {
            Intrinsics.checkNotNullParameter(x509Certificate, "<this>");
            ByteString.Companion companion = ByteString.f81071c;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "publicKey.encoded");
            return ByteString.Companion.of$default(companion, encoded, 0, 0, 3, null).sha256();
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f80188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f80189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f80190c;

        public c(@NotNull String pattern, @NotNull String pin) {
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Intrinsics.checkNotNullParameter(pin, "pin");
            if ((!kotlin.text.j.startsWith$default(pattern, "*.", false, 2, (Object) null) || kotlin.text.j.indexOf$default((CharSequence) pattern, ProxyConfig.MATCH_ALL_SCHEMES, 1, false, 4, (Object) null) != -1) && ((!kotlin.text.j.startsWith$default(pattern, "**.", false, 2, (Object) null) || kotlin.text.j.indexOf$default((CharSequence) pattern, ProxyConfig.MATCH_ALL_SCHEMES, 2, false, 4, (Object) null) != -1) && kotlin.text.j.indexOf$default((CharSequence) pattern, ProxyConfig.MATCH_ALL_SCHEMES, 0, false, 6, (Object) null) != -1)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected pattern: ", pattern).toString());
            }
            String canonicalHost = HostnamesKt.toCanonicalHost(pattern);
            if (canonicalHost == null) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("Invalid pattern: ", pattern));
            }
            this.f80188a = canonicalHost;
            if (kotlin.text.j.startsWith$default(pin, "sha1/", false, 2, (Object) null)) {
                this.f80189b = "sha1";
                ByteString.Companion companion = ByteString.f81071c;
                String strSubstring = pin.substring(5);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                ByteString byteStringDecodeBase64 = companion.decodeBase64(strSubstring);
                if (byteStringDecodeBase64 == null) {
                    throw new IllegalArgumentException(Intrinsics.stringPlus("Invalid pin hash: ", pin));
                }
                this.f80190c = byteStringDecodeBase64;
                return;
            }
            if (!kotlin.text.j.startsWith$default(pin, "sha256/", false, 2, (Object) null)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("pins must start with 'sha256/' or 'sha1/': ", pin));
            }
            this.f80189b = "sha256";
            ByteString.Companion companion2 = ByteString.f81071c;
            String strSubstring2 = pin.substring(7);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            ByteString byteStringDecodeBase642 = companion2.decodeBase64(strSubstring2);
            if (byteStringDecodeBase642 == null) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("Invalid pin hash: ", pin));
            }
            this.f80190c = byteStringDecodeBase642;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f80188a, cVar.f80188a) && Intrinsics.areEqual(this.f80189b, cVar.f80189b) && Intrinsics.areEqual(this.f80190c, cVar.f80190c);
        }

        @NotNull
        public final ByteString getHash() {
            return this.f80190c;
        }

        @NotNull
        public final String getHashAlgorithm() {
            return this.f80189b;
        }

        @NotNull
        public final String getPattern() {
            return this.f80188a;
        }

        public int hashCode() {
            return (((this.f80188a.hashCode() * 31) + this.f80189b.hashCode()) * 31) + this.f80190c.hashCode();
        }

        public final boolean matchesCertificate(@NotNull X509Certificate certificate) {
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            String str = this.f80189b;
            if (Intrinsics.areEqual(str, "sha256")) {
                return Intrinsics.areEqual(this.f80190c, CertificatePinner.f80183c.sha256Hash(certificate));
            }
            if (Intrinsics.areEqual(str, "sha1")) {
                return Intrinsics.areEqual(this.f80190c, CertificatePinner.f80183c.sha1Hash(certificate));
            }
            return false;
        }

        public final boolean matchesHostname(@NotNull String hostname) {
            Intrinsics.checkNotNullParameter(hostname, "hostname");
            if (kotlin.text.j.startsWith$default(this.f80188a, "**.", false, 2, (Object) null)) {
                int length = this.f80188a.length() - 3;
                int length2 = hostname.length() - length;
                if (!kotlin.text.j.regionMatches$default(hostname, hostname.length() - length, this.f80188a, 3, length, false, 16, (Object) null)) {
                    return false;
                }
                if (length2 != 0 && hostname.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else {
                if (!kotlin.text.j.startsWith$default(this.f80188a, "*.", false, 2, (Object) null)) {
                    return Intrinsics.areEqual(hostname, this.f80188a);
                }
                int length3 = this.f80188a.length() - 1;
                int length4 = hostname.length() - length3;
                if (!kotlin.text.j.regionMatches$default(hostname, hostname.length() - length3, this.f80188a, 1, length3, false, 16, (Object) null) || kotlin.text.j.lastIndexOf$default((CharSequence) hostname, '.', length4 - 1, false, 4, (Object) null) != -1) {
                    return false;
                }
            }
            return true;
        }

        @NotNull
        public String toString() {
            return this.f80189b + '/' + this.f80190c.base64();
        }
    }

    public CertificatePinner(@NotNull Set<c> pins, @Nullable pd.c cVar) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        this.f80185a = pins;
        this.f80186b = cVar;
    }

    @NotNull
    public static final String pin(@NotNull Certificate certificate) {
        return f80183c.pin(certificate);
    }

    @NotNull
    public static final ByteString sha1Hash(@NotNull X509Certificate x509Certificate) {
        return f80183c.sha1Hash(x509Certificate);
    }

    @NotNull
    public static final ByteString sha256Hash(@NotNull X509Certificate x509Certificate) {
        return f80183c.sha256Hash(x509Certificate);
    }

    public final void check(@NotNull final String hostname, @NotNull final List<? extends Certificate> peerCertificates) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
        check$okhttp(hostname, new oc.a() { // from class: okhttp3.CertificatePinner.check.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final List<X509Certificate> invoke() {
                pd.c certificateChainCleaner$okhttp = CertificatePinner.this.getCertificateChainCleaner$okhttp();
                List<Certificate> listClean = certificateChainCleaner$okhttp == null ? null : certificateChainCleaner$okhttp.clean(peerCertificates, hostname);
                if (listClean == null) {
                    listClean = peerCertificates;
                }
                List<Certificate> list = listClean;
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((X509Certificate) ((Certificate) it.next()));
                }
                return arrayList;
            }
        });
    }

    public final void check$okhttp(@NotNull String hostname, @NotNull oc.a cleanedPeerCertificatesFn) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        List<c> listFindMatchingPins = findMatchingPins(hostname);
        if (listFindMatchingPins.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : list) {
            ByteString byteStringSha256Hash = null;
            ByteString byteStringSha1Hash = null;
            for (c cVar : listFindMatchingPins) {
                String hashAlgorithm = cVar.getHashAlgorithm();
                if (Intrinsics.areEqual(hashAlgorithm, "sha256")) {
                    if (byteStringSha256Hash == null) {
                        byteStringSha256Hash = f80183c.sha256Hash(x509Certificate);
                    }
                    if (Intrinsics.areEqual(cVar.getHash(), byteStringSha256Hash)) {
                        return;
                    }
                } else {
                    if (!Intrinsics.areEqual(hashAlgorithm, "sha1")) {
                        throw new AssertionError(Intrinsics.stringPlus("unsupported hashAlgorithm: ", cVar.getHashAlgorithm()));
                    }
                    if (byteStringSha1Hash == null) {
                        byteStringSha1Hash = f80183c.sha1Hash(x509Certificate);
                    }
                    if (Intrinsics.areEqual(cVar.getHash(), byteStringSha1Hash)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Certificate pinning failure!");
        sb2.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb2.append("\n    ");
            sb2.append(f80183c.pin(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(hostname);
        sb2.append(CertificateUtil.DELIMITER);
        for (c cVar2 : listFindMatchingPins) {
            sb2.append("\n    ");
            sb2.append(cVar2);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) obj;
            if (Intrinsics.areEqual(certificatePinner.f80185a, this.f80185a) && Intrinsics.areEqual(certificatePinner.f80186b, this.f80186b)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final List<c> findMatchingPins(@NotNull String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Set set = this.f80185a;
        List<c> listEmptyList = b0.emptyList();
        for (Object obj : set) {
            if (((c) obj).matchesHostname(hostname)) {
                if (listEmptyList.isEmpty()) {
                    listEmptyList = new ArrayList<>();
                }
                TypeIntrinsics.asMutableList(listEmptyList).add(obj);
            }
        }
        return listEmptyList;
    }

    @Nullable
    public final pd.c getCertificateChainCleaner$okhttp() {
        return this.f80186b;
    }

    @NotNull
    public final Set<c> getPins() {
        return this.f80185a;
    }

    public int hashCode() {
        int iHashCode = (1517 + this.f80185a.hashCode()) * 41;
        pd.c cVar = this.f80186b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    @NotNull
    public final CertificatePinner withCertificateChainCleaner$okhttp(@NotNull pd.c certificateChainCleaner) {
        Intrinsics.checkNotNullParameter(certificateChainCleaner, "certificateChainCleaner");
        return Intrinsics.areEqual(this.f80186b, certificateChainCleaner) ? this : new CertificatePinner(this.f80185a, certificateChainCleaner);
    }

    public final void check(@NotNull String hostname, @NotNull Certificate... peerCertificates) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
        check(hostname, kotlin.collections.n.toList(peerCertificates));
    }

    public /* synthetic */ CertificatePinner(Set set, pd.c cVar, int i10, kotlin.jvm.internal.l lVar) {
        this(set, (i10 & 2) != 0 ? null : cVar);
    }
}
