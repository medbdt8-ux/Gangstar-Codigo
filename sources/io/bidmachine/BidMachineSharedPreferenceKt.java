package io.bidmachine;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.internal.version.VersionMilestone;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class BidMachineSharedPreferenceKt {

    @NotNull
    public static final BidMachineSharedPreferenceKt INSTANCE = new BidMachineSharedPreferenceKt();

    private BidMachineSharedPreferenceKt() {
    }

    @VisibleForTesting
    public final /* synthetic */ void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        k2.c(context);
    }

    public final /* synthetic */ VersionMilestone getCurrentVersionMilestone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return k2.f(context);
    }

    public final /* synthetic */ List getHistoryVersionMilestoneList(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List listG = k2.g(context);
        Intrinsics.checkNotNullExpressionValue(listG, "getHistoryVersionMilestoneList(context)");
        return listG;
    }

    public final /* synthetic */ long getSdkInstallTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return k2.s(context);
    }

    public final /* synthetic */ boolean hasBMIFV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return k2.y(context);
    }

    public final /* synthetic */ String obtainBMIFV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strC = k2.C(context);
        Intrinsics.checkNotNullExpressionValue(strC, "obtainBMIFV(context)");
        return strC;
    }

    public final /* synthetic */ void setCurrentVersionMilestone(Context context, VersionMilestone versionMilestone) {
        Intrinsics.checkNotNullParameter(context, "context");
        k2.G(context, versionMilestone);
    }

    public final /* synthetic */ void setHistoryVersionMilestoneList(Context context, List historyVersionMilestoneList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(historyVersionMilestoneList, "historyVersionMilestoneList");
        k2.H(context, historyVersionMilestoneList);
    }

    public final /* synthetic */ void setSdkInstallTime(Context context, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        k2.K(context, j10);
    }
}
