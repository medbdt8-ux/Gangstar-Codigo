package d0;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.transcode.UnitTranscoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f54201a = new ArrayList();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class f54202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f54203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f54204c;

        a(Class cls, Class cls2, e eVar) {
            this.f54202a = cls;
            this.f54203b = cls2;
            this.f54204c = eVar;
        }

        public boolean handles(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f54202a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f54203b);
        }
    }

    @NonNull
    public synchronized <Z, R> e get(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return UnitTranscoder.get();
        }
        for (a aVar : this.f54201a) {
            if (aVar.handles(cls, cls2)) {
                return aVar.f54204c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @NonNull
    public synchronized <Z, R> List<Class<R>> getTranscodeClasses(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f54201a) {
            if (aVar.handles(cls, cls2) && !arrayList.contains(aVar.f54203b)) {
                arrayList.add(aVar.f54203b);
            }
        }
        return arrayList;
    }

    public synchronized <Z, R> void register(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull e eVar) {
        this.f54201a.add(new a(cls, cls2, eVar));
    }
}
