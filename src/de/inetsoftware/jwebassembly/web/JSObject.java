/*
 * Copyright 2019 - 2026 Volker Berlin (i-net software)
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

import javax.annotation.Nonnull;

import de.inetsoftware.jwebassembly.api.annotation.Import;

/**
 * The base type for all wrapped JavaScript objects.
 *
 * @author Volker Berlin
 */
public class JSObject {

    /** module name for JavaScript helper of the web */
    protected final static String WEB = "Web";

    /**
     * Native object from JavaScript.
     */
    protected final JSValue     peer;

    /**
     * Create a Java instance as wrapper of the JavaScript object.
     *
     * @param peer
     *            the native JavaScript object
     */
    protected JSObject( JSValue peer ) {
        this.peer = peer;
    }

    /**
     * Native get a JavaScript property value by name from global variable window.
     *
     * @param propName
     *            the name of the property as DOMString
     * @return the value of the property
     */
    @Import( module = WEB, js = "(p)=>window[p]" )
    private static native JSValue win_get0( DOMString propName );

    /**
     * Get a JavaScript property value by name from global variable window.
     *
     * @param propName
     *            the name of the property as DOMString
     * @return the value of the property
     */
    protected static JSValue win_get( @Nonnull String propName ) {
        return win_get0( domString( propName ) );
    }

    /**
     * Native get a JavaScript property value by name.
     *
     * @param peer
     *            the JavaScript object
     * @param propName
     *            the name of the property as DOMString
     * @return the value of the property
     */
    @Import( module = WEB, js = "(o,p)=>o[p]" )
    private static native JSValue get0( JSValue peer, DOMString propName );

    /**
     * Native get a JavaScript property value by name.
     *
     * @param peer
     *            the JavaScript object
     * @param propName
     *            the name of the property as DOMString
     * @return the value of the property
     */
    @Import( module = WEB, js = "(o,p)=>o[p]" )
    private static native int get1( JSValue peer, DOMString propName );

    /**
     * Get the value of a property of this object.
     *
     * @param propName
     *            the name of the property
     * @return the value of the property
     */
    protected JSValue get( @Nonnull String propName ) {
        return get0( peer, domString( propName ) );
    }

    /**
     * Get the value of a property as Java String
     *
     * @param propName
     *            the name of the property
     * @return the value of the property
     */
    protected String getStr( @Nonnull String propName ) {
        return toJavaString( get0( peer, domString( propName ) ) );
    }

    /**
     * Get the value of a property as prinitive int
     *
     * @param propName
     *            the name of the property
     * @return the value of the property
     */
    protected int getInt( @Nonnull String propName ) {
        return get1( peer, domString( propName ) );
    }

    /**
     * Native set a JavaScript property value by name.
     *
     * @param peer
     *            the JavaScript object
     * @param propName
     *            the name of the property as DOMString
     * @param value
     *            the value of the property
     */
    @Import( module = WEB, js = "(o,p,v)=>o[p]=v" )
    private static native void set0( JSValue peer, @Nonnull DOMString propName, DOMString value );

    /**
     * Set the value of a property of this object.
     *
     * @param propName
     *            the name of the property
     * @param value
     *            the value of the property
     */
    protected void set( @Nonnull String propName, String value ) {
        set0( peer, domString( propName ), domString( value ) );
    }

    /**
     * Native invoke a JavaScript method with one parameter.
     *
     * @param peer
     *            the JavaScript object
     * @param methodName
     *            the method name
     * @param param1
     *            the parameter
     * @return the return value
     */
    @Import( module = WEB, js = "(o,m,p1)=>o[m](p1)" )
    private static native JSValue invoke0( JSValue peer, DOMString methodName, JSValue param1 );

    /**
     * Native invoke a JavaScript method with one int parameter.
     *
     * @param peer
     *            the JavaScript object
     * @param methodName
     *            the method name
     * @param param1
     *            the parameter
     * @return the return value
     */
    @Import( module = WEB, js = "(o,m,p1)=>o[m](p1)" )
    private static native JSValue invoke1( JSValue peer, DOMString methodName, int param1 );

    /**
     * Invoke a JavaScript method with one string parameter of this object.
     *
     * @param methodName
     *            the method name
     * @param param1
     *            the parameter
     * @return the return value
     */
    protected JSValue invoke( @Nonnull String methodName, String param1 ) {
        return invoke( methodName, domString( param1 ) );
    }

    /**
     * Invoke a JavaScript method with one native JavaScript parameter of this object.
     *
     * @param methodName
     *            the method name
     * @param param1
     *            the parameter
     * @return the return value
     */
    protected JSValue invoke( @Nonnull String methodName, JSValue param1 ) {
        return invoke0( peer, domString( methodName ), param1 );
    }

    /**
     * Invoke a JavaScript method with one int parameter of this object.
     *
     * @param methodName
     *            the method name
     * @param param1
     *            the parameter
     * @return the return value
     */
    protected JSValue invoke( @Nonnull String methodName, int param1 ) {
        return invoke1( peer, domString( methodName ), param1 );
    }

    /**
     * Get the dom string from a java string https://developer.mozilla.org/de/docs/Web/API/DOMString
     *
     * @param str
     *            the Java string
     * @return dom string
     */
    public static DOMString domString( @Nonnull String str ) {
        // in pure we return simple the string
        // in wasm code this method should be replaced
        return new DOMString() {
            @Override
            public String toString() {
                return str;
            }
        };
    }

    /**
     * Get the dom string from a java string. A null value returns null. This is used from the compiler for exported
     * functions with String in the signature.
     *
     * @param str
     *            the Java string or null
     * @return dom string or null
     */
    public static DOMString toDomString( String str ) {
        return str == null ? null : domString( str );
    }

    /**
     * Convert the native string (JavaScript) into a Java String.
     *
     * @param str
     *            the native string
     * @return the java string
     */
    public static String toJavaString( @Nonnull JSValue str ) {
        // in pure Java the value is a DOMString from domString() or an object of the emulator
        return str.toString();
    }
}
