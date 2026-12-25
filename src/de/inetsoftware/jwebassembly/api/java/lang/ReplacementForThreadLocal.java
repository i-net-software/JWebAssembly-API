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
package de.inetsoftware.jwebassembly.api.java.lang;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.lang.ThreadLocal.
 *
 * @author Volker Berlin
 */
class ReplacementForThreadLocal {

    /**
     * Replacement for traceVirtualThreadLocals() in Java 19 and higher. There are no virtual threads.
     *
     * @return always false
     */
    @Replace( "java/lang/ThreadLocal.traceVirtualThreadLocals()Z" )
    private static boolean traceVirtualThreadLocals() {
        return false;
    }

    /**
     * Replacement for dumpStackIfVirtualThread() in Java 19 and higher. There are no virtual threads.
     */
    @Replace( "java/lang/ThreadLocal.dumpStackIfVirtualThread()V" )
    static void dumpStackIfVirtualThread() {
        // nothing
    }

    /**
     * Replacement for printStackTrace() in Java 25. It is only called for virtual threads. There are no virtual threads.
     */
    @Replace( "java/lang/ThreadLocal.printStackTrace()V" )
    private static void printStackTrace() {
        // nothing
    }
}
