package io.bidmachine.media3.extractor.text;

import io.bidmachine.media3.common.text.Cue;
import java.util.List;
import v8.h;

/* JADX INFO: loaded from: classes9.dex */
public class LegacySubtitleUtil {
    private static int a(h hVar, long j10) {
        if (j10 == -9223372036854775807L) {
            return 0;
        }
        int nextEventTimeIndex = hVar.getNextEventTimeIndex(j10);
        if (nextEventTimeIndex == -1) {
            nextEventTimeIndex = hVar.getEventTimeCount();
        }
        return (nextEventTimeIndex <= 0 || hVar.getEventTime(nextEventTimeIndex + (-1)) != j10) ? nextEventTimeIndex : nextEventTimeIndex - 1;
    }

    private static void b(h hVar, int i10, io.bidmachine.media3.common.util.h hVar2) {
        long eventTime = hVar.getEventTime(i10);
        List<Cue> cues = hVar.getCues(eventTime);
        if (cues.isEmpty()) {
            return;
        }
        if (i10 == hVar.getEventTimeCount() - 1) {
            throw new IllegalStateException();
        }
        long eventTime2 = hVar.getEventTime(i10 + 1) - hVar.getEventTime(i10);
        if (eventTime2 > 0) {
            hVar2.accept(new v8.d(cues, eventTime, eventTime2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void toCuesWithTiming(v8.h r11, io.bidmachine.media3.extractor.text.SubtitleParser.OutputOptions r12, io.bidmachine.media3.common.util.h r13) {
        /*
            long r0 = r12.f62167a
            int r0 = a(r11, r0)
            long r1 = r12.f62167a
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 0
            if (r1 == 0) goto L3b
            int r1 = r11.getEventTimeCount()
            if (r0 >= r1) goto L3b
            long r3 = r12.f62167a
            java.util.List r6 = r11.getCues(r3)
            long r3 = r11.getEventTime(r0)
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L3b
            long r7 = r12.f62167a
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 >= 0) goto L3b
            v8.d r1 = new v8.d
            long r9 = r3 - r7
            r5 = r1
            r5.<init>(r6, r7, r9)
            r13.accept(r1)
            r1 = 1
            goto L3c
        L3b:
            r1 = r2
        L3c:
            r3 = r0
        L3d:
            int r4 = r11.getEventTimeCount()
            if (r3 >= r4) goto L49
            b(r11, r3, r13)
            int r3 = r3 + 1
            goto L3d
        L49:
            boolean r3 = r12.f62168b
            if (r3 == 0) goto L76
            if (r1 == 0) goto L51
            int r0 = r0 + (-1)
        L51:
            if (r2 >= r0) goto L59
            b(r11, r2, r13)
            int r2 = r2 + 1
            goto L51
        L59:
            if (r1 == 0) goto L76
            v8.d r1 = new v8.d
            long r2 = r12.f62167a
            java.util.List r4 = r11.getCues(r2)
            long r5 = r11.getEventTime(r0)
            long r2 = r12.f62167a
            long r11 = r11.getEventTime(r0)
            long r7 = r2 - r11
            r3 = r1
            r3.<init>(r4, r5, r7)
            r13.accept(r1)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.text.LegacySubtitleUtil.toCuesWithTiming(v8.h, io.bidmachine.media3.extractor.text.SubtitleParser$OutputOptions, io.bidmachine.media3.common.util.h):void");
    }
}
