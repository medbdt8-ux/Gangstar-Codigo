package f0;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f54670a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f54671b = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f54672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f54673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final s.e f54674c;

        public a(@NonNull Class<Object> cls, @NonNull Class<Object> cls2, s.e eVar) {
            this.f54672a = cls;
            this.f54673b = cls2;
            this.f54674c = eVar;
        }

        public boolean handles(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f54672a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f54673b);
        }
    }

    private synchronized List a(String str) {
        List arrayList;
        try {
            if (!this.f54670a.contains(str)) {
                this.f54670a.add(str);
            }
            arrayList = (List) this.f54671b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f54671b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized <T, R> void append(@NonNull String str, @NonNull s.e eVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        a(str).add(new a(cls, cls2, eVar));
    }

    @NonNull
    public synchronized <T, R> List<s.e> getDecoders(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f54670a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f54671b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.handles(cls, cls2)) {
                        arrayList.add(aVar.f54674c);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    public synchronized <T, R> List<Class<R>> getResourceClasses(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f54670a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f54671b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.handles(cls, cls2) && !arrayList.contains(aVar.f54673b)) {
                        arrayList.add(aVar.f54673b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> void prepend(@NonNull String str, @NonNull s.e eVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        a(str).add(0, new a(cls, cls2, eVar));
    }

    public synchronized void setBucketPriorityList(@NonNull List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f54670a);
            this.f54670a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f54670a.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f54670a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
