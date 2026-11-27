package com.smartcity.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Encapsulates the output of a secure data stream transmission or reception pipeline.
 */
public class StreamProcessingResult implements Serializable {
    private static final long serialVersionUID = 1L;

    private String rawData;
    private String processedData;
    private List<String> appliedLayers;
    private boolean authenticated;
    private boolean encrypted;
    private boolean compressed;
    private int originalBytes;
    private int processedBytes;
    private double compressionRatio;
    private String signature;
    private String statusMessage;
    private boolean successful;

    public StreamProcessingResult() {
        this.appliedLayers = new ArrayList<>();
    }

    public String getRawData() {
        return rawData;
    }

    public void setRawData(String rawData) {
        this.rawData = rawData;
    }

    public String getProcessedData() {
        return processedData;
    }

    public void setProcessedData(String processedData) {
        this.processedData = processedData;
    }

    public List<String> getAppliedLayers() {
        return appliedLayers;
    }

    public void setAppliedLayers(List<String> appliedLayers) {
        this.appliedLayers = appliedLayers;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public void setAuthenticated(boolean authenticated) {
        this.authenticated = authenticated;
    }

    public boolean isEncrypted() {
        return encrypted;
    }

    public void setEncrypted(boolean encrypted) {
        this.encrypted = encrypted;
    }

    public boolean isCompressed() {
        return compressed;
    }

    public void setCompressed(boolean compressed) {
        this.compressed = compressed;
    }

    public int getOriginalBytes() {
        return originalBytes;
    }

    public void setOriginalBytes(int originalBytes) {
        this.originalBytes = originalBytes;
    }

    public int getProcessedBytes() {
        return processedBytes;
    }

    public void setProcessedBytes(int processedBytes) {
        this.processedBytes = processedBytes;
    }

    public double getCompressionRatio() {
        return compressionRatio;
    }

    public void setCompressionRatio(double compressionRatio) {
        this.compressionRatio = compressionRatio;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public void setSuccessful(boolean successful) {
        this.successful = successful;
    }
}
