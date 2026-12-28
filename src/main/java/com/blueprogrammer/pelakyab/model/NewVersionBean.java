package com.blueprogrammer.pelakyab.model;

import com.blueprogrammer.pelakyab.BuildConfig;

import java.util.Random;

public class NewVersionBean {
    Boolean verOk=false;
    String impVersion="0", impInformation="", urldownlods="", urildownlods="";
    String appVersion = "0";
    private String url_version="https://blueprogrammer.ir/PelakYab/checkVer.php";
    private static final String TAG_SUCCESS = "success";
    private static final String TAG_PRODUCTS = "pelak";
    private static final String APPID = "920105";
    private static final String VERSION = "version";
    private static final String INFORMATION = "information";
    private static final String URLDOWNLOAD = "urldownlod";
    private static final String URILDOWNLOAD = "uridownlod";
    boolean showne=false;
    public NewVersionBean(){
        appVersion = BuildConfig.VERSION_NAME;
        setAppVersion(appVersion.replace(".", ""));
        setUrl_version(url_version+"?ver="+appVersion+"?appId="+APPID+"&unused="+randomString()+"");
    }

    public String getAppVersion() {
        return appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    public boolean isShowne() {
        return showne;
    }


    public void setShowne(boolean showne) {
        this.showne = showne;
    }

    public static String getTagSuccess() {
        return TAG_SUCCESS;
    }

    public static String getTagProducts() {
        return TAG_PRODUCTS;
    }

    public static String getVERSION() {
        return VERSION;
    }

    public static String getINFORMATION() {
        return INFORMATION;
    }

    public static String getURLDOWNLOAD() {
        return URLDOWNLOAD;
    }

    public static String getURILDOWNLOAD() {
        return URILDOWNLOAD;
    }

    public Boolean getVerOk() {
        return verOk;
    }

    public void setVerOk(Boolean verOk) {
        this.verOk = verOk;
    }

    public String getImpVersion() {
        return impVersion;
    }

    public void setImpVersion(String impVersion) {
        this.impVersion = impVersion;
    }

    public String getImpInformation() {
        return impInformation;
    }

    public void setImpInformation(String impInformation) {
        this.impInformation = impInformation;
    }

    public String getUrldownlods() {
        return urldownlods;
    }

    public void setUrldownlods(String urldownlods) {
        this.urldownlods = urldownlods;
    }

    public String getUrildownlods() {
        return urildownlods;
    }

    public void setUrildownlods(String urildownlods) {
        this.urildownlods = urildownlods;
    }

    public String getUrl_version() {
        return url_version;
    }

    public void setUrl_version(String url_version) {
        this.url_version = url_version;
    }

    String randomString()
    {
        int len =30;
        final String AB = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890+&*-=+";
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder( len );
        for( int i = 0; i < len; i++ )
            sb.append( AB.charAt( rnd.nextInt(AB.length()) ) );
        return sb.toString();
    }
}
