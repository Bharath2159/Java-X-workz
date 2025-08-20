package com.xworkz.playstore.App;

public class Application {

    private int applicationId;
    private String applicationName;
    private String applicationSize;
    private double version;
    private long downloads;
    private String updatesOn;
    private String publishedBy;

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public String getApplicationSize() {
        return applicationSize;
    }

    public void setApplicationSize(String applicationSize) {
        this.applicationSize = applicationSize;
    }

    public double getVersion() {
        return version;
    }

    public void setVersion(double version) {
        this.version = version;
    }

    public long getDownloads() {
        return downloads;
    }

    public void setDownloads(long downloads) {
        this.downloads = downloads;
    }

    public String getUpdatesOn() {
        return updatesOn;
    }

    public void setUpdatesOn(String updatesOn) {
        this.updatesOn = updatesOn;
    }

    public String getPublishedBy() {
        return publishedBy;
    }

    public void setPublishedBy(String publishedBy) {
        this.publishedBy = publishedBy;
    }
}
