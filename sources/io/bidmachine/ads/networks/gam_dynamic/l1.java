package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;
import java.net.SocketTimeoutException;
import java.net.URLConnection;
import java.net.UnknownHostException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes9.dex */
public class l1 extends NetworkRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f55718b;

    public interface b extends NetworkRequest.b, NetworkRequest.c {
        /* synthetic */ void onCanceled();

        @Override // io.bidmachine.core.NetworkRequest.b
        /* synthetic */ void onFail(@Nullable Object obj);

        @Override // io.bidmachine.core.NetworkRequest.b
        /* synthetic */ void onSuccess(@Nullable Object obj);
    }

    private static class c extends NetworkRequest.f {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.core.NetworkRequest.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Waterfall.Configuration createSuccessResult(NetworkRequest networkRequest, URLConnection uRLConnection, byte[] bArr) {
            return Waterfall.parseFrom(bArr).getResponse();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.core.NetworkRequest.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public byte[] obtainData(NetworkRequest networkRequest, URLConnection uRLConnection, Waterfall.Result result) {
            return Waterfall.newBuilder().setRequest(result).build().toByteArray();
        }

        @Override // io.bidmachine.core.NetworkRequest.f
        protected void prepareHeaders(NetworkRequest networkRequest, URLConnection uRLConnection) {
            uRLConnection.setRequestProperty("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
        }
    }

    public l1(@NonNull String str, @NonNull Waterfall.Result result, int i10) {
        super(NetworkRequest.Method.Post, null, result);
        this.f55717a = str;
        this.f55718b = i10;
        setDataBinder(new c());
    }

    @Override // io.bidmachine.core.NetworkRequest
    protected String getBaseUrl() {
        return this.f55717a;
    }

    @Override // io.bidmachine.core.NetworkRequest
    protected void prepareRequestParams(URLConnection uRLConnection) {
        super.prepareRequestParams(uRLConnection);
        uRLConnection.setConnectTimeout(this.f55718b);
        uRLConnection.setReadTimeout(this.f55718b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.core.NetworkRequest
    public BMError obtainError(URLConnection uRLConnection, int i10) {
        BMError bMErrorInternal;
        if (i10 >= 200 && i10 < 300) {
            return BMError.f65025s;
        }
        if (i10 >= 400 && i10 < 500) {
            bMErrorInternal = BMError.f65013g;
        } else if (i10 >= 500 && i10 < 600) {
            bMErrorInternal = BMError.f65014h;
        } else {
            bMErrorInternal = BMError.internal("Unknown server error");
        }
        return new BMError(bMErrorInternal, i10, "Server returned " + i10 + " code");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.core.NetworkRequest
    public BMError obtainError(URLConnection uRLConnection, Throwable th) {
        if (th instanceof UnknownHostException) {
            return BMError.f65011e;
        }
        if (!(th instanceof SocketTimeoutException) && !(th instanceof ConnectTimeoutException)) {
            return BMError.throwable("Unknown api request error", th);
        }
        return BMError.f65012f;
    }
}
