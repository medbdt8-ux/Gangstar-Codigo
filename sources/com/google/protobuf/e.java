package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLite;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class e extends d {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    e() {
    }

    @Override // com.google.protobuf.d
    int extensionNumber(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.b) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.d
    Object findExtensionByNumber(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i10) {
        return extensionRegistryLite.findLiteExtensionByNumber(messageLite, i10);
    }

    @Override // com.google.protobuf.d
    FieldSet<GeneratedMessageLite.b> getExtensions(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // com.google.protobuf.d
    FieldSet<GeneratedMessageLite.b> getMutableExtensions(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
    }

    @Override // com.google.protobuf.d
    boolean hasExtensions(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // com.google.protobuf.d
    void makeImmutable(Object obj) {
        getExtensions(obj).makeImmutable();
    }

    @Override // com.google.protobuf.d
    <UT, UB> UB parseExtension(Object obj, y yVar, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.b> fieldSet, UB ub2, d0 d0Var) throws IOException {
        Object objValueOf;
        Object field;
        ArrayList arrayList;
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj2;
        int number = generatedExtension.getNumber();
        if (generatedExtension.descriptor.isRepeated() && generatedExtension.descriptor.isPacked()) {
            switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    yVar.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    yVar.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    yVar.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    yVar.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    yVar.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    yVar.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    yVar.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    yVar.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    yVar.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    yVar.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    yVar.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    yVar.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    yVar.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    yVar.readEnumList(arrayList);
                    ub2 = (UB) SchemaUtil.filterUnknownEnumList(obj, number, arrayList, generatedExtension.descriptor.getEnumType(), ub2, d0Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + generatedExtension.descriptor.getLiteType());
            }
            fieldSet.setField(generatedExtension.descriptor, arrayList);
        } else {
            if (generatedExtension.getLiteType() != WireFormat.FieldType.ENUM) {
                switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(yVar.readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(yVar.readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(yVar.readInt64());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(yVar.readUInt64());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(yVar.readInt32());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(yVar.readFixed64());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(yVar.readFixed32());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(yVar.readBool());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(yVar.readUInt32());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(yVar.readSFixed32());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(yVar.readSFixed64());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(yVar.readSInt32());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(yVar.readSInt64());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = yVar.readBytes();
                        break;
                    case 16:
                        objValueOf = yVar.readString();
                        break;
                    case 17:
                        if (!generatedExtension.isRepeated()) {
                            Object field2 = fieldSet.getField(generatedExtension.descriptor);
                            if (field2 instanceof GeneratedMessageLite) {
                                z zVarSchemaFor = Protobuf.getInstance().schemaFor(field2);
                                if (!((GeneratedMessageLite) field2).isMutable()) {
                                    Object objNewInstance = zVarSchemaFor.newInstance();
                                    zVarSchemaFor.mergeFrom(objNewInstance, field2);
                                    fieldSet.setField(generatedExtension.descriptor, objNewInstance);
                                    field2 = objNewInstance;
                                }
                                yVar.mergeGroupField(field2, zVarSchemaFor, extensionRegistryLite);
                                return ub2;
                            }
                        }
                        objValueOf = yVar.readGroup(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                        break;
                    case 18:
                        if (!generatedExtension.isRepeated()) {
                            Object field3 = fieldSet.getField(generatedExtension.descriptor);
                            if (field3 instanceof GeneratedMessageLite) {
                                z zVarSchemaFor2 = Protobuf.getInstance().schemaFor(field3);
                                if (!((GeneratedMessageLite) field3).isMutable()) {
                                    Object objNewInstance2 = zVarSchemaFor2.newInstance();
                                    zVarSchemaFor2.mergeFrom(objNewInstance2, field3);
                                    fieldSet.setField(generatedExtension.descriptor, objNewInstance2);
                                    field3 = objNewInstance2;
                                }
                                yVar.mergeMessageField(field3, zVarSchemaFor2, extensionRegistryLite);
                                return ub2;
                            }
                        }
                        objValueOf = yVar.readMessage(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int int32 = yVar.readInt32();
                if (generatedExtension.descriptor.getEnumType().findValueByNumber(int32) == null) {
                    return (UB) SchemaUtil.storeUnknownEnum(obj, number, int32, ub2, d0Var);
                }
                objValueOf = Integer.valueOf(int32);
            }
            if (generatedExtension.isRepeated()) {
                fieldSet.addRepeatedField(generatedExtension.descriptor, objValueOf);
            } else {
                int i10 = a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()];
                if ((i10 == 17 || i10 == 18) && (field = fieldSet.getField(generatedExtension.descriptor)) != null) {
                    objValueOf = Internal.mergeMessage(field, objValueOf);
                }
                fieldSet.setField(generatedExtension.descriptor, objValueOf);
            }
        }
        return ub2;
    }

    @Override // com.google.protobuf.d
    void parseLengthPrefixedMessageSetItem(y yVar, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.b> fieldSet) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        fieldSet.setField(generatedExtension.descriptor, yVar.readMessage(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite));
    }

    @Override // com.google.protobuf.d
    void parseMessageSetItem(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.b> fieldSet) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        MessageLite.Builder builderNewBuilderForType = generatedExtension.getMessageDefaultInstance().newBuilderForType();
        CodedInputStream codedInputStreamNewCodedInput = byteString.newCodedInput();
        builderNewBuilderForType.mergeFrom(codedInputStreamNewCodedInput, extensionRegistryLite);
        fieldSet.setField(generatedExtension.descriptor, builderNewBuilderForType.buildPartial());
        codedInputStreamNewCodedInput.checkLastTagWas(0);
    }

    @Override // com.google.protobuf.d
    void serializeExtension(Writer writer, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.b bVar = (GeneratedMessageLite.b) entry.getKey();
        if (!bVar.isRepeated()) {
            switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[bVar.getLiteType().ordinal()]) {
                case 1:
                    writer.writeDouble(bVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.writeFloat(bVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.writeInt64(bVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.writeUInt64(bVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.writeInt32(bVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.writeFixed64(bVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.writeFixed32(bVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.writeBool(bVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.writeUInt32(bVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.writeSFixed32(bVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.writeSFixed64(bVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.writeSInt32(bVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.writeSInt64(bVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.writeInt32(bVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.writeBytes(bVar.getNumber(), (ByteString) entry.getValue());
                    break;
                case 16:
                    writer.writeString(bVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.writeGroup(bVar.getNumber(), entry.getValue(), Protobuf.getInstance().schemaFor((Class) entry.getValue().getClass()));
                    break;
                case 18:
                    writer.writeMessage(bVar.getNumber(), entry.getValue(), Protobuf.getInstance().schemaFor((Class) entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[bVar.getLiteType().ordinal()]) {
            case 1:
                SchemaUtil.writeDoubleList(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 2:
                SchemaUtil.writeFloatList(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 3:
                SchemaUtil.writeInt64List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 4:
                SchemaUtil.writeUInt64List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 5:
                SchemaUtil.writeInt32List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 6:
                SchemaUtil.writeFixed64List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 7:
                SchemaUtil.writeFixed32List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 8:
                SchemaUtil.writeBoolList(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 9:
                SchemaUtil.writeUInt32List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 10:
                SchemaUtil.writeSFixed32List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 11:
                SchemaUtil.writeSFixed64List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 12:
                SchemaUtil.writeSInt32List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 13:
                SchemaUtil.writeSInt64List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 14:
                SchemaUtil.writeInt32List(bVar.getNumber(), (List) entry.getValue(), writer, bVar.isPacked());
                break;
            case 15:
                SchemaUtil.writeBytesList(bVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                SchemaUtil.writeStringList(bVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    SchemaUtil.writeGroupList(bVar.getNumber(), (List) entry.getValue(), writer, Protobuf.getInstance().schemaFor((Class) list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    SchemaUtil.writeMessageList(bVar.getNumber(), (List) entry.getValue(), writer, Protobuf.getInstance().schemaFor((Class) list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }

    @Override // com.google.protobuf.d
    void setExtensions(Object obj, FieldSet<GeneratedMessageLite.b> fieldSet) {
        ((GeneratedMessageLite.ExtendableMessage) obj).extensions = fieldSet;
    }
}
