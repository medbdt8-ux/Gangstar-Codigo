package com.explorestack.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class LazyFieldLite {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ExtensionRegistryLite f14328e = ExtensionRegistryLite.getEmptyRegistry();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteString f14329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExtensionRegistryLite f14330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile MessageLite f14331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile ByteString f14332d;

    public LazyFieldLite(ExtensionRegistryLite extensionRegistryLite, ByteString byteString) {
        a(extensionRegistryLite, byteString);
        this.f14330b = extensionRegistryLite;
        this.f14329a = byteString;
    }

    private static void a(ExtensionRegistryLite extensionRegistryLite, ByteString byteString) {
        if (extensionRegistryLite == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (byteString == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    private static MessageLite c(MessageLite messageLite, ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        try {
            return messageLite.toBuilder().mergeFrom(byteString, extensionRegistryLite).build();
        } catch (InvalidProtocolBufferException unused) {
            return messageLite;
        }
    }

    public static LazyFieldLite fromValue(MessageLite messageLite) {
        LazyFieldLite lazyFieldLite = new LazyFieldLite();
        lazyFieldLite.setValue(messageLite);
        return lazyFieldLite;
    }

    protected void b(MessageLite messageLite) {
        if (this.f14331c != null) {
            return;
        }
        synchronized (this) {
            if (this.f14331c != null) {
                return;
            }
            try {
                if (this.f14329a != null) {
                    this.f14331c = (MessageLite) messageLite.getParserForType().parseFrom(this.f14329a, this.f14330b);
                    this.f14332d = this.f14329a;
                } else {
                    this.f14331c = messageLite;
                    this.f14332d = ByteString.EMPTY;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f14331c = messageLite;
                this.f14332d = ByteString.EMPTY;
            }
        }
    }

    public void clear() {
        this.f14329a = null;
        this.f14331c = null;
        this.f14332d = null;
    }

    public boolean containsDefaultInstance() {
        ByteString byteString;
        ByteString byteString2 = this.f14332d;
        ByteString byteString3 = ByteString.EMPTY;
        return byteString2 == byteString3 || (this.f14331c == null && ((byteString = this.f14329a) == null || byteString == byteString3));
    }

    void d(Writer writer, int i10) throws IOException {
        if (this.f14332d != null) {
            writer.writeBytes(i10, this.f14332d);
            return;
        }
        ByteString byteString = this.f14329a;
        if (byteString != null) {
            writer.writeBytes(i10, byteString);
        } else if (this.f14331c != null) {
            writer.writeMessage(i10, this.f14331c);
        } else {
            writer.writeBytes(i10, ByteString.EMPTY);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyFieldLite)) {
            return false;
        }
        LazyFieldLite lazyFieldLite = (LazyFieldLite) obj;
        MessageLite messageLite = this.f14331c;
        MessageLite messageLite2 = lazyFieldLite.f14331c;
        return (messageLite == null && messageLite2 == null) ? toByteString().equals(lazyFieldLite.toByteString()) : (messageLite == null || messageLite2 == null) ? messageLite != null ? messageLite.equals(lazyFieldLite.getValue(messageLite.getDefaultInstanceForType())) : getValue(messageLite2.getDefaultInstanceForType()).equals(messageLite2) : messageLite.equals(messageLite2);
    }

    public int getSerializedSize() {
        if (this.f14332d != null) {
            return this.f14332d.size();
        }
        ByteString byteString = this.f14329a;
        if (byteString != null) {
            return byteString.size();
        }
        if (this.f14331c != null) {
            return this.f14331c.getSerializedSize();
        }
        return 0;
    }

    public MessageLite getValue(MessageLite messageLite) {
        b(messageLite);
        return this.f14331c;
    }

    public int hashCode() {
        return 1;
    }

    public void merge(LazyFieldLite lazyFieldLite) {
        ByteString byteString;
        if (lazyFieldLite.containsDefaultInstance()) {
            return;
        }
        if (containsDefaultInstance()) {
            set(lazyFieldLite);
            return;
        }
        if (this.f14330b == null) {
            this.f14330b = lazyFieldLite.f14330b;
        }
        ByteString byteString2 = this.f14329a;
        if (byteString2 != null && (byteString = lazyFieldLite.f14329a) != null) {
            this.f14329a = byteString2.concat(byteString);
            return;
        }
        if (this.f14331c == null && lazyFieldLite.f14331c != null) {
            setValue(c(lazyFieldLite.f14331c, this.f14329a, this.f14330b));
        } else if (this.f14331c == null || lazyFieldLite.f14331c != null) {
            setValue(this.f14331c.toBuilder().mergeFrom(lazyFieldLite.f14331c).build());
        } else {
            setValue(c(this.f14331c, lazyFieldLite.f14329a, lazyFieldLite.f14330b));
        }
    }

    public void mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        if (containsDefaultInstance()) {
            setByteString(codedInputStream.readBytes(), extensionRegistryLite);
            return;
        }
        if (this.f14330b == null) {
            this.f14330b = extensionRegistryLite;
        }
        ByteString byteString = this.f14329a;
        if (byteString != null) {
            setByteString(byteString.concat(codedInputStream.readBytes()), this.f14330b);
        } else {
            try {
                setValue(this.f14331c.toBuilder().mergeFrom(codedInputStream, extensionRegistryLite).build());
            } catch (InvalidProtocolBufferException unused) {
            }
        }
    }

    public void set(LazyFieldLite lazyFieldLite) {
        this.f14329a = lazyFieldLite.f14329a;
        this.f14331c = lazyFieldLite.f14331c;
        this.f14332d = lazyFieldLite.f14332d;
        ExtensionRegistryLite extensionRegistryLite = lazyFieldLite.f14330b;
        if (extensionRegistryLite != null) {
            this.f14330b = extensionRegistryLite;
        }
    }

    public void setByteString(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        a(extensionRegistryLite, byteString);
        this.f14329a = byteString;
        this.f14330b = extensionRegistryLite;
        this.f14331c = null;
        this.f14332d = null;
    }

    public MessageLite setValue(MessageLite messageLite) {
        MessageLite messageLite2 = this.f14331c;
        this.f14329a = null;
        this.f14332d = null;
        this.f14331c = messageLite;
        return messageLite2;
    }

    public ByteString toByteString() {
        if (this.f14332d != null) {
            return this.f14332d;
        }
        ByteString byteString = this.f14329a;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            try {
                if (this.f14332d != null) {
                    return this.f14332d;
                }
                if (this.f14331c == null) {
                    this.f14332d = ByteString.EMPTY;
                } else {
                    this.f14332d = this.f14331c.toByteString();
                }
                return this.f14332d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public LazyFieldLite() {
    }
}
