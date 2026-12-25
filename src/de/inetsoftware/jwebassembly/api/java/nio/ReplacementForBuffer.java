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
package de.inetsoftware.jwebassembly.api.java.nio;

import java.nio.Buffer;

import de.inetsoftware.jwebassembly.api.annotation.Replace;
import de.inetsoftware.jwebassembly.api.jdk.internal.foreign.ReplacementForMemorySessionImpl;

/**
 * Replacement methods for the class java.nio.Buffer. There are only buffers on the heap. A buffer has never a memory
 * session of the foreign memory API. The original pulls jdk.internal.foreign into the module.
 *
 * @author Volker Berlin
 */
class ReplacementForBuffer {

    /**
     * Replacement for session() in Java 19 and higher.
     *
     * @return always null
     */
    @Replace( value = "java/nio/Buffer.session()Ljdk/internal/foreign/MemorySessionImpl;", minVersion = 19 )
    static ReplacementForMemorySessionImpl session( Buffer THIS ) {
        return null;
    }

    /**
     * Replacement for checkSession() in Java 21 and higher.
     */
    @Replace( "java/nio/Buffer.checkSession()V" )
    static void checkSession( Buffer THIS ) {
        // nothing
    }
}
