package com.explorestack.protobuf;

import com.explorestack.protobuf.MapEntryLite;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class i0 implements h0 {
    i0() {
    }

    private static int a(int i10, Object obj, Object obj2) {
        int iComputeTagSize = 0;
        if (obj == null) {
            return 0;
        }
        Map map = ((MapField) obj).getMap();
        MapEntry mapEntry = (MapEntry) obj2;
        if (map.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : map.entrySet()) {
            iComputeTagSize += CodedOutputStream.computeTagSize(i10) + CodedOutputStream.d(MapEntryLite.a(mapEntry.g(), entry.getKey(), entry.getValue()));
        }
        return iComputeTagSize;
    }

    private static Object b(Object obj, Object obj2) {
        MapField mapField = (MapField) obj;
        MapField mapField2 = (MapField) obj2;
        if (!mapField.isMutable()) {
            mapField.copy();
        }
        mapField.mergeFrom(mapField2);
        return mapField;
    }

    @Override // com.explorestack.protobuf.h0
    public Map<?, ?> forMapData(Object obj) {
        return ((MapField) obj).getMap();
    }

    @Override // com.explorestack.protobuf.h0
    public MapEntryLite.b forMapMetadata(Object obj) {
        return ((MapEntry) obj).g();
    }

    @Override // com.explorestack.protobuf.h0
    public Map<?, ?> forMutableMapData(Object obj) {
        return ((MapField) obj).getMutableMap();
    }

    @Override // com.explorestack.protobuf.h0
    public int getSerializedSize(int i10, Object obj, Object obj2) {
        return a(i10, obj, obj2);
    }

    @Override // com.explorestack.protobuf.h0
    public boolean isImmutable(Object obj) {
        return !((MapField) obj).isMutable();
    }

    @Override // com.explorestack.protobuf.h0
    public Object mergeFrom(Object obj, Object obj2) {
        return b(obj, obj2);
    }

    @Override // com.explorestack.protobuf.h0
    public Object newMapField(Object obj) {
        return MapField.newMapField((MapEntry) obj);
    }

    @Override // com.explorestack.protobuf.h0
    public Object toImmutable(Object obj) {
        ((MapField) obj).makeImmutable();
        return obj;
    }
}
