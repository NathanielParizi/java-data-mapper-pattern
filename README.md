# Data Mapper in Java

**Pattern type:** Enterprise application architecture (persistence).

Map a row of string columns to a customer and back. The domain object has no dependency on column names.

## Design tradeoff

Schema conversions are isolated in one class. Schema changes require keeping both mapping directions in sync.

## Big O complexity

With two fixed columns and integer-width IDs, mapping uses O(1) expected time and space, sharing the name string.

## Run the example and tests

```sh
javac DataMapperExample.java PatternTest.java
java DataMapperExample
java -ea PatternTest
```

Example output

```text
Ada
```
