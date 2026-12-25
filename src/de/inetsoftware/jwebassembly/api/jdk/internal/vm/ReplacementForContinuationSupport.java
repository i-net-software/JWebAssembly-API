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
package de.inetsoftware.jwebassembly.api.jdk.internal.vm;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class jdk.internal.vm.ContinuationSupport in Java 19 and higher. There are no continuations
 * and no virtual threads. The original pulls the native methods of the continuations into the module.
 *
 * @author Volker Berlin
 */
class ReplacementForContinuationSupport {

    /**
     * Replacement for the native method isSupported0().
     *
     * @return always false
     */
    @Replace( "jdk/internal/vm/ContinuationSupport.isSupported0()Z" )
    private static boolean isSupported0() {
        return false;
    }

    /**
     * Replacement for pinIfSupported().
     */
    @Replace( "jdk/internal/vm/ContinuationSupport.pinIfSupported()V" )
    static void pinIfSupported() {
        // nothing
    }

    /**
     * Replacement for unpinIfSupported().
     */
    @Replace( "jdk/internal/vm/ContinuationSupport.unpinIfSupported()V" )
    static void unpinIfSupported() {
        // nothing
    }
}
