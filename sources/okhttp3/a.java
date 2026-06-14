package okhttp3;

import androidx.webkit.ProxyConfig;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f80483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SocketFactory f80484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SSLSocketFactory f80485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HostnameVerifier f80486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CertificatePinner f80487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f80488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Proxy f80489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ProxySelector f80490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HttpUrl f80491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f80492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f80493k;

    public a(@NotNull String uriHost, int i10, @NotNull j dns, @NotNull SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable CertificatePinner certificatePinner, @NotNull b proxyAuthenticator, @Nullable Proxy proxy, @NotNull List<? extends Protocol> protocols, @NotNull List<ConnectionSpec> connectionSpecs, @NotNull ProxySelector proxySelector) {
        Intrinsics.checkNotNullParameter(uriHost, "uriHost");
        Intrinsics.checkNotNullParameter(dns, "dns");
        Intrinsics.checkNotNullParameter(socketFactory, "socketFactory");
        Intrinsics.checkNotNullParameter(proxyAuthenticator, "proxyAuthenticator");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        Intrinsics.checkNotNullParameter(proxySelector, "proxySelector");
        this.f80483a = dns;
        this.f80484b = socketFactory;
        this.f80485c = sSLSocketFactory;
        this.f80486d = hostnameVerifier;
        this.f80487e = certificatePinner;
        this.f80488f = proxyAuthenticator;
        this.f80489g = proxy;
        this.f80490h = proxySelector;
        this.f80491i = new HttpUrl.Builder().scheme(sSLSocketFactory != null ? "https" : ProxyConfig.MATCH_HTTP).host(uriHost).port(i10).build();
        this.f80492j = Util.toImmutableList(protocols);
        this.f80493k = Util.toImmutableList(connectionSpecs);
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_certificatePinner, reason: not valid java name */
    public final CertificatePinner m9028deprecated_certificatePinner() {
        return this.f80487e;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_connectionSpecs, reason: not valid java name */
    public final List<ConnectionSpec> m9029deprecated_connectionSpecs() {
        return this.f80493k;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_dns, reason: not valid java name */
    public final j m9030deprecated_dns() {
        return this.f80483a;
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_hostnameVerifier, reason: not valid java name */
    public final HostnameVerifier m9031deprecated_hostnameVerifier() {
        return this.f80486d;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_protocols, reason: not valid java name */
    public final List<Protocol> m9032deprecated_protocols() {
        return this.f80492j;
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_proxy, reason: not valid java name */
    public final Proxy m9033deprecated_proxy() {
        return this.f80489g;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_proxyAuthenticator, reason: not valid java name */
    public final b m9034deprecated_proxyAuthenticator() {
        return this.f80488f;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_proxySelector, reason: not valid java name */
    public final ProxySelector m9035deprecated_proxySelector() {
        return this.f80490h;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_socketFactory, reason: not valid java name */
    public final SocketFactory m9036deprecated_socketFactory() {
        return this.f80484b;
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_sslSocketFactory, reason: not valid java name */
    public final SSLSocketFactory m9037deprecated_sslSocketFactory() {
        return this.f80485c;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_url, reason: not valid java name */
    public final HttpUrl m9038deprecated_url() {
        return this.f80491i;
    }

    @Nullable
    public final CertificatePinner certificatePinner() {
        return this.f80487e;
    }

    @NotNull
    public final List<ConnectionSpec> connectionSpecs() {
        return this.f80493k;
    }

    @NotNull
    public final j dns() {
        return this.f80483a;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f80491i, aVar.f80491i) && equalsNonHost$okhttp(aVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equalsNonHost$okhttp(@NotNull a that) {
        Intrinsics.checkNotNullParameter(that, "that");
        return Intrinsics.areEqual(this.f80483a, that.f80483a) && Intrinsics.areEqual(this.f80488f, that.f80488f) && Intrinsics.areEqual(this.f80492j, that.f80492j) && Intrinsics.areEqual(this.f80493k, that.f80493k) && Intrinsics.areEqual(this.f80490h, that.f80490h) && Intrinsics.areEqual(this.f80489g, that.f80489g) && Intrinsics.areEqual(this.f80485c, that.f80485c) && Intrinsics.areEqual(this.f80486d, that.f80486d) && Intrinsics.areEqual(this.f80487e, that.f80487e) && this.f80491i.port() == that.f80491i.port();
    }

    public int hashCode() {
        return ((((((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f80491i.hashCode()) * 31) + this.f80483a.hashCode()) * 31) + this.f80488f.hashCode()) * 31) + this.f80492j.hashCode()) * 31) + this.f80493k.hashCode()) * 31) + this.f80490h.hashCode()) * 31) + Objects.hashCode(this.f80489g)) * 31) + Objects.hashCode(this.f80485c)) * 31) + Objects.hashCode(this.f80486d)) * 31) + Objects.hashCode(this.f80487e);
    }

    @Nullable
    public final HostnameVerifier hostnameVerifier() {
        return this.f80486d;
    }

    @NotNull
    public final List<Protocol> protocols() {
        return this.f80492j;
    }

    @Nullable
    public final Proxy proxy() {
        return this.f80489g;
    }

    @NotNull
    public final b proxyAuthenticator() {
        return this.f80488f;
    }

    @NotNull
    public final ProxySelector proxySelector() {
        return this.f80490h;
    }

    @NotNull
    public final SocketFactory socketFactory() {
        return this.f80484b;
    }

    @Nullable
    public final SSLSocketFactory sslSocketFactory() {
        return this.f80485c;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f80491i.host());
        sb2.append(':');
        sb2.append(this.f80491i.port());
        sb2.append(", ");
        Proxy proxy = this.f80489g;
        sb2.append(proxy != null ? Intrinsics.stringPlus("proxy=", proxy) : Intrinsics.stringPlus("proxySelector=", this.f80490h));
        sb2.append('}');
        return sb2.toString();
    }

    @NotNull
    public final HttpUrl url() {
        return this.f80491i;
    }
}
