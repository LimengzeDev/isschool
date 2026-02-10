package cn.sharesdk.framework.loopshare;

@Deprecated
public interface LoopShareResultListener<T> {
    void onError(Throwable th);

    void onResult(T t);
}