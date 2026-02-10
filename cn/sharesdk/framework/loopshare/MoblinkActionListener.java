package cn.sharesdk.framework.loopshare;

@Deprecated
public interface MoblinkActionListener<T> {
    void onError(Throwable th);

    void onResult(T t);
}