// Copyright 2000-2021 JetBrains s.r.o. Use of this source code is governed by the Apache 2.0 license that can be found in the LICENSE file.
package org.jetbrains.java.decompiler;

import net.fabricmc.fernflower.api.FabricJavadocStyle;
import net.fabricmc.fernflower.api.IFabricJavadocProvider;
import org.jetbrains.java.decompiler.main.extern.IFernflowerPreferences;
import org.jetbrains.java.decompiler.struct.StructClass;
import org.jetbrains.java.decompiler.struct.StructField;
import org.jetbrains.java.decompiler.struct.StructMethod;

import static org.jetbrains.java.decompiler.SingleClassesTestBase.TestDefinition.Version.*;

public class SingleClassesTest extends SingleClassesTestBase {
  @Override
  protected void registerAll() {
    registerSet("Default", this::registerDefault,
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.INCLUDE_ENTIRE_CLASSPATH, "0",
      IFernflowerPreferences.TERNARY_CONDITIONS, "1",
      IFernflowerPreferences.FORCE_JSR_INLINE, "1",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1",
      IFernflowerPreferences.DEBUG_MARKER_EXCEPTIONS, "1"
    );
    registerSet("Entire Classpath", this::registerEntireClassPath,
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.INCLUDE_ENTIRE_CLASSPATH, "1",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
    );
    registerSet("Java Runtime", this::registerJavaRuntime,
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.INCLUDE_JAVA_RUNTIME, "1",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
    );
    registerSet("Literals", this::registerLiterals,
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.LITERALS_AS_IS, "0",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
    );
    registerSet("Ternary Constant Simplification", this::registerTernaryConstantSimplification,
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.LITERALS_AS_IS, "0",
      IFernflowerPreferences.TERNARY_CONSTANT_SIMPLIFICATION, "1",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
    );
    registerSet("LVT", this::registerLVT,
      IFernflowerPreferences.DECOMPILE_INNER, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.DECOMPILE_GENERIC_SIGNATURES, "1",
      IFernflowerPreferences.ASCII_STRING_CHARACTERS, "1",
      IFernflowerPreferences.REMOVE_SYNTHETIC, "1",
      IFernflowerPreferences.REMOVE_BRIDGE, "1",
      IFernflowerPreferences.USE_DEBUG_VAR_NAMES, "1",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
    );
    registerSet("No LVT", this::registerNoLVT,
      IFernflowerPreferences.DECOMPILE_INNER, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.DECOMPILE_GENERIC_SIGNATURES, "1",
      IFernflowerPreferences.ASCII_STRING_CHARACTERS, "1",
      IFernflowerPreferences.REMOVE_SYNTHETIC, "1",
      IFernflowerPreferences.REMOVE_BRIDGE, "1",
      IFernflowerPreferences.USE_DEBUG_VAR_NAMES, "0",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
    );
    registerSet("Javadoc", () -> {
      register(JAVA_8, "TestJavadoc");
    }, IFabricJavadocProvider.PROPERTY_NAME, new IFabricJavadocProvider() {
      @Override
      public String getClassDoc(StructClass structClass) {
        return "Class javadoc for '" + structClass.qualifiedName + "'";
      }

      @Override
      public String getFieldDoc(StructClass structClass, StructField structField) {
        return "Field javadoc for '" + structField.getName() + "'";
      }

      @Override
      public String getMethodDoc(StructClass structClass, StructMethod structMethod) {
        return "Method javadoc for '" + structMethod.getName() + "'";
      }
    });
    registerSet("Markdown Javadoc", () -> {
      register(JAVA_8, "TestMarkdownJavadoc");
    }, IFabricJavadocProvider.PROPERTY_NAME, new IFabricJavadocProvider() {
      @Override
      public String getClassDoc(StructClass structClass) {
        return "Class javadoc for '" + structClass.qualifiedName + "'";
      }

      @Override
      public String getFieldDoc(StructClass structClass, StructField structField) {
        return "Field javadoc for '" + structField.getName() + "'";
      }

      @Override
      public String getMethodDoc(StructClass structClass, StructMethod structMethod) {
        return "Method javadoc for '" + structMethod.getName() + "'";
      }

      @Override
      public FabricJavadocStyle getClassJavadocStyle(StructClass structClass) {
        return FabricJavadocStyle.MARKDOWN;
      }
    });
    // TODO: converter renaming different on different platforms?
    registerSet("Renaming", () -> registerFailable(JAVA_8, "TestRenameEntities"),
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.INCLUDE_ENTIRE_CLASSPATH, "0",
      IFernflowerPreferences.RENAME_ENTITIES, "1",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
    );
    registerSet("Complex Condys", () -> register(JASM, "TestComplexCondy"),
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.INCLUDE_ENTIRE_CLASSPATH, "0",
      IFernflowerPreferences.DECOMPILE_COMPLEX_CONDYS, "1",
      IFernflowerPreferences.PREFERRED_LINE_LENGTH, "250",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
    );
    registerSet("Text Tokens", this::registerTextTokens,
      IFernflowerPreferences.DUMP_TEXT_TOKENS, "1",
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.INCLUDE_ENTIRE_CLASSPATH, "0",
      IFernflowerPreferences.TERNARY_CONDITIONS, "1",
      IFernflowerPreferences.FORCE_JSR_INLINE, "1",
      IFernflowerPreferences.PREFERRED_LINE_LENGTH, "120",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
    );
    registerSet("Synthetics Marking", this::registerSyntheticsMarking,
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.MARK_CORRESPONDING_SYNTHETICS, "1",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
      );
    registerSet("Lambda to Anonymous Class", this::registerLambdaToAnonymousClass,
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.INCLUDE_ENTIRE_CLASSPATH, "0",
      IFernflowerPreferences.TERNARY_CONDITIONS, "1",
      IFernflowerPreferences.FORCE_JSR_INLINE, "1",
      IFernflowerPreferences.LAMBDA_TO_ANONYMOUS_CLASS, "1",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1"
    );
    registerSet("Single method", this::registerSingleMethod,
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.INCLUDE_ENTIRE_CLASSPATH, "1",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1",
      IFernflowerPreferences.METHOD_TO_DECOMPILE, "test()V"
    );
    registerSet("Single method in inner class", this::registerSingleMethodInInnerClass,
      IFernflowerPreferences.BYTECODE_SOURCE_MAPPING, "1",
      IFernflowerPreferences.DUMP_ORIGINAL_LINES, "1",
      IFernflowerPreferences.DUMP_EXCEPTION_ON_ERROR, "0",
      IFernflowerPreferences.IGNORE_INVALID_BYTECODE, "1",
      IFernflowerPreferences.VERIFY_ANONYMOUS_CLASSES, "1",
      IFernflowerPreferences.INCLUDE_ENTIRE_CLASSPATH, "1",
      IFernflowerPreferences.VERIFY_PRE_POST_VARIABLE_MERGES, "1",
      IFernflowerPreferences.METHOD_TO_DECOMPILE, "pkg/TestSingleMethodInInnerClass$Inner.test()V"
    );
    // TODO: user renamer class test
  }

  private void registerDefault() {
    register(JAVA_8, "TestEnhancedForLoops");
    register(JAVA_8, "TestPrimitiveNarrowing");
    register(JAVA_8, "TestClassFields");
    register(JAVA_8, "TestInterfaceFields");
    register(JAVA_8, "TestClassLambda");
    // TODO: testLoopIpp eliminates loops that it should not!
    register(JAVA_8, "TestClassLoop");
    register(JAVA_8, "TestClassSwitch");
    register(JAVA_8, "TestClassVar");
    register(JAVA_8, "TestClassNestedInitializer");
    register(JAVA_8, "TestDeprecations");
    register(JAVA_8, "TestExtendsList");
    register(JAVA_8, "TestMethodParameters");
    register(JAVA_8, "TestMethodParametersAttr");
    register(JAVA_8, "TestCodeConstructs");
    register(JAVA_8, "TestConstants");
    register(JAVA_8, "TestEnum");
    register(JAVA_8, "TestDebugSymbols");
    registerRaw(CUSTOM, "InvalidMethodSignature").setExpectedFileName("i.java");
    register(JAVA_8, "TestAnonymousClassConstructor");
    register(JAVA_8, "TestInnerClassConstructor");
    register(CUSTOM, "v11/TestInnerClassConstructor");
    register(JAVA_8, "TestTryCatchFinally");
    register(JAVA_8, "TestTryCatchThrowable");
    register(JAVA_8, "TestTryFinally");
    register(JAVA_8, "TestTryFinallyMarkerExceptions");
    register(JAVA_8, "TestTryFinallyMarkerExceptionsInvalid");
    register(JAVA_8, "TestAmbiguousCall");
    register(JAVA_8, "TestSynchronizedMapping");
    register(JAVA_8, "TestAbstractMethods");
    register(JAVA_8, "TestLocalClass");
    register(JAVA_8, "TestChainedCFG");
    register(JAVA_8, "TestInnerLocal");
    register(JAVA_8, "TestInnerSignature");
    register(JAVA_8, "TestParameterizedTypes");
    // TODO: char ternary is printed as ints in testCharTernary
    register(JAVA_8, "TestStringConcat");
    register(JAVA_9, "TestJava9StringConcat");
    registerRaw(JAVA_9, "module-info");
    register(JAVA_11, "TestJava11StringConcat");
    register(JAVA_8, "TestMethodReferenceSameName");
    register(JAVA_8, "TestMethodReferenceLetterClass");
    register(JAVA_8, "TestConstructorReference");
    register(JAVA_8, "TestMemberAnnotations");
    register(JAVA_8, "MoreAnnotations");
    register(JAVA_8, "TypeAnnotations");
    register(JAVA_8, "TestStaticNameClash");
    register(JAVA_8, "TestExtendingSubclass");
    register(JAVA_8, "TestSyntheticAccess");
    register(KOTLIN, "TestIllegalVarName");
    register(JAVA_8, "TestIffSimplification");
    // TODO: test8 fails to decompile, test9 is not resugared, increment is moved into the assert in test10
    register(JAVA_8, "TestAsserts");
    register(JAVA_8, "TestLocalsNames");
    register(JAVA_8, "TestAnonymousParamNames");
    register(JAVA_8, "TestAccessReplace");
    register(JAVA_8, "TestStringLiterals");

    register(JAVA_8, "TestClashName", "SharedName1",
      "SharedName2", "SharedName3", "SharedName4", "NonSharedName",
      "TestClashNameParent", "ext/TestClashNameParent", "TestClashNameIface", "ext/TestClashNameIface");
    register(JAVA_8, "TestSwitchOnEnum");
    register(JAVA_8, "TestSwitchOnStrings");
    register(JAVA_8, "TestLambdaParams");
    register(JAVA_8, "TestInterfaceMethods");
    register(JAVA_8, "TestConstType");
    register(JASM, "TestPop2OneDoublePop2");
    register(JASM, "TestPop2OneLongPop2");
    register(JASM, "TestPop2TwoIntPop2");
    register(JASM, "TestPop2TwoIntTwoPop");
    register(JAVA_8, "TestSuperInner", "TestSuperInnerBase");
    register(JASM, "TestMissingConstructorCallGood");
    register(JASM, "TestMissingConstructorCallBad");
    // TODO: this doesn't compile
    register(JASM, "TestOldECJInner");
    register(JASM, "TestRecursiveLambda");
    register(JAVA_8, "TestEmptyBlocks");
    register(JAVA_8, "TestInvertedFloatComparison");
    register(JAVA_8, "TestPrivateEmptyConstructor");
    register(JAVA_8, "TestQualifiedNew");
    register(KOTLIN, "TestSynchronizedUnprotected");
    register(JAVA_8, "TestInterfaceSuper");
    register(JASM, "TestFieldSingleAccess");
    register(JAVA_8, "package-info");

    register(JAVA_8, "TestInner2");
    register(JAVA_8, "TestInUse");

    register(GROOVY, "TestGroovyClass");
    register(GROOVY, "TestGroovyFinallyBlockVariableUse");
    // TODO: parsing failure
    register(GROOVY, "TestGroovyFinallyThrow");
    // TODO: var in finally got split
    register(GROOVY, "TestGroovyFinallyVarDef");
    register(GROOVY, "TestGroovyTrait");
    register(GROOVY, "TestGroovyTryCatch");
    register(GROOVY, "TestGroovyTryCatchFinally");
    register(GROOVY, "TestGroovyTryFinally");
    register(GROOVY, "TestGroovyTryLoopReturnFinally");
    register(GROOVY, "TestGroovyTryLoopSimpleFinally");
    register(GROOVY, "TestGroovyTryReturn");
    register(GROOVY, "TestGroovyTrySplit");
    register(JAVA_8, "TestPrivateClasses");
    register(KOTLIN, "TestSuspendLambdaKt");
    register(KOTLIN, "TestRunSuspend");
    register(JAVA_8, "TestGenericArgs");
    register(JAVA_16, "TestRecordEmpty");
    register(JAVA_16, "TestRecordSimple");
    register(JAVA_16, "TestRecordVararg");
    register(JAVA_16, "TestRecordGenericVararg");
    register(JAVA_16, "TestRecordAnno");
    register(JAVA_16, "TestRecordBig");
    register(JAVA_16, "TestRecordGenericSuperclass");
    register(JAVA_8, "TestMultiCast");
    // TODO: some tests don't have proper if else chains
    register(JAVA_8, "TestComplexIfElseChain");
    register(JAVA_8, "TestNestedLambdas");
    register(JAVA_8, "TestSwitchAssign");
    register(JAVA_8, "TestSwitchReturn");
    register(JAVA_8, "TestWhileCondition");
    register(JAVA_8, "TestLocalScopes");
    register(JAVA_8, "TestInterfaceSubclass");
    register(JAVA_8, "TestGenericStatic");
    register(JAVA_8, "TestAssignmentInLoop");
    register(JAVA_8, "TestArrays");
    register(JAVA_8, "TestArrayForeach");
    register(JAVA_8, "TestArrayInitializations");
    register(JAVA_8, "TestTernaryCall");
    register(JAVA_8, "TestAnonymousObject");
    register(JAVA_8, "TestArrayAssignmentEquals");
    register(JAVA_8, "TestArrayCopy");
    register(JAVA_8, "TestArrayDoWhile");
    register(JAVA_8_NODEBUG, "TestArrayNull1");
    register(JAVA_8_NODEBUG, "TestArrayNull2");
    register(JAVA_8, "TestArrayNullAccess");
    register(JAVA_8, "TestArrayTernary");
    // TODO: Do while loops become standard while loops, and creates incorrect short-circuiting
    register(JAVA_8, "TestAssignmentInDoWhile");
    register(JAVA_8, "TestBooleanAssignment");
    register(JAVA_8, "TestCastObjectToPrimitive");
    register(JAVA_8, "TestCastPrimitiveToObject");
    register(JAVA_8, "TestDoWhileTrue");
    register(JAVA_8, "TestExtraClass");
    register(JAVA_8, "TestGenericMapInput");
    register(JAVA_8, "TestInlineAssignments");
    // TODO: Cast of (Func) is removed
    register(JAVA_8, "TestInterfaceLambdaCast");
    register(JAVA_8, "TestLocalScopeClash");
    register(JAVA_8, "TestMultiBoolean");
    register(JAVA_8, "TestNestedFor");
    register(JAVA_8, "TestNestedLoops2");
    register(JAVA_8, "TestOverloadedNull");
    register(JAVA_8, "TestReturnIf");
    // TODO: Shift equals is broken, and bitwise should be x & (x >> 2)
    register(JAVA_8, "TestShiftAssignmentInCall");
    register(JAVA_8, "TestSplitColorComponents");
    register(JAVA_8, "TestStaticBlockNull");
    register(JAVA_8, "TestStringLiteral");
    register(JAVA_8, "TestSwitchStringHashcodeCollision");
    register(JAVA_8, "TestSynchronized");
    register(JAVA_8, "TestSynchronizedLoop");
    register(JAVA_8, "TestSynchronizedTry");
    register(JAVA_8, "TestSynchronizedThrow");
    register(JAVA_8, "TestSynchronizeNull");
    // derived from: IDEA-180373
    register(JAVA_8, "TestSynchronizedTrySharing");
    register(JAVA_8, "TestWhileIterator");
    register(JAVA_8, "TestReturnTernaryChar");
    register(JAVA_8, "TestCompoundAssignment");
    register(JAVA_8, "TestInfiniteLoop");
    register(JAVA_8, "TestIfLoop");
    // Be careful when touching this class file, your IDE might freeze
    register(JASM, "TestInheritanceChainCycle");
    register(JAVA_16, "TestRecordEmptyConstructor");
    register(JAVA_16, "TestRecordInner");
    register(JAVA_16, "TestRecordMixup");
    register(JAVA_8, "TestMultiAssignmentInStaticBlock");
    register(JAVA_8, "TestMultiAssignmentInDynamicBlock");
    register(JAVA_8, "TestNextGaussian");
    register(JAVA_8, "TestLongMethodDeclaration");
    register(JAVA_8, "TestLongMethodInvocation");
    register(JAVA_8, "TestBinaryOperationWrapping");
    register(JAVA_8, "TestBlankLinesSpaces");
    register(JAVA_8, "TestLoopBreak");
    register(JAVA_8, "TestLoopBreak2");
    register(JAVA_8, "TestSimpleWhile");
    register(JAVA_8, "TestLoopBreakException");

    register(JAVA_8, "TestWhileTernary1");
    register(JAVA_8, "TestWhileTernary2");
    register(JAVA_8, "TestWhileTernaryFake");
    register(JAVA_8, "TestWhileTernary3");
    register(JAVA_8, "TestWhileTernary4");
    register(JAVA_8, "TestWhileTernary5");
    register(JAVA_8, "TestWhileTernary6");
    register(JAVA_8, "TestWhileTernary7");
    register(JAVA_8, "TestWhileTernary8");
    register(JAVA_8, "TestWhileTernary9");
    register(JAVA_8, "TestWhileTernary10");

    // TODO: multiple problems with ++/--
    register(JAVA_8, "TestOperatorPrecedence");
    register(JAVA_8, "TestMultipleStaticBlocks");
    register(JAVA_8, "TestTrySynchronized");
    register(JASM, "TestEnumStaticField");
    register(JASM, "TestEnumStaticField2");
    // Noted to say this would produce different code each time but it does not from testing
    register(JASM, "TestIrreducible");
    register(JAVA_8, "TestForContinue");
    // TODO: this needs a flat statement structure
    register(JAVA_8, "TestExceptionElse");
    register(JAVA_8, "TestGenericCasts");
    register(JAVA_8, "TestNativeMethods");
    register(JAVA_8, "TestThrowLoop");
    register(JAVA_8, "TestShiftLoop");
    register(JASM, "TestDoubleCast");
    register(JASM, "TestDoublePopAfterJump");
    register(JAVA_16, "TestLocalEnum");
    register(JAVA_16, "TestLocalInterface");
    register(JAVA_16, "TestLocalRecord");
    register(JAVA_9, "TestPrivateInterfaceMethod");

    register(JAVA_16, "TestAssignmentSwitchExpression1");
    register(JAVA_16, "TestAssignmentSwitchExpression2");
    register(JAVA_16, "TestAssignmentSwitchExpression3");
    register(JAVA_16, "TestAssignmentSwitchExpression4");
    register(JAVA_16, "TestAssignmentSwitchExpression5");
    register(JAVA_16, "TestAssignmentSwitchExpression6");
    register(JAVA_16, "TestAssignmentSwitchExpression7");

    register(JAVA_16, "TestBooleanSwitchExpression1");
    register(JAVA_16, "TestBooleanSwitchExpression2");
    register(JAVA_16, "TestBooleanSwitchExpression3");
    register(JAVA_16, "TestBooleanSwitchExpression4");
    register(JAVA_16, "TestBooleanSwitchExpression5");

    register(JAVA_16, "TestInlineSwitchExpression1", "ext/Direction");
    register(JAVA_16, "TestInlineSwitchExpression2");
    register(JAVA_16, "TestInlineSwitchExpression3", "ext/Direction");
    register(JAVA_16, "TestInlineSwitchExpression4");
    register(JAVA_16, "TestInlineSwitchExpression5");
    register(JAVA_16, "TestInlineSwitchExpression6");
    register(JAVA_16, "TestInlineSwitchExpression7");

    register(JAVA_16, "TestReturnSwitchExpression1");
    register(JAVA_16, "TestReturnSwitchExpression2");
    register(JAVA_16, "TestReturnSwitchExpression3");
    register(JAVA_16, "TestReturnSwitchExpression4");
    register(JAVA_16, "TestReturnSwitchExpression5");
    register(JAVA_16, "TestSwitchExprString1");

    register(JAVA_16, "TestConstructorSwitchExpression1");
    register(JAVA_16, "TestConstructorSwitchExpression2");
    register(JAVA_16, "TestAssertSwitchExpression");
    register(JAVA_16, "TestSwitchExpressionFallthrough1");
    register(JAVA_16, "TestConstructorSwitchExpression3");
    register(JAVA_16, "TestSwitchExpressionPPMM");
    register(JAVA_16, "TestSwitchExpressionNested1");
    register(JAVA_16, "TestSwitchExprInvoc");
    // TODO: Wrong variable analysis
    register(JAVA_16, "TestSwitchExpressionAssignmentOrder");

    register(JAVA_16, "TestAccidentalSwitchExpression");

    register(JAVA_16_PREVIEW, "TestSealedClasses");
    register(JAVA_16_PREVIEW, "PermittedSubClassA", "TestSealedClasses");
    register(JAVA_16_PREVIEW, "PermittedSubClassB", "PermittedSubClassA", "TestSealedClasses");
    register(JAVA_16_PREVIEW, "TestSealedInterfaces");
    register(JAVA_16_PREVIEW, "PermittedSubInterfaceA", "TestSealedInterfaces");
    register(JAVA_16_PREVIEW, "PermittedSubInterfaceB", "PermittedSubInterfaceA", "TestSealedInterfaces");
    register(JAVA_16_PREVIEW, "PermittedSubClassC", "TestSealedInterfaces");
    register(JAVA_16_PREVIEW, "PermittedSubClassD", "PermittedSubClassC", "TestSealedInterfaces");
    register(JAVA_16_PREVIEW, "PermittedSubClassE", "TestSealedInterfaces");

    register(JAVA_8_NODEBUG, "TestDuplicateLocals");
    register(CUSTOM, "TestConflictingLvtNamer"); // Generated by compiling, stripping LVT, and then remapping with tiny-remapper

    register(JAVA_8, "TestMethodHandles");
    register(JAVA_9, "TestVarHandles");
    // TODO: fix duplicate naming, propagate renames to all method calls
    register(JASM, "TestIllegalMethodNames");
    register(JAVA_8, "TestSwitchOnlyDefault");
    register(JAVA_8, "TestSwitchEmpty");
    register(JAVA_8, "TestSwitchDefaultBefore");
    register(JAVA_8_NODEBUG, "TestIterationOverGenericsWithoutLvt");
    register(JAVA_8_NODEBUG, "TestIterationOverGenericsWithoutLvt1");

    // TODO: fix removed assignments, and ternaries not being simplified
    register(JAVA_8, "TestNestedTernaryAssign");
    register(JAVA_8, "TestNestedTernaryCondition");

    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching1");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching2");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching3");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching4");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching5");
    // null labels fall under Pattern Matching for Switch
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching6", "ext/Direction");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching7");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching8");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching9");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching10");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching11");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching12");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching13");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching14");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching15");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching16");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching17");
    // TODO: invalid switch set
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching18");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching19");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching20");
    // TODO: wrong variables are being used
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching21");
    // TODO: incorrect fallthrough in test2, test2Null and testNonPattern
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatching22");

    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingLoop");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingInstanceof1");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingInstanceof2");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingInstanceof3");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingInstanceof4");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingReturn1");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingReturn2");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingConstructor1");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingConstructor2");
    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingWithNull");

    register(JAVA_17_PREVIEW, "TestSwitchPatternMatchingFuzz1");

    register(JASM, "TestCondy");
    register(JASM, "TestBackwardsExceptionHandler");
    register(JASM, "TestLeakyMethod");
    // TODO: issue #164: produces `for (var1 : var1)`
    //   seems to be caused by variable merging
    register(JASM, "TestSelfIterableLoop");

    register(JAVA_8, "TestStaticInit");
    register(JAVA_8_NODEBUG, "TestDoubleNestedClass");
    register(JAVA_8, "TestDuplicateSwitchLocals");

    register(JAVA_8, "TestIfTernary1");
    register(JAVA_8, "TestIfTernary2");
    register(JAVA_8, "TestIfTernary3");
    register(JAVA_8, "TestIfTernaryReturn");
    register(JAVA_8, "TestIfElseTernary1");

    register(JAVA_17, "TestIfTernary1J17");
    register(JAVA_17, "TestIfElseTernary1J17");

    register(JAVA_8, "TestSimpleIf");
    register(JAVA_8, "TestInlineNoSuccessor");

    register(JAVA_8, "TestEnumArrayStaticInit");

    register(JAVA_16, "TestAssertJ16");

    register(JAVA_8, "TestSynchronizedTernary");

    register(JAVA_8, "TestUnicodeIdentifiers");
    register(JAVA_8, "TestDoubleBraceInitializers");

    register(JAVA_8, "TestPPMM");
    register(JAVA_8, "TestPPMMByte");
    register(JAVA_8, "TestPPMMLong");
    register(JAVA_8, "TestPPMMBoxed");
    register(JAVA_8, "TestPPMMOnObjectField");
    register(JAVA_8, "TestPPMMOnStaticField");
    register(JAVA_8, "TestPPMMPhi");
    register(JAVA_17, "TestImplicitlySealedEnum");
    register(JAVA_16, "TestTextBlocks");
    registerRaw(CUSTOM, "Java14Test"); // Used from CFR
    registerRaw(CUSTOM, "JsHurt"); // Used from CFR
    registerRaw(CUSTOM, "TestJsr");
    // TODO: Returns not processing properly
    registerRaw(CUSTOM, "TestJsr2");
    register(JAVA_8, "TestOverrideIndirect");
    // INN resugaring is now in a separate plugin, so this produces intentionally "bad" output
    registerRaw(CUSTOM, "TestIdeaNotNull");
    registerRaw(CUSTOM, "TestHotjava");
    registerRaw(CUSTOM, "TestJava1Synchronized");
    register(JAVA_8, "TestLabeledBreaks");
    register(JAVA_8, "TestLabeledBlockInConstructor");
    // TODO: test9&10- for loop not created, loop extractor needs another pass
    register(JAVA_8, "TestSwitchLoop");
    // TODO: cases are reordered in test4, so other values fall through into the throw
    register(JAVA_8, "TestSwitchFinally");
    // TODO: look at underlying issue with finally and loops here
    // TODO: test5 variable usage in finally block is incorrect, <unknown> variable
    register(JAVA_8, "TestLoopFinally");
    // TODO: #162 produces a `(<unknown>)` cast between 2 booleans
    register(JAVA_8, "TestUnknownCast");
    // TODO: local classes not being put in the right spots
    register(JAVA_8, "TestLocalClassesSwitch"); // Adapted from CFR
    // TODO: return not condensed properly and throw is not put into finally
    register(JAVA_8, "TestFinallyThrow");
    // TODO: this code would be cleaner if return and continue were used instead of inverting the float comparison
    register(JAVA_8, "TestFloatInvertedIfConditionEarlyExit");
    register(JAVA_8, "TestWhile1");
    registerRaw(CUSTOM, "TestEclipseSwitchEnum");
    registerRaw(CUSTOM, "TestEclipseSwitchString");
    registerRaw(CUSTOM, "TestEclipseSwitchString2");
    registerRaw(CUSTOM, "TestEclipseSwitchStringOnField");
    registerRaw(CUSTOM, "TestStringConcatJ19");
    register(JAVA_8, "TestNestedAnonymousClass");
    // TODO: ppmm not created in test4-5
    register(JAVA_8, "TestPPMMLoop");
    // TODO: ppmm not created
    register(JAVA_8, "TestPPMMIf");
    // TODO: loops not eliminated properly, foreach not created
    register(JAVA_8, "TestForeachMultipleLoops");
    register(JAVA_8, "TestLoopBreak3");
    register(JAVA_8, "TestDoWhileMerge");
    register(JAVA_8, "TestTernaryReturn");
    register(JAVA_8, "TestArrayAssign");
    register(JASM, "TestGoto");
    register(JAVA_8, "TestLambdaQualified");
    register(JAVA_16, "TestTernaryReturn2");
    register(JAVA_8, "TestGenericMap");
    register(JAVA_8, "TestArrayNewAccess");
    register(JAVA_8, "TestAnnotationFormatting");
    register(JAVA_8, "TestConstructorInvoc");
    register(JAVA_8, "TestInterfaceNullInvoc");
    // TODO: extraneous casts
    register(JAVA_8, "TestUnionTypeAssign");
    register(JAVA_8, "TestGenericsInvocUnchecked");
    register(JAVA_8, "TestGenericSuperCast");
    register(JAVA_8, "TestLocalVariableMerge");
    register(JAVA_8, "TestLocalVariableMergeSwitch");
    register(JAVA_8, "TestLoopBreak4");
    register(JAVA_17, "TestDoubleBraceInitializersJ17");
    // TODO: code doesn't compile (redeclares variable)
    register(JAVA_17, "TestDuplicateAssignmentInSwitchExpr");
    register(JAVA_8, "TestLoopMerging2");
    register(JAVA_8, "TestAssertConst");
    register(JAVA_8, "TestLambdaLocalCapture");
    register(JAVA_8, "TestArrayFieldAccess");
    register(JAVA_8, "TestArrayPPMM");
    register(JAVA_8, "TestArrayPPMM1");
    register(JAVA_8, "TestDoubleAdd");
    register(JAVA_8, "TestTempAssign");
    register(JAVA_8, "TestArrayFieldAccess1");
    register(JAVA_8, "TestPPMMMath");
    register(JASM, "TestSwapException");
    register(KOTLIN, "TestKotlinEnumWhen");
    // TODO: causes invalid stack var simplification
    register(JAVA_8, "TestSynchronizedTryReturn");
    register(JAVA_8, "TestWhileConditionTernary");

    register(JAVA_17, "TestDefiniteAssignment");

    register(JAVA_8_NODEBUG, "TestNoUse");
    register(JAVA_8_NODEBUG, "TestTryReturnNoDebug");
    register(JAVA_8, "TestArrayAssign2");
    register(JAVA_8, "TestTryLoopNoCatch");
    // TODO: cast is missing
    register(JAVA_8, "TestCollectionItr");
    // TODO: missing qualifier on generic
    register(JAVA_8, "TestListEquals");
    register(JAVA_8, "TestIfElseSwitch");
    register(JAVA_8, "TestInstanceStaticInvoke");
    register(JAVA_8, "TestFinallyBlockVariableUse");
    register(JAVA_8, "TestIntBoolMerge");
    register(JAVA_8_NODEBUG, "TestIntBoolMergeNoDebug");
    register(JAVA_8, "TestInnerClassGeneric");
    // TODO: array access not simplified
    register(JAVA_8, "TestArrayFieldAccess2");
    register(JAVA_8, "TestNestedArrayPP");
    // TODO: variable stores completely ignored due to variable merging
    //   now is fixed by verify variable merges
    //   seems also is a bug in stack vars processing, disable main loop stackvars to replicate
    register(JAVA_8_NODEBUG, "TestCompoundAssignmentReplace");

    // TODO: types are merged; issue #574
    register(JAVA_8, "TestSharedVarIndex");

    // NOTE: regular fernflower fails to merge the variables here, leading to incorrect results in both
    //  Derived from IDEA-291806
    // TODO: test2 now successfully triggers the bug in Vineflower
    register(JAVA_8, "TestTryVar");
    register(JAVA_8_NODEBUG, "TestTryVarNoDebug");
    register(JAVA_8, "TestFloatOrderOfOperations");
    // TODO: not simplifying to `+=`
    register(JAVA_8, "TestMixedCompoundAssignment");
    register(JAVA_8, "TestForeachVardef");
    register(JAVA_8, "TestGenericStaticCall");
    // TODO: Assert is bundled into the loop header
    register(JAVA_8, "TestAssertMerge");
    register(JAVA_8, "TestTernaryAssign");
    register(JAVA_8, "TestLoopReturn");
    // TODO: var is used before it's defined, and it's not correct
    register(JAVA_8, "TestForCyclicVarDef");
    // TODO: merging of trycatch incorrect
    register(JAVA_8, "TestTryCatchNested");
    register(JAVA_8, "TestTryCatchNoIncrement"); // Issue #568
    register(JAVA_8, "TestSwitchTernary");
    register(JAVA_8, "TestBooleanExpressions");
    register(JAVA_8, "TestObjectBitwise");
    register(JAVA_17, "TestSealedFinal", "SealedInterface");
    register(JAVA_17, "TestSealedRecord", "SealedInterface");
    // TODO: empty switch leaves behind a synthetic field access
    register(JAVA_8, "TestEnumSwitchEmpty");
    // TODO: resugar "constructor references" for array creation
    register(JAVA_8, "TestArrayConstructorReference");

    // TODO: when in different classes, these two decompile incorrectly to super(outer, s)
    register(JAVA_8, "TestInnerClassExtend");
    register(JAVA_8, "TestInnerClassReference", "ext/SomeOuterClass", "ext/SomeOuterClass$SomeInner");
    register(JAVA_17, "TestInnerClassExtendJ17");

    // TODO: include scala stdlibs to avoid "import scala.runtime.ScalaRunTime."
    // this occurs in the plugin's "decompile scala to java" action too
    register(SCALA, "TestCaseClasses", "Option1", "Option1$", "Option2", "Option2$", "Option3", "Option3$", "EnumLike", "EnumLike$");
    register(SCALA, "TestObject", "TestObject$");
    register(SCALA, "TestCompanionObject", "TestCompanionObject$");
    // TODO: foreach array index increment is added into default branch of switch statement
    // TODO: clashing names processor wrongly uses catch's vars in try block
    register(JAVA_8, "TestForeachMultiDimensionalArray");
    // TODO: incorrect placement of yield
    register(JAVA_17_PREVIEW, "TestUnknownCastJ17");
    // TODO: These variables shouldn't be merged, and should be split because each version is used once and has a different type use
    register(JAVA_8_NODEBUG, "TestVarIndex");
    register(JAVA_8, "TestStaticIterator");
    register(JAVA_16, "TestPatternMatchingInline");
    register(JAVA_16, "TestPatternMatchingCompoundBool");
    // TODO: makes spurious var10002 for some reason
    register(JAVA_8, "TestStackCastParam");
    register(JAVA_8, "TestObjectPhi");
    register(JASM, "TestMethodParamsNoLvt");
    register(JAVA_8, "TestPrimitiveTypeClasses");
    register(JAVA_17, "TestVarRedef");
    register(JAVA_17, "TestDoubleForeach");
    register(JAVA_8, "TestVarMergeSupertype");
    register(JAVA_8, "TestAmbiguousArraylen");
    register(JAVA_17, "TestSwitchDefaultCaseReturn");
    register(JAVA_17, "TestSingleCaseStrSwitch");
    register(JAVA_16, "TestIfPatternMatchMethod");
    register(JAVA_16, "TestPatternMatchingInvoke");
    // TODO: Param type information is lost for lambdas where a more specific type is not required by the context
    register(JAVA_8, "TestLambdaParamTypes");
    register(JAVA_8, "TestGenericComparison");
    register(JAVA_8, "TestStaticBlockFinalField");
    register(JAVA_8, "TestWhileLambda");
    register(JAVA_8, "TestTrySplit");
    register(JAVA_8, "TestWhileForeach");
    register(JAVA_21, "TestRecordPatterns1");
    register(JAVA_21, "TestRecordPatterns2");
    register(JAVA_21, "TestRecordPatterns3");
    register(JAVA_21, "TestRecordPatterns4");
    register(JAVA_21, "TestRecordPatterns5");
    register(JAVA_21, "TestRecordPatterns6");
    register(JAVA_21, "TestRecordPatterns7");
    // TODO: parsing failure
    register(JAVA_21, "TestRecordPatterns8");
    register(JAVA_21, "TestRecordPatterns9");
    register(JAVA_21_PREVIEW, "TestStrProcessor");
    register(JAVA_21_PREVIEW, "TestRawProcessor");
    register(JAVA_21_PREVIEW, "TestFmtProcessor");
    register(JAVA_21_PREVIEW, "TestCustomProcessor");
    register(JAVA_16, "TestMissingLambdaBody");
    register(JAVA_25, "TestUnnamedVar1");
    register(JAVA_25, "TestRecordPatterns1J25");
    register(JAVA_25, "TestSwitchPatternMatchingJ25");
    register(JAVA_8, "TestNumberCasts");
    // TODO: Disambiguate only the required parameters
    register(JAVA_8, "TestNumberDisambiguation");
    // TODO: Dangling unboxing calls are still elided; issue #575
    register(JAVA_8, "TestDanglingBoxingCall");
    register(JAVA_21, "TestSwitchOnEnumJ21", "ext/TestEnum2");
    // Test switch-on-enum decompilation when enum does not exist in the classpath
    registerRaw(CUSTOM, "TestSwitchOnEnumWithoutEnumJ21");
    register(JAVA_21, "TestSwitchSimpleMultiLine");
    register(JAVA_21, "TestInnerClassesJ21");
    register(JAVA_21, "TestInnerClasses2J21");
    register(JAVA_21, "TestInnerClasses3J21");
    register(JAVA_21, "TestInnerClasses4J21");
    register(JAVA_8, "TestInnerClassesJ8");
    register(JAVA_8, "TestSwitchInTry");
    register(JAVA_21, "TestSwitchPatternMatchingJ21");
    register(JAVA_21, "TestCastIntersectionJ21");
    register(JAVA_16, "TestRecordLocal");
    register(JAVA_8, "TestAnonymousClassToLambda");
    register(JAVA_17, "TestPatternMatchingLoops");
    register(JAVA_8, "TestBoxingSuperclass");
    register(JAVA_8, "TestLVTReassignment");
    register(JAVA_8, "TestCatchVariable");
    register(JAVA_8, "TestExtraneousImports");
    register(JAVA_17, "TestSwitchOnEnumFake");
    register(JAVA_16, "TestSwitchExpressionReturnType");
    register(JAVA_8, "TestGenericMapping");
    register(JAVA_8, "TestNestedGenerics1");
    register(JAVA_11, "TestNestedGenerics2");

    registerRaw(CUSTOM, "TestCorruptedSignatures").setExpectedFileName("Signatures.java");

    register(JAVA_8, "TestWhileLoopPromotion");

    register(JAVA_21, "TestTypeAnnotations");
    register(JAVA_8, "TestCatchClashing");
    register(JAVA_8_NODEBUG, "TestLVTReassignmentNoDebug");
    register(JAVA_8, "TestMultiException");

    // TODO: testReturnTernaryComplex is not the most ideal form of the statement (pattern matching bool not distribution)
    // TODO: test against generics?
    // TODO: <unknown> variable type, sforms validation error in testInvertedLoop
    register(JAVA_16, "TestPatternMatching");
    register(JAVA_16, "TestPatternMatchingFake");
    register(JAVA_16, "TestPatternMatchingFakeLoops");
    register(JAVA_16, "TestPatternMatchingFakeLoopsInverted");
    register(JAVA_16, "TestPatternMatchingFakeNew");
    register(JAVA_16, "TestPatternMatchingMerge");
    register(JAVA_16, "TestPatternMatchingStatic");
    // TODO: local variables aren't merged properly, bring out of nodebug when they are
    register(JAVA_16_NODEBUG, "TestPatternMatchingAssign");
    register(JAVA_16, "TestPatternMatchingLocalCapture");
    register(JAVA_16, "TestPatternMatchingReturn");

    register(JAVA_17, "TestPatternMatching17");
    register(JAVA_17, "TestPatternMatching17Fake");
    register(JAVA_17, "TestPatternMatching17FakeLoops");
    register(JAVA_17, "TestPatternMatching17FakeLoopsInverted");
    register(JAVA_17, "TestPatternMatching17FakeNew");
    register(JAVA_17, "TestPatternMatching17AlreadyUsed");
    register(JAVA_17, "TestPatternMatchingInteger");

    register(JAVA_8, "TestTryLoop");
    register(JAVA_8, "TestTryLoop2");
    register(JAVA_8, "TestTryLoopRecompile");
    register(JAVA_8, "TestTryLoopSimpleFinally");
    register(JAVA_8, "TestTryLoopReturnFinally");
    register(JASM, "TestNumberCompareToBoolean");

    // TODO: this.ref() turned into rec$
    register(JAVA_21, "TestMethodReferenceJ21", "ext/RefsExt");
    register(JAVA_25, "TestMethodReferenceJ25", "ext/RefsExt");

    register(JAVA_16_NODEBUG, "TestObjectLambda");
    register(JAVA_25, "TestAnonymousClassJ25");
    register(JAVA_25, "TestAssertInterface1");
    register(JAVA_25, "TestAssertInterface2");
    register(JAVA_25, "TestAssertInterface3");
    register(JAVA_25, "TestAssertsEnabled");
    register(JAVA_8, "TestFloatPiAdd");
    register(JAVA_25, "TestAssertPatternMatching");
    // TODO: incorrect var splitting!
    register(JAVA_8, "TestFinallyVarDef");
    // TODO: fails to decompile
    register(JAVA_25, "TestPatternMatchSwitchString");
    register(JAVA_16, "TestPatternMatchingVariableScope");

    register(JAVA_17, "TestStringSwitchTypes");

    // TODO: Fix issue #543
    register(JAVA_8, "TestForEachInSwitch");

    register(JAVA_16, "TestSwitchExpressionIfBlocks");

    // TODO: String type info is lost; does not recompile; issue #573
    register(JAVA_8_NODEBUG, "TestStringConcatObjectAppend");
    register(JAVA_25, "TestStringConcatObjectAppendJ25");

    register(JAVA_25, "/TestCompactSourceFile");
    register(JAVA_25, "/TestCompactSourceFileArgs");
    register(JAVA_25, "/TestCompactSourceFileOtherMembers");
    register(JAVA_25, "/TestCompactSourceFileOtherMembersStatic");
    register(JAVA_8_NODEBUG, "TestByteArrayMerge");
    register(JAVA_8_NODEBUG, "TestByteVarIntMerge");
    register(JAVA_8, "TestFloatDupStoreTernary");
    register(JAVA_16, "TestRecordFakeSyntheticConstructor");

    // TODO: Couldn't be decompiled
    register(JAVA_17, "TestWhileAfterStringSwitch");
    // TODO: Couldn't be decompiled
    register(JAVA_11, "TestTryWithResourcesReturnFinallyDecrement");
    // TODO: parsing failure!
    register(JAVA_8, "TestTryInFinally");
    // TODO: while loops with constant false condition are not allowed in java
    register(JAVA_8, "TestConstantTernaryInLoopCondition");
    // TODO: (Object) cast on the boxed constant is dropped, so instanceof is applied to a primitive; same for locals that are inlined
    register(JAVA_17, "TestInstanceofBoxedConstant");
    // TODO: Illegal but correct break added
    register(JAVA_21, "TestPatternSwitchContinue");
    // TODO: Weird var issue?
    register(JAVA_16, "TestCompoundAssignmentInLoopSwitch");
    // TODO: loop in finally loses its exit and becomes infinite
    register(JAVA_11, "TestLoopInFinally");
    // TODO: variable assigned in two cases is declared in both; switch (0) becomes switch (false) in testPatternSwitch
    register(JAVA_21, "TestSwitchCaseAssignments");
    // TODO: assignment in the try goes to an undeclared variable
    register(JAVA_16, "TestAssignmentInTryDeclaration");
    // TODO: empty switch doesn't constrain type of selector
    register(JAVA_8, "TestSwitchConstantNoCases");
    // TODO: break added after the finally that continues
    register(JAVA_8, "TestBreakAfterFinallyContinue");
    // TODO: scope issues
    register(JAVA_8, "TestCodeMovedOutOfScope");
    // TODO: Various issues with variables being merged
    register(JAVA_8, "TestSlotSharedVariables");
    // TODO: switch statement turned into an invalid switch expression
    register(JAVA_21, "TestSwitchStatementAsExpression");
    // TODO: code after the switch is moved into a new default, declaring the variable twice
    register(JAVA_21, "TestCodeAfterSwitchInDefault");
    // TODO: case ending in break is merged into the next case, falling through into a pattern
    register(JAVA_21, "TestPatternSwitchBreakMerged");
    // TODO: case null is moved so that a case falls through into a pattern
    register(JAVA_21, "TestPatternSwitchNullReordered");
    // TODO: break in the finally becomes <unknown>; output is inconsistent between runs (see _1.dec)
    register(JAVA_8, "TestBreakInFinallyInSwitch");
    // TODO: unused concat is left as invalid
    register(JAVA_11, "TestUnusedTernaryConcat");
    // TODO: Fails to decompile: "No common supertype for ternary expression"
    register(JAVA_8, "TestWideTernaryPreIncrement");
    // TODO: binding is printed in place of the type and the operand is inlined
    register(JAVA_16, "TestPatternInstanceofInitializerBeforeLoop");
    // TODO: empty default is dropped
    register(JAVA_21, "TestPatternSwitchEmptyDefault");

    // TODO: lambda with only an assert loses its braces; cast of the lambda in testLambdaInAssert is dropped
    register(JAVA_8, "TestAssertLambda");
    // TODO: $assertionsDisabled is left in the loop condition for constant ternaries, and when the assert ends the loop
    register(JAVA_8, "TestAssertLoop");
    // TODO: code after the if is only run when the outer condition is false
    register(JAVA_8, "TestCodeAfterIfElse");
    // TODO: throw after the try is moved into the try, where it gets caught
    register(JAVA_8, "TestThrowAfterTry");
    // TODO: do while in the try loses its exit; testWhileInEndlessLoop fails to decompile
    register(JAVA_8, "TestLoopInTry");
    // TODO: Couldn't be decompiled
    register(JAVA_8, "TestTryLoopTwoCatches");
    // TODO: Couldn't be decompiled
    register(JAVA_8, "TestDoWhileBreakInWhile");
    // TODO: break out of the loop only leaves the try, code after the loop is unreachable
    register(JAVA_8, "TestSynchronizedLoopBreakInCatch");
    // TODO: case with a ternary condition loses its fallthrough
    register(JAVA_16, "TestTernaryInSwitchCase");
    // TODO: increment is lost for the finally block; variable assigned in the finally is declared there
    register(JAVA_8, "TestFinallyAssignments");
    // TODO: unused value is left as an invalid statement
    register(JAVA_11, "TestUnusedChainedAssignment");
    // TODO: lambda uses the old name of a renamed variable
    register(JAVA_8, "TestLambdaRenamedCapture");
    // TODO: captured variable is declared outside of the loop, so it is not effectively final
    register(JAVA_8, "TestCaptureInLoop");
    // TODO: Couldn't be decompiled
    register(JAVA_8, "TestNegativeArrayIndex");
    // TODO: negated negative constant becomes a decrement, cast of a negative constant becomes a subtraction
    register(JAVA_8, "TestNegativeConstants");
    // TODO: parentheses around boxed values are dropped
    register(JAVA_8, "TestBoxedParentheses");
    // TODO: parentheses around the receiver are dropped
    register(JAVA_8, "TestMethodReferenceReceiver");
    // TODO: unboxing cast is dropped, so references are compared
    register(JAVA_8, "TestBoxedComparison");
    // TODO: array passed as varargs is dropped or inlined incorrectly, which can select another overload
    register(JAVA_8, "TestVarargsArrays");
    // TODO: receiver turned into rec$, reassigned variable is captured, null check of the receiver is lost
    register(JAVA_8, "TestVarargsMethodReference");
    // TODO: constructor call with a constant condition is not resugared
    register(JAVA_8, "TestConstantAndInConstructor");
    // TODO: initializer blocks contain a return or always throw
    register(JAVA_8, "TestInitializerBlocks");
    // TODO: a failing method in an anonymous class fails the entire class
    register(JAVA_8, "TestFailedMethodInAnonymousClass");
    // TODO: enum constant is not inlined when its argument is a constant with the same name from another enum
    register(JAVA_8, "TestEnumArgumentFromOtherEnum");
    // TODO: last assignment in the compact constructor becomes a local variable
    register(JAVA_16, "TestRecordCompactConstructorAssignment");
    // TODO: guards are not resugared
    register(JAVA_21, "TestPatternSwitchGuard");
    // TODO: second enum constant in a label is printed as 1
    register(JAVA_21, "TestPatternSwitchMultipleConstants");
    // TODO: record patterns with an unused component are not resugared
    register(JAVA_21, "TestRecordPatterns10");
    // TODO: record pattern with a primitive component is not resugared in a switch statement
    register(JAVA_25, "TestRecordPatterns2J25");
    // TODO: decompiler doesn't terminate
//    register(JAVA_21, "TestSwitchNullEmptyMultiLabel");
  }

  private void registerEntireClassPath() {
    // These have better results with the kotlin standard library from the classpath
    register(KOTLIN, "TestKotlinConstructorKt");
    register(KOTLIN, "TestNamedSuspendFun2Kt");
  }

  private void registerJavaRuntime() {
    // TODO: reevaluate behavior, especially with casting
    register(JAVA_8, "TestGenerics");
    register(JAVA_8, "TestClassTypes");
    register(JAVA_8, "TestGenericNull");
    register(JAVA_8, "TestClassCast");
    // TODO: intValue() call where there shouldn't be
    register(JAVA_8, "TestBoxingConstructor");
    register(JAVA_8, "TestLocalsSignature");
    register(JAVA_8, "TestShadowing", "Shadow", "ext/Shadow", "TestShadowingSuperClass");
    register(JAVA_8, "TestPrimitives");
    register(JAVA_8, "TestVarArgCalls");
    register(JAVA_8, "TestUnionType");
    register(JAVA_8, "TestTryWithResources");
    register(JAVA_8, "TestTryWithResourcesLoop");
    register(JAVA_8, "TestTryWithResourcesMulti");
    register(JAVA_8, "TestTryWithResourcesNestedLoop");
    // TODO: Decompilation failure
    register(JAVA_8, "TestTryWithResourcesReturn");
    // TODO: continue not explicit
    register(JAVA_8, "TestNestedLoops");
    register(JAVA_8, "TestAnonymousClass");
    register(JAVA_16, "TestAnonymousClassJ16");
    register(JAVA_8, "TestObjectArrays");
    register(JAVA_8, "TestAnonymousParams");
    register(JAVA_8, "TestThrowException");
    register(JAVA_8, "TestClassSimpleBytecodeMapping");
    register(JAVA_8, "TestAnonymousSignature");
    register(JAVA_16, "TestTryWithResourcesJ16");
    register(JAVA_16, "TestTryWithResourcesCatchJ16");
    register(JAVA_16, "TestTryWithResourcesMultiJ16");
    register(JAVA_16, "TestTryWithResourcesFinallyJ16");
    register(JAVA_16, "TestTryWithResourcesCatchFinallyJ16");
    // TODO: returning in finally causes broken control flow and undecompileable methods
    register(JAVA_16, "TestTryWithResourcesReturnJ16");
    register(JAVA_16, "TestTryWithResourcesNestedJ16");
    // TODO: extra casts, var type reverted to object
    register(JAVA_16, "TestTryWithResourcesNullJ16");
    // TODO: doesn't make try with resources block
    register(JAVA_16, "TestTryWithResourcesOuterJ16");
    register(JAVA_16, "TestTryWithResourcesLoopJ16");
    register(JAVA_16, "TestTryWithResourcesFake");
    register(JAVA_16, "TestTryWithResourcesSwitchJ16");
    register(JAVA_16, "TestTryWithResourcesNestedLoopJ16");
    register(JAVA_16, "TestTryWithResourcesFakeTrigger");

    register(JAVA_16, "TestTryWithResourcesManyJ16");
    // TODO: VF doesn't handle the synthetic method in the finally correctly
//    register(JAVA_9, "TestTryWithResourcesManyJ9");

    register(JAVA_8, "TestGenericMapEntireClasspath");
    register(JAVA_8, "TestGenericsTernary");
    register(JAVA_8, "TestGenericSuper");
    register(JAVA_8, "TestGenericsQualified");
    // TODO: first method needs a cast
    register(JAVA_8, "TestGenericCast");
    // TODO: shouldn't make foreach
    register(JAVA_8, "TestItrLoop");
    // TODO: shouldn't place diamonds in constructor
    register(JAVA_8, "TestNoGenericDiamonds");
    // TODO: missing cast
    register(JAVA_8, "TestGenericCastSuper");
    // TODO: cast doesn't have generic type
    register(JAVA_8, "TestGenericCastCall");
    register(JAVA_8, "TestGenericInput");
    // TODO: cast on field assign and setField
    register(JAVA_8, "TestGenericsHierarchy");
    register(JAVA_8, "TestLambdaGenericCall");
    // TODO: crashes in const type
    register(JAVA_8, "TestTryWithResourcesAfterSwitch");
    register(JAVA_8, "TestArrayConstructorReferenceJrt");
    register(JAVA_8_NODEBUG, "TestVarIndex2");

    // TODO: parsing failure, wrong variable use, invalid variable splitting
    // TODO: finally return parsing wrong
    // TODO: postdom error only when ssau finally is disabled
    register(JAVA_8, "TestTryReturn");
    // TODO: otherGenericUnmapped loses mapping when it shouldn't
    register(JAVA_8, "TestGenericWildcard");
    register(JAVA_8, "TestGenericObjectType");
    register(JAVA_8, "TestGenericSubclassTypes");
    register(JAVA_16_NODEBUG, "TestRecordCanonicalConstructor");
    register(JAVA_16_NODEBUG, "TestRecordCanonicalConstructor2");
    register(JAVA_8, "TestGenericArrays");
    register(JAVA_8, "TestInstanceGeneric");
    // TODO: wrong cast in lambda for array
    register(JAVA_8, "TestArrayGenerics");
    register(JAVA_8, "TestEmptyLambda");
    // TODO: test5b is missing a required cast in the output; issue #582
    register(JAVA_8, "TestArrayArg");
    register(JAVA_8, "TestGenericLattice");
    // TODO: parsing failure
    register(JAVA_21, "TestTryWithResourcesJ21");

    // TODO: return through 2 synchronized blocks fails to decompile, conditional break becomes unconditional, code after the try is lost
    register(JAVA_16, "TestFinallyJumps");
    // TODO: endless loop exits when o is null, missing return
    register(JAVA_16, "TestTernaryLoopAfterTry");
    // TODO: field increment is merged into the self assignment and lost; parameter gets the type of its value
    register(JAVA_8, "TestSelfAssignment");
    // TODO: String field gets typed as Serializable; increment of the boxed parameter is not resugared
    register(JAVA_11, "TestStringFieldConcat");
    // TODO: casts, boxing and type arguments that select the overload are dropped
    register(JAVA_8, "TestOverloadCasts");
    // TODO: type arguments are dropped or inferred incorrectly
    register(JAVA_9, "TestGenericTypeArguments");
    // TODO: casts to an unrelated type variable with the same name
    register(JAVA_9, "TestTypeVariableNameClash");
    // TODO: cast of the selector is dropped
    register(JAVA_21, "TestPatternSwitchSelectorCast");
  }

  private void registerLiterals() {
    register(JAVA_8, "TestFloatPrecision");
    register(JAVA_8, "TestNotFloatPrecision");
    register(JAVA_8, "TestConstantUninlining");
    register(JAVA_8, "TestPiDivision");
    register(JAVA_8, "TestDoubleConstantContext");
    register(JAVA_17, "TestStringConcatWidening");
  }

  private void registerTernaryConstantSimplification() {
    register(JAVA_8, "TestReturnTernaryConstantSimplification");
    // TODO: ifOr, redundantIf, nestedIf and nestedIfs aren't reduced to a ternary that would be simplified
    register(JAVA_8, "TestAssignmentTernaryConstantSimplification");
  }

  private void registerLVT() {
    register(JAVA_8, "TestLVT");
    register(JAVA_8, "TestLVTScoping");
    register(JAVA_8, "TestLVTComplex");
    register(JAVA_8, "TestVarType");
    register(JAVA_8, "TestLoopMerging");
  }

  private void registerNoLVT() {
    register(JAVA_8, "TestNoLvt");
  }

  private void registerTextTokens() {
    register(JAVA_8, "TestTextTokens");
    register(JAVA_16, "TestTextTokens2");
    register(JAVA_8, "TestTextTokens3");
    register(JAVA_21, "TestTypeAnnotationsTokens");
  }

  private void registerSyntheticsMarking() {
    register(JAVA_8, "TestLambdaNaming");
    register(JAVA_8, "TestAnonymousClassNaming");
    register(JAVA_8, "TestLocalClassNaming");
  }

  private void registerLambdaToAnonymousClass() {
    register(JAVA_8, "TestLambdaToAnonymousClass");
    register(JAVA_8, "TestLambdaToAnonymousClass2");
  }

  private void registerSingleMethod() {
    register(JAVA_8, "TestSingleMethod");
  }

  private void registerSingleMethodInInnerClass() {
    register(JAVA_8, "TestSingleMethodInInnerClass");
  }
}
