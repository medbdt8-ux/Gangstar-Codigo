package v8;

import io.bidmachine.media3.common.text.Cue;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface h {
    List<Cue> getCues(long j10);

    long getEventTime(int i10);

    int getEventTimeCount();

    int getNextEventTimeIndex(long j10);
}
