package io.bidmachine;

import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.Context;
import io.bidmachine.protobuf.sdk.Device;
import io.bidmachine.utils.DeviceUtils;

/* JADX INFO: loaded from: classes9.dex */
final class u2 {
    u2() {
    }

    private Context.Device.Connection c(android.content.Context context, ConnectionType connectionType) {
        Context.Device.Connection.Builder builderNewBuilder = Context.Device.Connection.newBuilder();
        builderNewBuilder.setType(connectionType);
        builderNewBuilder.setVpn(DeviceUtils.getVpnStatus(context));
        builderNewBuilder.setProxy(DeviceUtils.getProxyStatus(context));
        return builderNewBuilder.build();
    }

    void a(android.content.Context context, Context.Device.Builder builder, ConnectionType connectionType) {
        builder.setConnection(c(context, connectionType));
    }

    void b(android.content.Context context, Device.Builder builder, ConnectionType connectionType) {
        builder.setConnection(c(context, connectionType));
    }
}
