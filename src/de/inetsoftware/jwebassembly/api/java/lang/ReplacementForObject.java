/*
 * Copyright 2020 - 2022 Volker Berlin (i-net software)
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

import de.inetsoftware.jwebassembly.api.annotation.GcMode;
import de.inetsoftware.jwebassembly.api.annotation.Import;
import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.lang.Object.
 * 
 * @author Volker Berlin
 */
class ReplacementForObject {

    /**
     * Replacement for {@link Object#hashCode()}
     */
    @Replace( "java/lang/Object.registerNatives()V" )
    private static void registerNatives() {
        // nothing
    }

    /**
     * Replacement for {@link Object#hashCode()}
     */
    @Replace( "java/lang/Object.hashCode()I" )
    static int hashCode(Object x) {
        return System.identityHashCode( x );
    }

    /**
     * Replacement for {@link Object#clone()} without GC. With GC the compiler creates the code for all types because
     * JavaScript can not clone a WebAssembly GC struct.
     */
    @Import( js = "(v)=>{" //
                    + "var c=Object.assign({},v);" // shallow copy of all fields, [0] is the vtable
                    + "c[1]=0;" // a new identity hash code
                    + "var a=v[2];" // the data of a Java array
                    + "if(Array.isArray(a))c[2]=Object.seal(a.slice());" //
                    + "else if(ArrayBuffer.isView(a))c[2]=a.slice();" //
                    + "return c}" )
    @Replace( value = "java/lang/Object.clone()Ljava/lang/Object;", gc = GcMode.NON_GC )
    private static native Object clone0();

    /**
     * Replacement for {@link Object#notify()}
     */
    @Replace( "java/lang/Object.notify()V" )
    public final void notify0() {
        // nothing
    }

    /**
     * Replacement for {@link Object#notifyAll()}
     */
    @Replace( "java/lang/Object.notifyAll()V" )
    public final void notifyAll0() {
        // nothing
    }

    /**
     * Replacement for {@link Object#wait(long)}
     */
    @Replace( "java/lang/Object.wait(J)V" )
    public final void wait0(long timeout) {
        // nothing
    }
}
