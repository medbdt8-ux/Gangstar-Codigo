package y1;

import com.google.android.datatransport.Encoding;

/* JADX INFO: loaded from: classes5.dex */
public interface c {
    <T> b getTransport(String str, Class<T> cls, Encoding encoding, a aVar);

    @Deprecated
    <T> b getTransport(String str, Class<T> cls, a aVar);
}
