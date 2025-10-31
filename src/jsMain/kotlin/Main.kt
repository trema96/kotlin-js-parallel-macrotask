package org.example

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.await
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.promise
import kotlin.js.Promise
import kotlin.random.Random
import kotlin.time.measureTime

@JsExport
fun doManyHashesSequence(reportProgress: (Int) -> Unit): Promise<Unit> = GlobalScope.promise {
	measureTime {
		repeat(200_000) {
			if (it % 1_000 == 0) reportProgress(it)
			sha256(Random.nextBytes(4))
		}
	}.also { println("Took ${it.inWholeMilliseconds}") }
}

@JsExport
fun doManyHashesParallel(reportProgress: (Int, Int) -> Unit): Promise<Unit> = GlobalScope.promise {
	measureTime {
		List(20) { taskId ->
			launch {
				repeat(10_000) { progress ->
					if (progress % 1_000 == 0) reportProgress(taskId, progress)
					sha256(Random.nextBytes(4))
				}
			}
		}.joinAll()
	}.also { println("Took ${it.inWholeMilliseconds}") }
}