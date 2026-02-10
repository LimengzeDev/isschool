package cn.sharesdk.framework.loopshare;

@Deprecated
public interface LoopSharePasswordListener<T> {
    void onError(Throwable th);

    void onResult(T t);
}