package com.ironsource.mediationsdk.metadata;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MetaData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f38136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<MetaDataValueTypes> f38137c;

    public enum MetaDataValueTypes {
        META_DATA_VALUE_STRING,
        META_DATA_VALUE_BOOLEAN,
        META_DATA_VALUE_INT,
        META_DATA_VALUE_LONG,
        META_DATA_VALUE_DOUBLE,
        META_DATA_VALUE_FLOAT
    }

    public MetaData(String str, List<String> list, List<MetaDataValueTypes> list2) {
        this.f38135a = str;
        this.f38136b = list;
        this.f38137c = list2;
    }

    public String getMetaDataKey() {
        return this.f38135a;
    }

    public List<String> getMetaDataValue() {
        return this.f38136b;
    }

    public List<MetaDataValueTypes> getMetaDataValueType() {
        return this.f38137c;
    }

    public MetaData(String str, List<String> list) {
        this.f38135a = str;
        this.f38136b = list;
        this.f38137c = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f38137c.add(MetaDataValueTypes.META_DATA_VALUE_STRING);
        }
    }
}
