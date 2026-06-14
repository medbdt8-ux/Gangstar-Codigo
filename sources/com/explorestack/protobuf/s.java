package com.explorestack.protobuf;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.ExtensionRegistry;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.WireFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class s extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f14788a = j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f14789b = 0;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14790a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f14790a = iArr;
            try {
                iArr[WireFormat.FieldType.f14521a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14790a[WireFormat.FieldType.f14522b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14790a[WireFormat.FieldType.f14523c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14790a[WireFormat.FieldType.f14524e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14790a[WireFormat.FieldType.f14525f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14790a[WireFormat.FieldType.f14526g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14790a[WireFormat.FieldType.f14527h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14790a[WireFormat.FieldType.f14528i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14790a[WireFormat.FieldType.f14533n.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14790a[WireFormat.FieldType.f14535p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14790a[WireFormat.FieldType.f14536q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14790a[WireFormat.FieldType.f14537r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14790a[WireFormat.FieldType.f14538s.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14790a[WireFormat.FieldType.f14534o.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14790a[WireFormat.FieldType.f14532m.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14790a[WireFormat.FieldType.f14529j.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14790a[WireFormat.FieldType.f14530k.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14790a[WireFormat.FieldType.f14531l.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    s() {
    }

    private static long j() {
        return y1.N(GeneratedMessageV3.ExtendableMessage.class.getDeclaredField("extensions"));
    }

    @Override // com.explorestack.protobuf.r
    int a(Map.Entry entry) {
        return ((Descriptors.FieldDescriptor) entry.getKey()).getNumber();
    }

    @Override // com.explorestack.protobuf.r
    Object b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i10) {
        return ((ExtensionRegistry) extensionRegistryLite).findExtensionByNumber(((Message) messageLite).getDescriptorForType(), i10);
    }

    @Override // com.explorestack.protobuf.r
    FieldSet c(Object obj) {
        FieldSet<Descriptors.FieldDescriptor> extensions = getExtensions(obj);
        if (!extensions.isImmutable()) {
            return extensions;
        }
        FieldSet fieldSetM4616clone = extensions.m4616clone();
        k(obj, fieldSetM4616clone);
        return fieldSetM4616clone;
    }

    @Override // com.explorestack.protobuf.r
    boolean d(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageV3.ExtendableMessage;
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
        ArrayList arrayList2;
        ExtensionRegistry.c cVar = (ExtensionRegistry.c) obj;
        int number = cVar.f14018a.getNumber();
        if (cVar.f14018a.isRepeated() && cVar.f14018a.isPacked()) {
            switch (a.f14790a[cVar.f14018a.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    e1Var.readDoubleList(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    e1Var.readFloatList(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    e1Var.readInt64List(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    e1Var.readUInt64List(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    e1Var.readInt32List(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    e1Var.readFixed64List(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    e1Var.readFixed32List(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    e1Var.readBoolList(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    e1Var.readUInt32List(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    e1Var.readSFixed32List(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    e1Var.readSFixed64List(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    e1Var.readSInt32List(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    e1Var.readSInt64List(arrayList);
                    arrayList2 = arrayList;
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                case 14:
                    ArrayList arrayList3 = new ArrayList();
                    e1Var.readEnumList(arrayList3);
                    arrayList2 = new ArrayList();
                    Iterator<Integer> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        int iIntValue = it.next().intValue();
                        Descriptors.EnumValueDescriptor enumValueDescriptorFindValueByNumber = cVar.f14018a.getEnumType().findValueByNumber(iIntValue);
                        if (enumValueDescriptorFindValueByNumber != null) {
                            arrayList2.add(enumValueDescriptorFindValueByNumber);
                        } else {
                            obj2 = SchemaUtil.J(number, iIntValue, obj2, u1Var);
                        }
                    }
                    fieldSet.setField(cVar.f14018a, arrayList2);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + cVar.f14018a.getLiteType());
            }
        } else {
            if (cVar.f14018a.getLiteType() != WireFormat.FieldType.f14534o) {
                switch (a.f14790a[cVar.f14018a.getLiteType().ordinal()]) {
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
                        objValueOf = e1Var.readGroup(cVar.f14019b.getClass(), extensionRegistryLite);
                        break;
                    case 18:
                        objValueOf = e1Var.readMessage(cVar.f14019b.getClass(), extensionRegistryLite);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int int32 = e1Var.readInt32();
                objValueOf = cVar.f14018a.getEnumType().findValueByNumber(int32);
                if (objValueOf == null) {
                    return SchemaUtil.J(number, int32, obj2, u1Var);
                }
            }
            if (cVar.f14018a.isRepeated()) {
                fieldSet.addRepeatedField(cVar.f14018a, objValueOf);
            } else {
                int i10 = a.f14790a[cVar.f14018a.getLiteType().ordinal()];
                if ((i10 == 17 || i10 == 18) && (field = fieldSet.getField(cVar.f14018a)) != null) {
                    objValueOf = Internal.d(field, objValueOf);
                }
                fieldSet.setField(cVar.f14018a, objValueOf);
            }
        }
        return obj2;
    }

    @Override // com.explorestack.protobuf.r
    void g(e1 e1Var, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) throws IOException {
        ExtensionRegistry.c cVar = (ExtensionRegistry.c) obj;
        if (!ExtensionRegistryLite.isEagerlyParseMessageSets()) {
            fieldSet.setField(cVar.f14018a, new b0(cVar.f14019b, extensionRegistryLite, e1Var.readBytes()));
        } else {
            fieldSet.setField(cVar.f14018a, e1Var.readMessage(cVar.f14019b.getClass(), extensionRegistryLite));
        }
    }

    @Override // com.explorestack.protobuf.r
    public FieldSet<Descriptors.FieldDescriptor> getExtensions(Object obj) {
        return (FieldSet) y1.H(obj, f14788a);
    }

    @Override // com.explorestack.protobuf.r
    void h(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) throws IOException {
        ExtensionRegistry.c cVar = (ExtensionRegistry.c) obj;
        Message messageBuildPartial = cVar.f14019b.newBuilderForType().buildPartial();
        if (!ExtensionRegistryLite.isEagerlyParseMessageSets()) {
            fieldSet.setField(cVar.f14018a, new b0(cVar.f14019b, extensionRegistryLite, byteString));
            return;
        }
        BinaryReader binaryReaderNewInstance = BinaryReader.newInstance(ByteBuffer.wrap(byteString.toByteArray()), true);
        Protobuf.getInstance().mergeFrom(messageBuildPartial, binaryReaderNewInstance, extensionRegistryLite);
        fieldSet.setField(cVar.f14018a, messageBuildPartial);
        if (binaryReaderNewInstance.getFieldNumber() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.explorestack.protobuf.r
    void i(Writer writer, Map.Entry entry) throws IOException {
        Descriptors.FieldDescriptor fieldDescriptor = (Descriptors.FieldDescriptor) entry.getKey();
        if (!fieldDescriptor.isRepeated()) {
            switch (a.f14790a[fieldDescriptor.getLiteType().ordinal()]) {
                case 1:
                    writer.writeDouble(fieldDescriptor.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.writeFloat(fieldDescriptor.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.writeInt64(fieldDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.writeUInt64(fieldDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.writeInt32(fieldDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.writeFixed64(fieldDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.writeFixed32(fieldDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.writeBool(fieldDescriptor.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.writeUInt32(fieldDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.writeSFixed32(fieldDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.writeSFixed64(fieldDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.writeSInt32(fieldDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.writeSInt64(fieldDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.writeInt32(fieldDescriptor.getNumber(), ((Descriptors.EnumValueDescriptor) entry.getValue()).getNumber());
                    break;
                case 15:
                    writer.writeBytes(fieldDescriptor.getNumber(), (ByteString) entry.getValue());
                    break;
                case 16:
                    writer.writeString(fieldDescriptor.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.writeGroup(fieldDescriptor.getNumber(), entry.getValue());
                    break;
                case 18:
                    writer.writeMessage(fieldDescriptor.getNumber(), entry.getValue());
                    break;
            }
        }
        switch (a.f14790a[fieldDescriptor.getLiteType().ordinal()]) {
            case 1:
                SchemaUtil.writeDoubleList(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 2:
                SchemaUtil.writeFloatList(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 3:
                SchemaUtil.writeInt64List(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 4:
                SchemaUtil.writeUInt64List(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 5:
                SchemaUtil.writeInt32List(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 6:
                SchemaUtil.writeFixed64List(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 7:
                SchemaUtil.writeFixed32List(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 8:
                SchemaUtil.writeBoolList(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 9:
                SchemaUtil.writeUInt32List(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 10:
                SchemaUtil.writeSFixed32List(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 11:
                SchemaUtil.writeSFixed64List(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 12:
                SchemaUtil.writeSInt32List(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 13:
                SchemaUtil.writeSInt64List(fieldDescriptor.getNumber(), (List) entry.getValue(), writer, fieldDescriptor.isPacked());
                break;
            case 14:
                List list = (List) entry.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((Descriptors.EnumValueDescriptor) it.next()).getNumber()));
                }
                SchemaUtil.writeInt32List(fieldDescriptor.getNumber(), arrayList, writer, fieldDescriptor.isPacked());
                break;
            case 15:
                SchemaUtil.writeBytesList(fieldDescriptor.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                SchemaUtil.writeStringList(fieldDescriptor.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                SchemaUtil.writeGroupList(fieldDescriptor.getNumber(), (List) entry.getValue(), writer);
                break;
            case 18:
                SchemaUtil.writeMessageList(fieldDescriptor.getNumber(), (List) entry.getValue(), writer);
                break;
        }
    }

    void k(Object obj, FieldSet fieldSet) {
        y1.Z(obj, f14788a, fieldSet);
    }
}
