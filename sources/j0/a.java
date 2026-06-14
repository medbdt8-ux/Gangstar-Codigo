package j0;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ArrayMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f77291a;

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public void clear() {
        this.f77291a = 0;
        super.clear();
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public int hashCode() {
        if (this.f77291a == 0) {
            this.f77291a = super.hashCode();
        }
        return this.f77291a;
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f77291a = 0;
        return super.put(obj, obj2);
    }

    @Override // androidx.collection.SimpleArrayMap
    public void putAll(SimpleArrayMap<Object, Object> simpleArrayMap) {
        this.f77291a = 0;
        super.putAll(simpleArrayMap);
    }

    @Override // androidx.collection.SimpleArrayMap
    public Object removeAt(int i10) {
        this.f77291a = 0;
        return super.removeAt(i10);
    }

    @Override // androidx.collection.SimpleArrayMap
    public Object setValueAt(int i10, Object obj) {
        this.f77291a = 0;
        return super.setValueAt(i10, obj);
    }
}
