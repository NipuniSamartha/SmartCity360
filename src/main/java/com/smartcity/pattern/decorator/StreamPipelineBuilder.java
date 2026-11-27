package com.smartcity.pattern.decorator;

/**
 * Fluent builder to assemble dynamically configured security pipelines.
 * Demonstrates how easily layers can be mixed, matched, and reordered.
 */
public class StreamPipelineBuilder {

    private DataStream currentStream;

    public StreamPipelineBuilder(String meterId) {
        this.currentStream = new EnergyMeterDataStream(meterId);
    }

    public static StreamPipelineBuilder forMeter(String meterId) {
        return new StreamPipelineBuilder(meterId);
    }

    public StreamPipelineBuilder withAuthentication() {
        this.currentStream = new AuthenticationDecorator(this.currentStream);
        return this;
    }

    public StreamPipelineBuilder withEncryption() {
        this.currentStream = new EncryptionDecorator(this.currentStream);
        return this;
    }

    public StreamPipelineBuilder withCompression() {
        this.currentStream = new CompressionDecorator(this.currentStream);
        return this;
    }

    public DataStream build() {
        return this.currentStream;
    }
}
