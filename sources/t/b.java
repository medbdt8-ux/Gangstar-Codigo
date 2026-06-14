package t;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    void clearMemory();

    <T> T get(int i10, Class<T> cls);

    <T> T getExact(int i10, Class<T> cls);

    <T> void put(T t10);

    @Deprecated
    <T> void put(T t10, Class<T> cls);

    void trimMemory(int i10);
}
