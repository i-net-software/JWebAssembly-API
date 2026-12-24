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
 * Replacement for sun.text.normalizer.NormalizerImpl (Java 8). The original constructor loads the ICU data via
 * Class.getResourceAsStream(). This is not possible in WebAssembly, see {@link ReplacementForNorm2AllModesSingleton}. A
 * Unicode normalization is not supported.
 *
 * @author Volker Berlin
 */
class ReplacementForNormalizerImpl {

    /**
     * Replacement of the constructor. Load nothing.
     */
    @Replace( value = "sun/text/normalizer/NormalizerImpl.<init>()V", maxVersion = 8 )
    ReplacementForNormalizerImpl() {
        // nothing
    }
}
