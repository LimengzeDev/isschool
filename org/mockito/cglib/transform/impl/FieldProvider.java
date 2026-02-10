package org.mockito.cglib.transform.impl;

public interface FieldProvider {
    Object getField(int i);

    Object getField(String str);

    String[] getFieldNames();

    Class[] getFieldTypes();

    void setField(int i, Object obj);

    void setField(String str, Object obj);
}