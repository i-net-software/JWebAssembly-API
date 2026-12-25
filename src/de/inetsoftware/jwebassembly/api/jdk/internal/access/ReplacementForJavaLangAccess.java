/*
 * Copyright 2026 Volker Berlin (i-net software)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package de.inetsoftware.jwebassembly.api.jdk.internal.access;

import java.util.concurrent.Callable;

import de.inetsoftware.jwebassembly.api.annotation.Partial;
import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Placeholder for the implementation of jdk.internal.access.JavaLangAccess which is an anonymous class in
 * java.lang.System. This class is needed to create an instance.
 *
 * @author Volker Berlin
 */
@Partial( value = "java/lang/System$2", minVersion = 17, maxVersion = 23 )
class ReplacementForJavaLangAccess {
    // use the methods of the original, only the methods of the virtual threads are replaced

    /**
     * Replacement for executeOnCarrierThread() in Java 19 and higher. The original pulls the complete implementation of the
     * virtual threads into the module.
     *
     * @param <V>
     *            the type of the result
     * @param task
     *            the task
     * @return the result of the task
     * @throws Exception
     *             if the task throws it
     */
    public <V> V executeOnCarrierThread( Callable<V> task ) throws Exception {
        return task.call();
    }

    /**
     * Replacement for parkVirtualThread() in Java 19 and higher.
     */
    public void parkVirtualThread() {
        throw new UnsupportedOperationException();
    }

    /**
     * Replacement for parkVirtualThread() in Java 19 and higher.
     *
     * @param nanos
     *            the maximum number of nanoseconds to wait
     */
    public void parkVirtualThread( long nanos ) {
        throw new UnsupportedOperationException();
    }

    /**
     * Replacement for unparkVirtualThread() in Java 21.
     *
     * @param thread
     *            the virtual thread
     */
    public void unparkVirtualThread( Thread thread ) {
        throw new UnsupportedOperationException();
    }

    /**
     * Replacement for virtualThreadContinuationScope() in Java 21.
     *
     * @return always null
     */
    @Replace( "java/lang/System$2.virtualThreadContinuationScope()Ljdk/internal/vm/ContinuationScope;" )
    public Object virtualThreadContinuationScope() {
        return null;
    }
}
