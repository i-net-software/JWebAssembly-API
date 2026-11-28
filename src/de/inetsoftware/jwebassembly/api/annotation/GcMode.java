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
package de.inetsoftware.jwebassembly.api.annotation;

/**
 * Condition for a replacement depending on the output mode of the compiler. With GC the objects and arrays are
 * WebAssembly GC structs and arrays. Without GC the objects and arrays are JavaScript objects.
 *
 * @see Replace#gc()
 * @see Partial#gc()
 * @author Volker Berlin
 */
public enum GcMode {
    /** No constraint, the replacement is used with and without GC. */
    ANY,

    /** The replacement is only used if the GC output is enabled. */
    GC,

    /** The replacement is only used if the GC output is disabled. */
    NON_GC,
}
