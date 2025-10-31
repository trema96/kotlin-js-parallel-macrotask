Sample project for https://youtrack.jetbrains.com/issue/KT-81765/Kotlin-JS-Coroutines-Yield-doesnt-seem-to-let-event-loop-resolve

To run build the kotlin library:

```bash
./gradlew jsBrowserProductionLibraryDistribution
```

Then open the `browser.html` file

- `Many hashes single` computes multiple hashes using a single coroutine
- `Many hashes parallel` computes the same number of hashes but uses multiple coroutines, running in parallel

Depending on the browser (or better depending on how crypto.subtle.digest is implemented) `Many hashes single` may let the DOM rerender only at the end of the entire computation, or progressively.
- Chrome 141.0.7390.66 updates only at the end of the computation
- Safari  18.6 (20621.3.11.11.3) updates progressively

Regardless of the browser `Many hashes parallel` always lets the DOM rerender during execution.
