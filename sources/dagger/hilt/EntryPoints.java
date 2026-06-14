package dagger.hilt;

import q6.a;
import q6.b;

/* JADX INFO: loaded from: classes8.dex */
public final class EntryPoints {
    public static <T> T get(Object obj, Class<T> cls) {
        if (obj instanceof b) {
            return (T) get(((b) obj).generatedComponent(), cls);
        }
        throw new IllegalStateException(String.format("Given component holder %s does not implement %s or %s", obj.getClass(), a.class, b.class));
    }
}
