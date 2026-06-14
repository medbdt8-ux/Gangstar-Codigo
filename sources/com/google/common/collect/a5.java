package com.google.common.collect;

import com.google.common.collect.q4;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
abstract class a5 {

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Field f27304a;

        void a(Object obj, int i10) {
            try {
                this.f27304a.set(obj, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        void b(Object obj, Object obj2) {
            try {
                this.f27304a.set(obj, obj2);
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        private b(Field field) {
            this.f27304a = field;
            field.setAccessible(true);
        }
    }

    static b a(Class cls, String str) {
        try {
            return new b(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e10) {
            throw new AssertionError(e10);
        }
    }

    static void b(Map map, ObjectInputStream objectInputStream) {
        c(map, objectInputStream, objectInputStream.readInt());
    }

    static void c(Map map, ObjectInputStream objectInputStream, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            map.put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    static void d(m4 m4Var, ObjectInputStream objectInputStream) throws IOException {
        e(m4Var, objectInputStream, objectInputStream.readInt());
    }

    static void e(m4 m4Var, ObjectInputStream objectInputStream, int i10) throws IOException {
        for (int i11 = 0; i11 < i10; i11++) {
            Collection<Object> collection = m4Var.get(objectInputStream.readObject());
            int i12 = objectInputStream.readInt();
            for (int i13 = 0; i13 < i12; i13++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    static void f(q4 q4Var, ObjectInputStream objectInputStream) {
        g(q4Var, objectInputStream, objectInputStream.readInt());
    }

    static void g(q4 q4Var, ObjectInputStream objectInputStream, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            q4Var.add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    static int h(ObjectInputStream objectInputStream) {
        return objectInputStream.readInt();
    }

    static void i(Map map, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    static void j(m4 m4Var, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(m4Var.asMap().size());
        for (Map.Entry<Object, Collection<Object>> entry : m4Var.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(entry.getValue().size());
            Iterator<Object> it = entry.getValue().iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    static void k(q4 q4Var, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(q4Var.entrySet().size());
        for (q4.a aVar : q4Var.entrySet()) {
            objectOutputStream.writeObject(aVar.getElement());
            objectOutputStream.writeInt(aVar.getCount());
        }
    }
}
