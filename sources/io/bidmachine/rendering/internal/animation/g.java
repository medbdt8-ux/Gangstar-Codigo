package io.bidmachine.rendering.internal.animation;

import io.bidmachine.rendering.model.SideType;
import kotlin.jvm.internal.Intrinsics;
import v9.d0;
import v9.n;

/* JADX INFO: loaded from: classes9.dex */
public abstract class g {
    public static final SideType a(n nVar) {
        d0 rightSideBindParams;
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        if (nVar.getLeftSideBindParams() != null) {
            d0 leftSideBindParams = nVar.getLeftSideBindParams();
            if (leftSideBindParams != null) {
                return leftSideBindParams.getTargetSideType();
            }
        } else if (nVar.getRightSideBindParams() != null && (rightSideBindParams = nVar.getRightSideBindParams()) != null) {
            return rightSideBindParams.getTargetSideType();
        }
        return null;
    }

    public static final SideType b(n nVar) {
        d0 bottomSideBindParams;
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        if (nVar.getTopSideBindParams() != null) {
            d0 topSideBindParams = nVar.getTopSideBindParams();
            if (topSideBindParams != null) {
                return topSideBindParams.getTargetSideType();
            }
        } else if (nVar.getBottomSideBindParams() != null && (bottomSideBindParams = nVar.getBottomSideBindParams()) != null) {
            return bottomSideBindParams.getTargetSideType();
        }
        return null;
    }
}
