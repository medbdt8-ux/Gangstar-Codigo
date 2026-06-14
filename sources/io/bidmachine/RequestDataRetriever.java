package io.bidmachine;

import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.Context;
import io.bidmachine.protobuf.sdk.App;
import io.bidmachine.utils.ProtoUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RequestDataRetriever {

    @NotNull
    public static final RequestDataRetriever INSTANCE = new RequestDataRetriever();

    private RequestDataRetriever() {
    }

    @NotNull
    public static final Context collectContext(@NotNull android.content.Context context, @NotNull g2 bidMachineImpl, @NotNull y5 userRestrictionParams, @NotNull TargetingParams targetingParams, @Nullable ConnectionType connectionType, @Nullable AdsType adsType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bidMachineImpl, "bidMachineImpl");
        Intrinsics.checkNotNullParameter(userRestrictionParams, "userRestrictionParams");
        Intrinsics.checkNotNullParameter(targetingParams, "targetingParams");
        Context.Builder builderNewBuilder = Context.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        Context.App.Builder builderNewBuilder2 = Context.App.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
        Publisher publisherO = bidMachineImpl.o();
        if (publisherO != null) {
            publisherO.build(builderNewBuilder2);
        }
        bidMachineImpl.h().build(context, builderNewBuilder2);
        targetingParams.build(builderNewBuilder2);
        App.Builder builderNewBuilder3 = App.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder()");
        targetingParams.fillAppExtension(builderNewBuilder3);
        bidMachineImpl.l().fill(builderNewBuilder3);
        long jK = bidMachineImpl.K(context);
        if (jK > 0) {
            builderNewBuilder3.setFirstLaunchTime(ProtoUtils.msToTimestamp(jK));
        }
        long jQ = bidMachineImpl.q(context);
        if (jQ > 0) {
            builderNewBuilder3.setSdkInstallTime(ProtoUtils.msToTimestamp(jQ));
        }
        builderNewBuilder2.addExtProto(Any.pack(builderNewBuilder3.build()));
        builderNewBuilder.setApp(builderNewBuilder2);
        BlockedParams blockedParams = targetingParams.getBlockedParams();
        if (blockedParams != null) {
            Context.Restrictions.Builder builderNewBuilder4 = Context.Restrictions.newBuilder();
            blockedParams.build(builderNewBuilder4);
            builderNewBuilder.setRestrictions(builderNewBuilder4);
        }
        Context.User.Builder builderNewBuilder5 = Context.User.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder5, "newBuilder()");
        userRestrictionParams.b(builderNewBuilder5);
        if (userRestrictionParams.canSendUserInfo()) {
            targetingParams.build(builderNewBuilder5);
        }
        bidMachineImpl.getSessionParams().g(context, builderNewBuilder5, adsType);
        builderNewBuilder.setUser(builderNewBuilder5);
        Context.Regs.Builder builderNewBuilder6 = Context.Regs.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder6, "newBuilder()");
        userRestrictionParams.a(builderNewBuilder6);
        builderNewBuilder.setRegs(builderNewBuilder6);
        bidMachineImpl.i().a(context, builderNewBuilder, targetingParams, bidMachineImpl.t(), userRestrictionParams, connectionType);
        Context contextBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(contextBuild, "contextBuilder.build()");
        return contextBuild;
    }
}
