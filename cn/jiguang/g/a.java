package cn.jiguang.g;

import cn.jiguang.f.g;
import cn.jiguang.internal.JConstants;

public class a<T> {
    public static String a = "cn.jiguang.sdk.share.profile";
    public static String b = "cn.jpush.preferences.v2";
    String c;
    String d;
    T e;
    boolean f;
    boolean g;

    public a(String str, String str2, T t) {
        this.c = str;
        this.d = str2;
        if (t == null) {
            throw new IllegalArgumentException("default value can not be null");
        }
        this.e = t;
    }

    public a(String str, String str2, T t, boolean z, boolean z2) {
        this.c = str;
        this.d = str2;
        if (t == null) {
            throw new IllegalArgumentException("default value can not be null");
        }
        this.e = t;
        this.f = z;
        this.g = z2;
    }

    public static a<Long> A() {
        return new a<>("Push_Page_Config", "cse", 0L);
    }

    public static a<Long> B() {
        return new a<>("Push_Page_Config", "last_pause", -1L);
    }

    public static a<String> C() {
        return new a<>("Push_Page_Config", "session_id", "");
    }

    public static a<String> D() {
        return new a("cn.jiguang.sdk.report", "report_urls", "").ao();
    }

    public static a<String> E() {
        return new a("cn.jiguang.sdk.report", "report_sis_urls", "").ao();
    }

    public static a<Long> F() {
        return new a<>("cn.jiguang.sdk.report", "last_update_report_urls", 0L);
    }

    public static a<Long> G() {
        return new a<>("cn.jiguang.sdk.report", "report_urls_ttl_millis", Long.valueOf((long) JConstants.HOUR));
    }

    public static a<String> H() {
        return new a(b, "sdk_version", "").an();
    }

    public static a<Long> I() {
        return new a<>(b, "first_init", 0L);
    }

    public static a<Long> J() {
        return new a<>(b, "exception_report_mill", 0L);
    }

    public static a<Long> K() {
        return new a<>(b, "lbs_delay", 0L);
    }

    public static a<Boolean> L() {
        return new a<>(b, "jcore_lbs_enable", true);
    }

    public static a<Boolean> M() {
        return new a<>("cn.jpush.android.user.profile", "is_tcp_close", false);
    }

    public static a<Integer> N() {
        return new a("cn.jpush.android.user.profile", "jpush_register_code", -1).an();
    }

    public static a<String> O() {
        return new a<>(b, "device_config_appkey", "");
    }

    public static a<String> P() {
        return new a<>(b, "i_new", "");
    }

    public static a<String> Q() {
        return new a<>(b, "push_udid", "");
    }

    public static a<String> R() {
        return new a<>(b, "last_connection_type", "");
    }

    public static a<String> S() {
        return new a(b, "sis_report_history", "").ao();
    }

    public static a<Boolean> T() {
        return new a("internal_debug", "cmd_export_log", false).an();
    }

    public static a<Long> U() {
        return new a<>("cn.jpush.preferences.v2.rid", "next_rid", -1L);
    }

    public static a<Integer> V() {
        return new a<>("cn.jpush.preferences.v2.rid", "seq_id", -1);
    }

    public static a<String> W() {
        return new a("cn.jiguang.sdk.address", "ips_in_last_good_sis", "").ao();
    }

    public static a<String> X() {
        return new a("cn.jiguang.sdk.address", "ssl_ips_in_last_good_sis", "").ao();
    }

    public static a<Boolean> Y() {
        return new a<>("cn.jiguang.sdk.address", "udp_data_report", false);
    }

    public static a<Long> Z() {
        return new a<>("cn.jiguang.sdk.address", "sis_last_update", 0L);
    }

    public static a<String> a() {
        return new a("cn.jpush.android.user.profile", "devcie_id_generated", "").an();
    }

    public static a<String> a(String str) {
        return new a<>("cn.jpush.android.user.profile", "sdk_version_" + str, "");
    }

    public static a<String> a(boolean z) {
        return (a<T>) new a("cn.jiguang.sdk.address", z ? "default_https_report" : "default_http_report", "").an().ao();
    }

    public static a<Long> aa() {
        return new a<>("cn.jiguang.sdk.address", "last_sis_report_time", 0L);
    }

    public static a<String> ab() {
        return new a("cn.jiguang.sdk.address", "default_sis_ips", "").ao();
    }

    public static a<String> ac() {
        return new a("cn.jiguang.sdk.address", "default_conn", "").ao();
    }

    public static a<String> ad() {
        return new a("cn.jiguang.sdk.address", "default_conn_srv", "").ao();
    }

    public static a<String> ae() {
        return (a<T>) new a("cn.jiguang.sdk.address", "tcp_report", "").an().ao();
    }

    public static a<String> af() {
        return new a<>("PrefsFile", "key", "");
    }

    public static a<Integer> ag() {
        return new a("internal_debug", "log_enable", 0).an();
    }

    public static a<Integer> ah() {
        return new a("internal_debug", "cmd_print_log", 0).an();
    }

    public static a<Long> ai() {
        return new a("internal_debug", "expire", 0L).an();
    }

    public static a<Integer> aj() {
        return new a("internal_debug", "delay_upload", 0).an();
    }

    public static a<Long> ak() {
        return new a<>("internal_debug", "sentry_time", 0L);
    }

    public static a<Boolean> al() {
        return new a<>("internal_debug", "sentry_sample_switch", false);
    }

    public static a<Boolean> am() {
        return new a<>("internal_debug", "net_m_switch", true);
    }

    private a<T> an() {
        this.f = true;
        return this;
    }

    private a<T> ao() {
        this.g = true;
        return this;
    }

    public static a<String> b() {
        return new a("cn.jpush.android.user.profile", "cid_desc_data", "").an();
    }

    public static a<String> b(String str) {
        return new a("cn.jiguang.sdk.address", "dns_" + str, "").ao();
    }

    public static a<String> b(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("last_good_sis_address");
        sb.append(z ? "_V4" : "_V6");
        return new a("cn.jiguang.sdk.address", sb.toString(), "").ao();
    }

    public static a<Long> c() {
        return new a<>("cn.jpush.android.user.profile", "ex_report_time", 0L);
    }

    public static a<Long> c(String str) {
        return new a<>("cn.jiguang.sdk.address", "dns_last_update_" + str, 0L);
    }

    public static a<String> c(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("last_good_conn");
        sb.append(z ? "_V4" : "_V6");
        return new a("cn.jiguang.sdk.address", sb.toString(), "").ao();
    }

    public static a<Boolean> d() {
        return new a<>("cn.jpush.android.user.profile", "enable_auto_wakeup", true);
    }

    public static a<String> d(String str) {
        return new a("cn.jiguang.sdk.address", "srv_" + str, "").ao();
    }

    public static a<String> d(boolean z) {
        return (a<T>) new a("cn.jiguang.sdk.address", z ? "default_https_report" : "default_http_report", "").an().ao();
    }

    public static a<Boolean> e() {
        return new a<>("cn.jpush.android.user.profile", "enable_ci", false);
    }

    public static a<Long> e(String str) {
        return new a<>("cn.jiguang.sdk.address", "srv_last_update_" + str, 0L);
    }

    public static a<Boolean> f() {
        return new a<>("cn.jpush.android.user.profile", "enable_dynamicload", true);
    }

    public static a<String> f(String str) {
        return new a("IpInfos", str, "").ao();
    }

    public static a<Boolean> g() {
        return new a<>("cn.jpush.android.user.profile", "enable_appterminate", true);
    }

    public static a<String> g(String str) {
        return new a("IpInfos", g.d(str), "").ao();
    }

    public static a<Boolean> h() {
        return new a<>("cn.jpush.android.user.profile", "use_tcp_ssl", false);
    }

    public static a<Integer> h(String str) {
        return new a<>("netinfo", str, 0);
    }

    public static a<Boolean> i() {
        return new a<>("cn.jpush.android.user.profile", "count_switch", true);
    }

    public static a<Boolean> j() {
        return new a<>("cn.jpush.android.user.profile", "android_tcpreport_switch", true);
    }

    public static a<Long> k() {
        return new a("cn.jiguang.sdk.user.profile", "key_uid", 0L).an();
    }

    public static a<String> l() {
        return new a("cn.jiguang.sdk.user.profile", "key_rid", "").an();
    }

    public static a<Long> m() {
        return new a("cn.jiguang.sdk.user.profile", "key_rid_time", 0L).an();
    }

    public static a<String> n() {
        return (a<T>) new a("cn.jiguang.sdk.user.profile", "key_ww", "").an().ao();
    }

    public static a<String> o() {
        return new a("cn.jiguang.sdk.user.profile", "key_pwd", "").an();
    }

    public static a<Integer> p() {
        return new a("cn.jiguang.sdk.user.profile", "idc", -1).an();
    }

    public static a<Long> q() {
        return new a<>("cn.jiguang.sdk.user.profile", "login_local_time", -1L);
    }

    public static a<Long> r() {
        return new a<>("cn.jiguang.sdk.user.profile", "login_server_time", -1L);
    }

    public static a<Long> s() {
        return new a<>("cn.jiguang.sdk.user.profile", "sync_auth", -1L);
    }

    public static a<String> t() {
        return new a(a, "key_share_process_uuid", "").an();
    }

    public static a<Long> u() {
        return new a(a, "key_share_process_uuid_creattime", -1L).an();
    }

    public static a<Integer> v() {
        return new a(a, "sp_state", -1).an();
    }

    public static a<String> w() {
        return new a<>("cn.jiguang.sdk.user.set.profile", "option_channel", "");
    }

    public static a<String> x() {
        return new a<>("cn.jiguang.sdk.user.set.profile", "analytics_account_id", "");
    }

    public static a<Boolean> y() {
        return new a<>("cn.jiguang.sdk.user.set.profile", "is_ups_register", true);
    }

    public static a<Long> z() {
        return new a<>("Push_Page_Config", "css", 0L);
    }

    public a<T> a(T t) {
        this.e = t;
        return this;
    }

    public a<T> i(String str) {
        this.c = str;
        return this;
    }

    public a<T> j(String str) {
        this.d = str;
        return this;
    }
}