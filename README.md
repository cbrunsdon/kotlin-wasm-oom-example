## Sample project exposing two errors in wasm IR compilation:

See the [Related Issue](https://youtrack.jetbrains.com/issue/KT-87078)

```
> Task :sharedLogic:compileKotlinWasmJs FAILED
e: java.lang.OutOfMemoryError: Java heap space
        at org.jetbrains.kotlin.library.impl.LowLevelReadersKt.readIndexToOffset(lowLevelReaders.kt:137)
        at org.jetbrains.kotlin.library.impl.LowLevelReadersKt.access$readIndexToOffset(lowLevelReaders.kt:1)
        at org.jetbrains.kotlin.library.impl.IrArrayReader.<init>(lowLevelReaders.kt:31)
        at org.jetbrains.kotlin.library.impl.LowLevelReadersKt.IrArrayReader(lowLevelReaders.kt:19)
```

and rarely:
```
> Task :sharedLogic:compileKotlinWasmJs FAILED
e: java.nio.BufferUnderflowException
        at java.base/java.nio.Buffer.nextGetIndex(Buffer.java:721)
        at java.base/java.nio.HeapByteBuffer.getInt(HeapByteBuffer.java:498)
        at org.jetbrains.kotlin.library.impl.ReadBuffer$MemoryBuffer.getInt(ReadBuffer.kt:49)
        at org.jetbrains.kotlin.library.impl.LowLevelReadersKt.readIndexToOffset(lowLevelReaders.kt:129)
```

# Recreation Instructions

In a console run:
`./gradlew compileKotlinWasmJs -t`

Edit the text in either:
 - [Greeting.kt](/sharedLogic/src/wasmJsMain/kotlin/org/example/com/GreetExport.kt)
 - [AnotherGreetExport.kt](/sharedLogic/src/wasmJsMain/kotlin/org/example/com/AnotherGreetExport.kt)
