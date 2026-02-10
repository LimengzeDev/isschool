package org.mockito.exceptions;

import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.mockito.exceptions.base.MockitoAssertionError;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.exceptions.misusing.FriendlyReminderException;
import org.mockito.exceptions.misusing.InvalidUseOfMatchersException;
import org.mockito.exceptions.misusing.MissingMethodInvocationException;
import org.mockito.exceptions.misusing.NotAMockException;
import org.mockito.exceptions.misusing.NullInsteadOfMockException;
import org.mockito.exceptions.misusing.UnfinishedStubbingException;
import org.mockito.exceptions.misusing.UnfinishedVerificationException;
import org.mockito.exceptions.misusing.WrongTypeOfReturnValue;
import org.mockito.exceptions.verification.ArgumentsAreDifferent;
import org.mockito.exceptions.verification.NeverWantedButInvoked;
import org.mockito.exceptions.verification.NoInteractionsWanted;
import org.mockito.exceptions.verification.SmartNullPointerException;
import org.mockito.exceptions.verification.TooLittleActualInvocations;
import org.mockito.exceptions.verification.TooManyActualInvocations;
import org.mockito.exceptions.verification.VerificationInOrderFailure;
import org.mockito.exceptions.verification.WantedButNotInvoked;
import org.mockito.internal.debugging.LocationImpl;
import org.mockito.internal.exceptions.VerificationAwareInvocation;
import org.mockito.internal.exceptions.util.ScenarioPrinter;
import org.mockito.internal.junit.JUnitTool;
import org.mockito.internal.matchers.LocalizedMatcher;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.StringJoiner;
import org.mockito.invocation.DescribedInvocation;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.invocation.Location;
import org.mockito.listeners.InvocationListener;

public class Reporter {
    public void checkedExceptionInvalid(Throwable th) {
        throw new MockitoException(StringJoiner.join("Checked exception is invalid for this method!", "Invalid: " + th));
    }

    public void cannotStubWithNullThrowable() {
        throw new MockitoException(StringJoiner.join("Cannot stub with null throwable!"));
    }

    public void unfinishedStubbing(Location location) {
        throw new UnfinishedStubbingException(StringJoiner.join("Unfinished stubbing detected here:", location, "", "E.g. thenReturn() may be missing.", "Examples of correct stubbing:", "    when(mock.isOk()).thenReturn(true);", "    when(mock.isOk()).thenThrow(exception);", "    doThrow(exception).when(mock).someVoidMethod();", "Hints:", " 1. missing thenReturn()", " 2. you are trying to stub a final method, you naughty developer!", ""));
    }

    public void incorrectUseOfApi() {
        throw new MockitoException(StringJoiner.join("Incorrect use of API detected here:", new LocationImpl(), "", "You probably stored a reference to OngoingStubbing returned by when() and called stubbing methods like thenReturn() on this reference more than once.", "Examples of correct usage:", "    when(mock.isOk()).thenReturn(true).thenReturn(false).thenThrow(exception);", "    when(mock.isOk()).thenReturn(true, false).thenThrow(exception);", ""));
    }

    public void missingMethodInvocation() {
        throw new MissingMethodInvocationException(StringJoiner.join("when() requires an argument which has to be 'a method call on a mock'.", "For example:", "    when(mock.getArticles()).thenReturn(articles);", "", "Also, this error might show up because:", "1. you stub either of: final/private/equals()/hashCode() methods.", "   Those methods *cannot* be stubbed/verified.", "2. inside when() you don't call method on mock but on some other object.", "3. the parent of the mocked class is not public.", "   It is a limitation of the mock engine.", ""));
    }

    public void unfinishedVerificationException(Location location) {
        throw new UnfinishedVerificationException(StringJoiner.join("Missing method call for verify(mock) here:", location, "", "Example of correct verification:", "    verify(mock).doSomething()", "", "Also, this error might show up because you verify either of: final/private/equals()/hashCode() methods.", "Those methods *cannot* be stubbed/verified.", ""));
    }

    public void notAMockPassedToVerify(Class cls) {
        throw new NotAMockException(StringJoiner.join("Argument passed to verify() is of type " + cls.getSimpleName() + " and is not a mock!", "Make sure you place the parenthesis correctly!", "See the examples of correct verifications:", "    verify(mock).someMethod();", "    verify(mock, times(10)).someMethod();", "    verify(mock, atLeastOnce()).someMethod();"));
    }

    public void nullPassedToVerify() {
        throw new NullInsteadOfMockException(StringJoiner.join("Argument passed to verify() should be a mock but is null!", "Examples of correct verifications:", "    verify(mock).someMethod();", "    verify(mock, times(10)).someMethod();", "    verify(mock, atLeastOnce()).someMethod();", "Also, if you use @Mock annotation don't miss initMocks()"));
    }

    public void notAMockPassedToWhenMethod() {
        throw new NotAMockException(StringJoiner.join("Argument passed to when() is not a mock!", "Example of correct stubbing:", "    doThrow(new RuntimeException()).when(mock).someMethod();"));
    }

    public void nullPassedToWhenMethod() {
        throw new NullInsteadOfMockException(StringJoiner.join("Argument passed to when() is null!", "Example of correct stubbing:", "    doThrow(new RuntimeException()).when(mock).someMethod();", "Also, if you use @Mock annotation don't miss initMocks()"));
    }

    public void mocksHaveToBePassedToVerifyNoMoreInteractions() {
        throw new MockitoException(StringJoiner.join("Method requires argument(s)!", "Pass mocks that should be verified, e.g:", "    verifyNoMoreInteractions(mockOne, mockTwo);", "    verifyZeroInteractions(mockOne, mockTwo);", ""));
    }

    public void notAMockPassedToVerifyNoMoreInteractions() {
        throw new NotAMockException(StringJoiner.join("Argument(s) passed is not a mock!", "Examples of correct verifications:", "    verifyNoMoreInteractions(mockOne, mockTwo);", "    verifyZeroInteractions(mockOne, mockTwo);", ""));
    }

    public void nullPassedToVerifyNoMoreInteractions() {
        throw new NullInsteadOfMockException(StringJoiner.join("Argument(s) passed is null!", "Examples of correct verifications:", "    verifyNoMoreInteractions(mockOne, mockTwo);", "    verifyZeroInteractions(mockOne, mockTwo);"));
    }

    public void notAMockPassedWhenCreatingInOrder() {
        throw new NotAMockException(StringJoiner.join("Argument(s) passed is not a mock!", "Pass mocks that require verification in order.", "For example:", "    InOrder inOrder = inOrder(mockOne, mockTwo);"));
    }

    public void nullPassedWhenCreatingInOrder() {
        throw new NullInsteadOfMockException(StringJoiner.join("Argument(s) passed is null!", "Pass mocks that require verification in order.", "For example:", "    InOrder inOrder = inOrder(mockOne, mockTwo);"));
    }

    public void mocksHaveToBePassedWhenCreatingInOrder() {
        throw new MockitoException(StringJoiner.join("Method requires argument(s)!", "Pass mocks that require verification in order.", "For example:", "    InOrder inOrder = inOrder(mockOne, mockTwo);"));
    }

    public void inOrderRequiresFamiliarMock() {
        throw new MockitoException(StringJoiner.join("InOrder can only verify mocks that were passed in during creation of InOrder.", "For example:", "    InOrder inOrder = inOrder(mockOne);", "    inOrder.verify(mockOne).doStuff();"));
    }

    public void invalidUseOfMatchers(int i, List<LocalizedMatcher> list) {
        throw new InvalidUseOfMatchersException(StringJoiner.join("Invalid use of argument matchers!", i + " matchers expected, " + list.size() + " recorded:" + locationsOf(list), "", "This exception may occur if matchers are combined with raw values:", "    //incorrect:", "    someMethod(anyObject(), \"raw String\");", "When using matchers, all arguments have to be provided by matchers.", "For example:", "    //correct:", "    someMethod(anyObject(), eq(\"String by matcher\"));", "", "For more info see javadoc for Matchers class.", ""));
    }

    public void incorrectUseOfAdditionalMatchers(String str, int i, Collection<LocalizedMatcher> collection) {
        throw new InvalidUseOfMatchersException(StringJoiner.join("Invalid use of argument matchers inside additional matcher " + str + " !", new LocationImpl(), "", i + " sub matchers expected, " + collection.size() + " recorded:", locationsOf(collection), "", "This exception may occur if matchers are combined with raw values:", "    //incorrect:", "    someMethod(AdditionalMatchers.and(isNotNull(), \"raw String\");", "When using matchers, all arguments have to be provided by matchers.", "For example:", "    //correct:", "    someMethod(AdditionalMatchers.and(isNotNull(), eq(\"raw String\"));", "", "For more info see javadoc for Matchers and AdditionalMatchers classes.", ""));
    }

    public void reportNoSubMatchersFound(String str) {
        throw new InvalidUseOfMatchersException(StringJoiner.join("No matchers found for additional matcher " + str, new LocationImpl(), ""));
    }

    private Object locationsOf(Collection<LocalizedMatcher> collection) {
        ArrayList arrayList = new ArrayList();
        for (LocalizedMatcher localizedMatcher : collection) {
            arrayList.add(localizedMatcher.getLocation().toString());
        }
        return StringJoiner.join(arrayList.toArray());
    }

    public void argumentsAreDifferent(String str, String str2, Location location) {
        String join = StringJoiner.join("Argument(s) are different! Wanted:", str, new LocationImpl(), "Actual invocation has different arguments:", str2, location, "");
        if (JUnitTool.hasJUnit()) {
            throw JUnitTool.createArgumentsAreDifferentException(join, str, str2);
        }
        throw new ArgumentsAreDifferent(join);
    }

    public void wantedButNotInvoked(DescribedInvocation describedInvocation) {
        throw new WantedButNotInvoked(createWantedButNotInvokedMessage(describedInvocation));
    }

    public void wantedButNotInvoked(DescribedInvocation describedInvocation, List<? extends DescribedInvocation> list) {
        String str;
        if (list.isEmpty()) {
            str = "Actually, there were zero interactions with this mock.\n";
        } else {
            StringBuilder sb = new StringBuilder("\nHowever, there were other interactions with this mock:\n");
            for (DescribedInvocation describedInvocation2 : list) {
                sb.append(describedInvocation2.getLocation());
                sb.append("\n");
            }
            str = sb.toString();
        }
        String createWantedButNotInvokedMessage = createWantedButNotInvokedMessage(describedInvocation);
        throw new WantedButNotInvoked(createWantedButNotInvokedMessage + str);
    }

    private String createWantedButNotInvokedMessage(DescribedInvocation describedInvocation) {
        return StringJoiner.join("Wanted but not invoked:", describedInvocation.toString(), new LocationImpl(), "");
    }

    public void wantedButNotInvokedInOrder(DescribedInvocation describedInvocation, DescribedInvocation describedInvocation2) {
        throw new VerificationInOrderFailure(StringJoiner.join("Verification in order failure", "Wanted but not invoked:", describedInvocation.toString(), new LocationImpl(), "Wanted anywhere AFTER following interaction:", describedInvocation2.toString(), describedInvocation2.getLocation(), ""));
    }

    public void tooManyActualInvocations(int i, int i2, DescribedInvocation describedInvocation, Location location) {
        throw new TooManyActualInvocations(createTooManyInvocationsMessage(i, i2, describedInvocation, location));
    }

    private String createTooManyInvocationsMessage(int i, int i2, DescribedInvocation describedInvocation, Location location) {
        return StringJoiner.join(describedInvocation.toString(), "Wanted " + org.mockito.internal.reporting.Pluralizer.pluralize(i) + Constants.COLON_SEPARATOR, new LocationImpl(), "But was " + org.mockito.internal.reporting.Pluralizer.pluralize(i2) + ". Undesired invocation:", location, "");
    }

    public void neverWantedButInvoked(DescribedInvocation describedInvocation, Location location) {
        throw new NeverWantedButInvoked(StringJoiner.join(describedInvocation.toString(), "Never wanted here:", new LocationImpl(), "But invoked here:", location, ""));
    }

    public void tooManyActualInvocationsInOrder(int i, int i2, DescribedInvocation describedInvocation, Location location) {
        String createTooManyInvocationsMessage = createTooManyInvocationsMessage(i, i2, describedInvocation, location);
        throw new VerificationInOrderFailure(StringJoiner.join("Verification in order failure:" + createTooManyInvocationsMessage));
    }

    private String createTooLittleInvocationsMessage(org.mockito.internal.reporting.Discrepancy discrepancy, DescribedInvocation describedInvocation, Location location) {
        String str = "\n";
        if (location != null) {
            str = location + "\n";
        }
        return StringJoiner.join(describedInvocation.toString(), "Wanted " + discrepancy.getPluralizedWantedCount() + Constants.COLON_SEPARATOR, new LocationImpl(), "But was " + discrepancy.getPluralizedActualCount() + Constants.COLON_SEPARATOR, str);
    }

    public void tooLittleActualInvocations(org.mockito.internal.reporting.Discrepancy discrepancy, DescribedInvocation describedInvocation, Location location) {
        throw new TooLittleActualInvocations(createTooLittleInvocationsMessage(discrepancy, describedInvocation, location));
    }

    public void tooLittleActualInvocationsInOrder(org.mockito.internal.reporting.Discrepancy discrepancy, DescribedInvocation describedInvocation, Location location) {
        String createTooLittleInvocationsMessage = createTooLittleInvocationsMessage(discrepancy, describedInvocation, location);
        throw new VerificationInOrderFailure(StringJoiner.join("Verification in order failure:" + createTooLittleInvocationsMessage));
    }

    public void noMoreInteractionsWanted(Invocation invocation, List<VerificationAwareInvocation> list) {
        throw new NoInteractionsWanted(StringJoiner.join("No interactions wanted here:", new LocationImpl(), "But found this interaction:", invocation.getLocation(), new ScenarioPrinter().print(list)));
    }

    public void noMoreInteractionsWantedInOrder(Invocation invocation) {
        throw new VerificationInOrderFailure(StringJoiner.join("No interactions wanted here:", new LocationImpl(), "But found this interaction:", invocation.getLocation(), ""));
    }

    public void cannotMockFinalClass(Class<?> cls) {
        throw new MockitoException(StringJoiner.join("Cannot mock/spy " + cls.toString(), "Mockito cannot mock/spy following:", "  - final classes", "  - anonymous classes", "  - primitive types"));
    }

    public void cannotStubVoidMethodWithAReturnValue(String str) {
        throw new MockitoException(StringJoiner.join("'" + str + "' is a *void method* and it *cannot* be stubbed with a *return value*!", "Voids are usually stubbed with Throwables:", "    doThrow(exception).when(mock).someVoidMethod();", "***", "If you're unsure why you're getting above error read on.", "Due to the nature of the syntax above problem might occur because:", "1. The method you are trying to stub is *overloaded*. Make sure you are calling the right overloaded version.", "2. Somewhere in your test you are stubbing *final methods*. Sorry, Mockito does not verify/stub final methods.", "3. A spy is stubbed using when(spy.foo()).then() syntax. It is safer to stub spies - ", "   - with doReturn|Throw() family of methods. More in javadocs for Mockito.spy() method.", ""));
    }

    public void onlyVoidMethodsCanBeSetToDoNothing() {
        throw new MockitoException(StringJoiner.join("Only void methods can doNothing()!", "Example of correct use of doNothing():", "    doNothing().", "    doThrow(new RuntimeException())", "    .when(mock).someVoidMethod();", "Above means:", "someVoidMethod() does nothing the 1st time but throws an exception the 2nd time is called"));
    }

    public void wrongTypeOfReturnValue(String str, String str2, String str3) {
        throw new WrongTypeOfReturnValue(StringJoiner.join(str2 + " cannot be returned by " + str3 + "()", str3 + "() should return " + str, "***", "If you're unsure why you're getting above error read on.", "Due to the nature of the syntax above problem might occur because:", "1. This exception *might* occur in wrongly written multi-threaded tests.", "   Please refer to Mockito FAQ on limitations of concurrency testing.", "2. A spy is stubbed using when(spy.foo()).then() syntax. It is safer to stub spies - ", "   - with doReturn|Throw() family of methods. More in javadocs for Mockito.spy() method.", ""));
    }

    public void wantedAtMostX(int i, int i2) {
        throw new MockitoAssertionError(StringJoiner.join("Wanted at most " + org.mockito.internal.reporting.Pluralizer.pluralize(i) + " but was " + i2));
    }

    public void misplacedArgumentMatcher(List<LocalizedMatcher> list) {
        throw new InvalidUseOfMatchersException(StringJoiner.join("Misplaced argument matcher detected here:", locationsOf(list), "", "You cannot use argument matchers outside of verification or stubbing.", "Examples of correct usage of argument matchers:", "    when(mock.get(anyInt())).thenReturn(null);", "    doThrow(new RuntimeException()).when(mock).someVoidMethod(anyObject());", "    verify(mock).someMethod(contains(\"foo\"))", "", "Also, this error might show up because you use argument matchers with methods that cannot be mocked.", "Following methods *cannot* be stubbed/verified: final/private/equals()/hashCode().", ""));
    }

    public void smartNullPointerException(String str, Location location) {
        throw new SmartNullPointerException(StringJoiner.join("You have a NullPointerException here:", new LocationImpl(), "because this method call was *not* stubbed correctly:", location, str, ""));
    }

    public void noArgumentValueWasCaptured() {
        throw new MockitoException(StringJoiner.join("No argument value was captured!", "You might have forgotten to use argument.capture() in verify()...", "...or you used capture() in stubbing but stubbed method was not called.", "Be aware that it is recommended to use capture() only with verify()", "", "Examples of correct argument capturing:", "    ArgumentCaptor<Person> argument = ArgumentCaptor.forClass(Person.class);", "    verify(mock).doSomething(argument.capture());", "    assertEquals(\"John\", argument.getValue().getName());", ""));
    }

    public void extraInterfacesDoesNotAcceptNullParameters() {
        throw new MockitoException(StringJoiner.join("extraInterfaces() does not accept null parameters."));
    }

    public void extraInterfacesAcceptsOnlyInterfaces(Class<?> cls) {
        throw new MockitoException(StringJoiner.join("extraInterfaces() accepts only interfaces.", "You passed following type: " + cls.getSimpleName() + " which is not an interface."));
    }

    public void extraInterfacesCannotContainMockedType(Class<?> cls) {
        throw new MockitoException(StringJoiner.join("extraInterfaces() does not accept the same type as the mocked type.", "You mocked following type: " + cls.getSimpleName(), "and you passed the same very interface to the extraInterfaces()"));
    }

    public void extraInterfacesRequiresAtLeastOneInterface() {
        throw new MockitoException(StringJoiner.join("extraInterfaces() requires at least one interface."));
    }

    public void mockedTypeIsInconsistentWithSpiedInstanceType(Class<?> cls, Object obj) {
        throw new MockitoException(StringJoiner.join("Mocked type must be the same as the type of your spied instance.", "Mocked type must be: " + obj.getClass().getSimpleName() + ", but is: " + cls.getSimpleName(), "  //correct spying:", "  spy = mock( ->ArrayList.class<- , withSettings().spiedInstance( ->new ArrayList()<- );", "  //incorrect - types don't match:", "  spy = mock( ->List.class<- , withSettings().spiedInstance( ->new ArrayList()<- );"));
    }

    public void cannotCallRealMethodOnInterface() {
        throw new MockitoException(StringJoiner.join("Cannot call real method on java interface. Interface does not have any implementation!", "Calling real methods is only possible when mocking concrete classes.", "  //correct example:", "  when(mockOfConcreteClass.doStuff()).thenCallRealMethod();"));
    }

    public void cannotVerifyToString() {
        throw new MockitoException(StringJoiner.join("Mockito cannot verify toString()", "toString() is too often used behind of scenes  (i.e. during String concatenation, in IDE debugging views). Verifying it may give inconsistent or hard to understand results. Not to mention that verifying toString() most likely hints awkward design (hard to explain in a short exception message. Trust me...)", "However, it is possible to stub toString(). Stubbing toString() smells a bit funny but there are rare, legitimate use cases."));
    }

    public void moreThanOneAnnotationNotAllowed(String str) {
        throw new MockitoException("You cannot have more than one Mockito annotation on a field!\nThe field '" + str + "' has multiple Mockito annotations.\nFor info how to use annotations see examples in javadoc for MockitoAnnotations class.");
    }

    public void unsupportedCombinationOfAnnotations(String str, String str2) {
        throw new MockitoException("This combination of annotations is not permitted on a single field:\n@" + str + " and @" + str2);
    }

    public void cannotInitializeForSpyAnnotation(String str, Exception exc) {
        throw new MockitoException(StringJoiner.join("Cannot instantiate a @Spy for '" + str + "' field.", "You haven't provided the instance for spying at field declaration so I tried to construct the instance.", "However, I failed because: " + exc.getMessage(), "Examples of correct usage of @Spy:", "   @Spy List mock = new LinkedList();", "   @Spy Foo foo; //only if Foo has parameterless constructor", "   //also, don't forget about MockitoAnnotations.initMocks();", ""), exc);
    }

    public void cannotInitializeForInjectMocksAnnotation(String str, Exception exc) {
        throw new MockitoException(StringJoiner.join("Cannot instantiate @InjectMocks field named '" + str + "'.", "You haven't provided the instance at field declaration so I tried to construct the instance.", "However, I failed because: " + exc.getMessage(), "Examples of correct usage of @InjectMocks:", "   @InjectMocks Service service = new Service();", "   @InjectMocks Service service;", "   //also, don't forget about MockitoAnnotations.initMocks();", "   //and... don't forget about some @Mocks for injection :)", ""), exc);
    }

    public void atMostShouldNotBeUsedWithTimeout() {
        throw new FriendlyReminderException(StringJoiner.join("", "Don't panic! I'm just a friendly reminder!", "timeout() should not be used with atMost() because...", "...it does not make much sense - the test would have passed immediately in concurency", "We kept this method only to avoid compilation errors when upgrading Mockito.", "In future release we will remove timeout(x).atMost(y) from the API.", "If you want to find out more please refer to issue 235", ""));
    }

    public void fieldInitialisationThrewException(Field field, Throwable th) {
        throw new MockitoException(StringJoiner.join("Cannot instantiate @InjectMocks field named '" + field.getName() + "' of type '" + field.getType() + "'.", "You haven't provided the instance at field declaration so I tried to construct the instance.", "However the constructor or the initialization block threw an exception : " + th.getMessage(), ""), th);
    }

    public void invocationListenerDoesNotAcceptNullParameters() {
        throw new MockitoException("invocationListeners() does not accept null parameters");
    }

    public void invocationListenersRequiresAtLeastOneListener() {
        throw new MockitoException("invocationListeners() requires at least one listener");
    }

    public void invocationListenerThrewException(InvocationListener invocationListener, Throwable th) {
        throw new MockitoException(StringJoiner.join("The invocation listener with type " + invocationListener.getClass().getName(), "threw an exception : " + th.getClass().getName() + th.getMessage()), th);
    }

    public void cannotInjectDependency(Field field, Object obj, Exception exc) {
        throw new MockitoException(StringJoiner.join("Mockito couldn't inject mock dependency '" + new MockUtil().getMockName(obj) + "' on field ", "'" + field + "'", "whose type '" + field.getDeclaringClass().getCanonicalName() + "' was annotated by @InjectMocks in your test.", "Also I failed because: " + exc.getCause().getMessage(), ""), exc);
    }

    public void mockedTypeIsInconsistentWithDelegatedInstanceType(Class cls, Object obj) {
        throw new MockitoException(StringJoiner.join("Mocked type must be the same as the type of your delegated instance.", "Mocked type must be: " + obj.getClass().getSimpleName() + ", but is: " + cls.getSimpleName(), "  //correct delegate:", "  spy = mock( ->List.class<- , withSettings().delegatedInstance( ->new ArrayList()<- );", "  //incorrect - types don't match:", "  spy = mock( ->List.class<- , withSettings().delegatedInstance( ->new HashSet()<- );"));
    }

    public void spyAndDelegateAreMutuallyExclusive() {
        throw new MockitoException(StringJoiner.join("Settings should not define a spy instance and a delegated instance at the same time."));
    }

    public void invalidArgumentRangeAtIdentityAnswerCreationTime() {
        throw new MockitoException(StringJoiner.join("Invalid argument index.", "The index need to be a positive number that indicates the position of the argument to return.", "However it is possible to use the -1 value to indicates that the last argument should be", "returned."));
    }

    public int invalidArgumentPositionRangeAtInvocationTime(InvocationOnMock invocationOnMock, boolean z, int i) {
        String str;
        Object[] objArr = new Object[7];
        objArr[0] = "Invalid argument index for the current invocation of method : ";
        objArr[1] = " -> " + new MockUtil().getMockName(invocationOnMock.getMock()) + "." + invocationOnMock.getMethod().getName() + "()";
        objArr[2] = "";
        StringBuilder sb = new StringBuilder();
        if (z) {
            str = "Last parameter wanted";
        } else {
            str = "Wanted parameter at position " + i;
        }
        sb.append(str);
        sb.append(" but ");
        sb.append((Object) possibleArgumentTypesOf(invocationOnMock));
        objArr[3] = sb.toString();
        objArr[4] = "The index need to be a positive number that indicates a valid position of the argument in the invocation.";
        objArr[5] = "However it is possible to use the -1 value to indicates that the last argument should be returned.";
        objArr[6] = "";
        throw new MockitoException(StringJoiner.join(objArr));
    }

    private StringBuilder possibleArgumentTypesOf(InvocationOnMock invocationOnMock) {
        Class<?>[] parameterTypes = invocationOnMock.getMethod().getParameterTypes();
        if (parameterTypes.length == 0) {
            return new StringBuilder("the method has no arguments.\n");
        }
        StringBuilder sb = new StringBuilder("the possible argument indexes for this method are :\n");
        int length = parameterTypes.length;
        for (int i = 0; i < length; i++) {
            sb.append("    [");
            sb.append(i);
            if (invocationOnMock.getMethod().isVarArgs() && i == length - 1) {
                sb.append("+] ");
                sb.append(parameterTypes[i].getComponentType().getSimpleName());
                sb.append("  <- Vararg");
                sb.append("\n");
            } else {
                sb.append("] ");
                sb.append(parameterTypes[i].getSimpleName());
                sb.append("\n");
            }
        }
        return sb;
    }

    public void wrongTypeOfArgumentToReturn(InvocationOnMock invocationOnMock, String str, Class cls, int i) {
        throw new WrongTypeOfReturnValue(StringJoiner.join("The argument of type '" + cls.getSimpleName() + "' cannot be returned because the following ", "method should return the type '" + str + "'", " -> " + new MockUtil().getMockName(invocationOnMock.getMock()) + "." + invocationOnMock.getMethod().getName() + "()", "", "The reason for this error can be :", "1. The wanted argument position is incorrect.", "2. The answer is used on the wrong interaction.", "", "Position of the wanted argument is " + i + " and " + ((Object) possibleArgumentTypesOf(invocationOnMock)), "***", "However if you're still unsure why you're getting above error read on.", "Due to the nature of the syntax above problem might occur because:", "1. This exception *might* occur in wrongly written multi-threaded tests.", "   Please refer to Mockito FAQ on limitations of concurrency testing.", "2. A spy is stubbed using when(spy.foo()).then() syntax. It is safer to stub spies - ", "   - with doReturn|Throw() family of methods. More in javadocs for Mockito.spy() method.", ""));
    }
}