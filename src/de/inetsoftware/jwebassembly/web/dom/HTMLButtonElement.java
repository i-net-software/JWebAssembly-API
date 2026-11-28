/*
 * Copyright 2021 Volker Berlin (i-net software)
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
package de.inetsoftware.jwebassembly.web.dom;

import de.inetsoftware.jwebassembly.web.JSValue;

/**
 * https://developer.mozilla.org/en-US/docs/Web/API/HTMLButtonElement
 * 
 * @author Volker Berlin
 */
public class HTMLButtonElement extends HTMLElement {

    /**
     * Create a Java instance as wrapper of the DOM object.
     * 
     * @param peer
     *            the native DOM object
     */
    HTMLButtonElement( JSValue peer ) {
        super( peer );
    }

    public NodeList labels() {
        return new NodeList( get( "labels" ) );
    }
}
