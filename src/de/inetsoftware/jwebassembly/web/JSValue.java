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
package de.inetsoftware.jwebassembly.web;

/**
 * Marker for a native JavaScript value, for example a JavaScript object or string. In WebAssembly it is an externref.
 * <p>
 * Such a value is not a Java object. It must not be assigned to a variable, parameter, field or array of type
 * java.lang.Object (or any other Java class) and no method of java.lang.Object can be called on it. With the GC output
 * of the compiler this would produce invalid WebAssembly code. Sub interfaces like {@link DOMString} are also native
 * JavaScript values.
 *
 * @author Volker Berlin
 */
public interface JSValue {

}
