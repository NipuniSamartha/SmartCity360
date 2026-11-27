package com.smartcity.pattern.decorator;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract Base Decorator for Data Streams (Part A).
 * Maintains a reference to a wrapped Component object and conforms to the DataStream interface.
 * All concrete decorators extend this class to add runtime security features.
 */
public abstract class DataStreamSecurityDecorator implements DataStream {

    protected final DataStream wrappedStream;

    public DataStreamSecurityDecorator(DataStream wrappedStream) {
        if (wrappedStream == null) {
            throw new IllegalArgumentException("Wrapped DataStream cannot be null in Security Decorator.");
        }
        this.wrappedStream = wrappedStream;
    }

    @Override
    public String writeData(String rawData) {
        // Default behavior delegates to wrapped component
        return wrappedStream.writeData(rawData);
    }

    @Override
    public String readData(String securedData) {
        // Default behavior delegates to wrapped component
        return wrappedStream.readData(securedData);
    }

    @Override
    public List<String> getSecurityLayers() {
        return new ArrayList<>(wrappedStream.getSecurityLayers());
    }

    @Override
    public String getStreamId() {
        return wrappedStream.getStreamId();
    }
}
