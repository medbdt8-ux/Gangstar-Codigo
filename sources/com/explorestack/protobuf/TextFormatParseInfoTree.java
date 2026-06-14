package com.explorestack.protobuf;

import com.explorestack.protobuf.Descriptors;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TextFormatParseInfoTree {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f14461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Map f14462b;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map f14463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f14464b;

        public TextFormatParseInfoTree build() {
            return new TextFormatParseInfoTree(this.f14463a, this.f14464b);
        }

        public b getBuilderForSubMessageField(Descriptors.FieldDescriptor fieldDescriptor) {
            List arrayList = (List) this.f14464b.get(fieldDescriptor);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f14464b.put(fieldDescriptor, arrayList);
            }
            b bVar = new b();
            arrayList.add(bVar);
            return bVar;
        }

        public b setLocation(Descriptors.FieldDescriptor fieldDescriptor, p1 p1Var) {
            List arrayList = (List) this.f14463a.get(fieldDescriptor);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f14463a.put(fieldDescriptor, arrayList);
            }
            arrayList.add(p1Var);
            return this;
        }

        private b() {
            this.f14463a = new HashMap();
            this.f14464b = new HashMap();
        }
    }

    private static Object a(List list, int i10, Descriptors.FieldDescriptor fieldDescriptor) {
        if (i10 >= list.size() || i10 < 0) {
            throw new IllegalArgumentException(String.format("Illegal index field: %s, index %d", fieldDescriptor == null ? "<null>" : fieldDescriptor.getName(), Integer.valueOf(i10)));
        }
        return list.get(i10);
    }

    public static b builder() {
        return new b();
    }

    public p1 getLocation(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
        return (p1) a(getLocations(fieldDescriptor), i10, fieldDescriptor);
    }

    public List<p1> getLocations(Descriptors.FieldDescriptor fieldDescriptor) {
        List<p1> list = (List) this.f14461a.get(fieldDescriptor);
        return list == null ? Collections.emptyList() : list;
    }

    public TextFormatParseInfoTree getNestedTree(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
        return (TextFormatParseInfoTree) a(getNestedTrees(fieldDescriptor), i10, fieldDescriptor);
    }

    public List<TextFormatParseInfoTree> getNestedTrees(Descriptors.FieldDescriptor fieldDescriptor) {
        List<TextFormatParseInfoTree> list = (List) this.f14462b.get(fieldDescriptor);
        return list == null ? Collections.emptyList() : list;
    }

    private TextFormatParseInfoTree(Map map, Map map2) {
        HashMap map3 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map3.put(entry.getKey(), Collections.unmodifiableList((List) entry.getValue()));
        }
        this.f14461a = Collections.unmodifiableMap(map3);
        HashMap map4 = new HashMap();
        for (Map.Entry entry2 : map2.entrySet()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) entry2.getValue()).iterator();
            while (it.hasNext()) {
                arrayList.add(((b) it.next()).build());
            }
            map4.put(entry2.getKey(), Collections.unmodifiableList(arrayList));
        }
        this.f14462b = Collections.unmodifiableMap(map4);
    }
}
