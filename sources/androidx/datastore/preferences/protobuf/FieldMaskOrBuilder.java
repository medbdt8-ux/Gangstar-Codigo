package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface FieldMaskOrBuilder extends MessageLiteOrBuilder {
    String getPaths(int i10);

    ByteString getPathsBytes(int i10);

    int getPathsCount();

    List<String> getPathsList();
}
