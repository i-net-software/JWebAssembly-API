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
package de.inetsoftware.jwebassembly.api.sun.nio.fs;

import java.nio.file.FileSystem;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class sun.nio.fs.DefaultFileSystemProvider. There is no file system in WebAssembly.
 *
 * @author Volker Berlin
 */
class ReplacementForDefaultFileSystemProvider {

    /**
     * Replacement for static code.
     */
    @Replace( "sun/nio/fs/DefaultFileSystemProvider.<clinit>()V" )
    private static void init() {
        // nothing
    }

    /**
     * Replacement for theFileSystem(). It is also called from static initializers. That this can not throw an error.
     */
    @Replace( "sun/nio/fs/DefaultFileSystemProvider.theFileSystem()Ljava/nio/file/FileSystem;" )
    static FileSystem theFileSystem() {
        return null;
    }
}
