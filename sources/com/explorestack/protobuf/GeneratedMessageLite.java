package com.explorestack.protobuf;

import com.explorestack.protobuf.FieldSet;
import com.explorestack.protobuf.GeneratedMessageLite;
import com.explorestack.protobuf.GeneratedMessageLite.a;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.WireFormat;
import com.explorestack.protobuf.a;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a> extends com.explorestack.protobuf.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f14203c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected UnknownFieldSetLite f14204a = UnknownFieldSetLite.getDefaultInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f14205b = -1;

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final byte[] asBytes;
        private final Class<?> messageClass;
        private final String messageClassName;

        SerializedForm(MessageLite messageLite) {
            Class<?> cls = messageLite.getClass();
            this.messageClass = cls;
            this.messageClassName = cls.getName();
            this.asBytes = messageLite.toByteArray();
        }

        private Object d() {
            try {
                java.lang.reflect.Field declaredField = g().getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((MessageLite) declaredField.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            } catch (InvalidProtocolBufferException e10) {
                throw new RuntimeException("Unable to understand proto buffer", e10);
            } catch (ClassNotFoundException e11) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e11);
            } catch (IllegalAccessException e12) {
                throw new RuntimeException("Unable to call parsePartialFrom", e12);
            } catch (NoSuchFieldException e13) {
                throw new RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e13);
            } catch (SecurityException e14) {
                throw new RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e14);
            }
        }

        private Class g() {
            Class<?> cls = this.messageClass;
            return cls != null ? cls : Class.forName(this.messageClassName);
        }

        public static SerializedForm of(MessageLite messageLite) {
            return new SerializedForm(messageLite);
        }

        protected Object readResolve() throws ObjectStreamException {
            try {
                java.lang.reflect.Field declaredField = g().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((MessageLite) declaredField.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            } catch (InvalidProtocolBufferException e10) {
                throw new RuntimeException("Unable to understand proto buffer", e10);
            } catch (ClassNotFoundException e11) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e11);
            } catch (IllegalAccessException e12) {
                throw new RuntimeException("Unable to call parsePartialFrom", e12);
            } catch (NoSuchFieldException unused) {
                return d();
            } catch (SecurityException e13) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e13);
            }
        }
    }

    public static abstract class a extends a.AbstractC0274a {
    }

    public interface c extends n0 {
        @Override // com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        <Type> Type getExtension(q qVar);

        <Type> Type getExtension(q qVar, int i10);

        <Type> int getExtensionCount(q qVar);

        <Type> boolean hasExtension(q qVar);

        @Override // com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static final class d implements FieldSet.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Internal.d f14215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f14216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WireFormat.FieldType f14217c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f14218e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final boolean f14219f;

        d(Internal.d dVar, int i10, WireFormat.FieldType fieldType, boolean z10, boolean z11) {
            this.f14215a = dVar;
            this.f14216b = i10;
            this.f14217c = fieldType;
            this.f14218e = z10;
            this.f14219f = z11;
        }

        @Override // com.explorestack.protobuf.FieldSet.b
        public Internal.d getEnumType() {
            return this.f14215a;
        }

        @Override // com.explorestack.protobuf.FieldSet.b
        public WireFormat.JavaType getLiteJavaType() {
            return this.f14217c.getJavaType();
        }

        @Override // com.explorestack.protobuf.FieldSet.b
        public WireFormat.FieldType getLiteType() {
            return this.f14217c;
        }

        @Override // com.explorestack.protobuf.FieldSet.b
        public int getNumber() {
            return this.f14216b;
        }

        @Override // com.explorestack.protobuf.FieldSet.b
        public MessageLite.Builder internalMergeFrom(MessageLite.Builder builder, MessageLite messageLite) {
            coil.intercept.a.a(builder);
            throw null;
        }

        @Override // com.explorestack.protobuf.FieldSet.b
        public boolean isPacked() {
            return this.f14219f;
        }

        @Override // com.explorestack.protobuf.FieldSet.b
        public boolean isRepeated() {
            return this.f14218e;
        }

        @Override // java.lang.Comparable
        public int compareTo(d dVar) {
            return this.f14216b - dVar.f14216b;
        }
    }

    public static class e extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageLite f14220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f14221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final MessageLite f14222c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final d f14223d;

        e(MessageLite messageLite, Object obj, MessageLite messageLite2, d dVar, Class cls) {
            if (messageLite == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (dVar.getLiteType() == WireFormat.FieldType.f14531l && messageLite2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f14220a = messageLite;
            this.f14221b = obj;
            this.f14222c = messageLite2;
            this.f14223d = dVar;
        }

        Object b(Object obj) {
            if (!this.f14223d.isRepeated()) {
                return c(obj);
            }
            if (this.f14223d.getLiteJavaType() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(c(it.next()));
            }
            return arrayList;
        }

        Object c(Object obj) {
            return this.f14223d.getLiteJavaType() == WireFormat.JavaType.ENUM ? this.f14223d.f14215a.findValueByNumber(((Integer) obj).intValue()) : obj;
        }

        public MessageLite getContainingTypeDefaultInstance() {
            return this.f14220a;
        }

        @Override // com.explorestack.protobuf.q
        public Object getDefaultValue() {
            return this.f14221b;
        }

        @Override // com.explorestack.protobuf.q
        public WireFormat.FieldType getLiteType() {
            return this.f14223d.getLiteType();
        }

        @Override // com.explorestack.protobuf.q
        public MessageLite getMessageDefaultInstance() {
            return this.f14222c;
        }

        @Override // com.explorestack.protobuf.q
        public int getNumber() {
            return this.f14223d.getNumber();
        }

        @Override // com.explorestack.protobuf.q
        public boolean isRepeated() {
            return this.f14223d.f14218e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static e e(q qVar) {
        if (qVar.a()) {
            return (e) qVar;
        }
        throw new IllegalArgumentException("Expected a lite extension.");
    }

    static GeneratedMessageLite i(Class cls) {
        GeneratedMessageLite defaultInstanceForType = (GeneratedMessageLite) f14203c.get(cls);
        if (defaultInstanceForType == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                defaultInstanceForType = (GeneratedMessageLite) f14203c.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (defaultInstanceForType == null) {
            defaultInstanceForType = ((GeneratedMessageLite) y1.l(cls)).getDefaultInstanceForType();
            if (defaultInstanceForType == null) {
                throw new IllegalStateException();
            }
            f14203c.put(cls, defaultInstanceForType);
        }
        return defaultInstanceForType;
    }

    static Object j(java.lang.reflect.Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final boolean k(GeneratedMessageLite generatedMessageLite, boolean z10) {
        byte bByteValue = ((Byte) generatedMessageLite.f(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zIsInitialized = Protobuf.getInstance().schemaFor(generatedMessageLite).isInitialized(generatedMessageLite);
        if (z10) {
            generatedMessageLite.g(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zIsInitialized ? generatedMessageLite : null);
        }
        return zIsInitialized;
    }

    public static <ContainingType extends MessageLite, Type> e newRepeatedGeneratedExtension(ContainingType containingtype, MessageLite messageLite, Internal.d dVar, int i10, WireFormat.FieldType fieldType, boolean z10, Class cls) {
        return new e(containingtype, Collections.emptyList(), messageLite, new d(dVar, i10, fieldType, true, z10), cls);
    }

    public static <ContainingType extends MessageLite, Type> e newSingularGeneratedExtension(ContainingType containingtype, Type type, MessageLite messageLite, Internal.d dVar, int i10, WireFormat.FieldType fieldType, Class cls) {
        return new e(containingtype, type, messageLite, new d(dVar, i10, fieldType, false, false), cls);
    }

    Object d() {
        return f(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Protobuf.getInstance().schemaFor(this).equals(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    protected Object f(MethodToInvoke methodToInvoke) {
        return h(methodToInvoke, null, null);
    }

    protected Object g(MethodToInvoke methodToInvoke, Object obj) {
        return h(methodToInvoke, obj, null);
    }

    @Override // com.explorestack.protobuf.a
    int getMemoizedSerializedSize() {
        return this.f14205b;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final a1 getParserForType() {
        return (a1) f(MethodToInvoke.GET_PARSER);
    }

    @Override // com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        if (this.f14205b == -1) {
            this.f14205b = Protobuf.getInstance().schemaFor(this).getSerializedSize(this);
        }
        return this.f14205b;
    }

    protected abstract Object h(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Protobuf.getInstance().schemaFor(this).hashCode(this);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return k(this, true);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
        newBuilderForType();
        return null;
    }

    @Override // com.explorestack.protobuf.a
    void setMemoizedSerializedSize(int i10) {
        this.f14205b = i10;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
        toBuilder();
        return null;
    }

    public String toString() {
        return o0.e(this, super.toString());
    }

    @Override // com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        Protobuf.getInstance().schemaFor(this).writeTo(this, CodedOutputStreamWriter.forCodedOutput(codedOutputStream));
    }

    @Override // com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) f(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final BuilderType newBuilderForType() {
        coil.intercept.a.a(f(MethodToInvoke.NEW_BUILDER));
        return null;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final BuilderType toBuilder() {
        coil.intercept.a.a(f(MethodToInvoke.NEW_BUILDER));
        throw null;
    }

    public static abstract class b extends GeneratedMessageLite implements c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected FieldSet f14214e = FieldSet.emptySet();

        private void m(e eVar) {
            if (eVar.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageLite, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageLite.c
        public final <Type> Type getExtension(q qVar) {
            e eVarE = GeneratedMessageLite.e(qVar);
            m(eVarE);
            Object field = this.f14214e.getField(eVarE.f14223d);
            return field == null ? (Type) eVarE.f14221b : (Type) eVarE.b(field);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageLite.c
        public final <Type> int getExtensionCount(q qVar) {
            e eVarE = GeneratedMessageLite.e(qVar);
            m(eVarE);
            return this.f14214e.getRepeatedFieldCount(eVarE.f14223d);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageLite.c
        public final <Type> boolean hasExtension(q qVar) {
            e eVarE = GeneratedMessageLite.e(qVar);
            m(eVarE);
            return this.f14214e.hasField(eVarE.f14223d);
        }

        FieldSet l() {
            if (this.f14214e.isImmutable()) {
                this.f14214e = this.f14214e.m4616clone();
            }
            return this.f14214e;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageLite, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            super.newBuilderForType();
            return null;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageLite, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            super.toBuilder();
            return null;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageLite.c
        public final <Type> Type getExtension(q qVar, int i10) {
            e eVarE = GeneratedMessageLite.e(qVar);
            m(eVarE);
            return (Type) eVarE.c(this.f14214e.getRepeatedField(eVarE.f14223d, i10));
        }
    }
}
