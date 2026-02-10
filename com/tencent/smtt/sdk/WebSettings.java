package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import android.webkit.WebSettings;
import com.tencent.smtt.export.external.interfaces.IX5WebSettings;

public class WebSettings {
    public static final int LOAD_CACHE_ELSE_NETWORK = 1;
    public static final int LOAD_CACHE_ONLY = 3;
    public static final int LOAD_DEFAULT = -1;
    public static final int LOAD_NORMAL = 0;
    public static final int LOAD_NO_CACHE = 2;
    private IX5WebSettings a;
    private android.webkit.WebSettings b;
    private boolean c;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum LayoutAlgorithm {
        NORMAL,
        SINGLE_COLUMN,
        NARROW_COLUMNS
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum PluginState {
        ON,
        ON_DEMAND,
        OFF
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum RenderPriority {
        NORMAL,
        HIGH,
        LOW
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum TextSize {
        SMALLEST(50),
        SMALLER(75),
        NORMAL(100),
        LARGER(125),
        LARGEST(150);
        
        int value;

        TextSize(int i) {
            this.value = i;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum ZoomDensity {
        FAR(150),
        MEDIUM(100),
        CLOSE(75);
        
        int value;

        ZoomDensity(int i) {
            this.value = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebSettings(android.webkit.WebSettings webSettings) {
        this.a = null;
        this.b = webSettings;
        this.c = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebSettings(IX5WebSettings iX5WebSettings) {
        this.a = iX5WebSettings;
        this.b = null;
        this.c = true;
    }

    public static String getDefaultUserAgent(Context context) {
        Object a;
        if (w.a().b()) {
            return w.a().c().i(context);
        }
        if (Build.VERSION.SDK_INT >= 17 && (a = com.tencent.smtt.utils.j.a((Class<?>) android.webkit.WebSettings.class, "getDefaultUserAgent", (Class<?>[]) new Class[]{Context.class}, context)) != null) {
            return (String) a;
        }
        return null;
    }

    @Deprecated
    public boolean enableSmoothTransition() {
        Object a;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || this.b == null || Build.VERSION.SDK_INT < 11 || (a = com.tencent.smtt.utils.j.a(this.b, "enableSmoothTransition")) == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        }
        return iX5WebSettings.enableSmoothTransition();
    }

    public boolean getAllowContentAccess() {
        Object a;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || this.b == null || Build.VERSION.SDK_INT < 11 || (a = com.tencent.smtt.utils.j.a(this.b, "getAllowContentAccess")) == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        }
        return iX5WebSettings.getAllowContentAccess();
    }

    public boolean getAllowFileAccess() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getAllowFileAccess();
        }
        return iX5WebSettings.getAllowFileAccess();
    }

    public synchronized boolean getBlockNetworkImage() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getBlockNetworkImage();
        }
        return iX5WebSettings.getBlockNetworkImage();
    }

    public synchronized boolean getBlockNetworkLoads() {
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || this.b == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 8) {
                return this.b.getBlockNetworkLoads();
            }
            return false;
        }
        return iX5WebSettings.getBlockNetworkLoads();
    }

    public boolean getBuiltInZoomControls() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getBuiltInZoomControls();
        }
        return iX5WebSettings.getBuiltInZoomControls();
    }

    public int getCacheMode() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return 0;
            }
            return webSettings.getCacheMode();
        }
        return iX5WebSettings.getCacheMode();
    }

    public synchronized String getCursiveFontFamily() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        return (!z || (iX5WebSettings = this.a) == null) ? (z || (webSettings = this.b) == null) ? "" : webSettings.getCursiveFontFamily() : iX5WebSettings.getCursiveFontFamily();
    }

    public synchronized boolean getDatabaseEnabled() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getDatabaseEnabled();
        }
        return iX5WebSettings.getDatabaseEnabled();
    }

    @Deprecated
    public synchronized String getDatabasePath() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        return (!z || (iX5WebSettings = this.a) == null) ? (z || (webSettings = this.b) == null) ? "" : webSettings.getDatabasePath() : iX5WebSettings.getDatabasePath();
    }

    public synchronized int getDefaultFixedFontSize() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return 0;
            }
            return webSettings.getDefaultFixedFontSize();
        }
        return iX5WebSettings.getDefaultFixedFontSize();
    }

    public synchronized int getDefaultFontSize() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return 0;
            }
            return webSettings.getDefaultFontSize();
        }
        return iX5WebSettings.getDefaultFontSize();
    }

    public synchronized String getDefaultTextEncodingName() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        return (!z || (iX5WebSettings = this.a) == null) ? (z || (webSettings = this.b) == null) ? "" : webSettings.getDefaultTextEncodingName() : iX5WebSettings.getDefaultTextEncodingName();
    }

    @Deprecated
    public ZoomDensity getDefaultZoom() {
        android.webkit.WebSettings webSettings;
        String name;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            name = iX5WebSettings.getDefaultZoom().name();
        } else if (z || (webSettings = this.b) == null) {
            return null;
        } else {
            name = webSettings.getDefaultZoom().name();
        }
        return ZoomDensity.valueOf(name);
    }

    public boolean getDisplayZoomControls() {
        Object a;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || this.b == null || Build.VERSION.SDK_INT < 11 || (a = com.tencent.smtt.utils.j.a(this.b, "getDisplayZoomControls")) == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        }
        return iX5WebSettings.getDisplayZoomControls();
    }

    public synchronized boolean getDomStorageEnabled() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getDomStorageEnabled();
        }
        return iX5WebSettings.getDomStorageEnabled();
    }

    public synchronized String getFantasyFontFamily() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        return (!z || (iX5WebSettings = this.a) == null) ? (z || (webSettings = this.b) == null) ? "" : webSettings.getFantasyFontFamily() : iX5WebSettings.getFantasyFontFamily();
    }

    public synchronized String getFixedFontFamily() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        return (!z || (iX5WebSettings = this.a) == null) ? (z || (webSettings = this.b) == null) ? "" : webSettings.getFixedFontFamily() : iX5WebSettings.getFixedFontFamily();
    }

    public synchronized boolean getJavaScriptCanOpenWindowsAutomatically() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getJavaScriptCanOpenWindowsAutomatically();
        }
        return iX5WebSettings.getJavaScriptCanOpenWindowsAutomatically();
    }

    public synchronized boolean getJavaScriptEnabled() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getJavaScriptEnabled();
        }
        return iX5WebSettings.getJavaScriptEnabled();
    }

    public synchronized LayoutAlgorithm getLayoutAlgorithm() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return null;
            }
            return LayoutAlgorithm.valueOf(webSettings.getLayoutAlgorithm().name());
        }
        return LayoutAlgorithm.valueOf(iX5WebSettings.getLayoutAlgorithm().name());
    }

    @Deprecated
    public boolean getLightTouchEnabled() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getLightTouchEnabled();
        }
        return iX5WebSettings.getLightTouchEnabled();
    }

    public boolean getLoadWithOverviewMode() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getLoadWithOverviewMode();
        }
        return iX5WebSettings.getLoadWithOverviewMode();
    }

    public synchronized boolean getLoadsImagesAutomatically() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getLoadsImagesAutomatically();
        }
        return iX5WebSettings.getLoadsImagesAutomatically();
    }

    public boolean getMediaPlaybackRequiresUserGesture() {
        Object a;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || this.b == null || Build.VERSION.SDK_INT < 17 || (a = com.tencent.smtt.utils.j.a(this.b, "getMediaPlaybackRequiresUserGesture")) == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        }
        return iX5WebSettings.getMediaPlaybackRequiresUserGesture();
    }

    public synchronized int getMinimumFontSize() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return 0;
            }
            return webSettings.getMinimumFontSize();
        }
        return iX5WebSettings.getMinimumFontSize();
    }

    public synchronized int getMinimumLogicalFontSize() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return 0;
            }
            return webSettings.getMinimumLogicalFontSize();
        }
        return iX5WebSettings.getMinimumLogicalFontSize();
    }

    public synchronized int getMixedContentMode() {
        IX5WebSettings iX5WebSettings;
        int i = -1;
        if (!this.c || (iX5WebSettings = this.a) == null) {
            if (Build.VERSION.SDK_INT < 21) {
                return -1;
            }
            Object a = com.tencent.smtt.utils.j.a(this.b, "getMixedContentMode", new Class[0], new Object[0]);
            if (a != null) {
                i = ((Integer) a).intValue();
            }
            return i;
        }
        return iX5WebSettings.getMixedContentMode();
    }

    @Deprecated
    public boolean getNavDump() {
        android.webkit.WebSettings webSettings;
        Object a;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null || (a = com.tencent.smtt.utils.j.a(webSettings, "getNavDump")) == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        }
        return iX5WebSettings.getNavDump();
    }

    @Deprecated
    public synchronized PluginState getPluginState() {
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || this.b == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 8) {
                Object a = com.tencent.smtt.utils.j.a(this.b, "getPluginState");
                if (a == null) {
                    return null;
                }
                return PluginState.valueOf(((WebSettings.PluginState) a).name());
            }
            return null;
        }
        return PluginState.valueOf(iX5WebSettings.getPluginState().name());
    }

    @Deprecated
    public synchronized boolean getPluginsEnabled() {
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || this.b == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT > 17) {
                if (Build.VERSION.SDK_INT == 18) {
                    return WebSettings.PluginState.ON == this.b.getPluginState();
                }
                return false;
            }
            Object a = com.tencent.smtt.utils.j.a(this.b, "getPluginsEnabled");
            if (a != null) {
                r1 = ((Boolean) a).booleanValue();
            }
            return r1;
        }
        return iX5WebSettings.getPluginsEnabled();
    }

    @Deprecated
    public synchronized String getPluginsPath() {
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || this.b == null) {
                return "";
            }
            if (Build.VERSION.SDK_INT <= 17) {
                Object a = com.tencent.smtt.utils.j.a(this.b, "getPluginsPath");
                return a == null ? null : (String) a;
            }
            return "";
        }
        return iX5WebSettings.getPluginsPath();
    }

    public boolean getSafeBrowsingEnabled() {
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z && this.b != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                return this.b.getSafeBrowsingEnabled();
            }
            return false;
        } else if (!z || (iX5WebSettings = this.a) == null) {
            return false;
        } else {
            try {
                return iX5WebSettings.getSafeBrowsingEnabled();
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        }
    }

    public synchronized String getSansSerifFontFamily() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        return (!z || (iX5WebSettings = this.a) == null) ? (z || (webSettings = this.b) == null) ? "" : webSettings.getSansSerifFontFamily() : iX5WebSettings.getSansSerifFontFamily();
    }

    @Deprecated
    public boolean getSaveFormData() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getSaveFormData();
        }
        return iX5WebSettings.getSaveFormData();
    }

    @Deprecated
    public boolean getSavePassword() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getSavePassword();
        }
        return iX5WebSettings.getSavePassword();
    }

    public synchronized String getSerifFontFamily() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        return (!z || (iX5WebSettings = this.a) == null) ? (z || (webSettings = this.b) == null) ? "" : webSettings.getSerifFontFamily() : iX5WebSettings.getSerifFontFamily();
    }

    public synchronized String getStandardFontFamily() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        return (!z || (iX5WebSettings = this.a) == null) ? (z || (webSettings = this.b) == null) ? "" : webSettings.getStandardFontFamily() : iX5WebSettings.getStandardFontFamily();
    }

    @Deprecated
    public TextSize getTextSize() {
        android.webkit.WebSettings webSettings;
        String name;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            name = iX5WebSettings.getTextSize().name();
        } else if (z || (webSettings = this.b) == null) {
            return null;
        } else {
            name = webSettings.getTextSize().name();
        }
        return TextSize.valueOf(name);
    }

    public synchronized int getTextZoom() {
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || this.b == null) {
                return 0;
            }
            if (Build.VERSION.SDK_INT < 14) {
                return 0;
            }
            try {
                return this.b.getTextZoom();
            } catch (Exception unused) {
                Object a = com.tencent.smtt.utils.j.a(this.b, "getTextZoom");
                if (a == null) {
                    return 0;
                }
                return ((Integer) a).intValue();
            }
        }
        return iX5WebSettings.getTextZoom();
    }

    @Deprecated
    public boolean getUseWebViewBackgroundForOverscrollBackground() {
        android.webkit.WebSettings webSettings;
        Object a;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null || (a = com.tencent.smtt.utils.j.a(webSettings, "getUseWebViewBackgroundForOverscrollBackground")) == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        }
        return iX5WebSettings.getUseWebViewBackgroundForOverscrollBackground();
    }

    public synchronized boolean getUseWideViewPort() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.getUseWideViewPort();
        }
        return iX5WebSettings.getUseWideViewPort();
    }

    public String getUserAgentString() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        return (!z || (iX5WebSettings = this.a) == null) ? (z || (webSettings = this.b) == null) ? "" : webSettings.getUserAgentString() : iX5WebSettings.getUserAgentString();
    }

    public void setAllowContentAccess(boolean z) {
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setAllowContentAccess(z);
        } else if (z2 || this.b == null || Build.VERSION.SDK_INT < 11) {
        } else {
            com.tencent.smtt.utils.j.a(this.b, "setAllowContentAccess", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void setAllowFileAccess(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setAllowFileAccess(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setAllowFileAccess(z);
        }
    }

    public void setAllowFileAccessFromFileURLs(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setAllowFileAccessFromFileURLs(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            com.tencent.smtt.utils.j.a(webSettings, "setAllowFileAccessFromFileURLs", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void setAllowUniversalAccessFromFileURLs(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setAllowUniversalAccessFromFileURLs(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            com.tencent.smtt.utils.j.a(webSettings, "setAllowUniversalAccessFromFileURLs", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void setAppCacheEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setAppCacheEnabled(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setAppCacheEnabled(z);
        }
    }

    @Deprecated
    public void setAppCacheMaxSize(long j) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setAppCacheMaxSize(j);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setAppCacheMaxSize(j);
        }
    }

    public void setAppCachePath(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setAppCachePath(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setAppCachePath(str);
        }
    }

    public void setBlockNetworkImage(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setBlockNetworkImage(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setBlockNetworkImage(z);
        }
    }

    public synchronized void setBlockNetworkLoads(boolean z) {
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setBlockNetworkLoads(z);
        } else if (z2 || this.b == null) {
        } else {
            if (Build.VERSION.SDK_INT >= 8) {
                this.b.setBlockNetworkLoads(z);
            }
        }
    }

    public void setBuiltInZoomControls(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setBuiltInZoomControls(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setBuiltInZoomControls(z);
        }
    }

    public void setCacheMode(int i) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setCacheMode(i);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setCacheMode(i);
        }
    }

    public synchronized void setCursiveFontFamily(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setCursiveFontFamily(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setCursiveFontFamily(str);
        }
    }

    public void setDatabaseEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setDatabaseEnabled(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setDatabaseEnabled(z);
        }
    }

    @Deprecated
    public void setDatabasePath(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setDatabasePath(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            com.tencent.smtt.utils.j.a(webSettings, "setDatabasePath", new Class[]{String.class}, str);
        }
    }

    public synchronized void setDefaultFixedFontSize(int i) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setDefaultFixedFontSize(i);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setDefaultFixedFontSize(i);
        }
    }

    public synchronized void setDefaultFontSize(int i) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setDefaultFontSize(i);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setDefaultFontSize(i);
        }
    }

    public synchronized void setDefaultTextEncodingName(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setDefaultTextEncodingName(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setDefaultTextEncodingName(str);
        }
    }

    @Deprecated
    public void setDefaultZoom(ZoomDensity zoomDensity) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setDefaultZoom(IX5WebSettings.ZoomDensity.valueOf(zoomDensity.name()));
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setDefaultZoom(WebSettings.ZoomDensity.valueOf(zoomDensity.name()));
        }
    }

    public void setDisplayZoomControls(boolean z) {
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setDisplayZoomControls(z);
        } else if (z2 || this.b == null || Build.VERSION.SDK_INT < 11) {
        } else {
            com.tencent.smtt.utils.j.a(this.b, "setDisplayZoomControls", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void setDomStorageEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setDomStorageEnabled(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setDomStorageEnabled(z);
        }
    }

    @Deprecated
    public void setEnableSmoothTransition(boolean z) {
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setEnableSmoothTransition(z);
        } else if (z2 || this.b == null || Build.VERSION.SDK_INT < 11) {
        } else {
            com.tencent.smtt.utils.j.a(this.b, "setEnableSmoothTransition", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setFantasyFontFamily(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setFantasyFontFamily(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setFantasyFontFamily(str);
        }
    }

    public synchronized void setFixedFontFamily(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setFixedFontFamily(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setFixedFontFamily(str);
        }
    }

    @Deprecated
    public void setGeolocationDatabasePath(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setGeolocationDatabasePath(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setGeolocationDatabasePath(str);
        }
    }

    public void setGeolocationEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setGeolocationEnabled(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setGeolocationEnabled(z);
        }
    }

    public synchronized void setJavaScriptCanOpenWindowsAutomatically(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setJavaScriptCanOpenWindowsAutomatically(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setJavaScriptCanOpenWindowsAutomatically(z);
        }
    }

    @Deprecated
    public void setJavaScriptEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        try {
            boolean z2 = this.c;
            if (z2 && (iX5WebSettings = this.a) != null) {
                iX5WebSettings.setJavaScriptEnabled(z);
            } else if (z2 || (webSettings = this.b) == null) {
            } else {
                webSettings.setJavaScriptEnabled(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setLayoutAlgorithm(LayoutAlgorithm layoutAlgorithm) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setLayoutAlgorithm(IX5WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
        }
    }

    @Deprecated
    public void setLightTouchEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setLightTouchEnabled(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setLightTouchEnabled(z);
        }
    }

    public void setLoadWithOverviewMode(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setLoadWithOverviewMode(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setLoadWithOverviewMode(z);
        }
    }

    public void setLoadsImagesAutomatically(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setLoadsImagesAutomatically(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setLoadsImagesAutomatically(z);
        }
    }

    public void setMediaPlaybackRequiresUserGesture(boolean z) {
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setMediaPlaybackRequiresUserGesture(z);
        } else if (z2 || this.b == null || Build.VERSION.SDK_INT < 17) {
        } else {
            com.tencent.smtt.utils.j.a(this.b, "setMediaPlaybackRequiresUserGesture", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setMinimumFontSize(int i) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setMinimumFontSize(i);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setMinimumFontSize(i);
        }
    }

    public synchronized void setMinimumLogicalFontSize(int i) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setMinimumLogicalFontSize(i);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setMinimumLogicalFontSize(i);
        }
    }

    public void setMixedContentMode(int i) {
        boolean z = this.c;
        if ((!z || this.a == null) && !z && this.b != null && Build.VERSION.SDK_INT >= 21) {
            com.tencent.smtt.utils.j.a(this.b, "setMixedContentMode", new Class[]{Integer.TYPE}, Integer.valueOf(i));
        }
    }

    @Deprecated
    public void setNavDump(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setNavDump(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            com.tencent.smtt.utils.j.a(webSettings, "setNavDump", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void setNeedInitialFocus(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setNeedInitialFocus(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setNeedInitialFocus(z);
        }
    }

    @Deprecated
    public synchronized void setPluginState(PluginState pluginState) {
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setPluginState(IX5WebSettings.PluginState.valueOf(pluginState.name()));
        } else if (z || this.b == null) {
        } else {
            if (Build.VERSION.SDK_INT >= 8) {
                com.tencent.smtt.utils.j.a(this.b, "setPluginState", new Class[]{WebSettings.PluginState.class}, WebSettings.PluginState.valueOf(pluginState.name()));
            }
        }
    }

    @Deprecated
    public void setPluginsEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setPluginsEnabled(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            com.tencent.smtt.utils.j.a(webSettings, "setPluginsEnabled", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @Deprecated
    public synchronized void setPluginsPath(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setPluginsPath(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            com.tencent.smtt.utils.j.a(webSettings, "setPluginsPath", new Class[]{String.class}, str);
        }
    }

    @Deprecated
    public void setRenderPriority(RenderPriority renderPriority) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setRenderPriority(IX5WebSettings.RenderPriority.valueOf(renderPriority.name()));
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setRenderPriority(WebSettings.RenderPriority.valueOf(renderPriority.name()));
        }
    }

    public void setSafeBrowsingEnabled(boolean z) {
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (!z2 && this.b != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.b.setSafeBrowsingEnabled(z);
            }
        } else if (!z2 || (iX5WebSettings = this.a) == null) {
        } else {
            try {
                iX5WebSettings.setSafeBrowsingEnabled(z);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public synchronized void setSansSerifFontFamily(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setSansSerifFontFamily(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setSansSerifFontFamily(str);
        }
    }

    @Deprecated
    public void setSaveFormData(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setSaveFormData(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setSaveFormData(z);
        }
    }

    @Deprecated
    public void setSavePassword(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setSavePassword(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setSavePassword(z);
        }
    }

    public synchronized void setSerifFontFamily(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setSerifFontFamily(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setSerifFontFamily(str);
        }
    }

    public synchronized void setStandardFontFamily(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setStandardFontFamily(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setStandardFontFamily(str);
        }
    }

    public void setSupportMultipleWindows(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setSupportMultipleWindows(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setSupportMultipleWindows(z);
        }
    }

    public void setSupportZoom(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setSupportZoom(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setSupportZoom(z);
        }
    }

    @Deprecated
    public void setTextSize(TextSize textSize) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setTextSize(IX5WebSettings.TextSize.valueOf(textSize.name()));
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setTextSize(WebSettings.TextSize.valueOf(textSize.name()));
        }
    }

    public synchronized void setTextZoom(int i) {
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setTextZoom(i);
        } else if (!z && this.b != null) {
            if (Build.VERSION.SDK_INT < 14) {
                return;
            }
            try {
                this.b.setTextZoom(i);
            } catch (Exception unused) {
                com.tencent.smtt.utils.j.a(this.b, "setTextZoom", new Class[]{Integer.TYPE}, Integer.valueOf(i));
            }
        }
    }

    @Deprecated
    public void setUseWebViewBackgroundForOverscrollBackground(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setUseWebViewBackgroundForOverscrollBackground(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            com.tencent.smtt.utils.j.a(webSettings, "setUseWebViewBackgroundForOverscrollBackground", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void setUseWideViewPort(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z2 = this.c;
        if (z2 && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setUseWideViewPort(z);
        } else if (z2 || (webSettings = this.b) == null) {
        } else {
            webSettings.setUseWideViewPort(z);
        }
    }

    public void setUserAgent(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setUserAgent(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setUserAgentString(str);
        }
    }

    public void setUserAgentString(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (z && (iX5WebSettings = this.a) != null) {
            iX5WebSettings.setUserAgentString(str);
        } else if (z || (webSettings = this.b) == null) {
        } else {
            webSettings.setUserAgentString(str);
        }
    }

    public synchronized boolean supportMultipleWindows() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.supportMultipleWindows();
        }
        return iX5WebSettings.supportMultipleWindows();
    }

    public boolean supportZoom() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        boolean z = this.c;
        if (!z || (iX5WebSettings = this.a) == null) {
            if (z || (webSettings = this.b) == null) {
                return false;
            }
            return webSettings.supportZoom();
        }
        return iX5WebSettings.supportZoom();
    }
}