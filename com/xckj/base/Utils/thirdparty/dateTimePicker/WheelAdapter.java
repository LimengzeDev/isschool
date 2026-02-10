package com.xckj.base.Utils.thirdparty.dateTimePicker;

public interface WheelAdapter<T> {
    T getItem(int i);

    int getItemsCount();

    int indexOf(T t);
}