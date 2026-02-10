package org.mockito.internal.progress;

import org.mockito.exceptions.Reporter;
import org.mockito.internal.configuration.GlobalConfiguration;
import org.mockito.internal.debugging.Localized;
import org.mockito.internal.debugging.LocationImpl;
import org.mockito.internal.listeners.MockingProgressListener;
import org.mockito.internal.listeners.MockingStartedListener;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.Location;
import org.mockito.verification.VerificationMode;

public class MockingProgressImpl implements MockingProgress {
    IOngoingStubbing iOngoingStubbing;
    private MockingProgressListener listener;
    private Localized<VerificationMode> verificationMode;
    private final Reporter reporter = new Reporter();
    private final ArgumentMatcherStorage argumentMatcherStorage = new ArgumentMatcherStorageImpl();
    private Location stubbingInProgress = null;

    @Override // org.mockito.internal.progress.MockingProgress
    public void reportOngoingStubbing(IOngoingStubbing iOngoingStubbing) {
        this.iOngoingStubbing = iOngoingStubbing;
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public IOngoingStubbing pullOngoingStubbing() {
        IOngoingStubbing iOngoingStubbing = this.iOngoingStubbing;
        this.iOngoingStubbing = null;
        return iOngoingStubbing;
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public void verificationStarted(VerificationMode verificationMode) {
        validateState();
        resetOngoingStubbing();
        this.verificationMode = new Localized<>(verificationMode);
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public void resetOngoingStubbing() {
        this.iOngoingStubbing = null;
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public VerificationMode pullVerificationMode() {
        Localized<VerificationMode> localized = this.verificationMode;
        if (localized == null) {
            return null;
        }
        VerificationMode object = localized.getObject();
        this.verificationMode = null;
        return object;
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public void stubbingStarted() {
        validateState();
        this.stubbingInProgress = new LocationImpl();
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public void validateState() {
        validateMostStuff();
        Location location = this.stubbingInProgress;
        if (location != null) {
            this.stubbingInProgress = null;
            this.reporter.unfinishedStubbing(location);
        }
    }

    private void validateMostStuff() {
        GlobalConfiguration.validate();
        Localized<VerificationMode> localized = this.verificationMode;
        if (localized != null) {
            Location location = localized.getLocation();
            this.verificationMode = null;
            this.reporter.unfinishedVerificationException(location);
        }
        getArgumentMatcherStorage().validateState();
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public void stubbingCompleted(Invocation invocation) {
        this.stubbingInProgress = null;
    }

    public String toString() {
        return "iOngoingStubbing: " + this.iOngoingStubbing + ", verificationMode: " + this.verificationMode + ", stubbingInProgress: " + this.stubbingInProgress;
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public void reset() {
        this.stubbingInProgress = null;
        this.verificationMode = null;
        getArgumentMatcherStorage().reset();
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public ArgumentMatcherStorage getArgumentMatcherStorage() {
        return this.argumentMatcherStorage;
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public void mockingStarted(Object obj, Class cls) {
        MockingProgressListener mockingProgressListener = this.listener;
        if (mockingProgressListener != null && (mockingProgressListener instanceof MockingStartedListener)) {
            ((MockingStartedListener) mockingProgressListener).mockingStarted(obj, cls);
        }
        validateMostStuff();
    }

    @Override // org.mockito.internal.progress.MockingProgress
    public void setListener(MockingProgressListener mockingProgressListener) {
        this.listener = mockingProgressListener;
    }
}