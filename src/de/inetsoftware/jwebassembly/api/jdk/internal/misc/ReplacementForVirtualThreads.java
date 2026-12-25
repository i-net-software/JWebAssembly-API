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
package de.inetsoftware.jwebassembly.api.jdk.internal.misc;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class jdk.internal.misc.VirtualThreads in Java 19 and higher. There are no virtual threads.
 * The methods are never called because Thread.isVirtual() is always false. But the original pulls the complete
 * implementation of the virtual threads into the module.
 *
 * @author Volker Berlin
 */
class ReplacementForVirtualThreads {

    /**
     * Replacement for park().
     */
    @Replace( "jdk/internal/misc/VirtualThreads.park()V" )
    static void park() {
        // nothing
    }

    /**
     * Replacement for park(long).
     *
     * @param nanos
     *            the maximum number of nanoseconds to wait
     */
    @Replace( "jdk/internal/misc/VirtualThreads.park(J)V" )
    static void park( long nanos ) {
        // nothing
    }

    /**
     * Replacement for parkUntil(long).
     *
     * @param deadline
     *            the time in milliseconds
     */
    @Replace( "jdk/internal/misc/VirtualThreads.parkUntil(J)V" )
    static void parkUntil( long deadline ) {
        // nothing
    }

    /**
     * Replacement for unpark(Thread).
     *
     * @param thread
     *            the virtual thread
     */
    @Replace( "jdk/internal/misc/VirtualThreads.unpark(Ljava/lang/Thread;)V" )
    static void unpark( Thread thread ) {
        // nothing
    }
}
