
package com.trupload.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "trupload.rtr")
public class RtrProperties {

    private String remoteServer;
    private String remoteExecutablePath;
    private String outputDirectory;
    private String fileExtension;
    private String powerShellExecutable;
    private String databaseUsername;
    private String databasePassword;
    private String remoteUsername;
    private String remotePassword;
    private String mainframeFtpHost;
    private String mainframeFtpUsername;
    private String mainframeFtpPassword;
    private int mainframeFtpLrecl = 316;
    private String mainframeFtpRecfm = "FB";
    private int mainframeFtpBlockSize = 31600;
    private String logDirectory = "D:/TRUpload/Logs/RTR";
    private int connectionTimeoutSeconds;
    private int executionTimeoutSeconds;

    public String getRemoteServer() {
        return remoteServer;
    }

    public void setRemoteServer(String remoteServer) {
        this.remoteServer = remoteServer;
    }

    public String getRemoteExecutablePath() {
        return remoteExecutablePath;
    }

    public void setRemoteExecutablePath(String remoteExecutablePath) {
        this.remoteExecutablePath = remoteExecutablePath;
    }

    public String getOutputDirectory() {
        return outputDirectory;
    }

    public void setOutputDirectory(String outputDirectory) {
        this.outputDirectory = outputDirectory;
    }

    public String getPowerShellExecutable() {
        return powerShellExecutable;
    }

    public void setPowerShellExecutable(String powerShellExecutable) {
        this.powerShellExecutable = powerShellExecutable;
    }

    public String getFileExtension() {
        return fileExtension;
    }

    public void setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension;
    }

    public String getDatabaseUsername() {
        return databaseUsername;
    }

    public void setDatabaseUsername(String databaseUsername) {
        this.databaseUsername = databaseUsername;
    }

    public String getDatabasePassword() {
        return databasePassword;
    }

    public void setDatabasePassword(String databasePassword) {
        this.databasePassword = databasePassword;
    }

    public String getRemoteUsername() {
        return remoteUsername;
    }

    public void setRemoteUsername(String remoteUsername) {
        this.remoteUsername = remoteUsername;
    }

    public String getRemotePassword() {
        return remotePassword;
    }

    public void setRemotePassword(String remotePassword) {
        this.remotePassword = remotePassword;
    }

    public String getMainframeFtpHost() {
        return mainframeFtpHost;
    }

    public void setMainframeFtpHost(String mainframeFtpHost) {
        this.mainframeFtpHost = mainframeFtpHost;
    }

    public String getMainframeFtpUsername() {
        return mainframeFtpUsername;
    }

    public void setMainframeFtpUsername(String mainframeFtpUsername) {
        this.mainframeFtpUsername = mainframeFtpUsername;
    }

    public String getMainframeFtpPassword() {
        return mainframeFtpPassword;
    }

    public void setMainframeFtpPassword(String mainframeFtpPassword) {
        this.mainframeFtpPassword = mainframeFtpPassword;
    }

    public int getMainframeFtpLrecl() {
        return mainframeFtpLrecl;
    }

    public void setMainframeFtpLrecl(int mainframeFtpLrecl) {
        this.mainframeFtpLrecl = mainframeFtpLrecl;
    }

    public String getMainframeFtpRecfm() {
        return mainframeFtpRecfm;
    }

    public void setMainframeFtpRecfm(String mainframeFtpRecfm) {
        this.mainframeFtpRecfm = mainframeFtpRecfm;
    }

    public int getMainframeFtpBlockSize() {
        return mainframeFtpBlockSize;
    }

    public void setMainframeFtpBlockSize(int mainframeFtpBlockSize) {
        this.mainframeFtpBlockSize = mainframeFtpBlockSize;
    }

    public String getLogDirectory() {
        return logDirectory;
    }

    public void setLogDirectory(String logDirectory) {
        this.logDirectory = logDirectory;
    }

    public int getConnectionTimeoutSeconds() {
        return connectionTimeoutSeconds;
    }

    public void setConnectionTimeoutSeconds(int connectionTimeoutSeconds) {
        this.connectionTimeoutSeconds = connectionTimeoutSeconds;
    }

    public int getExecutionTimeoutSeconds() {
        return executionTimeoutSeconds;
    }

    public void setExecutionTimeoutSeconds(int executionTimeoutSeconds) {
        this.executionTimeoutSeconds = executionTimeoutSeconds;
    }
}
