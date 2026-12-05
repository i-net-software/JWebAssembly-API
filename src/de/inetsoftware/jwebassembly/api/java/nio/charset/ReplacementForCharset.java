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
package de.inetsoftware.jwebassembly.api.java.nio.charset;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.nio.charset.Charset.
 *
 * @author Volker Berlin
 */
class ReplacementForCharset {

    /**
     * Replacement for defaultCharset(). The original reads the system property "file.encoding", which is not set in
     * WebAssembly, and looks up the charset by name. The strings of JavaScript are converted with UTF-8, so UTF-8 is
     * the default charset. With Java 11, for example, new String(byte[]) uses StringCoding.decode(), which compares the
     * default charset with sun.nio.cs.UTF_8.INSTANCE. That is the same instance as StandardCharsets.UTF_8.
     *
     * @return the UTF-8 charset
     */
    @Replace( "java/nio/charset/Charset.defaultCharset()Ljava/nio/charset/Charset;" )
    private static Charset defaultCharset() {
        return StandardCharsets.UTF_8;
    }
}
