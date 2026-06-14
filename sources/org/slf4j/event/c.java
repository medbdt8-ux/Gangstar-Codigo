package org.slf4j.event;

import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes10.dex */
public interface c {
    Object[] getArgumentArray();

    List<Object> getArguments();

    default String getCallerBoundary() {
        return null;
    }

    List<b> getKeyValuePairs();

    Level getLevel();

    String getLoggerName();

    List<Marker> getMarkers();

    String getMessage();

    String getThreadName();

    Throwable getThrowable();

    long getTimeStamp();
}
