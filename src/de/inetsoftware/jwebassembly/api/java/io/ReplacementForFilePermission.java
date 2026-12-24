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
package de.inetsoftware.jwebassembly.api.java.io;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.io.FilePermission.
 *
 * @author Volker Berlin
 */
class ReplacementForFilePermission {

    /**
     * Replacement for static code. The original creates paths of the default file system. There is no file system in
     * WebAssembly.
     */
    @Replace( "java/io/FilePermission.<clinit>()V" )
    private static void init() {
        // nothing
    }
}
