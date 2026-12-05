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
package de.inetsoftware.jwebassembly.api.sun.text.normalizer;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement for sun.text.normalizer.Norm2AllModes$Norm2AllModesSingleton (Java 9 and higher). The original constructor
 * loads the ICU data via Class.getResourceAsStream(). This is not possible in WebAssembly. Because all static
 * initializer run in the start function, this would occur on every module that use for example java.util.regex.Pattern.
 * A failing load throws an exception which can not be caught without exception handling.
 * <p>
 * The normalizer will not work. Every use of the singleton returns null.
 *
 * @author Volker Berlin
 */
class ReplacementForNorm2AllModesSingleton {

    /**
     * Replacement of the constructor. Load nothing.
     *
     * @param name
     *            the name of the ICU data file
     */
    @Replace( "sun/text/normalizer/Norm2AllModes$Norm2AllModesSingleton.<init>(Ljava/lang/String;)V" )
    ReplacementForNorm2AllModesSingleton( String name ) {
        // nothing
    }
}
