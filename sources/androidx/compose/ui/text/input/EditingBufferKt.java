package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;

/* JADX INFO: loaded from: classes.dex */
public final class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m3835updateRangeAfterDeletepWDy79M(long j10, long j11) {
        int iM3709getLengthimpl;
        int iM3711getMinimpl = TextRange.m3711getMinimpl(j10);
        int iM3710getMaximpl = TextRange.m3710getMaximpl(j10);
        if (TextRange.m3715intersects5zctL8(j11, j10)) {
            if (TextRange.m3703contains5zctL8(j11, j10)) {
                iM3711getMinimpl = TextRange.m3711getMinimpl(j11);
                iM3710getMaximpl = iM3711getMinimpl;
            } else {
                if (TextRange.m3703contains5zctL8(j10, j11)) {
                    iM3709getLengthimpl = TextRange.m3709getLengthimpl(j11);
                } else if (TextRange.m3704containsimpl(j11, iM3711getMinimpl)) {
                    iM3711getMinimpl = TextRange.m3711getMinimpl(j11);
                    iM3709getLengthimpl = TextRange.m3709getLengthimpl(j11);
                } else {
                    iM3710getMaximpl = TextRange.m3711getMinimpl(j11);
                }
                iM3710getMaximpl -= iM3709getLengthimpl;
            }
        } else if (iM3710getMaximpl > TextRange.m3711getMinimpl(j11)) {
            iM3711getMinimpl -= TextRange.m3709getLengthimpl(j11);
            iM3709getLengthimpl = TextRange.m3709getLengthimpl(j11);
            iM3710getMaximpl -= iM3709getLengthimpl;
        }
        return TextRangeKt.TextRange(iM3711getMinimpl, iM3710getMaximpl);
    }
}
