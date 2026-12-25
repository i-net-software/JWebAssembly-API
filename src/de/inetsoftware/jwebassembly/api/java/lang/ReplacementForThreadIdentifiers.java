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
 * Replacement methods for the class java.lang.Thread$ThreadIdentifiers in Java 19 and higher. The original counts the id
 * in the native memory of the VM.
 *
 * @author Volker Berlin
 */
class ReplacementForThreadIdentifiers {

    private static long nextId = 3; // the same first id like in Java, 1 is the primordial thread

    /**
     * Replacement for static code.
     */
    @Replace( "java/lang/Thread$ThreadIdentifiers.<clinit>()V" )
    private static void init() {
        // nothing
    }

    /**
     * Replacement for next().
     *
     * @return the id for a new thread
     */
    @Replace( "java/lang/Thread$ThreadIdentifiers.next()J" )
    static long next() {
        return nextId++;
    }
}
