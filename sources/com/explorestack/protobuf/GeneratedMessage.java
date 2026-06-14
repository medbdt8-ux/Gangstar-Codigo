package com.explorestack.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.Extension;
import com.explorestack.protobuf.GeneratedMessageLite;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.WireFormat;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class GeneratedMessage extends AbstractMessage implements Serializable {
    private static final long serialVersionUID = 1;
    protected UnknownFieldSet unknownFields;

    class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractMessage.BuilderParent f14128a;

        a(AbstractMessage.BuilderParent builderParent) {
            this.f14128a = builderParent;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.BuilderParent
        public void markDirty() {
            this.f14128a.markDirty();
        }
    }

    static class b extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Message f14130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f14131c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Message message, int i10) {
            super(null);
            this.f14130b = message;
            this.f14131c = i10;
        }

        @Override // com.explorestack.protobuf.GeneratedMessage.h
        public Descriptors.FieldDescriptor loadDescriptor() {
            return this.f14130b.getDescriptorForType().getExtensions().get(this.f14131c);
        }
    }

    static class c extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Message f14132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f14133c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Message message, String str) {
            super(null);
            this.f14132b = message;
            this.f14133c = str;
        }

        @Override // com.explorestack.protobuf.GeneratedMessage.h
        protected Descriptors.FieldDescriptor loadDescriptor() {
            return this.f14132b.getDescriptorForType().findFieldByName(this.f14133c);
        }
    }

    static class d extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f14134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f14135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f14136d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Class cls, String str, String str2) {
            super(null);
            this.f14134b = cls;
            this.f14135c = str;
            this.f14136d = str2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessage.h
        protected Descriptors.FieldDescriptor loadDescriptor() {
            try {
                return ((Descriptors.FileDescriptor) this.f14134b.getClassLoader().loadClass(this.f14135c).getField("descriptor").get(null)).findExtensionByName(this.f14136d);
            } catch (Exception e10) {
                throw new RuntimeException("Cannot load descriptors: " + this.f14135c + " is not a valid descriptor class name", e10);
            }
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14137a;

        static {
            int[] iArr = new int[Descriptors.FieldDescriptor.JavaType.values().length];
            f14137a = iArr;
            try {
                iArr[Descriptors.FieldDescriptor.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14137a[Descriptors.FieldDescriptor.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class f extends AbstractMessage.Builder {
    }

    protected interface g extends AbstractMessage.BuilderParent {
    }

    private static abstract class h implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile Descriptors.FieldDescriptor f14138a;

        private h() {
        }

        @Override // com.explorestack.protobuf.GeneratedMessage.i
        public Descriptors.FieldDescriptor getDescriptor() {
            if (this.f14138a == null) {
                synchronized (this) {
                    try {
                        if (this.f14138a == null) {
                            this.f14138a = loadDescriptor();
                        }
                    } finally {
                    }
                }
            }
            return this.f14138a;
        }

        protected abstract Descriptors.FieldDescriptor loadDescriptor();

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    interface i {
        Descriptors.FieldDescriptor getDescriptor();
    }

    public static class k extends Extension {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i f14194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f14195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Message f14196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final java.lang.reflect.Method f14197d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final java.lang.reflect.Method f14198e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Extension.ExtensionType f14199f;

        class a implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Descriptors.FieldDescriptor f14200a;

            a(Descriptors.FieldDescriptor fieldDescriptor) {
                this.f14200a = fieldDescriptor;
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.i
            public Descriptors.FieldDescriptor getDescriptor() {
                return this.f14200a;
            }
        }

        k(i iVar, Class cls, Message message, Extension.ExtensionType extensionType) {
            if (Message.class.isAssignableFrom(cls) && !cls.isInstance(message)) {
                throw new IllegalArgumentException("Bad messageDefaultInstance for " + cls.getName());
            }
            this.f14194a = iVar;
            this.f14195b = cls;
            this.f14196c = message;
            if (c1.class.isAssignableFrom(cls)) {
                this.f14197d = GeneratedMessage.e(cls, "valueOf", Descriptors.EnumValueDescriptor.class);
                this.f14198e = GeneratedMessage.e(cls, "getValueDescriptor", new Class[0]);
            } else {
                this.f14197d = null;
                this.f14198e = null;
            }
            this.f14199f = extensionType;
        }

        @Override // com.explorestack.protobuf.Extension
        protected Object b(Object obj) {
            Descriptors.FieldDescriptor descriptor = getDescriptor();
            if (!descriptor.isRepeated()) {
                return d(obj);
            }
            if (descriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE && descriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(d(it.next()));
            }
            return arrayList;
        }

        @Override // com.explorestack.protobuf.Extension
        protected Extension.ExtensionType c() {
            return this.f14199f;
        }

        @Override // com.explorestack.protobuf.Extension
        protected Object d(Object obj) {
            int i10 = e.f14137a[getDescriptor().getJavaType().ordinal()];
            return i10 != 1 ? i10 != 2 ? obj : GeneratedMessage.h(this.f14197d, null, (Descriptors.EnumValueDescriptor) obj) : this.f14195b.isInstance(obj) ? obj : this.f14196c.newBuilderForType().mergeFrom((Message) obj).build();
        }

        @Override // com.explorestack.protobuf.Extension
        protected Object e(Object obj) {
            return e.f14137a[getDescriptor().getJavaType().ordinal()] != 2 ? obj : GeneratedMessage.h(this.f14198e, obj, new Object[0]);
        }

        @Override // com.explorestack.protobuf.Extension
        protected Object f(Object obj) {
            Descriptors.FieldDescriptor descriptor = getDescriptor();
            if (!descriptor.isRepeated()) {
                return e(obj);
            }
            if (descriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(e(it.next()));
            }
            return arrayList;
        }

        @Override // com.explorestack.protobuf.q
        public Object getDefaultValue() {
            return isRepeated() ? Collections.emptyList() : getDescriptor().getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? this.f14196c : d(getDescriptor().getDefaultValue());
        }

        @Override // com.explorestack.protobuf.Extension
        public Descriptors.FieldDescriptor getDescriptor() {
            i iVar = this.f14194a;
            if (iVar != null) {
                return iVar.getDescriptor();
            }
            throw new IllegalStateException("getDescriptor() called before internalInit()");
        }

        @Override // com.explorestack.protobuf.q
        public WireFormat.FieldType getLiteType() {
            return getDescriptor().getLiteType();
        }

        @Override // com.explorestack.protobuf.q
        public int getNumber() {
            return getDescriptor().getNumber();
        }

        public void internalInit(Descriptors.FieldDescriptor fieldDescriptor) {
            if (this.f14194a != null) {
                throw new IllegalStateException("Already initialized.");
            }
            this.f14194a = new a(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.q
        public boolean isRepeated() {
            return getDescriptor().isRepeated();
        }

        @Override // com.explorestack.protobuf.Extension, com.explorestack.protobuf.q
        public Message getMessageDefaultInstance() {
            return this.f14196c;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map d(boolean r7) {
        /*
            r6 = this;
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            com.explorestack.protobuf.GeneratedMessage$j r1 = r6.g()
            com.explorestack.protobuf.Descriptors$Descriptor r1 = com.explorestack.protobuf.GeneratedMessage.j.a(r1)
            java.util.List r1 = r1.getFields()
            r2 = 0
        L12:
            int r3 = r1.size()
            if (r2 >= r3) goto L70
            java.lang.Object r3 = r1.get(r2)
            com.explorestack.protobuf.Descriptors$FieldDescriptor r3 = (com.explorestack.protobuf.Descriptors.FieldDescriptor) r3
            com.explorestack.protobuf.Descriptors$OneofDescriptor r4 = r3.getContainingOneof()
            if (r4 == 0) goto L37
            int r3 = r4.getFieldCount()
            int r3 = r3 + (-1)
            int r2 = r2 + r3
            boolean r3 = r6.hasOneof(r4)
            if (r3 != 0) goto L32
            goto L6d
        L32:
            com.explorestack.protobuf.Descriptors$FieldDescriptor r3 = r6.getOneofFieldDescriptor(r4)
            goto L54
        L37:
            boolean r4 = r3.isRepeated()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r6.getField(r3)
            java.util.List r4 = (java.util.List) r4
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L6d
            r0.put(r3, r4)
            goto L6d
        L4d:
            boolean r4 = r6.hasField(r3)
            if (r4 != 0) goto L54
            goto L6d
        L54:
            if (r7 == 0) goto L66
            com.explorestack.protobuf.Descriptors$FieldDescriptor$JavaType r4 = r3.getJavaType()
            com.explorestack.protobuf.Descriptors$FieldDescriptor$JavaType r5 = com.explorestack.protobuf.Descriptors.FieldDescriptor.JavaType.STRING
            if (r4 != r5) goto L66
            java.lang.Object r4 = r6.getFieldRaw(r3)
            r0.put(r3, r4)
            goto L6d
        L66:
            java.lang.Object r4 = r6.getField(r3)
            r0.put(r3, r4)
        L6d:
            int r2 = r2 + 1
            goto L12
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.GeneratedMessage.d(boolean):java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Method e(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object h(java.lang.reflect.Method method, Object obj, Object... objArr) {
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

    public static <ContainingType extends Message, Type> k newFileScopedGeneratedExtension(Class cls, Message message) {
        return new k(null, cls, message, Extension.ExtensionType.IMMUTABLE);
    }

    public static <ContainingType extends Message, Type> k newMessageScopedGeneratedExtension(Message message, int i10, Class cls, Message message2) {
        return new k(new b(message, i10), cls, message2, Extension.ExtensionType.IMMUTABLE);
    }

    protected abstract j g();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
        return Collections.unmodifiableMap(d(false));
    }

    Map getAllFieldsRaw() {
        return Collections.unmodifiableMap(d(true));
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public abstract /* synthetic */ MessageLite getDefaultInstanceForType();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return g().f14139a;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        return g().e(fieldDescriptor).get(this);
    }

    Object getFieldRaw(Descriptors.FieldDescriptor fieldDescriptor) {
        return g().e(fieldDescriptor).getRaw(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageOrBuilder
    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor) {
        return g().f(oneofDescriptor).get(this);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a1 getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
        return g().e(fieldDescriptor).getRepeated(this, i10);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        return g().e(fieldDescriptor).getRepeatedCount(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iE = MessageReflection.e(this, getAllFieldsRaw());
        this.memoizedSize = iE;
        return iE;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public UnknownFieldSet getUnknownFields() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        return g().e(fieldDescriptor).has(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageOrBuilder
    public boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        return g().f(oneofDescriptor).has(this);
    }

    protected abstract Message.Builder i(g gVar);

    protected MapField internalGetMapField(int i10) {
        throw new RuntimeException("No map fields found in " + getClass().getName());
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public boolean isInitialized() {
        for (Descriptors.FieldDescriptor fieldDescriptor : getDescriptorForType().getFields()) {
            if (fieldDescriptor.isRequired() && !hasField(fieldDescriptor)) {
                return false;
            }
            if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (fieldDescriptor.isRepeated()) {
                    Iterator it = ((List) getField(fieldDescriptor)).iterator();
                    while (it.hasNext()) {
                        if (!((Message) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (hasField(fieldDescriptor) && !((Message) getField(fieldDescriptor)).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage
    protected Message.Builder newBuilderForType(AbstractMessage.BuilderParent builderParent) {
        return i(new a(builderParent));
    }

    protected Object writeReplace() throws ObjectStreamException {
        return new GeneratedMessageLite.SerializedForm(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        MessageReflection.k(this, getAllFieldsRaw(), codedOutputStream, false);
    }

    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Descriptors.Descriptor f14139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a[] f14140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f14141c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c[] f14142d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile boolean f14143e;

        private interface a {
            void addRepeated(f fVar, Object obj);

            void clear(f fVar);

            Object get(f fVar);

            Object get(GeneratedMessage generatedMessage);

            Message.Builder getBuilder(f fVar);

            Object getRaw(f fVar);

            Object getRaw(GeneratedMessage generatedMessage);

            Object getRepeated(f fVar, int i10);

            Object getRepeated(GeneratedMessage generatedMessage, int i10);

            Message.Builder getRepeatedBuilder(f fVar, int i10);

            int getRepeatedCount(f fVar);

            int getRepeatedCount(GeneratedMessage generatedMessage);

            Object getRepeatedRaw(f fVar, int i10);

            Object getRepeatedRaw(GeneratedMessage generatedMessage, int i10);

            boolean has(f fVar);

            boolean has(GeneratedMessage generatedMessage);

            Message.Builder newBuilder();

            void set(f fVar, Object obj);

            void setRepeated(f fVar, int i10, Object obj);
        }

        private static class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Descriptors.FieldDescriptor f14144a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Message f14145b;

            b(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2) {
                this.f14144a = fieldDescriptor;
                this.f14145b = b((GeneratedMessage) GeneratedMessage.h(GeneratedMessage.e(cls, "getDefaultInstance", new Class[0]), null, new Object[0])).f();
            }

            private MapField a(f fVar) {
                this.f14144a.getNumber();
                throw null;
            }

            private MapField b(GeneratedMessage generatedMessage) {
                return generatedMessage.internalGetMapField(this.f14144a.getNumber());
            }

            private MapField c(f fVar) {
                this.f14144a.getNumber();
                throw null;
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void addRepeated(f fVar, Object obj) {
                c(fVar).g().add((Message) obj);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void clear(f fVar) {
                c(fVar).g().clear();
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object get(GeneratedMessage generatedMessage) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < getRepeatedCount(generatedMessage); i10++) {
                    arrayList.add(getRepeated(generatedMessage, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder getBuilder(f fVar) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRaw(GeneratedMessage generatedMessage) {
                return get(generatedMessage);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeated(GeneratedMessage generatedMessage, int i10) {
                return b(generatedMessage).e().get(i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder getRepeatedBuilder(f fVar, int i10) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public int getRepeatedCount(GeneratedMessage generatedMessage) {
                return b(generatedMessage).e().size();
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeatedRaw(GeneratedMessage generatedMessage, int i10) {
                return getRepeated(generatedMessage, i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public boolean has(GeneratedMessage generatedMessage) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder newBuilder() {
                return this.f14145b.newBuilderForType();
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void set(f fVar, Object obj) {
                clear(fVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    addRepeated(fVar, it.next());
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void setRepeated(f fVar, int i10, Object obj) {
                c(fVar).g().set(i10, (Message) obj);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRaw(f fVar) {
                return get(fVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeated(f fVar, int i10) {
                return a(fVar).e().get(i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public int getRepeatedCount(f fVar) {
                return a(fVar).e().size();
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeatedRaw(f fVar, int i10) {
                return getRepeated(fVar, i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public boolean has(f fVar) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object get(f fVar) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < getRepeatedCount(fVar); i10++) {
                    arrayList.add(getRepeated(fVar, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }
        }

        private static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Descriptors.Descriptor f14146a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final java.lang.reflect.Method f14147b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final java.lang.reflect.Method f14148c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final java.lang.reflect.Method f14149d;

            c(Descriptors.Descriptor descriptor, String str, Class cls, Class cls2) {
                this.f14146a = descriptor;
                this.f14147b = GeneratedMessage.e(cls, "get" + str + "Case", new Class[0]);
                this.f14148c = GeneratedMessage.e(cls2, "get" + str + "Case", new Class[0]);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("clear");
                sb2.append(str);
                this.f14149d = GeneratedMessage.e(cls2, sb2.toString(), new Class[0]);
            }

            public void clear(f fVar) {
                GeneratedMessage.h(this.f14149d, fVar, new Object[0]);
            }

            public Descriptors.FieldDescriptor get(GeneratedMessage generatedMessage) {
                int number = ((Internal.c) GeneratedMessage.h(this.f14147b, generatedMessage, new Object[0])).getNumber();
                if (number > 0) {
                    return this.f14146a.findFieldByNumber(number);
                }
                return null;
            }

            public boolean has(GeneratedMessage generatedMessage) {
                return ((Internal.c) GeneratedMessage.h(this.f14147b, generatedMessage, new Object[0])).getNumber() != 0;
            }

            public boolean has(f fVar) {
                return ((Internal.c) GeneratedMessage.h(this.f14148c, fVar, new Object[0])).getNumber() != 0;
            }

            public Descriptors.FieldDescriptor get(f fVar) {
                int number = ((Internal.c) GeneratedMessage.h(this.f14148c, fVar, new Object[0])).getNumber();
                if (number > 0) {
                    return this.f14146a.findFieldByNumber(number);
                }
                return null;
            }
        }

        private static class e implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            protected final Class f14158a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected final java.lang.reflect.Method f14159b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            protected final java.lang.reflect.Method f14160c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            protected final java.lang.reflect.Method f14161d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            protected final java.lang.reflect.Method f14162e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            protected final java.lang.reflect.Method f14163f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            protected final java.lang.reflect.Method f14164g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            protected final java.lang.reflect.Method f14165h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            protected final java.lang.reflect.Method f14166i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            protected final java.lang.reflect.Method f14167j;

            e(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2) {
                this.f14159b = GeneratedMessage.e(cls, "get" + str + "List", new Class[0]);
                this.f14160c = GeneratedMessage.e(cls2, "get" + str + "List", new Class[0]);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("get");
                sb2.append(str);
                String string = sb2.toString();
                Class cls3 = Integer.TYPE;
                java.lang.reflect.Method methodE = GeneratedMessage.e(cls, string, cls3);
                this.f14161d = methodE;
                this.f14162e = GeneratedMessage.e(cls2, "get" + str, cls3);
                Class<?> returnType = methodE.getReturnType();
                this.f14158a = returnType;
                this.f14163f = GeneratedMessage.e(cls2, "set" + str, cls3, returnType);
                this.f14164g = GeneratedMessage.e(cls2, ProductAction.ACTION_ADD + str, returnType);
                this.f14165h = GeneratedMessage.e(cls, "get" + str + "Count", new Class[0]);
                this.f14166i = GeneratedMessage.e(cls2, "get" + str + "Count", new Class[0]);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("clear");
                sb3.append(str);
                this.f14167j = GeneratedMessage.e(cls2, sb3.toString(), new Class[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void addRepeated(f fVar, Object obj) {
                GeneratedMessage.h(this.f14164g, fVar, obj);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void clear(f fVar) {
                GeneratedMessage.h(this.f14167j, fVar, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object get(GeneratedMessage generatedMessage) {
                return GeneratedMessage.h(this.f14159b, generatedMessage, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder getBuilder(f fVar) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRaw(GeneratedMessage generatedMessage) {
                return get(generatedMessage);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeated(GeneratedMessage generatedMessage, int i10) {
                return GeneratedMessage.h(this.f14161d, generatedMessage, Integer.valueOf(i10));
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder getRepeatedBuilder(f fVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public int getRepeatedCount(GeneratedMessage generatedMessage) {
                return ((Integer) GeneratedMessage.h(this.f14165h, generatedMessage, new Object[0])).intValue();
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeatedRaw(GeneratedMessage generatedMessage, int i10) {
                return getRepeated(generatedMessage, i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public boolean has(GeneratedMessage generatedMessage) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder newBuilder() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void set(f fVar, Object obj) {
                clear(fVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    addRepeated(fVar, it.next());
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void setRepeated(f fVar, int i10, Object obj) {
                GeneratedMessage.h(this.f14163f, fVar, Integer.valueOf(i10), obj);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object get(f fVar) {
                return GeneratedMessage.h(this.f14160c, fVar, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRaw(f fVar) {
                return get(fVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeated(f fVar, int i10) {
                return GeneratedMessage.h(this.f14162e, fVar, Integer.valueOf(i10));
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public int getRepeatedCount(f fVar) {
                return ((Integer) GeneratedMessage.h(this.f14166i, fVar, new Object[0])).intValue();
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeatedRaw(f fVar, int i10) {
                return getRepeated(fVar, i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public boolean has(f fVar) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }
        }

        private static final class f extends e {

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private final java.lang.reflect.Method f14168k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private final java.lang.reflect.Method f14169l;

            f(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2) {
                super(fieldDescriptor, str, cls, cls2);
                this.f14168k = GeneratedMessage.e(this.f14158a, "newBuilder", new Class[0]);
                this.f14169l = GeneratedMessage.e(cls2, "get" + str + "Builder", Integer.TYPE);
            }

            private Object a(Object obj) {
                return this.f14158a.isInstance(obj) ? obj : ((Message.Builder) GeneratedMessage.h(this.f14168k, null, new Object[0])).mergeFrom((Message) obj).build();
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.e, com.explorestack.protobuf.GeneratedMessage.j.a
            public void addRepeated(f fVar, Object obj) {
                super.addRepeated(fVar, a(obj));
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.e, com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder getRepeatedBuilder(f fVar, int i10) {
                return (Message.Builder) GeneratedMessage.h(this.f14169l, fVar, Integer.valueOf(i10));
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.e, com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder newBuilder() {
                return (Message.Builder) GeneratedMessage.h(this.f14168k, null, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.e, com.explorestack.protobuf.GeneratedMessage.j.a
            public void setRepeated(f fVar, int i10, Object obj) {
                super.setRepeated(fVar, i10, a(obj));
            }
        }

        private static class h implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            protected final Class f14177a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected final java.lang.reflect.Method f14178b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            protected final java.lang.reflect.Method f14179c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            protected final java.lang.reflect.Method f14180d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            protected final java.lang.reflect.Method f14181e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            protected final java.lang.reflect.Method f14182f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            protected final java.lang.reflect.Method f14183g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            protected final java.lang.reflect.Method f14184h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            protected final java.lang.reflect.Method f14185i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            protected final Descriptors.FieldDescriptor f14186j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            protected final boolean f14187k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            protected final boolean f14188l;

            h(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
                java.lang.reflect.Method methodE;
                java.lang.reflect.Method methodE2;
                java.lang.reflect.Method methodE3;
                this.f14186j = fieldDescriptor;
                boolean z10 = true;
                boolean z11 = fieldDescriptor.getContainingOneof() != null;
                this.f14187k = z11;
                if (!j.h(fieldDescriptor.getFile()) && (z11 || fieldDescriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)) {
                    z10 = false;
                }
                this.f14188l = z10;
                java.lang.reflect.Method methodE4 = GeneratedMessage.e(cls, "get" + str, new Class[0]);
                this.f14178b = methodE4;
                this.f14179c = GeneratedMessage.e(cls2, "get" + str, new Class[0]);
                Class<?> returnType = methodE4.getReturnType();
                this.f14177a = returnType;
                this.f14180d = GeneratedMessage.e(cls2, "set" + str, returnType);
                java.lang.reflect.Method methodE5 = null;
                if (z10) {
                    methodE = GeneratedMessage.e(cls, "has" + str, new Class[0]);
                } else {
                    methodE = null;
                }
                this.f14181e = methodE;
                if (z10) {
                    methodE2 = GeneratedMessage.e(cls2, "has" + str, new Class[0]);
                } else {
                    methodE2 = null;
                }
                this.f14182f = methodE2;
                this.f14183g = GeneratedMessage.e(cls2, "clear" + str, new Class[0]);
                if (z11) {
                    methodE3 = GeneratedMessage.e(cls, "get" + str2 + "Case", new Class[0]);
                } else {
                    methodE3 = null;
                }
                this.f14184h = methodE3;
                if (z11) {
                    methodE5 = GeneratedMessage.e(cls2, "get" + str2 + "Case", new Class[0]);
                }
                this.f14185i = methodE5;
            }

            private int a(f fVar) {
                return ((Internal.c) GeneratedMessage.h(this.f14185i, fVar, new Object[0])).getNumber();
            }

            private int b(GeneratedMessage generatedMessage) {
                return ((Internal.c) GeneratedMessage.h(this.f14184h, generatedMessage, new Object[0])).getNumber();
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void addRepeated(f fVar, Object obj) {
                throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void clear(f fVar) {
                GeneratedMessage.h(this.f14183g, fVar, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object get(GeneratedMessage generatedMessage) {
                return GeneratedMessage.h(this.f14178b, generatedMessage, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder getBuilder(f fVar) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRaw(GeneratedMessage generatedMessage) {
                return get(generatedMessage);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeated(GeneratedMessage generatedMessage, int i10) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder getRepeatedBuilder(f fVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public int getRepeatedCount(GeneratedMessage generatedMessage) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeatedRaw(GeneratedMessage generatedMessage, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public boolean has(GeneratedMessage generatedMessage) {
                return !this.f14188l ? this.f14187k ? b(generatedMessage) == this.f14186j.getNumber() : !get(generatedMessage).equals(this.f14186j.getDefaultValue()) : ((Boolean) GeneratedMessage.h(this.f14181e, generatedMessage, new Object[0])).booleanValue();
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder newBuilder() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void set(f fVar, Object obj) {
                GeneratedMessage.h(this.f14180d, fVar, obj);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public void setRepeated(f fVar, int i10, Object obj) {
                throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object get(f fVar) {
                return GeneratedMessage.h(this.f14179c, fVar, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRaw(f fVar) {
                return get(fVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeated(f fVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public int getRepeatedCount(f fVar) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeatedRaw(f fVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.a
            public boolean has(f fVar) {
                if (this.f14188l) {
                    return ((Boolean) GeneratedMessage.h(this.f14182f, fVar, new Object[0])).booleanValue();
                }
                if (this.f14187k) {
                    return a(fVar) == this.f14186j.getNumber();
                }
                return !get(fVar).equals(this.f14186j.getDefaultValue());
            }
        }

        private static final class i extends h {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private final java.lang.reflect.Method f14189m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private final java.lang.reflect.Method f14190n;

            i(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
                super(fieldDescriptor, str, cls, cls2, str2);
                this.f14189m = GeneratedMessage.e(this.f14177a, "newBuilder", new Class[0]);
                this.f14190n = GeneratedMessage.e(cls2, "get" + str + "Builder", new Class[0]);
            }

            private Object c(Object obj) {
                return this.f14177a.isInstance(obj) ? obj : ((Message.Builder) GeneratedMessage.h(this.f14189m, null, new Object[0])).mergeFrom((Message) obj).buildPartial();
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.h, com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder getBuilder(f fVar) {
                return (Message.Builder) GeneratedMessage.h(this.f14190n, fVar, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.h, com.explorestack.protobuf.GeneratedMessage.j.a
            public Message.Builder newBuilder() {
                return (Message.Builder) GeneratedMessage.h(this.f14189m, null, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.h, com.explorestack.protobuf.GeneratedMessage.j.a
            public void set(f fVar, Object obj) {
                super.set(fVar, c(obj));
            }
        }

        /* JADX INFO: renamed from: com.explorestack.protobuf.GeneratedMessage$j$j, reason: collision with other inner class name */
        private static final class C0271j extends h {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private final java.lang.reflect.Method f14191m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private final java.lang.reflect.Method f14192n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private final java.lang.reflect.Method f14193o;

            C0271j(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
                super(fieldDescriptor, str, cls, cls2, str2);
                this.f14191m = GeneratedMessage.e(cls, "get" + str + "Bytes", new Class[0]);
                this.f14192n = GeneratedMessage.e(cls2, "get" + str + "Bytes", new Class[0]);
                this.f14193o = GeneratedMessage.e(cls2, "set" + str + "Bytes", ByteString.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.h, com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRaw(GeneratedMessage generatedMessage) {
                return GeneratedMessage.h(this.f14191m, generatedMessage, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.h, com.explorestack.protobuf.GeneratedMessage.j.a
            public void set(f fVar, Object obj) {
                if (obj instanceof ByteString) {
                    GeneratedMessage.h(this.f14193o, fVar, obj);
                } else {
                    super.set(fVar, obj);
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.h, com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRaw(f fVar) {
                return GeneratedMessage.h(this.f14192n, fVar, new Object[0]);
            }
        }

        public j(Descriptors.Descriptor descriptor, String[] strArr, Class<? extends GeneratedMessage> cls, Class<? extends f> cls2) {
            this(descriptor, strArr);
            ensureFieldAccessorsInitialized(cls, cls2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a e(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.getContainingType() != this.f14139a) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
            if (fieldDescriptor.isExtension()) {
                throw new IllegalArgumentException("This type does not have extensions.");
            }
            return this.f14140b[fieldDescriptor.getIndex()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public c f(Descriptors.OneofDescriptor oneofDescriptor) {
            if (oneofDescriptor.getContainingType() == this.f14139a) {
                return this.f14142d[oneofDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        private boolean g(Descriptors.FieldDescriptor fieldDescriptor) {
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean h(Descriptors.FileDescriptor fileDescriptor) {
            return fileDescriptor.getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO2;
        }

        public j ensureFieldAccessorsInitialized(Class<? extends GeneratedMessage> cls, Class<? extends f> cls2) {
            if (this.f14143e) {
                return this;
            }
            synchronized (this) {
                try {
                    if (this.f14143e) {
                        return this;
                    }
                    int length = this.f14140b.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        Descriptors.FieldDescriptor fieldDescriptor = this.f14139a.getFields().get(i10);
                        String str = fieldDescriptor.getContainingOneof() != null ? this.f14141c[fieldDescriptor.getContainingOneof().getIndex() + length] : null;
                        if (fieldDescriptor.isRepeated()) {
                            if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                                if (fieldDescriptor.isMapField() && g(fieldDescriptor)) {
                                    this.f14140b[i10] = new b(fieldDescriptor, this.f14141c[i10], cls, cls2);
                                } else {
                                    this.f14140b[i10] = new f(fieldDescriptor, this.f14141c[i10], cls, cls2);
                                }
                            } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                                this.f14140b[i10] = new d(fieldDescriptor, this.f14141c[i10], cls, cls2);
                            } else {
                                this.f14140b[i10] = new e(fieldDescriptor, this.f14141c[i10], cls, cls2);
                            }
                        } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                            this.f14140b[i10] = new i(fieldDescriptor, this.f14141c[i10], cls, cls2, str);
                        } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                            this.f14140b[i10] = new g(fieldDescriptor, this.f14141c[i10], cls, cls2, str);
                        } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.STRING) {
                            this.f14140b[i10] = new C0271j(fieldDescriptor, this.f14141c[i10], cls, cls2, str);
                        } else {
                            this.f14140b[i10] = new h(fieldDescriptor, this.f14141c[i10], cls, cls2, str);
                        }
                        i10++;
                    }
                    int length2 = this.f14142d.length;
                    for (int i11 = 0; i11 < length2; i11++) {
                        this.f14142d[i11] = new c(this.f14139a, this.f14141c[i11 + length], cls, cls2);
                    }
                    this.f14143e = true;
                    this.f14141c = null;
                    return this;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public j(Descriptors.Descriptor descriptor, String[] strArr) {
            this.f14139a = descriptor;
            this.f14141c = strArr;
            this.f14140b = new a[descriptor.getFields().size()];
            this.f14142d = new c[descriptor.getOneofs().size()];
            this.f14143e = false;
        }

        private static final class d extends e {

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private Descriptors.EnumDescriptor f14150k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private final java.lang.reflect.Method f14151l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private final java.lang.reflect.Method f14152m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private boolean f14153n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private java.lang.reflect.Method f14154o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private java.lang.reflect.Method f14155p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private java.lang.reflect.Method f14156q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private java.lang.reflect.Method f14157r;

            d(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2) {
                super(fieldDescriptor, str, cls, cls2);
                this.f14150k = fieldDescriptor.getEnumType();
                this.f14151l = GeneratedMessage.e(this.f14158a, "valueOf", Descriptors.EnumValueDescriptor.class);
                this.f14152m = GeneratedMessage.e(this.f14158a, "getValueDescriptor", new Class[0]);
                boolean zSupportsUnknownEnumValue = fieldDescriptor.getFile().supportsUnknownEnumValue();
                this.f14153n = zSupportsUnknownEnumValue;
                if (zSupportsUnknownEnumValue) {
                    Class cls3 = Integer.TYPE;
                    this.f14154o = GeneratedMessage.e(cls, "get" + str + "Value", cls3);
                    this.f14155p = GeneratedMessage.e(cls2, "get" + str + "Value", cls3);
                    this.f14156q = GeneratedMessage.e(cls2, "set" + str + "Value", cls3, cls3);
                    this.f14157r = GeneratedMessage.e(cls2, ProductAction.ACTION_ADD + str + "Value", cls3);
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.e, com.explorestack.protobuf.GeneratedMessage.j.a
            public void addRepeated(f fVar, Object obj) {
                if (this.f14153n) {
                    GeneratedMessage.h(this.f14157r, fVar, Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber()));
                } else {
                    super.addRepeated(fVar, GeneratedMessage.h(this.f14151l, null, obj));
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.e, com.explorestack.protobuf.GeneratedMessage.j.a
            public Object get(GeneratedMessage generatedMessage) {
                ArrayList arrayList = new ArrayList();
                int repeatedCount = getRepeatedCount(generatedMessage);
                for (int i10 = 0; i10 < repeatedCount; i10++) {
                    arrayList.add(getRepeated(generatedMessage, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.e, com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeated(GeneratedMessage generatedMessage, int i10) {
                if (!this.f14153n) {
                    return GeneratedMessage.h(this.f14152m, super.getRepeated(generatedMessage, i10), new Object[0]);
                }
                return this.f14150k.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessage.h(this.f14154o, generatedMessage, Integer.valueOf(i10))).intValue());
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.e, com.explorestack.protobuf.GeneratedMessage.j.a
            public void setRepeated(f fVar, int i10, Object obj) {
                if (this.f14153n) {
                    GeneratedMessage.h(this.f14156q, fVar, Integer.valueOf(i10), Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber()));
                } else {
                    super.setRepeated(fVar, i10, GeneratedMessage.h(this.f14151l, null, obj));
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.e, com.explorestack.protobuf.GeneratedMessage.j.a
            public Object get(f fVar) {
                ArrayList arrayList = new ArrayList();
                int repeatedCount = getRepeatedCount(fVar);
                for (int i10 = 0; i10 < repeatedCount; i10++) {
                    arrayList.add(getRepeated(fVar, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.e, com.explorestack.protobuf.GeneratedMessage.j.a
            public Object getRepeated(f fVar, int i10) {
                if (this.f14153n) {
                    return this.f14150k.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessage.h(this.f14155p, fVar, Integer.valueOf(i10))).intValue());
                }
                return GeneratedMessage.h(this.f14152m, super.getRepeated(fVar, i10), new Object[0]);
            }
        }

        private static final class g extends h {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private Descriptors.EnumDescriptor f14170m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private java.lang.reflect.Method f14171n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private java.lang.reflect.Method f14172o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private boolean f14173p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private java.lang.reflect.Method f14174q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private java.lang.reflect.Method f14175r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private java.lang.reflect.Method f14176s;

            g(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
                super(fieldDescriptor, str, cls, cls2, str2);
                this.f14170m = fieldDescriptor.getEnumType();
                this.f14171n = GeneratedMessage.e(this.f14177a, "valueOf", Descriptors.EnumValueDescriptor.class);
                this.f14172o = GeneratedMessage.e(this.f14177a, "getValueDescriptor", new Class[0]);
                boolean zSupportsUnknownEnumValue = fieldDescriptor.getFile().supportsUnknownEnumValue();
                this.f14173p = zSupportsUnknownEnumValue;
                if (zSupportsUnknownEnumValue) {
                    this.f14174q = GeneratedMessage.e(cls, "get" + str + "Value", new Class[0]);
                    this.f14175r = GeneratedMessage.e(cls2, "get" + str + "Value", new Class[0]);
                    this.f14176s = GeneratedMessage.e(cls2, "set" + str + "Value", Integer.TYPE);
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.h, com.explorestack.protobuf.GeneratedMessage.j.a
            public Object get(GeneratedMessage generatedMessage) {
                if (!this.f14173p) {
                    return GeneratedMessage.h(this.f14172o, super.get(generatedMessage), new Object[0]);
                }
                return this.f14170m.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessage.h(this.f14174q, generatedMessage, new Object[0])).intValue());
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.h, com.explorestack.protobuf.GeneratedMessage.j.a
            public void set(f fVar, Object obj) {
                if (this.f14173p) {
                    GeneratedMessage.h(this.f14176s, fVar, Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber()));
                } else {
                    super.set(fVar, GeneratedMessage.h(this.f14171n, null, obj));
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessage.j.h, com.explorestack.protobuf.GeneratedMessage.j.a
            public Object get(f fVar) {
                if (this.f14173p) {
                    return this.f14170m.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessage.h(this.f14175r, fVar, new Object[0])).intValue());
                }
                return GeneratedMessage.h(this.f14172o, super.get(fVar), new Object[0]);
            }
        }
    }

    public static <ContainingType extends Message, Type> k newFileScopedGeneratedExtension(Class cls, Message message, String str, String str2) {
        return new k(new d(cls, str, str2), cls, message, Extension.ExtensionType.MUTABLE);
    }

    public static <ContainingType extends Message, Type> k newMessageScopedGeneratedExtension(Message message, String str, Class cls, Message message2) {
        return new k(new c(message, str), cls, message2, Extension.ExtensionType.MUTABLE);
    }
}
