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
package de.inetsoftware.jwebassembly.api.java.lang;

import java.io.PrintStream;
import java.util.Properties;

import de.inetsoftware.jwebassembly.api.annotation.GcMode;
import de.inetsoftware.jwebassembly.api.annotation.Import;
import de.inetsoftware.jwebassembly.api.annotation.Partial;
import de.inetsoftware.jwebassembly.api.annotation.Replace;
import de.inetsoftware.jwebassembly.api.annotation.WasmTextCode;

/**
 * Replacement methods for the class java.lang.System.
 * 
 * @author Volker Berlin
 */
@Partial( value = "java/lang/System" )
class ReplacementForSystem {

    private static Properties props;

    /**
     * Replacement for static code.
     */
    @Replace( "java/lang/System.<clinit>()V" )
    private static void init() {
        /*
        JavaScriptConsole console = new JavaScriptConsole();
        System.setOut( console );
        System.setErr( console );
        */
        props = new Properties();
    }

    @WasmTextCode( value = "local.get 0 " + //
                    "global.set $java/lang/System.out" )
    static native void setOut(PrintStream out);

    @WasmTextCode( value = "local.get 0 " + //
                    "global.set $java/lang/System.err" )
    static native void setErr( PrintStream err );

    /**
     * Replacement for System.registerNatives()
     */
    private static void registerNatives() {
        // nothing
    }

    /**
     * Replacement for System.currentTimeMillis()
     */
    @Import( module = "System", name = "currentTimeMillis", js = "()=>BigInt(Date.now())")
    static native long currentTimeMillis();

    /**
     * Replacement for System.nanoTime()
     */
    @Import( module = "System", name = "nanoTime", js = "()=>BigInt(Date.now()*1000000)")
    static native long nanoTime();

    /**
     * Replacement for {@link System#arraycopy(Object, int, Object, int, int)}
     */
    @Import( js = "(src,srcPos,dest,destPos,length)=>{" + //
                    "src=src[2];" + //
                    "dest=dest[2];" + //
                    "if(destPos<srcPos){" + //
                    "for (var i=0;i<length;i++)dest[i+destPos]=src[i+srcPos];" + //
                    "}else{" + //
                    "for (var i=length-1;i>=0;i--)dest[i+destPos]=src[i+srcPos];" + //
                    "}" + //
                    "}" )
    static native void arraycopy( Object src, int srcPos, Object dest, int destPos, int length );

    /**
     * Copy for one array type in GC mode. The type of src is checked at runtime because the parameters are declared as
     * Object. All reference arrays share the same native array type.
     */
    private static final String ARRAYCOPY_GC_TYPE_C      = "local.get 0 ref.test [C if " // instanceof of the source
                    + "local.get 2 ref.cast [C struct.get [C .array " // dest
                    + "local.get 3 " // destPos
                    + "local.get 0 ref.cast [C struct.get [C .array " // src
                    + "local.get 1 " // srcPos
                    + "local.get 4 " // length
                    + "array.copy [C return end ";

    private static final String ARRAYCOPY_GC_TYPE_OBJECT = "local.get 0 ref.test [Ljava/lang/Object; if "
                    + "local.get 2 ref.cast [Ljava/lang/Object; struct.get [Ljava/lang/Object; .array "
                    + "local.get 3 "
                    + "local.get 0 ref.cast [Ljava/lang/Object; struct.get [Ljava/lang/Object; .array "
                    + "local.get 1 "
                    + "local.get 4 "
                    + "array.copy [Ljava/lang/Object; return end ";

    private static final String ARRAYCOPY_GC_TYPE_B      = "local.get 0 ref.test [B if "
                    + "local.get 2 ref.cast [B struct.get [B .array "
                    + "local.get 3 "
                    + "local.get 0 ref.cast [B struct.get [B .array "
                    + "local.get 1 "
                    + "local.get 4 "
                    + "array.copy [B return end ";

    private static final String ARRAYCOPY_GC_TYPE_I      = "local.get 0 ref.test [I if "
                    + "local.get 2 ref.cast [I struct.get [I .array "
                    + "local.get 3 "
                    + "local.get 0 ref.cast [I struct.get [I .array "
                    + "local.get 1 "
                    + "local.get 4 "
                    + "array.copy [I return end ";

    private static final String ARRAYCOPY_GC_TYPE_J      = "local.get 0 ref.test [J if "
                    + "local.get 2 ref.cast [J struct.get [J .array "
                    + "local.get 3 "
                    + "local.get 0 ref.cast [J struct.get [J .array "
                    + "local.get 1 "
                    + "local.get 4 "
                    + "array.copy [J return end ";

    private static final String ARRAYCOPY_GC_TYPE_S      = "local.get 0 ref.test [S if "
                    + "local.get 2 ref.cast [S struct.get [S .array "
                    + "local.get 3 "
                    + "local.get 0 ref.cast [S struct.get [S .array "
                    + "local.get 1 "
                    + "local.get 4 "
                    + "array.copy [S return end ";

    private static final String ARRAYCOPY_GC_TYPE_Z      = "local.get 0 ref.test [Z if "
                    + "local.get 2 ref.cast [Z struct.get [Z .array "
                    + "local.get 3 "
                    + "local.get 0 ref.cast [Z struct.get [Z .array "
                    + "local.get 1 "
                    + "local.get 4 "
                    + "array.copy [Z return end ";

    private static final String ARRAYCOPY_GC_TYPE_D      = "local.get 0 ref.test [D if "
                    + "local.get 2 ref.cast [D struct.get [D .array "
                    + "local.get 3 "
                    + "local.get 0 ref.cast [D struct.get [D .array "
                    + "local.get 1 "
                    + "local.get 4 "
                    + "array.copy [D return end ";

    private static final String ARRAYCOPY_GC_TYPE_F      = "local.get 0 ref.test [F if "
                    + "local.get 2 ref.cast [F struct.get [F .array "
                    + "local.get 3 "
                    + "local.get 0 ref.cast [F struct.get [F .array "
                    + "local.get 1 "
                    + "local.get 4 "
                    + "array.copy [F return end ";

    /**
     * Replacement for {@link System#arraycopy(Object, int, Object, int, int)} in GC mode. The JavaScript replacement
     * can not access the WebAssembly GC arrays. The array type is detected at runtime, frequently used types first. If
     * src is null or not an array then the code traps.
     */
    @Replace( value = "java/lang/System.arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V", gc = GcMode.GC )
    @WasmTextCode( ARRAYCOPY_GC_TYPE_C + ARRAYCOPY_GC_TYPE_OBJECT + ARRAYCOPY_GC_TYPE_B + ARRAYCOPY_GC_TYPE_I + ARRAYCOPY_GC_TYPE_J //
                    + ARRAYCOPY_GC_TYPE_S + ARRAYCOPY_GC_TYPE_Z + ARRAYCOPY_GC_TYPE_D + ARRAYCOPY_GC_TYPE_F //
                    + "unreachable" ) // null or not an array
    private static native void arraycopyGC( Object src, int srcPos, Object dest, int destPos, int length );

    /**
     * Replacement for {@link System#identityHashCode(Object)}
     */
    @Import( module = "NonGC", name = "identityHashCode", js = "(o)=>{" //
                    + "var h=o[1];" // 
                    + "while(h==0){" //
                    + "o[1]=h=Math.round((Math.random()-0.5)*0xffff);" //
                    + "}" // 
                    + "return h}" )
    static native int identityHashCode(Object x);

    /**
     * Replacement for {@link System#exit(int)}
     */
    public static void exit(int status) {
        // nothing
    }
}
