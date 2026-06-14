package com.moloco.sdk;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class MetricsRequest {

    public static final class PostMetricsRequest extends GeneratedMessageLite<PostMetricsRequest, a> implements b {
        public static final int COUNTS_FIELD_NUMBER = 1;
        private static final PostMetricsRequest DEFAULT_INSTANCE;
        public static final int DURATIONS_FIELD_NUMBER = 2;
        private static volatile Parser<PostMetricsRequest> PARSER;
        private Internal.ProtobufList<CountEvent> counts_ = GeneratedMessageLite.emptyProtobufList();
        private Internal.ProtobufList<TimerEvent> durations_ = GeneratedMessageLite.emptyProtobufList();

        public static final class CountEvent extends GeneratedMessageLite<CountEvent, a> implements b {
            public static final int COUNT_FIELD_NUMBER = 2;
            private static final CountEvent DEFAULT_INSTANCE;
            public static final int NAME_FIELD_NUMBER = 1;
            private static volatile Parser<CountEvent> PARSER = null;
            public static final int TAGS_FIELD_NUMBER = 3;
            private int count_;
            private String name_ = "";
            private Internal.ProtobufList<String> tags_ = GeneratedMessageLite.emptyProtobufList();

            public static final class a extends GeneratedMessageLite.Builder implements b {
                public a addAllTags(Iterable<String> iterable) {
                    copyOnWrite();
                    ((CountEvent) this.instance).l(iterable);
                    return this;
                }

                public a addTags(String str) {
                    copyOnWrite();
                    ((CountEvent) this.instance).m(str);
                    return this;
                }

                public a addTagsBytes(ByteString byteString) {
                    copyOnWrite();
                    ((CountEvent) this.instance).n(byteString);
                    return this;
                }

                public a clearCount() {
                    copyOnWrite();
                    ((CountEvent) this.instance).o();
                    return this;
                }

                public a clearName() {
                    copyOnWrite();
                    ((CountEvent) this.instance).clearName();
                    return this;
                }

                public a clearTags() {
                    copyOnWrite();
                    ((CountEvent) this.instance).p();
                    return this;
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
                public int getCount() {
                    return ((CountEvent) this.instance).getCount();
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
                public String getName() {
                    return ((CountEvent) this.instance).getName();
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
                public ByteString getNameBytes() {
                    return ((CountEvent) this.instance).getNameBytes();
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
                public String getTags(int i10) {
                    return ((CountEvent) this.instance).getTags(i10);
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
                public ByteString getTagsBytes(int i10) {
                    return ((CountEvent) this.instance).getTagsBytes(i10);
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
                public int getTagsCount() {
                    return ((CountEvent) this.instance).getTagsCount();
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
                public List<String> getTagsList() {
                    return Collections.unmodifiableList(((CountEvent) this.instance).getTagsList());
                }

                public a setCount(int i10) {
                    copyOnWrite();
                    ((CountEvent) this.instance).r(i10);
                    return this;
                }

                public a setName(String str) {
                    copyOnWrite();
                    ((CountEvent) this.instance).setName(str);
                    return this;
                }

                public a setNameBytes(ByteString byteString) {
                    copyOnWrite();
                    ((CountEvent) this.instance).setNameBytes(byteString);
                    return this;
                }

                public a setTags(int i10, String str) {
                    copyOnWrite();
                    ((CountEvent) this.instance).s(i10, str);
                    return this;
                }

                private a() {
                    super(CountEvent.DEFAULT_INSTANCE);
                }
            }

            static {
                CountEvent countEvent = new CountEvent();
                DEFAULT_INSTANCE = countEvent;
                GeneratedMessageLite.registerDefaultInstance(CountEvent.class, countEvent);
            }

            private CountEvent() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearName() {
                this.name_ = getDefaultInstance().getName();
            }

            public static CountEvent getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void l(Iterable iterable) {
                q();
                AbstractMessageLite.addAll(iterable, (List) this.tags_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m(String str) {
                str.getClass();
                q();
                this.tags_.add(str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void n(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                q();
                this.tags_.add(byteString.toStringUtf8());
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void o() {
                this.count_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void p() {
                this.tags_ = GeneratedMessageLite.emptyProtobufList();
            }

            public static CountEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (CountEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static CountEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (CountEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<CountEvent> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            private void q() {
                Internal.ProtobufList<String> protobufList = this.tags_;
                if (protobufList.isModifiable()) {
                    return;
                }
                this.tags_ = GeneratedMessageLite.mutableCopy(protobufList);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void r(int i10) {
                this.count_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void s(int i10, String str) {
                str.getClass();
                q();
                this.tags_.set(i10, str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setName(String str) {
                str.getClass();
                this.name_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNameBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.name_ = byteString.toStringUtf8();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47613a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new CountEvent();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u000b\u0003Ț", new Object[]{"name_", "count_", "tags_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<CountEvent> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (CountEvent.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
            public int getCount() {
                return this.count_;
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
            public String getName() {
                return this.name_;
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
            public ByteString getNameBytes() {
                return ByteString.copyFromUtf8(this.name_);
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
            public String getTags(int i10) {
                return this.tags_.get(i10);
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
            public ByteString getTagsBytes(int i10) {
                return ByteString.copyFromUtf8(this.tags_.get(i10));
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
            public int getTagsCount() {
                return this.tags_.size();
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.b
            public List<String> getTagsList() {
                return this.tags_;
            }

            public static a newBuilder(CountEvent countEvent) {
                return DEFAULT_INSTANCE.createBuilder(countEvent);
            }

            public static CountEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (CountEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static CountEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (CountEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static CountEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (CountEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static CountEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (CountEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static CountEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (CountEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static CountEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (CountEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static CountEvent parseFrom(InputStream inputStream) throws IOException {
                return (CountEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static CountEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (CountEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static CountEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (CountEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static CountEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (CountEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class TimerEvent extends GeneratedMessageLite<TimerEvent, a> implements c {
            private static final TimerEvent DEFAULT_INSTANCE;
            public static final int ELAPSED_TIME_MILLIS_FIELD_NUMBER = 2;
            public static final int NAME_FIELD_NUMBER = 1;
            private static volatile Parser<TimerEvent> PARSER = null;
            public static final int TAGS_FIELD_NUMBER = 3;
            private long elapsedTimeMillis_;
            private String name_ = "";
            private Internal.ProtobufList<String> tags_ = GeneratedMessageLite.emptyProtobufList();

            public static final class a extends GeneratedMessageLite.Builder implements c {
                public a addAllTags(Iterable<String> iterable) {
                    copyOnWrite();
                    ((TimerEvent) this.instance).l(iterable);
                    return this;
                }

                public a addTags(String str) {
                    copyOnWrite();
                    ((TimerEvent) this.instance).m(str);
                    return this;
                }

                public a addTagsBytes(ByteString byteString) {
                    copyOnWrite();
                    ((TimerEvent) this.instance).n(byteString);
                    return this;
                }

                public a clearElapsedTimeMillis() {
                    copyOnWrite();
                    ((TimerEvent) this.instance).o();
                    return this;
                }

                public a clearName() {
                    copyOnWrite();
                    ((TimerEvent) this.instance).clearName();
                    return this;
                }

                public a clearTags() {
                    copyOnWrite();
                    ((TimerEvent) this.instance).p();
                    return this;
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
                public long getElapsedTimeMillis() {
                    return ((TimerEvent) this.instance).getElapsedTimeMillis();
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
                public String getName() {
                    return ((TimerEvent) this.instance).getName();
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
                public ByteString getNameBytes() {
                    return ((TimerEvent) this.instance).getNameBytes();
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
                public String getTags(int i10) {
                    return ((TimerEvent) this.instance).getTags(i10);
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
                public ByteString getTagsBytes(int i10) {
                    return ((TimerEvent) this.instance).getTagsBytes(i10);
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
                public int getTagsCount() {
                    return ((TimerEvent) this.instance).getTagsCount();
                }

                @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
                public List<String> getTagsList() {
                    return Collections.unmodifiableList(((TimerEvent) this.instance).getTagsList());
                }

                public a setElapsedTimeMillis(long j10) {
                    copyOnWrite();
                    ((TimerEvent) this.instance).r(j10);
                    return this;
                }

                public a setName(String str) {
                    copyOnWrite();
                    ((TimerEvent) this.instance).setName(str);
                    return this;
                }

                public a setNameBytes(ByteString byteString) {
                    copyOnWrite();
                    ((TimerEvent) this.instance).setNameBytes(byteString);
                    return this;
                }

                public a setTags(int i10, String str) {
                    copyOnWrite();
                    ((TimerEvent) this.instance).s(i10, str);
                    return this;
                }

                private a() {
                    super(TimerEvent.DEFAULT_INSTANCE);
                }
            }

            static {
                TimerEvent timerEvent = new TimerEvent();
                DEFAULT_INSTANCE = timerEvent;
                GeneratedMessageLite.registerDefaultInstance(TimerEvent.class, timerEvent);
            }

            private TimerEvent() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearName() {
                this.name_ = getDefaultInstance().getName();
            }

            public static TimerEvent getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void l(Iterable iterable) {
                q();
                AbstractMessageLite.addAll(iterable, (List) this.tags_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m(String str) {
                str.getClass();
                q();
                this.tags_.add(str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void n(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                q();
                this.tags_.add(byteString.toStringUtf8());
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void o() {
                this.elapsedTimeMillis_ = 0L;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void p() {
                this.tags_ = GeneratedMessageLite.emptyProtobufList();
            }

            public static TimerEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (TimerEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static TimerEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (TimerEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<TimerEvent> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            private void q() {
                Internal.ProtobufList<String> protobufList = this.tags_;
                if (protobufList.isModifiable()) {
                    return;
                }
                this.tags_ = GeneratedMessageLite.mutableCopy(protobufList);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void r(long j10) {
                this.elapsedTimeMillis_ = j10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void s(int i10, String str) {
                str.getClass();
                q();
                this.tags_.set(i10, str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setName(String str) {
                str.getClass();
                this.name_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNameBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.name_ = byteString.toStringUtf8();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47613a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new TimerEvent();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u0003\u0003Ț", new Object[]{"name_", "elapsedTimeMillis_", "tags_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<TimerEvent> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (TimerEvent.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
            public long getElapsedTimeMillis() {
                return this.elapsedTimeMillis_;
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
            public String getName() {
                return this.name_;
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
            public ByteString getNameBytes() {
                return ByteString.copyFromUtf8(this.name_);
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
            public String getTags(int i10) {
                return this.tags_.get(i10);
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
            public ByteString getTagsBytes(int i10) {
                return ByteString.copyFromUtf8(this.tags_.get(i10));
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
            public int getTagsCount() {
                return this.tags_.size();
            }

            @Override // com.moloco.sdk.MetricsRequest.PostMetricsRequest.c
            public List<String> getTagsList() {
                return this.tags_;
            }

            public static a newBuilder(TimerEvent timerEvent) {
                return DEFAULT_INSTANCE.createBuilder(timerEvent);
            }

            public static TimerEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (TimerEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static TimerEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (TimerEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static TimerEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (TimerEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static TimerEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (TimerEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static TimerEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (TimerEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static TimerEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (TimerEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static TimerEvent parseFrom(InputStream inputStream) throws IOException {
                return (TimerEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static TimerEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (TimerEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static TimerEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (TimerEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static TimerEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (TimerEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder implements b {
            public a addAllCounts(Iterable<? extends CountEvent> iterable) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).n(iterable);
                return this;
            }

            public a addAllDurations(Iterable<? extends TimerEvent> iterable) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).o(iterable);
                return this;
            }

            public a addCounts(CountEvent countEvent) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).q(countEvent);
                return this;
            }

            public a addDurations(TimerEvent timerEvent) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).s(timerEvent);
                return this;
            }

            public a clearCounts() {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).t();
                return this;
            }

            public a clearDurations() {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).u();
                return this;
            }

            @Override // com.moloco.sdk.MetricsRequest.b
            public CountEvent getCounts(int i10) {
                return ((PostMetricsRequest) this.instance).getCounts(i10);
            }

            @Override // com.moloco.sdk.MetricsRequest.b
            public int getCountsCount() {
                return ((PostMetricsRequest) this.instance).getCountsCount();
            }

            @Override // com.moloco.sdk.MetricsRequest.b
            public List<CountEvent> getCountsList() {
                return Collections.unmodifiableList(((PostMetricsRequest) this.instance).getCountsList());
            }

            @Override // com.moloco.sdk.MetricsRequest.b
            public TimerEvent getDurations(int i10) {
                return ((PostMetricsRequest) this.instance).getDurations(i10);
            }

            @Override // com.moloco.sdk.MetricsRequest.b
            public int getDurationsCount() {
                return ((PostMetricsRequest) this.instance).getDurationsCount();
            }

            @Override // com.moloco.sdk.MetricsRequest.b
            public List<TimerEvent> getDurationsList() {
                return Collections.unmodifiableList(((PostMetricsRequest) this.instance).getDurationsList());
            }

            public a removeCounts(int i10) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).x(i10);
                return this;
            }

            public a removeDurations(int i10) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).y(i10);
                return this;
            }

            public a setCounts(int i10, CountEvent countEvent) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).z(i10, countEvent);
                return this;
            }

            public a setDurations(int i10, TimerEvent timerEvent) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).A(i10, timerEvent);
                return this;
            }

            private a() {
                super(PostMetricsRequest.DEFAULT_INSTANCE);
            }

            public a addCounts(int i10, CountEvent countEvent) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).p(i10, countEvent);
                return this;
            }

            public a addDurations(int i10, TimerEvent timerEvent) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).r(i10, timerEvent);
                return this;
            }

            public a setCounts(int i10, CountEvent.a aVar) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).z(i10, (CountEvent) aVar.build());
                return this;
            }

            public a setDurations(int i10, TimerEvent.a aVar) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).A(i10, (TimerEvent) aVar.build());
                return this;
            }

            public a addCounts(CountEvent.a aVar) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).q((CountEvent) aVar.build());
                return this;
            }

            public a addDurations(TimerEvent.a aVar) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).s((TimerEvent) aVar.build());
                return this;
            }

            public a addCounts(int i10, CountEvent.a aVar) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).p(i10, (CountEvent) aVar.build());
                return this;
            }

            public a addDurations(int i10, TimerEvent.a aVar) {
                copyOnWrite();
                ((PostMetricsRequest) this.instance).r(i10, (TimerEvent) aVar.build());
                return this;
            }
        }

        public interface b extends MessageLiteOrBuilder {
            int getCount();

            String getName();

            ByteString getNameBytes();

            String getTags(int i10);

            ByteString getTagsBytes(int i10);

            int getTagsCount();

            List<String> getTagsList();
        }

        public interface c extends MessageLiteOrBuilder {
            long getElapsedTimeMillis();

            String getName();

            ByteString getNameBytes();

            String getTags(int i10);

            ByteString getTagsBytes(int i10);

            int getTagsCount();

            List<String> getTagsList();
        }

        static {
            PostMetricsRequest postMetricsRequest = new PostMetricsRequest();
            DEFAULT_INSTANCE = postMetricsRequest;
            GeneratedMessageLite.registerDefaultInstance(PostMetricsRequest.class, postMetricsRequest);
        }

        private PostMetricsRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A(int i10, TimerEvent timerEvent) {
            timerEvent.getClass();
            w();
            this.durations_.set(i10, timerEvent);
        }

        public static PostMetricsRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(Iterable iterable) {
            v();
            AbstractMessageLite.addAll(iterable, (List) this.counts_);
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(Iterable iterable) {
            w();
            AbstractMessageLite.addAll(iterable, (List) this.durations_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(int i10, CountEvent countEvent) {
            countEvent.getClass();
            v();
            this.counts_.add(i10, countEvent);
        }

        public static PostMetricsRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PostMetricsRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PostMetricsRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PostMetricsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PostMetricsRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(CountEvent countEvent) {
            countEvent.getClass();
            v();
            this.counts_.add(countEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r(int i10, TimerEvent timerEvent) {
            timerEvent.getClass();
            w();
            this.durations_.add(i10, timerEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(TimerEvent timerEvent) {
            timerEvent.getClass();
            w();
            this.durations_.add(timerEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t() {
            this.counts_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u() {
            this.durations_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void v() {
            Internal.ProtobufList<CountEvent> protobufList = this.counts_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.counts_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        private void w() {
            Internal.ProtobufList<TimerEvent> protobufList = this.durations_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.durations_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x(int i10) {
            v();
            this.counts_.remove(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(int i10) {
            w();
            this.durations_.remove(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z(int i10, CountEvent countEvent) {
            countEvent.getClass();
            v();
            this.counts_.set(i10, countEvent);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47613a[methodToInvoke.ordinal()]) {
                case 1:
                    return new PostMetricsRequest();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"counts_", CountEvent.class, "durations_", TimerEvent.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PostMetricsRequest> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (PostMetricsRequest.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.moloco.sdk.MetricsRequest.b
        public CountEvent getCounts(int i10) {
            return this.counts_.get(i10);
        }

        @Override // com.moloco.sdk.MetricsRequest.b
        public int getCountsCount() {
            return this.counts_.size();
        }

        @Override // com.moloco.sdk.MetricsRequest.b
        public List<CountEvent> getCountsList() {
            return this.counts_;
        }

        public b getCountsOrBuilder(int i10) {
            return this.counts_.get(i10);
        }

        public List<? extends b> getCountsOrBuilderList() {
            return this.counts_;
        }

        @Override // com.moloco.sdk.MetricsRequest.b
        public TimerEvent getDurations(int i10) {
            return this.durations_.get(i10);
        }

        @Override // com.moloco.sdk.MetricsRequest.b
        public int getDurationsCount() {
            return this.durations_.size();
        }

        @Override // com.moloco.sdk.MetricsRequest.b
        public List<TimerEvent> getDurationsList() {
            return this.durations_;
        }

        public c getDurationsOrBuilder(int i10) {
            return this.durations_.get(i10);
        }

        public List<? extends c> getDurationsOrBuilderList() {
            return this.durations_;
        }

        public static a newBuilder(PostMetricsRequest postMetricsRequest) {
            return DEFAULT_INSTANCE.createBuilder(postMetricsRequest);
        }

        public static PostMetricsRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PostMetricsRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PostMetricsRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PostMetricsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PostMetricsRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PostMetricsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PostMetricsRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PostMetricsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PostMetricsRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PostMetricsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PostMetricsRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PostMetricsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PostMetricsRequest parseFrom(InputStream inputStream) throws IOException {
            return (PostMetricsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PostMetricsRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PostMetricsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PostMetricsRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PostMetricsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PostMetricsRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PostMetricsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class SDKInitFailureTrackingRequest extends GeneratedMessageLite<SDKInitFailureTrackingRequest, a> implements c {
        public static final int CLIENT_ERROR_FIELD_NUMBER = 2;
        private static final SDKInitFailureTrackingRequest DEFAULT_INSTANCE;
        private static volatile Parser<SDKInitFailureTrackingRequest> PARSER = null;
        public static final int SERVER_ERROR_FIELD_NUMBER = 1;
        private int errorTypeCase_ = 0;
        private Object errorType_;

        public static final class ClientError extends GeneratedMessageLite<ClientError, a> implements b {
            public static final int CLIENT_FAILURE_TYPE_FIELD_NUMBER = 1;
            private static final ClientError DEFAULT_INSTANCE;
            private static volatile Parser<ClientError> PARSER;
            private int bitField0_;
            private int clientFailureType_;

            public enum ClientErrorTypes implements Internal.EnumLite {
                UNKNOWN(0),
                HTTP_SSL_ERROR(1),
                HTTP_UKNOWN_HOST(2),
                HTTP_REQUEST_TIMEOUT(3),
                HTTP_SOCKET(4),
                ANDROID_WORK_MANAGER_ISSUE(5),
                UNRECOGNIZED(-1);


                /* JADX INFO: renamed from: i, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47602i = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ClientErrorTypes findValueByNumber(int i10) {
                        return ClientErrorTypes.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47604a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return ClientErrorTypes.forNumber(i10) != null;
                    }
                }

                ClientErrorTypes(int i10) {
                    this.value = i10;
                }

                public static ClientErrorTypes forNumber(int i10) {
                    if (i10 == 0) {
                        return UNKNOWN;
                    }
                    if (i10 == 1) {
                        return HTTP_SSL_ERROR;
                    }
                    if (i10 == 2) {
                        return HTTP_UKNOWN_HOST;
                    }
                    if (i10 == 3) {
                        return HTTP_REQUEST_TIMEOUT;
                    }
                    if (i10 == 4) {
                        return HTTP_SOCKET;
                    }
                    if (i10 != 5) {
                        return null;
                    }
                    return ANDROID_WORK_MANAGER_ISSUE;
                }

                public static Internal.EnumLiteMap<ClientErrorTypes> internalGetValueMap() {
                    return f47602i;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47604a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    if (this != UNRECOGNIZED) {
                        return this.value;
                    }
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }

                @Deprecated
                public static ClientErrorTypes valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder implements b {
                public a clearClientFailureType() {
                    copyOnWrite();
                    ((ClientError) this.instance).e();
                    return this;
                }

                @Override // com.moloco.sdk.MetricsRequest.SDKInitFailureTrackingRequest.b
                public ClientErrorTypes getClientFailureType() {
                    return ((ClientError) this.instance).getClientFailureType();
                }

                @Override // com.moloco.sdk.MetricsRequest.SDKInitFailureTrackingRequest.b
                public int getClientFailureTypeValue() {
                    return ((ClientError) this.instance).getClientFailureTypeValue();
                }

                @Override // com.moloco.sdk.MetricsRequest.SDKInitFailureTrackingRequest.b
                public boolean hasClientFailureType() {
                    return ((ClientError) this.instance).hasClientFailureType();
                }

                public a setClientFailureType(ClientErrorTypes clientErrorTypes) {
                    copyOnWrite();
                    ((ClientError) this.instance).f(clientErrorTypes);
                    return this;
                }

                public a setClientFailureTypeValue(int i10) {
                    copyOnWrite();
                    ((ClientError) this.instance).g(i10);
                    return this;
                }

                private a() {
                    super(ClientError.DEFAULT_INSTANCE);
                }
            }

            static {
                ClientError clientError = new ClientError();
                DEFAULT_INSTANCE = clientError;
                GeneratedMessageLite.registerDefaultInstance(ClientError.class, clientError);
            }

            private ClientError() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e() {
                this.bitField0_ &= -2;
                this.clientFailureType_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void f(ClientErrorTypes clientErrorTypes) {
                this.clientFailureType_ = clientErrorTypes.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g(int i10) {
                this.bitField0_ |= 1;
                this.clientFailureType_ = i10;
            }

            public static ClientError getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static ClientError parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ClientError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ClientError parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (ClientError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ClientError> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47613a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ClientError();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"bitField0_", "clientFailureType_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ClientError> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (ClientError.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.MetricsRequest.SDKInitFailureTrackingRequest.b
            public ClientErrorTypes getClientFailureType() {
                ClientErrorTypes clientErrorTypesForNumber = ClientErrorTypes.forNumber(this.clientFailureType_);
                return clientErrorTypesForNumber == null ? ClientErrorTypes.UNRECOGNIZED : clientErrorTypesForNumber;
            }

            @Override // com.moloco.sdk.MetricsRequest.SDKInitFailureTrackingRequest.b
            public int getClientFailureTypeValue() {
                return this.clientFailureType_;
            }

            @Override // com.moloco.sdk.MetricsRequest.SDKInitFailureTrackingRequest.b
            public boolean hasClientFailureType() {
                return (this.bitField0_ & 1) != 0;
            }

            public static a newBuilder(ClientError clientError) {
                return DEFAULT_INSTANCE.createBuilder(clientError);
            }

            public static ClientError parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ClientError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ClientError parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ClientError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ClientError parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (ClientError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ClientError parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ClientError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ClientError parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (ClientError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ClientError parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ClientError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ClientError parseFrom(InputStream inputStream) throws IOException {
                return (ClientError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ClientError parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ClientError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ClientError parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (ClientError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ClientError parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ClientError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public enum ErrorTypeCase {
            SERVER_ERROR(1),
            CLIENT_ERROR(2),
            ERRORTYPE_NOT_SET(0);

            private final int value;

            ErrorTypeCase(int i10) {
                this.value = i10;
            }

            public static ErrorTypeCase forNumber(int i10) {
                if (i10 == 0) {
                    return ERRORTYPE_NOT_SET;
                }
                if (i10 == 1) {
                    return SERVER_ERROR;
                }
                if (i10 != 2) {
                    return null;
                }
                return CLIENT_ERROR;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static ErrorTypeCase valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public static final class ServerError extends GeneratedMessageLite<ServerError, a> implements c {
            private static final ServerError DEFAULT_INSTANCE;
            private static volatile Parser<ServerError> PARSER = null;
            public static final int SERVER_HTTP_STATUS_FIELD_NUMBER = 1;
            private int bitField0_;
            private int serverHttpStatus_;

            public static final class a extends GeneratedMessageLite.Builder implements c {
                public a clearServerHttpStatus() {
                    copyOnWrite();
                    ((ServerError) this.instance).d();
                    return this;
                }

                @Override // com.moloco.sdk.MetricsRequest.SDKInitFailureTrackingRequest.c
                public int getServerHttpStatus() {
                    return ((ServerError) this.instance).getServerHttpStatus();
                }

                @Override // com.moloco.sdk.MetricsRequest.SDKInitFailureTrackingRequest.c
                public boolean hasServerHttpStatus() {
                    return ((ServerError) this.instance).hasServerHttpStatus();
                }

                public a setServerHttpStatus(int i10) {
                    copyOnWrite();
                    ((ServerError) this.instance).e(i10);
                    return this;
                }

                private a() {
                    super(ServerError.DEFAULT_INSTANCE);
                }
            }

            static {
                ServerError serverError = new ServerError();
                DEFAULT_INSTANCE = serverError;
                GeneratedMessageLite.registerDefaultInstance(ServerError.class, serverError);
            }

            private ServerError() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d() {
                this.bitField0_ &= -2;
                this.serverHttpStatus_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e(int i10) {
                this.bitField0_ |= 1;
                this.serverHttpStatus_ = i10;
            }

            public static ServerError getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static ServerError parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ServerError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ServerError parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (ServerError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ServerError> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47613a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ServerError();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဋ\u0000", new Object[]{"bitField0_", "serverHttpStatus_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ServerError> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (ServerError.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.MetricsRequest.SDKInitFailureTrackingRequest.c
            public int getServerHttpStatus() {
                return this.serverHttpStatus_;
            }

            @Override // com.moloco.sdk.MetricsRequest.SDKInitFailureTrackingRequest.c
            public boolean hasServerHttpStatus() {
                return (this.bitField0_ & 1) != 0;
            }

            public static a newBuilder(ServerError serverError) {
                return DEFAULT_INSTANCE.createBuilder(serverError);
            }

            public static ServerError parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ServerError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ServerError parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ServerError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ServerError parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (ServerError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ServerError parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ServerError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ServerError parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (ServerError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ServerError parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ServerError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ServerError parseFrom(InputStream inputStream) throws IOException {
                return (ServerError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ServerError parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ServerError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ServerError parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (ServerError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ServerError parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ServerError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder implements c {
            public a clearClientError() {
                copyOnWrite();
                ((SDKInitFailureTrackingRequest) this.instance).i();
                return this;
            }

            public a clearErrorType() {
                copyOnWrite();
                ((SDKInitFailureTrackingRequest) this.instance).clearErrorType();
                return this;
            }

            public a clearServerError() {
                copyOnWrite();
                ((SDKInitFailureTrackingRequest) this.instance).j();
                return this;
            }

            @Override // com.moloco.sdk.MetricsRequest.c
            public ClientError getClientError() {
                return ((SDKInitFailureTrackingRequest) this.instance).getClientError();
            }

            @Override // com.moloco.sdk.MetricsRequest.c
            public ErrorTypeCase getErrorTypeCase() {
                return ((SDKInitFailureTrackingRequest) this.instance).getErrorTypeCase();
            }

            @Override // com.moloco.sdk.MetricsRequest.c
            public ServerError getServerError() {
                return ((SDKInitFailureTrackingRequest) this.instance).getServerError();
            }

            @Override // com.moloco.sdk.MetricsRequest.c
            public boolean hasClientError() {
                return ((SDKInitFailureTrackingRequest) this.instance).hasClientError();
            }

            @Override // com.moloco.sdk.MetricsRequest.c
            public boolean hasServerError() {
                return ((SDKInitFailureTrackingRequest) this.instance).hasServerError();
            }

            public a mergeClientError(ClientError clientError) {
                copyOnWrite();
                ((SDKInitFailureTrackingRequest) this.instance).k(clientError);
                return this;
            }

            public a mergeServerError(ServerError serverError) {
                copyOnWrite();
                ((SDKInitFailureTrackingRequest) this.instance).l(serverError);
                return this;
            }

            public a setClientError(ClientError clientError) {
                copyOnWrite();
                ((SDKInitFailureTrackingRequest) this.instance).m(clientError);
                return this;
            }

            public a setServerError(ServerError serverError) {
                copyOnWrite();
                ((SDKInitFailureTrackingRequest) this.instance).n(serverError);
                return this;
            }

            private a() {
                super(SDKInitFailureTrackingRequest.DEFAULT_INSTANCE);
            }

            public a setClientError(ClientError.a aVar) {
                copyOnWrite();
                ((SDKInitFailureTrackingRequest) this.instance).m((ClientError) aVar.build());
                return this;
            }

            public a setServerError(ServerError.a aVar) {
                copyOnWrite();
                ((SDKInitFailureTrackingRequest) this.instance).n((ServerError) aVar.build());
                return this;
            }
        }

        public interface b extends MessageLiteOrBuilder {
            ClientError.ClientErrorTypes getClientFailureType();

            int getClientFailureTypeValue();

            boolean hasClientFailureType();
        }

        public interface c extends MessageLiteOrBuilder {
            int getServerHttpStatus();

            boolean hasServerHttpStatus();
        }

        static {
            SDKInitFailureTrackingRequest sDKInitFailureTrackingRequest = new SDKInitFailureTrackingRequest();
            DEFAULT_INSTANCE = sDKInitFailureTrackingRequest;
            GeneratedMessageLite.registerDefaultInstance(SDKInitFailureTrackingRequest.class, sDKInitFailureTrackingRequest);
        }

        private SDKInitFailureTrackingRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearErrorType() {
            this.errorTypeCase_ = 0;
            this.errorType_ = null;
        }

        public static SDKInitFailureTrackingRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i() {
            if (this.errorTypeCase_ == 2) {
                this.errorTypeCase_ = 0;
                this.errorType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j() {
            if (this.errorTypeCase_ == 1) {
                this.errorTypeCase_ = 0;
                this.errorType_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(ClientError clientError) {
            clientError.getClass();
            if (this.errorTypeCase_ != 2 || this.errorType_ == ClientError.getDefaultInstance()) {
                this.errorType_ = clientError;
            } else {
                this.errorType_ = ((ClientError.a) ClientError.newBuilder((ClientError) this.errorType_).mergeFrom(clientError)).buildPartial();
            }
            this.errorTypeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(ServerError serverError) {
            serverError.getClass();
            if (this.errorTypeCase_ != 1 || this.errorType_ == ServerError.getDefaultInstance()) {
                this.errorType_ = serverError;
            } else {
                this.errorType_ = ((ServerError.a) ServerError.newBuilder((ServerError) this.errorType_).mergeFrom(serverError)).buildPartial();
            }
            this.errorTypeCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(ClientError clientError) {
            clientError.getClass();
            this.errorType_ = clientError;
            this.errorTypeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(ServerError serverError) {
            serverError.getClass();
            this.errorType_ = serverError;
            this.errorTypeCase_ = 1;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKInitFailureTrackingRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKInitFailureTrackingRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SDKInitFailureTrackingRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47613a[methodToInvoke.ordinal()]) {
                case 1:
                    return new SDKInitFailureTrackingRequest();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"errorType_", "errorTypeCase_", ServerError.class, ClientError.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SDKInitFailureTrackingRequest> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SDKInitFailureTrackingRequest.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.moloco.sdk.MetricsRequest.c
        public ClientError getClientError() {
            return this.errorTypeCase_ == 2 ? (ClientError) this.errorType_ : ClientError.getDefaultInstance();
        }

        @Override // com.moloco.sdk.MetricsRequest.c
        public ErrorTypeCase getErrorTypeCase() {
            return ErrorTypeCase.forNumber(this.errorTypeCase_);
        }

        @Override // com.moloco.sdk.MetricsRequest.c
        public ServerError getServerError() {
            return this.errorTypeCase_ == 1 ? (ServerError) this.errorType_ : ServerError.getDefaultInstance();
        }

        @Override // com.moloco.sdk.MetricsRequest.c
        public boolean hasClientError() {
            return this.errorTypeCase_ == 2;
        }

        @Override // com.moloco.sdk.MetricsRequest.c
        public boolean hasServerError() {
            return this.errorTypeCase_ == 1;
        }

        public static a newBuilder(SDKInitFailureTrackingRequest sDKInitFailureTrackingRequest) {
            return DEFAULT_INSTANCE.createBuilder(sDKInitFailureTrackingRequest);
        }

        public static SDKInitFailureTrackingRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKInitFailureTrackingRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SDKInitFailureTrackingRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SDKInitFailureTrackingRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SDKInitFailureTrackingRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKInitFailureTrackingRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SDKInitFailureTrackingRequest parseFrom(InputStream inputStream) throws IOException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKInitFailureTrackingRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKInitFailureTrackingRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SDKInitFailureTrackingRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitFailureTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class SDKInitSuccessTrackingRequest extends GeneratedMessageLite<SDKInitSuccessTrackingRequest, a> implements MessageLiteOrBuilder {
        private static final SDKInitSuccessTrackingRequest DEFAULT_INSTANCE;
        private static volatile Parser<SDKInitSuccessTrackingRequest> PARSER;

        public static final class a extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
            private a() {
                super(SDKInitSuccessTrackingRequest.DEFAULT_INSTANCE);
            }
        }

        static {
            SDKInitSuccessTrackingRequest sDKInitSuccessTrackingRequest = new SDKInitSuccessTrackingRequest();
            DEFAULT_INSTANCE = sDKInitSuccessTrackingRequest;
            GeneratedMessageLite.registerDefaultInstance(SDKInitSuccessTrackingRequest.class, sDKInitSuccessTrackingRequest);
        }

        private SDKInitSuccessTrackingRequest() {
        }

        public static SDKInitSuccessTrackingRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKInitSuccessTrackingRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKInitSuccessTrackingRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SDKInitSuccessTrackingRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47613a[methodToInvoke.ordinal()]) {
                case 1:
                    return new SDKInitSuccessTrackingRequest();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SDKInitSuccessTrackingRequest> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SDKInitSuccessTrackingRequest.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(SDKInitSuccessTrackingRequest sDKInitSuccessTrackingRequest) {
            return DEFAULT_INSTANCE.createBuilder(sDKInitSuccessTrackingRequest);
        }

        public static SDKInitSuccessTrackingRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKInitSuccessTrackingRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SDKInitSuccessTrackingRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SDKInitSuccessTrackingRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SDKInitSuccessTrackingRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKInitSuccessTrackingRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SDKInitSuccessTrackingRequest parseFrom(InputStream inputStream) throws IOException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKInitSuccessTrackingRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKInitSuccessTrackingRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SDKInitSuccessTrackingRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitSuccessTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class SDKInitTrackingRequest extends GeneratedMessageLite<SDKInitTrackingRequest, a> implements d {
        private static final SDKInitTrackingRequest DEFAULT_INSTANCE;
        public static final int FAILURE_FIELD_NUMBER = 2;
        public static final int LATENCY_MS_FIELD_NUMBER = 3;
        private static volatile Parser<SDKInitTrackingRequest> PARSER = null;
        public static final int SUCCESS_FIELD_NUMBER = 1;
        private int bitField0_;
        private int initStatusCase_ = 0;
        private Object initStatus_;
        private long latencyMs_;

        public enum InitStatusCase {
            SUCCESS(1),
            FAILURE(2),
            INITSTATUS_NOT_SET(0);

            private final int value;

            InitStatusCase(int i10) {
                this.value = i10;
            }

            public static InitStatusCase forNumber(int i10) {
                if (i10 == 0) {
                    return INITSTATUS_NOT_SET;
                }
                if (i10 == 1) {
                    return SUCCESS;
                }
                if (i10 != 2) {
                    return null;
                }
                return FAILURE;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static InitStatusCase valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder implements d {
            public a clearFailure() {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).k();
                return this;
            }

            public a clearInitStatus() {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).l();
                return this;
            }

            public a clearLatencyMs() {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).m();
                return this;
            }

            public a clearSuccess() {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).n();
                return this;
            }

            @Override // com.moloco.sdk.MetricsRequest.d
            public SDKInitFailureTrackingRequest getFailure() {
                return ((SDKInitTrackingRequest) this.instance).getFailure();
            }

            @Override // com.moloco.sdk.MetricsRequest.d
            public InitStatusCase getInitStatusCase() {
                return ((SDKInitTrackingRequest) this.instance).getInitStatusCase();
            }

            @Override // com.moloco.sdk.MetricsRequest.d
            public long getLatencyMs() {
                return ((SDKInitTrackingRequest) this.instance).getLatencyMs();
            }

            @Override // com.moloco.sdk.MetricsRequest.d
            public SDKInitSuccessTrackingRequest getSuccess() {
                return ((SDKInitTrackingRequest) this.instance).getSuccess();
            }

            @Override // com.moloco.sdk.MetricsRequest.d
            public boolean hasFailure() {
                return ((SDKInitTrackingRequest) this.instance).hasFailure();
            }

            @Override // com.moloco.sdk.MetricsRequest.d
            public boolean hasLatencyMs() {
                return ((SDKInitTrackingRequest) this.instance).hasLatencyMs();
            }

            @Override // com.moloco.sdk.MetricsRequest.d
            public boolean hasSuccess() {
                return ((SDKInitTrackingRequest) this.instance).hasSuccess();
            }

            public a mergeFailure(SDKInitFailureTrackingRequest sDKInitFailureTrackingRequest) {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).o(sDKInitFailureTrackingRequest);
                return this;
            }

            public a mergeSuccess(SDKInitSuccessTrackingRequest sDKInitSuccessTrackingRequest) {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).p(sDKInitSuccessTrackingRequest);
                return this;
            }

            public a setFailure(SDKInitFailureTrackingRequest sDKInitFailureTrackingRequest) {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).q(sDKInitFailureTrackingRequest);
                return this;
            }

            public a setLatencyMs(long j10) {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).r(j10);
                return this;
            }

            public a setSuccess(SDKInitSuccessTrackingRequest sDKInitSuccessTrackingRequest) {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).s(sDKInitSuccessTrackingRequest);
                return this;
            }

            private a() {
                super(SDKInitTrackingRequest.DEFAULT_INSTANCE);
            }

            public a setFailure(SDKInitFailureTrackingRequest.a aVar) {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).q((SDKInitFailureTrackingRequest) aVar.build());
                return this;
            }

            public a setSuccess(SDKInitSuccessTrackingRequest.a aVar) {
                copyOnWrite();
                ((SDKInitTrackingRequest) this.instance).s((SDKInitSuccessTrackingRequest) aVar.build());
                return this;
            }
        }

        static {
            SDKInitTrackingRequest sDKInitTrackingRequest = new SDKInitTrackingRequest();
            DEFAULT_INSTANCE = sDKInitTrackingRequest;
            GeneratedMessageLite.registerDefaultInstance(SDKInitTrackingRequest.class, sDKInitTrackingRequest);
        }

        private SDKInitTrackingRequest() {
        }

        public static SDKInitTrackingRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k() {
            if (this.initStatusCase_ == 2) {
                this.initStatusCase_ = 0;
                this.initStatus_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l() {
            this.initStatusCase_ = 0;
            this.initStatus_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m() {
            this.bitField0_ &= -2;
            this.latencyMs_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n() {
            if (this.initStatusCase_ == 1) {
                this.initStatusCase_ = 0;
                this.initStatus_ = null;
            }
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(SDKInitFailureTrackingRequest sDKInitFailureTrackingRequest) {
            sDKInitFailureTrackingRequest.getClass();
            if (this.initStatusCase_ != 2 || this.initStatus_ == SDKInitFailureTrackingRequest.getDefaultInstance()) {
                this.initStatus_ = sDKInitFailureTrackingRequest;
            } else {
                this.initStatus_ = ((SDKInitFailureTrackingRequest.a) SDKInitFailureTrackingRequest.newBuilder((SDKInitFailureTrackingRequest) this.initStatus_).mergeFrom(sDKInitFailureTrackingRequest)).buildPartial();
            }
            this.initStatusCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(SDKInitSuccessTrackingRequest sDKInitSuccessTrackingRequest) {
            sDKInitSuccessTrackingRequest.getClass();
            if (this.initStatusCase_ != 1 || this.initStatus_ == SDKInitSuccessTrackingRequest.getDefaultInstance()) {
                this.initStatus_ = sDKInitSuccessTrackingRequest;
            } else {
                this.initStatus_ = ((SDKInitSuccessTrackingRequest.a) SDKInitSuccessTrackingRequest.newBuilder((SDKInitSuccessTrackingRequest) this.initStatus_).mergeFrom(sDKInitSuccessTrackingRequest)).buildPartial();
            }
            this.initStatusCase_ = 1;
        }

        public static SDKInitTrackingRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKInitTrackingRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SDKInitTrackingRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(SDKInitFailureTrackingRequest sDKInitFailureTrackingRequest) {
            sDKInitFailureTrackingRequest.getClass();
            this.initStatus_ = sDKInitFailureTrackingRequest;
            this.initStatusCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r(long j10) {
            this.bitField0_ |= 1;
            this.latencyMs_ = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(SDKInitSuccessTrackingRequest sDKInitSuccessTrackingRequest) {
            sDKInitSuccessTrackingRequest.getClass();
            this.initStatus_ = sDKInitSuccessTrackingRequest;
            this.initStatusCase_ = 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47613a[methodToInvoke.ordinal()]) {
                case 1:
                    return new SDKInitTrackingRequest();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003ဃ\u0000", new Object[]{"initStatus_", "initStatusCase_", "bitField0_", SDKInitSuccessTrackingRequest.class, SDKInitFailureTrackingRequest.class, "latencyMs_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SDKInitTrackingRequest> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SDKInitTrackingRequest.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.moloco.sdk.MetricsRequest.d
        public SDKInitFailureTrackingRequest getFailure() {
            return this.initStatusCase_ == 2 ? (SDKInitFailureTrackingRequest) this.initStatus_ : SDKInitFailureTrackingRequest.getDefaultInstance();
        }

        @Override // com.moloco.sdk.MetricsRequest.d
        public InitStatusCase getInitStatusCase() {
            return InitStatusCase.forNumber(this.initStatusCase_);
        }

        @Override // com.moloco.sdk.MetricsRequest.d
        public long getLatencyMs() {
            return this.latencyMs_;
        }

        @Override // com.moloco.sdk.MetricsRequest.d
        public SDKInitSuccessTrackingRequest getSuccess() {
            return this.initStatusCase_ == 1 ? (SDKInitSuccessTrackingRequest) this.initStatus_ : SDKInitSuccessTrackingRequest.getDefaultInstance();
        }

        @Override // com.moloco.sdk.MetricsRequest.d
        public boolean hasFailure() {
            return this.initStatusCase_ == 2;
        }

        @Override // com.moloco.sdk.MetricsRequest.d
        public boolean hasLatencyMs() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.moloco.sdk.MetricsRequest.d
        public boolean hasSuccess() {
            return this.initStatusCase_ == 1;
        }

        public static a newBuilder(SDKInitTrackingRequest sDKInitTrackingRequest) {
            return DEFAULT_INSTANCE.createBuilder(sDKInitTrackingRequest);
        }

        public static SDKInitTrackingRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKInitTrackingRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SDKInitTrackingRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SDKInitTrackingRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SDKInitTrackingRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKInitTrackingRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SDKInitTrackingRequest parseFrom(InputStream inputStream) throws IOException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKInitTrackingRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKInitTrackingRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SDKInitTrackingRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitTrackingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class SDKInitTrackingResponse extends GeneratedMessageLite<SDKInitTrackingResponse, a> implements MessageLiteOrBuilder {
        private static final SDKInitTrackingResponse DEFAULT_INSTANCE;
        private static volatile Parser<SDKInitTrackingResponse> PARSER;

        public static final class a extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
            private a() {
                super(SDKInitTrackingResponse.DEFAULT_INSTANCE);
            }
        }

        static {
            SDKInitTrackingResponse sDKInitTrackingResponse = new SDKInitTrackingResponse();
            DEFAULT_INSTANCE = sDKInitTrackingResponse;
            GeneratedMessageLite.registerDefaultInstance(SDKInitTrackingResponse.class, sDKInitTrackingResponse);
        }

        private SDKInitTrackingResponse() {
        }

        public static SDKInitTrackingResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKInitTrackingResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKInitTrackingResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SDKInitTrackingResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47613a[methodToInvoke.ordinal()]) {
                case 1:
                    return new SDKInitTrackingResponse();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SDKInitTrackingResponse> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SDKInitTrackingResponse.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(SDKInitTrackingResponse sDKInitTrackingResponse) {
            return DEFAULT_INSTANCE.createBuilder(sDKInitTrackingResponse);
        }

        public static SDKInitTrackingResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKInitTrackingResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SDKInitTrackingResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SDKInitTrackingResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SDKInitTrackingResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKInitTrackingResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SDKInitTrackingResponse parseFrom(InputStream inputStream) throws IOException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKInitTrackingResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKInitTrackingResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SDKInitTrackingResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitTrackingResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f47613a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f47613a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47613a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47613a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f47613a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f47613a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f47613a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f47613a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface b extends MessageLiteOrBuilder {
        PostMetricsRequest.CountEvent getCounts(int i10);

        int getCountsCount();

        List<PostMetricsRequest.CountEvent> getCountsList();

        PostMetricsRequest.TimerEvent getDurations(int i10);

        int getDurationsCount();

        List<PostMetricsRequest.TimerEvent> getDurationsList();
    }

    public interface c extends MessageLiteOrBuilder {
        SDKInitFailureTrackingRequest.ClientError getClientError();

        SDKInitFailureTrackingRequest.ErrorTypeCase getErrorTypeCase();

        SDKInitFailureTrackingRequest.ServerError getServerError();

        boolean hasClientError();

        boolean hasServerError();
    }

    public interface d extends MessageLiteOrBuilder {
        SDKInitFailureTrackingRequest getFailure();

        SDKInitTrackingRequest.InitStatusCase getInitStatusCase();

        long getLatencyMs();

        SDKInitSuccessTrackingRequest getSuccess();

        boolean hasFailure();

        boolean hasLatencyMs();

        boolean hasSuccess();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
