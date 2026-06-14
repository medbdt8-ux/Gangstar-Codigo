package kotlinx.io;

import kotlin.jvm.internal.Intrinsics;
import oc.p;

/* JADX INFO: loaded from: classes10.dex */
public final class BufferKt {
    public static final /* synthetic */ <T> T seek(Buffer buffer, long j10, p lambda) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        if (buffer.getHead() == null) {
            return (T) lambda.invoke(null, -1L);
        }
        if (buffer.getSize() - j10 < j10) {
            Segment tail = buffer.getTail();
            long size = buffer.getSize();
            while (tail != null && size > j10) {
                size -= (long) (tail.getLimit() - tail.getPos());
                if (size <= j10) {
                    break;
                }
                tail = tail.getPrev();
            }
            return (T) lambda.invoke(tail, Long.valueOf(size));
        }
        Segment head = buffer.getHead();
        long j11 = 0;
        while (head != null) {
            long limit = ((long) (head.getLimit() - head.getPos())) + j11;
            if (limit > j10) {
                break;
            }
            head = head.getNext();
            j11 = limit;
        }
        return (T) lambda.invoke(head, Long.valueOf(j11));
    }
}
