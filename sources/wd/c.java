package wd;

import java.util.function.Supplier;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes4.dex */
public interface c {
    c addArgument(Object obj);

    c addArgument(Supplier<?> supplier);

    c addKeyValue(String str, Object obj);

    c addKeyValue(String str, Supplier<Object> supplier);

    c addMarker(Marker marker);

    void log();

    void log(String str);

    void log(String str, Object obj);

    void log(String str, Object obj, Object obj2);

    void log(String str, Object... objArr);

    void log(Supplier<String> supplier);

    c setCause(Throwable th);

    c setMessage(String str);

    c setMessage(Supplier<String> supplier);
}
