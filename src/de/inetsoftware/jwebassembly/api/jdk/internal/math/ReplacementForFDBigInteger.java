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
package de.inetsoftware.jwebassembly.api.jdk.internal.math;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class jdk.internal.math.FDBigInteger of Java 9 and higher.
 *
 * @author Volker Berlin
 */
class ReplacementForFDBigInteger {

    /**
     * Replacement for toString(). The original is only for debugging and converts the value via java.math.BigInteger.
     * Because Object.toString() is needed in nearly every module, every use of float or double to String conversion
     * would pull BigInteger and MutableBigInteger into the module.
     *
     * @return a constant string
     */
    @Replace( "jdk/internal/math/FDBigInteger.toString()Ljava/lang/String;" )
    public String toString() {
        return "FDBigInteger";
    }
}
