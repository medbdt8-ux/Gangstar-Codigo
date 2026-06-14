package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionSpec;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f80682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f80683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f80684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f80685d;

    public b(@NotNull List<ConnectionSpec> connectionSpecs) {
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        this.f80682a = connectionSpecs;
    }

    private final boolean a(SSLSocket sSLSocket) {
        int i10 = this.f80683b;
        int size = this.f80682a.size();
        while (i10 < size) {
            int i11 = i10 + 1;
            if (((ConnectionSpec) this.f80682a.get(i10)).isCompatible(sSLSocket)) {
                return true;
            }
            i10 = i11;
        }
        return false;
    }

    @NotNull
    public final ConnectionSpec configureSecureSocket(@NotNull SSLSocket sslSocket) throws IOException {
        ConnectionSpec connectionSpec;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        int i10 = this.f80683b;
        int size = this.f80682a.size();
        while (true) {
            if (i10 >= size) {
                connectionSpec = null;
                break;
            }
            int i11 = i10 + 1;
            connectionSpec = (ConnectionSpec) this.f80682a.get(i10);
            if (connectionSpec.isCompatible(sslSocket)) {
                this.f80683b = i11;
                break;
            }
            i10 = i11;
        }
        if (connectionSpec != null) {
            this.f80684c = a(sslSocket);
            connectionSpec.apply$okhttp(sslSocket, this.f80685d);
            return connectionSpec;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unable to find acceptable protocols. isFallback=");
        sb2.append(this.f80685d);
        sb2.append(", modes=");
        sb2.append(this.f80682a);
        sb2.append(", supported protocols=");
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        Intrinsics.checkNotNull(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        sb2.append(string);
        throw new UnknownServiceException(sb2.toString());
    }

    public final boolean connectionFailed(@NotNull IOException e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        this.f80685d = true;
        return (!this.f80684c || (e10 instanceof ProtocolException) || (e10 instanceof InterruptedIOException) || ((e10 instanceof SSLHandshakeException) && (e10.getCause() instanceof CertificateException)) || (e10 instanceof SSLPeerUnverifiedException) || !(e10 instanceof SSLException)) ? false : true;
    }
}
