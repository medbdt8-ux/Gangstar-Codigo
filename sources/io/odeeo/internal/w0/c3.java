package io.odeeo.internal.w0;

import io.odeeo.internal.w0.h2;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class c3 {

    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Field f75653a;

        public void a(T t10, Object obj) {
            try {
                this.f75653a.set(t10, obj);
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        public b(Field field) {
            this.f75653a = field;
            field.setAccessible(true);
        }

        public void a(T t10, int i10) {
            try {
                this.f75653a.set(t10, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public static int a(ObjectInputStream objectInputStream) throws IOException {
        return objectInputStream.readInt();
    }

    public static <E> void a(h2<E> h2Var, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(h2Var.entrySet().size());
        for (h2.a<E> aVar : h2Var.entrySet()) {
            objectOutputStream.writeObject(aVar.getElement());
            objectOutputStream.writeInt(aVar.getCount());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> void a(h2<E> h2Var, ObjectInputStream objectInputStream, int i10) throws IOException, ClassNotFoundException {
        for (int i11 = 0; i11 < i10; i11++) {
            h2Var.add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    public static <K, V> void a(e2<K, V> e2Var, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(e2Var.asMap().size());
        for (Map.Entry<K, Collection<V>> entry : e2Var.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(entry.getValue().size());
            Iterator<V> it = entry.getValue().iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    public static <T> b<T> a(Class<T> cls, String str) {
        try {
            return new b<>(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e10) {
            throw new AssertionError(e10);
        }
    }
}
