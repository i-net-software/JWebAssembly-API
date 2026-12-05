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
 * Replacement methods for the class java.lang.ModuleLayer of Java 9 and higher.
 *
 * @author Volker Berlin
 */
class ReplacementForModuleLayer {

    /**
     * Replacement for static code. The original code creates the empty layer with Module.defineModules() which needs
     * the native module system of the VM. There is no module system in WebAssembly.
     */
    @Replace( "java/lang/ModuleLayer.<clinit>()V" )
    private static void init() {
        // nothing
    }
}
