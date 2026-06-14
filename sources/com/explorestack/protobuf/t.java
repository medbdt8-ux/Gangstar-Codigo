package com.explorestack.protobuf;

import com.explorestack.protobuf.GeneratedMessageLite;
import com.explorestack.protobuf.WireFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class t extends r {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14791a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f14791a = iArr;
            try {
                iArr[WireFormat.FieldType.f14521a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14791a[WireFormat.FieldType.f14522b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14791a[WireFormat.FieldType.f14523c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14791a[WireFormat.FieldType.f14524e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14791a[WireFormat.FieldType.f14525f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14791a[WireFormat.FieldType.f14526g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14791a[WireFormat.FieldType.f14527h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14791a[WireFormat.FieldType.f14528i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14791a[WireFormat.FieldType.f14533n.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14791a[WireFormat.FieldType.f14535p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14791a[WireFormat.FieldType.f14536q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14791a[WireFormat.FieldType.f14537r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14791a[WireFormat.FieldType.f14538s.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14791a[WireFormat.FieldType.f14534o.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14791a[WireFormat.FieldType.f14532m.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14791a[WireFormat.FieldType.f14529j.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14791a[WireFormat.FieldType.f14530k.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14791a[WireFormat.FieldType.f14531l.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    t() {
    }

    @Override // com.explorestack.protobuf.r
    int a(Map.Entry entry) {
        return ((GeneratedMessageLite.d) entry.getKey()).getNumber();
    }

    @Override // com.explorestack.protobuf.r
    Object b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i10) {
        return extensionRegistryLite.findLiteExtensionByNumber(messageLite, i10);
    }

    @Override // com.explorestack.protobuf.r
    FieldSet c(Object obj) {
        return ((GeneratedMessageLite.b) obj).l();
    }

    @Override // com.explorestack.protobuf.r
    boolean d(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.b;
    }

    @Override // com.explorestack.protobuf.r
    void e(Object obj) {
        getExtensions(obj).makeImmutable();
    }

    @Override // com.explorestack.protobuf.r
    Object f(e1 e1Var, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet, Object obj2, u1 u1Var) throws IOException {
        Object objValueOf;
        Object field;
        ArrayList arrayList;
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        int number = eVar.getNumber();
        if (eVar.f14223d.isRepeated() && eVar.f14223d.isPacked()) {
            switch (a.f14791a[eVar.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    e1Var.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    e1Var.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    e1Var.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    e1Var.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    e1Var.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    e1Var.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    e1Var.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    e1Var.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    e1Var.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    e1Var.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    e1Var.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    e1Var.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    e1Var.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    e1Var.readEnumList(arrayList);
                    obj2 = SchemaUtil.z(number, arrayList, eVar.f14223d.getEnumType(), obj2, u1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f14223d.getLiteType());
            }
            fieldSet.setField(eVar.f14223d, arrayList);
        } else {
            if (eVar.getLiteType() != WireFormat.FieldType.f14534o) {
                switch (a.f14791a[eVar.getLiteType().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(e1Var.readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(e1Var.readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(e1Var.readInt64());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(e1Var.readUInt64());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(e1Var.readInt32());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(e1Var.readFixed64());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(e1Var.readFixed32());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(e1Var.readBool());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(e1Var.readUInt32());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(e1Var.readSFixed32());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(e1Var.readSFixed64());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(e1Var.readSInt32());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(e1Var.readSInt64());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = e1Var.readBytes();
                        break;
                    case 16:
                        objValueOf = e1Var.readString();
                        break;
                    case 17:
                        objValueOf = e1Var.readGroup(eVar.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                        break;
                    case 18:
                        objValueOf = e1Var.readMessage(eVar.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int int32 = e1Var.readInt32();
                if (eVar.f14223d.getEnumType().findValueByNumber(int32) == null) {
                    return SchemaUtil.J(number, int32, obj2, u1Var);
                }
                objValueOf = Integer.valueOf(int32);
            }
            if (eVar.isRepeated()) {
                fieldSet.addRepeatedField(eVar.f14223d, objValueOf);
            } else {
                int i10 = a.f14791a[eVar.getLiteType().ordinal()];
                if ((i10 == 17 || i10 == 18) && (field = fieldSet.getField(eVar.f14223d)) != null) {
                    objValueOf = Internal.d(field, objValueOf);
                }
                fieldSet.setField(eVar.f14223d, objValueOf);
            }
        }
        return obj2;
    }

    @Override // com.explorestack.protobuf.r
    void g(e1 e1Var, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) throws IOException {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        fieldSet.setField(eVar.f14223d, e1Var.readMessage(eVar.getMessageDefaultInstance().getClass(), extensionRegistryLite));
    }

    @Override // com.explorestack.protobuf.r
    FieldSet getExtensions(Object obj) {
        return ((GeneratedMessageLite.b) obj).f14214e;
    }

    @Override // com.explorestack.protobuf.r
    void h(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) throws IOException {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        MessageLite messageLiteBuildPartial = eVar.getMessageDefaultInstance().newBuilderForType().buildPartial();
        BinaryReader binaryReaderNewInstance = BinaryReader.newInstance(ByteBuffer.wrap(byteString.toByteArray()), true);
        Protobuf.getInstance().mergeFrom(messageLiteBuildPartial, binaryReaderNewInstance, extensionRegistryLite);
        fieldSet.setField(eVar.f14223d, messageLiteBuildPartial);
        if (binaryReaderNewInstance.getFieldNumber() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.explorestack.protobuf.r
    void i(Writer writer, Map.Entry entry) throws IOException {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) entry.getKey();
        if (!dVar.isRepeated()) {
            switch (a.f14791a[dVar.getLiteType().ordinal()]) {
                case 1:
                    writer.writeDouble(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.writeFloat(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.writeInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.writeUInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.writeInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.writeFixed64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.writeFixed32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.writeBool(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.writeUInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.writeSFixed32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.writeSFixed64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.writeSInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.writeSInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.writeInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.writeBytes(dVar.getNumber(), (ByteString) entry.getValue());
                    break;
                case 16:
                    writer.writeString(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.writeGroup(dVar.getNumber(), entry.getValue(), Protobuf.getInstance().schemaFor((Class) entry.getValue().getClass()));
                    break;
                case 18:
                    writer.writeMessage(dVar.getNumber(), entry.getValue(), Protobuf.getInstance().schemaFor((Class) entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f14791a[dVar.getLiteType().ordinal()]) {
            case 1:
                SchemaUtil.writeDoubleList(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 2:
                SchemaUtil.writeFloatList(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 3:
                SchemaUtil.writeInt64List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 4:
                SchemaUtil.writeUInt64List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 5:
                SchemaUtil.writeInt32List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 6:
                SchemaUtil.writeFixed64List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 7:
                SchemaUtil.writeFixed32List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 8:
                SchemaUtil.writeBoolList(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 9:
                SchemaUtil.writeUInt32List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 10:
                SchemaUtil.writeSFixed32List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 11:
                SchemaUtil.writeSFixed64List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 12:
                SchemaUtil.writeSInt32List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 13:
                SchemaUtil.writeSInt64List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 14:
                SchemaUtil.writeInt32List(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 15:
                SchemaUtil.writeBytesList(dVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                SchemaUtil.writeStringList(dVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    SchemaUtil.writeGroupList(dVar.getNumber(), (List) entry.getValue(), writer, Protobuf.getInstance().schemaFor((Class) list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    SchemaUtil.writeMessageList(dVar.getNumber(), (List) entry.getValue(), writer, Protobuf.getInstance().schemaFor((Class) list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
