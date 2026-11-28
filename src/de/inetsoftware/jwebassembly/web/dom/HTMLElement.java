/*
 * Copyright 2019 - 2022 Volker Berlin (i-net software)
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
import de.inetsoftware.jwebassembly.web.css.CSSStyleDeclaration;
import de.inetsoftware.jwebassembly.web.event.EventListener;

/**
 * <a href="https://developer.mozilla.org/en-US/docs/Web/API/HTMLElement">https://developer.mozilla.org/en-US/docs/Web/API/HTMLElement</a>
 * 
 * @author Volker Berlin
 */
public class HTMLElement extends Element {

    /**
     * Create a Java instance as wrapper of the DOM object.
     * 
     * @param peer
     *            the native DOM object
     */
    HTMLElement( JSValue peer ) {
        super( peer );
    }

    /**
     * Create a wrapper for a HTML peer element.
     * 
     * @param <T>
     *            the return type
     * @param tagName
     *            the tag name of the element
     * @param peer
     *            the native DOM object
     * @return the wrapper
     */
    @SuppressWarnings( "unchecked" )
    static <T extends HTMLElement> T createWrapper( String tagName, JSValue peer ) {
        switch( tagName ) {
            case "a":
                return (T)new HTMLAnchorElement( peer );
            case "area":
                return (T)new HTMLAreaElement( peer );
            case "button":
                return (T)new HTMLButtonElement( peer );
            case "canvas":
                return (T)new HTMLCanvasElement( peer );
            case "div":
                return (T)new HTMLDivElement( peer );
            default:
                return (T)new HTMLElement( peer );
        }
    }

    /**
     * <a href="https://developer.mozilla.org/en-US/docs/Web/API/HTMLElement/style">https://developer.mozilla.org/en-US/docs/Web/API/HTMLElement/style</a>
     * @return the style object
     */
    public CSSStyleDeclaration getStyle() {
        return new CSSStyleDeclaration( get( "style" ) );
    }

    /**
     * <a href="https://developer.mozilla.org/de/docs/Web/API/GlobalEventHandlers/onclick">https://developer.mozilla.org/de/docs/Web/API/GlobalEventHandlers/onclick</a>
     * 
     * @param listener
     *            the listener
     */
    public void onclick( EventListener listener ) {
        addEventListener( "click", listener );
    }
}
