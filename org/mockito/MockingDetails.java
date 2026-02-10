package org.mockito;

@Incubating
public interface MockingDetails {
    boolean isMock();

    boolean isSpy();
}